package com.credentek.fantailp.service;

import java.text.SimpleDateFormat;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Random;
import java.util.stream.Collectors;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.MailException;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.dao.UserLoginDaoImpl;
import com.credentek.fantailp.model.Menu;
import com.credentek.fantailp.entity.FTP_USER_MST;
import com.credentek.fantailp.entity.Password_Policy;
import com.credentek.fantailp.exception.PasswordPolicyRetrievalException;
import com.credentek.fantailp.exception.UserNotFoundException;
import com.credentek.fantailp.model.CheckBoxStatus;
import com.credentek.fantailp.model.PasswordPolicyResponse;
import com.credentek.fantailp.model.UserModel;
import com.credentek.fantailp.repository.ComBankMstRepository;
import com.credentek.fantailp.repository.UserLoginRepository;
import com.credentek.fantailp.util.PasswordValidator;
@Service
public class UserLoginService
{
	private static final Logger log=LogManager.getLogger(UserLoginService.class);


	private static final Random random = new Random();

	@Autowired
	UserLoginDaoImpl dao;
	@Autowired
	private UserLoginRepository userLoginRepository;


	private DateTimeFormatter otpExpirationFormatter = DateTimeFormatter.ofPattern("yyMMddHHmmss");

	@Autowired
	private JavaMailSender javaMailSender;

	@Autowired
	private ComBankMstRepository comBankMstRepository;

	@Transactional
	public UserModel validateuser(UserModel user)
	{
		//log.info("UserLIst : " + user.toString());
		String result = "Error";
		UserModel lUser = new UserModel();

		try {
			log.info("Inside service");

			FTP_USER_MST list = userLoginRepository.findByUserCd(user.getUserId());

			//log.info("User list :"+list.toString());

			if (list != null) {
				lUser.setRoleId(Utils.safeString(list.getRoleId()));
				lUser.setUserId(list.getUserCd());
				lUser.setEncryptpassword(list.getEncryptedPasswd());

				if (list.getLastLoginDt() != null) {

					lUser.setLastLoginDt(String
							.valueOf(Utils.toDate(Utils.safeString(list.getLastLoginDt()), "yyyy-MM-dd HH:mm:ss")));

				}
				Date currentDate = new Date();

				SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
				String currentDateTimeString = dateFormat.format(currentDate);

				lUser.setCurrentLoginDt(currentDateTimeString);
				lUser.setUserName(Utils.safeString(list.getUserName()));
				lUser.setTwoFactorAuthFlag(list.getTwoFactorAuthFlag());
				lUser.setLogOutDate(String.valueOf(list.getLogoutDate()));
				lUser.setAdAuthenticateFlag(list.getAdAuthenticateFlag());
				lUser.setLoginAttempts(list.getLoginAttempts());
				lUser.setDisabledUser(list.getDisabledUser());
				result="Success";
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		lUser.setErrorMessage(result);
		log.info("validate uesr result: " + result);
		return lUser;
	}

	public boolean twoFactorAuthentication(UserModel userModel) {
		log.info("Inside twoFactorAuthentication() method : " + userModel.getUserId());
		boolean sendflag=false;
		try {
			sendflag=send2FAOtpByEmail(userModel);
			return sendflag;
		} catch (Exception ex) {
			log.error("Failed to get User By User Code : " + userModel.getUserId() + ", " + ex.getMessage(), ex);
			return false;
		}

	}
	public boolean send2FAOtpByEmail(UserModel userModel) {
		String otp = generateRandomOtp();
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		boolean send2faqOtpemail=false;

		Optional<FTP_USER_MST> optionalUser = userLoginRepository.findByUserCdAndEmail(userCode, email);
		log.info("Inside twoFactorAuthentication() method : "+" OTP : [" + otp+"]");

		if (optionalUser.isPresent()) {
			FTP_USER_MST user = optionalUser.get();
			LocalDateTime otpExpiration = LocalDateTime.now().plusMinutes(10);
			String formattedOtpExpiration = otpExpiration.format(otpExpirationFormatter);
			LocalDateTime parsedOtpExpiration = LocalDateTime.parse(formattedOtpExpiration, otpExpirationFormatter);
			user.setOtp(otp);
			user.setOtpExpiration(parsedOtpExpiration);
			userLoginRepository.save(user);

			send2faqOtpemail=send2FAOtpEmail(email, otp);
			return send2faqOtpemail;
		} else {
			return false;
		}
	}	

	private String generateRandomOtp() {
		int otpValue = 100000 + random.nextInt(900000);
		return String.valueOf(otpValue);
	}

	private boolean send2FAOtpEmail(String email, String otp) {
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject("2FA OTP");
		mailMessage.setText("Your OTP for two factor authentication is: " + otp + ". OTP will be valid for 10 minutes");

		try {
			javaMailSender.send(mailMessage);
		} catch (MailException e) { 
			log.error("Error : "+e);
			return false;
		}
		return true;
	}

	public UserModel singleuser(UserModel user)
	{
		log.info("Inside method of singleuser");
		String result = "Success";
		UserModel lUser = new UserModel();
		SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy HH:mm:ss");

		try {
			log.info("Inside service");

			FTP_USER_MST list = userLoginRepository.findByUserCd(user.getUserId());

			if (list != null) {

				lUser.setRoleId(Utils.safeString(list.getRoleId()));
				lUser.setUserId(user.getUserId());
				lUser.setTwoFactorAuthFlag(list.getTwoFactorAuthFlag());
				if (list.getLastLoginDt() != null) 
				{
					lUser.setLastLoginDt(dateFormat.format(list.getLastLoginDt()));
				}
				lUser.setUserName(Utils.safeString(list.getUserName()));
				lUser.setUserAgentRole(list.getUserRoll());
				lUser.setEmail(list.getEmail());
				lUser.setBankId(list.getBankId());
				Date currentDate = new Date();

				String currentDateTimeString = dateFormat.format(currentDate);

				lUser.setCurrentLoginDt(currentDateTimeString);


				List<Object[]> menuDataList = userLoginRepository.findMenuDataByUserCd(user.getUserId());

				List<Menu> menuLists = new ArrayList<>();
				for (Object[] menuData : menuDataList) {
					Menu menu = new Menu();
					menu.setId(Utils.safeLong(menuData[0]));
					menu.setMenuId(Utils.safeString(menuData[1]));
					menu.setAction(Utils.safeString(menuData[2]));
					menuLists.add(menu);
				}

				lUser.setMenu(menuLists);

			}

		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		lUser.setErrorMessage(result);
		return lUser;
	}

	public String updateLoginDate(String userCd) {
		log.info("inside updateLoginDate userId:[" + userCd+"]");
		String msg = null;
		FTP_USER_MST userUpdate = null;
		try {

			if (userCd != null) {
				FTP_USER_MST user = userLoginRepository.findByUserCd(userCd);

				if (user != null) {
					user.setLastLoginDt(new Date());
					user.setLogoutDate(new Date());
					userUpdate = userLoginRepository.save(user);
				}
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
		}

		if (userUpdate != null) {
			msg = "Success";
			log.info("Exit from updateLoginDate: " + new Date());
		} else {
			msg = "Fail";

		}
		return msg;
	}

	@Transactional
	public UserModel validateOtpuser(UserModel user) {
		log.info("Inside method of validateOtpuser : UserLIst" + user.toString());
		String result = "Success";
		UserModel lUser = new UserModel();

		try {
			log.info("Inside service");
			String userCode = "";
			String email = "";
			String password = "";
			String encryptPassword = "";
			String encryptedPassword = "";

			FTP_USER_MST list = userLoginRepository.findByUserCd(user.getUserId());
			if (list != null) {
				userCode = list.getUserCd();
				email = list.getEmail();
				password = list.getUserPassword();
				encryptPassword = list.getEncryptedPasswd();
				lUser.setRoleId(Utils.safeString(list.getRoleId()));
				lUser.setUserId(user.getUserId());
				if (list.getLastLoginDt() != null) {
					lUser.setLastLoginDt(String.valueOf(
							Utils.toDate(Utils.safeString(list.getLastLoginDt()), "yyyy-MM-dd HH:mm:ss")
							));
				}
				lUser.setUserName(Utils.safeString(list.getUserName()));
			}

			if (userCode.equals(user.getUserId()) && email.equals(user.getEmail())) {
				result = "Success";
			} else if (userCode.equals(user.getUserId()) && password.equals(user.getUserPassword())) {

				result = "Success";
			} else {
				result = "Error";
			}
		} catch (Exception e) {
			log.error("Exception: ", e);
			result = "Error";
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			result = "Error";
		}
		lUser.setErrorMessage(result);
		return lUser;
	}


	public boolean sendOtpByEmail(UserModel userModel) {
		log.info("Inside method of sendOtpByEmail");
		String otp = generateRandomOtp();
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		boolean sendOtpemail=false;
		Optional<FTP_USER_MST> optionalUser = userLoginRepository.findByUserCdAndEmail(userCode, email);

		try {
			if (optionalUser.isPresent()) 
			{
				FTP_USER_MST user = optionalUser.get();
				user.setOtp(otp);
				user.setOtpExpiration(LocalDateTime.now().plusMinutes(10));
				userLoginRepository.save(user);

				sendOtpemail=sendOtpEmail(email, otp);
				return sendOtpemail;
			} 
			else 
			{
				return false;
			}
		}catch(Exception e)
		{
			log.error("Error : "+e);
			return false;
		}
	}

	private boolean sendOtpEmail(String email, String otp) {
		log.info("Inside method of sendOtpEmail");
		SimpleMailMessage mailMessage = new SimpleMailMessage();
		mailMessage.setTo(email);
		mailMessage.setSubject("Password Reset OTP");
		mailMessage.setText("Your OTP for password reset is: " + otp + ". OTP will be valid for 10 minutes");
		boolean re = false;
		try {
			javaMailSender.send(mailMessage);
			re = true;
		} catch (MailException e) {
			log.error("Error : "+e);

			return false;


		}
		return re;
	}

	public String validateOtp(UserModel userModel) {
		log.info("Inside method of validateOtp");
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		String otp = userModel.getOtp();
		try {
			Optional<FTP_USER_MST> userOptional = userLoginRepository.findByUserCdAndEmail(userCode, email);

			if (!userOptional.isPresent()) {
				return "User not found";
			}

			FTP_USER_MST user = userOptional.get();
			if (!user.getOtp().equals(otp)) {
				return "Invalid OTP";
			}

			LocalDateTime currentDateTime = LocalDateTime.now();
			if (user.getOtpExpiration().isBefore(currentDateTime)) {
				return "OTP has expired";
			}

			return "Success";
		} catch (Exception e) {
			return "Unexpected error occurred";
		}
	}

	public String validate2FAOtp(UserModel userModel) {
		log.info("Inside method of validate2FAOtp");
		String userCode = userModel.getUserId();
		String otp = userModel.getOtp();
		try {
			FTP_USER_MST user = userLoginRepository.findByUserCd(userCode);

			if (user == null) {
				return "User not found";
			}

			if (!user.getOtp().equals(otp)) {
				return "Invalid OTP";
			}

			LocalDateTime currentDateTime = LocalDateTime.now();
			if (user.getOtpExpiration().isBefore(currentDateTime)) {
				return "OTP has expired";
			}

			return "Success";
		} catch (Exception e) {
			log.error("Error : "+e);
			return "Unexpected error occurred";
		}
	}

	public void setPassword(UserModel userModel) {
		log.info("Inside method of setPassword");
		String email = userModel.getEmail();
		String userCode = userModel.getUserId();
		String newPassword = userModel.getUserPassword();
		try {
			Optional<FTP_USER_MST> userOptional = userLoginRepository.findByUserCdAndEmail(userCode, email);
			FTP_USER_MST user = userOptional.orElseThrow(() -> new UserNotFoundException("User not found"));

			String encryptedPassword = com.credentek.fantailp.config.Utils.encrypt(userCode, newPassword);

			user.setEncryptedPasswd(encryptedPassword);
			user.setUserPassword(newPassword);
			userLoginRepository.save(user);
		} catch (UserNotFoundException e) {
			throw e;
		} catch (Exception e) {
			throw new PasswordPolicyRetrievalException("An error occurred while setting the password");
		}
	}

	public boolean changePassword(UserModel userModel) throws UserNotFoundException {
		log.info("Inside method of changePassword");
		try {
			String oldPassword = userModel.getUserPassword();
			String userCode = userModel.getUserId();
			String newPassword = userModel.getNewPassword();
			FTP_USER_MST user = userLoginRepository.findByUserCd(userCode);

			Long policyId = 1L;
			Password_Policy passwordPolicy = getPasswordPolicyById(policyId).orElse(null);

			int minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());
			int maxPasswordLength = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

			if (!isPasswordPolicyValid2(passwordPolicy, newPassword)) {
				return false; 
			}

			if (user == null) {
				throw new UserNotFoundException("User not found");
			}

			if (!user.getUserPassword().equals(oldPassword)) {
				return false;
			}

			if (newPassword.length() < minPasswordLength || newPassword.length() > maxPasswordLength) {
				return false;
			}

			String encryptedPassword = com.credentek.fantailp.config.Utils.encrypt(userCode, newPassword);
			user.setUserPassword(newPassword);
			user.setEncryptedPasswd(encryptedPassword);
			user.setLastPasswdChangeDt(new Date());
			userLoginRepository.save(user);
			return true;

		} catch (Exception e) {
			throw new PasswordPolicyRetrievalException("Failed to change password");
		}
	}

	private boolean isPasswordPolicyValid2(Password_Policy passwordPolicy, String newPassword) {
		log.info("Inside method of isPasswordPolicyValid2");
		int minPasswordLength;
		int passNewLength = newPassword.length();
		boolean passwordPolicyValidator = true;
		CheckBoxStatus checkBoxStatus = passwordPolicy.getCheckBoxStatus();

		try {
			minPasswordLength = Integer.parseInt(passwordPolicy.getMinPasswordLength());

			if (passNewLength > 29 ||
					minPasswordLength > passNewLength ||
					(checkBoxStatus.isUppercase() && !PasswordValidator.isUppercasePresent(newPassword)) ||
					(checkBoxStatus.isNumeric() && !PasswordValidator.isNumericPresent(newPassword)) ||
					(checkBoxStatus.isSpecial() && !PasswordValidator.isSpecialCharacterPresent(newPassword))) {
				passwordPolicyValidator= false;
			}

			return passwordPolicyValidator;
		} catch (NumberFormatException e) {
			return passwordPolicyValidator; 
		}
	}

	public Optional<Password_Policy> getPasswordPolicyById(Long id) {
		return comBankMstRepository.findById(id);
	}

	public Map<String, Object> savePasswordPolicy(Password_Policy passwordPolicy) {
		log.info("Inside method of savePasswordPolicy");
		if (isPasswordPolicyValid(passwordPolicy)) {
			Optional<Password_Policy> existingPolicyOptional = getPasswordPolicyById(passwordPolicy.getId());

			if (existingPolicyOptional.isPresent()) {

				Password_Policy existingPolicy = existingPolicyOptional.get();

				existingPolicy.setPasswordExpiry(passwordPolicy.getPasswordExpiry());
				existingPolicy.setMinPasswordLength(passwordPolicy.getMinPasswordLength());
				existingPolicy.setMaxPasswordLength(passwordPolicy.getMaxPasswordLength());

				existingPolicy.setRequireUppercase(passwordPolicy.getCheckBoxStatus().isUppercase() ? "Y" : "N");
				existingPolicy.setRequireSpecial(passwordPolicy.getCheckBoxStatus().isSpecial() ? "Y" : "N");
				existingPolicy.setRequireNumeric(passwordPolicy.getCheckBoxStatus().isNumeric() ? "Y" : "N");

				CheckBoxStatus checkBoxStatus = existingPolicy.getCheckBoxStatus();

				if (checkBoxStatus == null) {
					checkBoxStatus = new CheckBoxStatus();
					existingPolicy.setCheckBoxStatus(checkBoxStatus);
				}

				checkBoxStatus.setUppercase(passwordPolicy.getCheckBoxStatus().isUppercase());
				checkBoxStatus.setNumeric(passwordPolicy.getCheckBoxStatus().isNumeric());
				checkBoxStatus.setSpecial(passwordPolicy.getCheckBoxStatus().isSpecial());

				comBankMstRepository.save(existingPolicy);

				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put("passwordExpiry", existingPolicy.getPasswordExpiry());
				dataMap.put("minPasswordLength", existingPolicy.getMinPasswordLength());
				dataMap.put("maxPasswordLength", existingPolicy.getMaxPasswordLength());

				Map<String, Object> checkBoxStatusMap = new HashMap<>();
				checkBoxStatusMap.put("uppercase", checkBoxStatus.isUppercase());
				checkBoxStatusMap.put("numeric", checkBoxStatus.isNumeric());
				checkBoxStatusMap.put("special", checkBoxStatus.isSpecial());

				dataMap.put("checkBoxStatus", checkBoxStatusMap);

				Map<String, Object> response = new HashMap<>();

				response.put("data", dataMap);
				return response;
			} else {

				Map<String, Object> dataMap = new HashMap<>();
				dataMap.put("passwordExpiry", passwordPolicy.getPasswordExpiry());
				dataMap.put("minPasswordLength", passwordPolicy.getMinPasswordLength());
				dataMap.put("maxPasswordLength", passwordPolicy.getMaxPasswordLength());

				Map<String, Object> checkBoxStatusMap = new HashMap<>();
				checkBoxStatusMap.put("requireUppercase", passwordPolicy.getCheckBoxStatus().isUppercase() ? "Y" : "N");
				checkBoxStatusMap.put("requireNumeric", passwordPolicy.getCheckBoxStatus().isNumeric() ? "Y" : "N");
				checkBoxStatusMap.put("requireSpecial", passwordPolicy.getCheckBoxStatus().isSpecial() ? "Y" : "N");

				dataMap.put("checkBoxStatus", checkBoxStatusMap);

				comBankMstRepository.save(passwordPolicy);
				Map<String, Object> response = new HashMap<>();
				response.put("message", "Password policy created successfully");
				response.put("data", dataMap);
				return response;
			}
		} else {

			Map<String, Object> errorResponse = new HashMap<>();
			errorResponse.put("error", "Invalid password policy, please check policy requirements");
			return errorResponse;
		}
	}

	private boolean isPasswordPolicyValid(Password_Policy passwordPolicy) {
		log.info("Inside method of isPasswordPolicyValid");
		int maxPasswordLength;
		String newPassword = "samplePassword"; 
		boolean passwordValidator = true;
		CheckBoxStatus checkBoxStatus = new CheckBoxStatus();

		try {
			maxPasswordLength = Integer.parseInt(passwordPolicy.getMaxPasswordLength());

			if (maxPasswordLength > 29 ||
					(checkBoxStatus.isUppercase() && !PasswordValidator.isUppercasePresent(newPassword)) ||
					(checkBoxStatus.isNumeric() && !PasswordValidator.isNumericPresent(newPassword)) ||
					(checkBoxStatus.isSpecial() && !PasswordValidator.isSpecialCharacterPresent(newPassword))) {
				passwordValidator= false;
			}

			return passwordValidator;
		} catch (NumberFormatException e) {
			return passwordValidator;
		}
	}


	public List<PasswordPolicyResponse> getpasswordPolicy() {
		log.info("Inside method of getpasswordPolicy");
		try {
			List<Password_Policy> passwordPolicies = comBankMstRepository.findAll();
			List<PasswordPolicyResponse> responseList = passwordPolicies.stream().map(PasswordPolicyResponse::new)
					.collect(Collectors.toList());

			log.info("Retrieved {} passwordPolicy from the database.", responseList.size());
			return responseList;
		} catch (Exception e) {
			log.error("An error occurred while fetching all passwordPolicy: {}", e.getMessage());
			throw new PasswordPolicyRetrievalException("Failed to retrieve passwordPolicy.");
		}
	}

	public String getMessage(int ldapStatus) {
		log.info("Inside method of getMessage");
		String msg="Login Success";
		switch (ldapStatus) {
		case -1:
			msg="Invalid User";
			break;
		case -4:
			msg="Invalid Bank";
			break;
		case -2:
			msg="Your account is Locked";
			break;
		case -5:
			msg="Your account is Inactive";
			break;
		case -3:
			msg="Your account is Locked after 3 attempts";
			break;
		case 3:
			msg="Your password is expired";
			break;
		case 5:
			msg="Your password is about to expire. Kindly change the password";
			break;
		case 100:
			msg="You are a new user";
			break;
		case 6:
			msg="Your account validity is expired";
			break;
		case 7:
			msg="You are not allowed to login in this time window";
			break;
		case 8:
			msg="You are not allowed to login today";
			break;
		case 9:
			msg="You are already logged in from another device";
			break;
		case 10:
			msg="You have entered an incorrect password";
			break;
		default:
			break;
		}
		return msg;
	}
}
