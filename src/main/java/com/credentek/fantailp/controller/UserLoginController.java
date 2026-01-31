package com.credentek.fantailp.controller;

import java.awt.image.BufferedImage;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.ObjectFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import com.credentek.fantailp.dao.UserLoginDaoImpl;
import com.credentek.fantailp.entity.Password_Policy;
import com.credentek.fantailp.exception.UserNotFoundException;
import com.credentek.fantailp.model.PasswordPolicyResponse;
import com.credentek.fantailp.model.UserModel;
import com.credentek.fantailp.service.JwtUserDetailsService;
import com.credentek.fantailp.service.UserLoginService;
import com.credentek.fantailp.util.CaptchaResponse;
import com.credentek.fantailp.util.CaptchaUtil;
import com.credentek.fantailp.util.CustomResponse;
import com.credentek.fantailp.util.DataLoader;
import com.credentek.fantailp.util.Decrypt;
import com.credentek.fantailp.util.PasswordValidator;
import com.credentek.fantailp.config.TokenManager;

@RestController
@CrossOrigin("*")
public class UserLoginController {

	private static final Logger log=LogManager.getLogger(UserLoginController.class);


	@Autowired
	private UserLoginService userLoginService;

	@Autowired
	UserLoginDaoImpl dao;

	@Autowired
	ObjectFactory<HttpSession> httpSessionFactory;

	@Autowired
	private CaptchaUtil captchaUtil;

	@Autowired
	private Environment env;

	@Autowired
	private JwtUserDetailsService userDetailsService;
	@Autowired
	private TokenManager tokenManager;
	@Autowired
	private HttpServletRequest request;

	private final Map<String, String> parameterMap;


	@Autowired
	public UserLoginController(DataLoader dataLoader) {
		this.parameterMap = dataLoader.getParameterMap();
	}

	private final Map<String, String> captchaTokenMap = new HashMap<>();

	@Autowired
	private HttpSession session;

	@PostMapping("/login")
	public ResponseEntity<UserModel> login(@RequestBody UserModel user) {
		log.info(" Inside User Details login: ");
		String msg = "";
		String captcha="";
		String userEnterCaptcha ="";
		String decrptdUser = "";
		String decrptdPass = "";

		if ("Y".equals(user.getCaptchaFlag()) && user.getCaptchaFlag()!=null ) 
		{
			captcha = captchaTokenMap.get(user.getCaptchaToken());
			userEnterCaptcha = user.getUserEnteredCaptcha();
			if(captcha != null && !(captcha.replace(" ", "")).equals(userEnterCaptcha)) {
				log.info("Invalid Captcha");
				UserModel response = new UserModel();
				response.setMessage("Invalid Captcha");
				tokenManager.invalidateLastLogin(user.getUserId());
				return ResponseEntity.status(HttpStatus.OK).body(response);
			}

		}
		if (user.getUserId().length() > 0) {
			try {

				try {
					decrptdUser = Decrypt.decryptedData(user.getUserId()).replace("\"", "");
				} catch (Exception e1) {
					log.error("Exception", e1);
				}

			} catch (Exception e) {
				log.error("Exception", e);		
			}
		}


		if (user.getUserPassword().length() > 0) {

			try {
				decrptdPass = Decrypt.decryptedData(user.getUserPassword()).replace("\"", "");
			} catch (Exception e1) {
				log.error("Exception", e1);
			}
		}

		user.setUserId(decrptdUser);

		UserModel validateUser = userLoginService.validateuser(user);

		validateUser.setUserPassword(decrptdPass);
		user.setRoleId(validateUser.getRoleId());
		String jwtToken = "";

		//log.error("validateUser :"+validateUser.toString());	

		if ("Success".equals(validateUser.getErrorMessage())) 
		{

			if("Y".equals(validateUser.getAdAuthenticateFlag()))
			{
				int ldapStatus=dao.checkLoginLDAP(validateUser);

				if(ldapStatus==0)
				{
					dao.resetLoginAttempt(user.getUserId());
					user.setErrorMessage("Success");
					user.setMessage(userLoginService.getMessage(ldapStatus));
				}
				else
				{
					user.setErrorMessage("error");
					user.setMessage(userLoginService.getMessage(ldapStatus));
					return ResponseEntity.status(HttpStatus.OK).body(user);
				}
			}
			else
			{
				int normalLoginStatus=dao.checkLogin(validateUser);


				if(normalLoginStatus==0)
				{
					dao.resetLoginAttempt(user.getUserId());
					user.setErrorMessage("Success");
					user.setMessage(userLoginService.getMessage(normalLoginStatus));
				}
				else
				{
					user.setErrorMessage("error");
					user.setMessage(userLoginService.getMessage(normalLoginStatus));
					return ResponseEntity.status(HttpStatus.OK).body(user);
				}

			}
			if ("Y".equals(validateUser.getTwoFactorAuthFlag())) {
				boolean twoFactorAuthenticationStatus = userLoginService.twoFactorAuthentication(user);
				if (twoFactorAuthenticationStatus) 
				{
					user.setTwoFactorAuthFlag(validateUser.getTwoFactorAuthFlag());
				}else 
				{
					user.setMessage("Email session timeout");
					user.setErrorMessage("error");
					return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(user);
				}
			}
		
			UserModel response=performLogin(user);


			if("Success".equals(response.getErrorMessage())) {
				dao.updateLogoutDate(validateUser.getUserId());	
				response.setMessage(response.getMessage());
				final UserDetails userDetails = userDetailsService.loadUserByUsername(user.getUserId());

				jwtToken = tokenManager.generateJwtToken(userDetails, response);
				if(jwtToken == null) {
					return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
				}
				response.setJwtToken(jwtToken);
				return ResponseEntity.status(HttpStatus.OK).body(response);
			}
		} else {
			if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
				msg = "Sorry. You have entered an incorrect username/password";
			} else {
				msg = validateUser.getMessage();
			}
			user.setMessage(msg);
		}

		user.setErrorMessage(validateUser.getErrorMessage());
		return ResponseEntity.status(HttpStatus.OK).body(user);
	}

	private UserModel performLogin(UserModel user) {
		log.info("Inside method of performLogin");
		UserModel lUser = null;
		String msg = "";
		HttpSession session = httpSessionFactory.getObject();

		try {
			lUser = userLoginService.singleuser(user);
			if ("Success".equals(lUser.getErrorMessage())) {
				msg = "Hello " + lUser.getUserName();
				user.setLastLoginDt(lUser.getLastLoginDt());
				user.setMenu(lUser.getMenu());
				user.setMessage(msg);
				user.setUserName(lUser.getUserName());
				user.setUserPassword("");
				user.setErrorMessage(lUser.getErrorMessage());
				user.setTwoFactorAuthFlag(lUser.getTwoFactorAuthFlag());
				user.setCurrentLoginDt(lUser.getCurrentLoginDt()); 
				user.setEmail(lUser.getEmail());
				user.setRoleId(lUser.getRoleId());
				user.setUserAgentRole(lUser.getUserAgentRole()); 
				user.setBankId(lUser.getBankId());
				user.setCurrentLoginDt(lUser.getCurrentLoginDt());
				session.setAttribute("userID", lUser.getUserId()); 
				session.setAttribute("username", lUser.getUserName()); 
				session.setAttribute("lastlogin", lUser.getLastLoginDt());
				session.setAttribute("role", lUser.getRoleId()); 

				session.getAttribute("userID");
				return user;
			} else {
				if (lUser.getMessage() == null || lUser.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect user name/password";
				} else {
					msg = lUser.getMessage();
				}
				user.setMessage(msg);
			}
			user.setErrorMessage(lUser.getErrorMessage());
		} catch (Exception e) {
			log.error("Exception: ", e);
			msg = "Sorry " + user.getUserId() + ", Unable to login due to a technical issue. Please try again later!";
			user.setMessage(msg);
			user.setErrorMessage(msg);
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			msg = "Sorry " + user.getUserId() + ", Unable to login due to a technical issue. Please try again later!";
			user.setMessage(msg);
			user.setErrorMessage(msg);
		}

		user.setUserPassword("");

		return user;
	}

	@PostMapping("/logOut")
	public String logoutUser(@RequestBody UserModel user) {
		log.info("logoutUser Details: " + user.getUserId());
		String msg = null;
		try {
			String tokenHeader = request.getHeader("Authorization");
			if (tokenHeader == null || !tokenHeader.startsWith("Bearer ")) {
				return "Invalid or missing token";
			}
			String token = tokenHeader.substring(7);
			msg = userLoginService.updateLoginDate(user.getUserId());
			if(msg.equals("Success")) {

				String invalidateJwtToken = tokenManager.invalidateJwtToken(token, user.getUserId());
			}

			session.invalidate();
		} catch (Exception e) {
			log.error("Error", e);
		}
		return msg;
	}

	@GetMapping("/captcha")
	public ResponseEntity<CaptchaResponse> getCaptchas() 
	{
		String cFlag = parameterMap.get("CAPTCHA_FLAG"); 

		if (cFlag != null && cFlag.equals("Y")) {
			String captchaText = captchaUtil.generateCaptchaText();
			BufferedImage captchaImage = captchaUtil.generateCaptchaImage(captchaText);

			if (captchaImage != null) {
				String base64Image = captchaUtil.encodeImageToBase64(captchaImage);
				String captchaToken = UUID.randomUUID().toString();

				captchaTokenMap.put(captchaToken, captchaText);

				HttpHeaders headers = new HttpHeaders();
				headers.setContentType(MediaType.APPLICATION_JSON);

				CaptchaResponse captchaResponse = new CaptchaResponse(base64Image, captchaToken, cFlag);

				return new ResponseEntity<>(captchaResponse, headers, HttpStatus.OK);
			} else {
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} else {
			CaptchaResponse captchaResponse = new CaptchaResponse("", "", cFlag);
			return ResponseEntity.ok(captchaResponse);
		}
	}

	@PostMapping("/sendOtp")
	public ResponseEntity<CustomResponse<String>> sendOtp(@RequestBody UserModel userModel) {
		try {
			String msg;

			String decrptdUser = "";
			String decrptdPass = "";

			Decrypt dec = new Decrypt();

			if (userModel.getUserId().length() > 0) {
				try {
					try {
						decrptdUser = dec.decryptedData(userModel.getUserId()).replace("\"", "");
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				} catch (Exception e) {
					log.error("Exception", e);
				}
			}



			userModel.setUserId(decrptdUser);

			UserModel validateUser = userLoginService.validateOtpuser(userModel);
			if ("Success".equals(validateUser.getErrorMessage())) {
				boolean success = userLoginService.sendOtpByEmail(userModel);

				if (success) {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
				} else {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("fail", null));
				}
			} else {
				if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect User Name/Email Id";
				} else {
					msg = validateUser.getMessage();
				}
				userModel.setMessage(msg);
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(msg, null));
			}
		} catch (Exception e) {
			log.error("Error : "+e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("Internal server error", null));
		}
	}

	@PostMapping("/validateOtp")
	public ResponseEntity<CustomResponse<String>> validateOtp(@RequestBody UserModel userModel) {
		try {

			String decrptdUser = "";

			Decrypt dec = new Decrypt();

			if (userModel.getUserId().length() > 0) {
				try {
					try {
						decrptdUser = dec.decryptedData(userModel.getUserId()).replace("\"", "");
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				} catch (Exception e) {
					log.error("Exception", e);
				}
			}

			userModel.setUserId(decrptdUser);
			String validationMessage = userLoginService.validateOtp(userModel);

			if ("Success".equals(validationMessage)) {
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
			} else {
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(validationMessage, null));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
	}

	@PostMapping("/validate2FAOtp")
	public ResponseEntity<UserModel> validate2FAOtp(@RequestBody UserModel userModel) {
		try {

			String decrptdUser = "";
			String decrptdPass = "";

			Decrypt dec = new Decrypt();

			if (userModel.getUserId().length() > 0) {
				try {
					try {
						decrptdUser = dec.decryptedData(userModel.getUserId()).replace("\"", "");
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				} catch (Exception e) {
					log.error("Exception", e);
				}
			}

			if (userModel.getUserPassword().length() > 0) {
				try {
					decrptdPass = dec.decryptedData(userModel.getUserPassword()).replace("\"", "");
				} catch (Exception e1) {
					log.error("Exception", e1);
				}
			}

			userModel.setUserId(decrptdUser);
			userModel.setUserPassword(decrptdPass);

			String validationMessage = userLoginService.validate2FAOtp(userModel);
			if ("Success".equals(validationMessage)) {
				return ResponseEntity.ok(performLogin(userModel));
			} else {
				UserModel response = new UserModel();
				response.setMessage("Authentication Failed,You have entered an incorrect otp");

				return ResponseEntity.ok(response);
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}

	public ResponseEntity<String> twoFactorAuthentication(@RequestBody UserModel userModel) {
		try {
			boolean twoFactorAuthenticationSatus = userLoginService.twoFactorAuthentication(userModel);
			if (twoFactorAuthenticationSatus) {
				return ResponseEntity.status(HttpStatus.OK).body("success");
			} else {
				return ResponseEntity.status(HttpStatus.OK).body("Failed to authenticate");
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body("An error occurred");
		}
	}

	@PostMapping("/setPassword")
	public ResponseEntity<CustomResponse<String>> setPassword(@RequestBody UserModel userModel) {
		try {

			String decrptdUser = "";
			String decrptdPass = "";

			Decrypt dec = new Decrypt();

			if (userModel.getUserId().length() > 0) {
				try {
					try {
						decrptdUser = dec.decryptedData(userModel.getUserId()).replace("\"", "");
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				} catch (Exception e) {
					log.error("Exception", e);
				}
			}

			if (userModel.getUserPassword().length() > 0) {
				try {
					decrptdPass = dec.decryptedData(userModel.getUserPassword()).replace("\"", "");
				} catch (Exception e1) {
					log.error("Exception", e1);
				}
			}

			userModel.setUserId(decrptdUser);
			userModel.setUserPassword(decrptdPass);

			userLoginService.setPassword(userModel);
			return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
		} catch (UserNotFoundException e) {
			return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(e.getMessage(), null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
	}

	@PostMapping("/changePassword")
	public ResponseEntity<CustomResponse<List<String>>> changePassword(@RequestBody UserModel userModel) {
		try {
			String msg = "";

			String decrptdUser = "";
			String decrptdPass = "";
			String decrptdNewPass = "";

			Decrypt dec = new Decrypt();

			if (userModel.getUserId().length() > 0) {
				try {
					try {
						decrptdUser = dec.decryptedData(userModel.getUserId()).replace("\"", "");
					} catch (Exception e1) {
						e1.printStackTrace();
					}

				} catch (Exception e) {
					log.error("Exception", e);
				}
			}

			if (userModel.getUserPassword().length() > 0) {
				try {
					decrptdPass = dec.decryptedData(userModel.getUserPassword()).replace("\"", "");
				} catch (Exception e1) {
					log.error("Exception", e1);
				}
			}

			if (userModel.getNewPassword().length() > 0) {
				try {
					decrptdNewPass = dec.decryptedData(userModel.getNewPassword()).replace("\"", "");
				} catch (Exception e1) {
					log.error("Exception", e1);
				}
			}

			userModel.setUserId(decrptdUser);
			userModel.setUserPassword(decrptdPass);
			userModel.setNewPassword(decrptdNewPass);

			UserModel validateUser = userLoginService.validateOtpuser(userModel);

			if ("Success".equals(validateUser.getErrorMessage())) {
				boolean passwordChanged = userLoginService.changePassword(userModel);

				if (passwordChanged) {
					return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>("success", null));
				} else {
					Long policyId = 1L; 
					Password_Policy passwordPolicy = userLoginService.getPasswordPolicyById(policyId).orElseThrow(
							() -> new UserNotFoundException("Password policy not found with ID: " + policyId));
					int minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());
					int maxPasswordLength = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

					List<String> errorMessages = new ArrayList<>();


					if ("Y".equals(passwordPolicy.getRequireUppercase())
							&& !PasswordValidator.isUppercasePresent(userModel.getNewPassword())) {
						errorMessages.add("- Uppercase Letter is required");
					}

					if ("Y".equals(passwordPolicy.getRequireNumeric())
							&& !PasswordValidator.isNumericPresent(userModel.getNewPassword())) {
						errorMessages.add("- Numeric Character is required");
					}

					if ("Y".equals(passwordPolicy.getRequireSpecial())
							&& !PasswordValidator.isSpecialCharacterPresent(userModel.getNewPassword())) {
						errorMessages.add("- Special Character is required");
					}


					if (userModel.getNewPassword().length() < minPasswordLength) {
						errorMessages.add("- Minimum password length is " + minPasswordLength);
					}


					if (userModel.getNewPassword().length() > maxPasswordLength) {
						errorMessages.add("- Maximum password length is " + maxPasswordLength);
					}

					if (!errorMessages.isEmpty()) {
						String listAsString = errorMessages.toString().replace(",", "\n").replace("[", "").replace("]",
								"");
						return ResponseEntity.status(HttpStatus.BAD_REQUEST)
								.body(new CustomResponse<>(listAsString, null));
					} else {

					}
				}
			} else {
				if (validateUser.getMessage() == null || validateUser.getMessage().isEmpty()) {
					msg = "Sorry, You have entered an incorrect User Name/Password";
				} else {
					msg = validateUser.getMessage();
				}
				userModel.setMessage(msg);
				return ResponseEntity.status(HttpStatus.OK).body(new CustomResponse<>(msg, null));
			}
		} catch (UserNotFoundException e) {
			return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new CustomResponse<>(e.getMessage(), null));
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>("An error occurred", null));
		}
		return null;
	}

	@PostMapping("/setPasswordPolicy")
	public ResponseEntity<CustomResponse<Map<String, Object>>> setPasswordPolicy(
			@RequestBody Password_Policy passwordPolicy) {
		try {

			if (passwordPolicy.getPasswordExpiry() == null || passwordPolicy.getPasswordExpiry().isEmpty()
					|| passwordPolicy.getMinPasswordLength() == null
					|| passwordPolicy.getMinPasswordLength().isEmpty()) {
				return ResponseEntity.badRequest()
						.body(new CustomResponse<>("Please Pass Appropriate Parameters", null));
			}

			Map<String, Object> setPasswordPolicy = userLoginService.savePasswordPolicy(passwordPolicy);

			if (setPasswordPolicy.containsKey("error")) {
				return ResponseEntity.badRequest()
						.body(new CustomResponse<>(setPasswordPolicy.get("error").toString(), null));
			} else {
				return ResponseEntity.ok()
						.body(new CustomResponse<>("Password updated successfully", setPasswordPolicy));
			}
		} catch (Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<Map<String, Object>>("An error occurred", null));
		}
	}

	@GetMapping("/getPassword")
	public ResponseEntity<CustomResponse<List<PasswordPolicyResponse>>> getCityCode() {
		log.info("Inside getPassword");
		try {
			List<PasswordPolicyResponse> passwordPolicyResponses = userLoginService.getpasswordPolicy();

			if (!passwordPolicyResponses.isEmpty()) {
				log.info("getPassword: {} results", passwordPolicyResponses.size());
				return ResponseEntity.status(HttpStatus.OK)
						.body(new CustomResponse<>(env.getProperty("data.found"), passwordPolicyResponses));
			} else {
				log.info("getPassword.");
				return ResponseEntity.status(HttpStatus.OK)
						.body(new CustomResponse<>(env.getProperty("data.notFound"), null));
			}
		} catch (Exception e) {
			log.error("Error occurred during getPassword:", e);
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
					.body(new CustomResponse<>(env.getProperty("server.error.msg"), null));
		}
	}

}
