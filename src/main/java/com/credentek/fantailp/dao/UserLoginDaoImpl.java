package com.credentek.fantailp.dao;

import java.sql.Timestamp;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.servlet.http.HttpSession;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.Transaction;
import org.hibernate.query.Query;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.entity.ComSecuritylogDtl;
import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
import com.credentek.fantailp.entity.FTP_USER_MST;
import com.credentek.fantailp.entity.ParameterMst;
import com.credentek.fantailp.model.UserDetals;
import com.credentek.fantailp.model.UserModel;
import com.credentek.fantailp.util.ApplicationConstants;
import com.credentek.fantailp.util.ad_bean;

@Repository
@Transactional
public class UserLoginDaoImpl {

	private static final Logger log = LogManager.getLogger(UserLoginDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	private ad_bean adbean;


	public List<FTP_USER_MST> fetchByUserIdAndPassword() {
		log.info("Inside method of fetchByUserIdAndPassword");
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);

			query = session.createQuery("from FTP_USER_MST");
			lst = query.getResultList();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		return lst;
	}

	public List<FTP_USER_MST> fetchByUserIdAndEmailId(String userId, String emailID) {
		log.info("Inside method of fetchByUserIdAndEmailId : userId ["+userId+"]");
		Session session = null;
		Query query = null;
		List<FTP_USER_MST> lst = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);

			query = session.createQuery("from FTP_USER_MST where userId =:userId and emailID=:emailID");
			query.setParameter("userId", userId);
			query.setParameter("emailID", emailID);

			lst = query.getResultList();

		} catch (Exception e) {
			log.info("Exception : " + e);
		}
		return lst;
	}

	public void updateLogoutDate(String userId) {
		log.info("inside updateLogoutDate : userId [" + userId + "]");
		Session session = null;
		Query query = null;
		int i = 0;
		try {
			session = entityManager.unwrap(Session.class);
			query = session.createQuery("update FTP_USER_MST set logoutDate=null where userCd=:userCd ");
			query.setParameter("userCd", userId);
			i = query.executeUpdate();
			log.info("Exit from updateLogout method : Result [" + i + "]");
		} catch (Exception e) {
			log.info("Exception : " + e);
		}
	}

	public UserDetals getUserDetals(String userId) {
		log.info("inside getUserDetals : userId [" + userId + "]");
		Session hibernateSession = null;
		Query query = null;
		List<FTP_USER_MST> bankList = null;
		UserDetals userDetals = new UserDetals();
		try {
			hibernateSession = entityManager.unwrap(Session.class);

			query = hibernateSession.createQuery("FROM FTP_USER_MST where userCd=:userCd");
			query.setParameter("userCd", userId);
			bankList = query.list();
			if (bankList.size() > 0) {

				for (FTP_USER_MST comMstObj : bankList) {
					userDetals.setUser_id(comMstObj.getUserCd());
					userDetals.setUser_name(comMstObj.getUserName());
					userDetals.setUser_pass(comMstObj.getEncryptedPasswd());
				}
			}

		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);

		} catch (Exception e) {
			log.error("Exception : ", e);
		}

		log.info("end of the checkMpassFlag()");

		return userDetals;

	}

	public List getMenus(long roleID) {

		try {
			log.info("Inside method of getMenus");
			Session session = entityManager.unwrap(Session.class);
			Query query = session.createQuery(
					"SELECT cmm.menuID, cmm.menuDescription, cmm.screen_action FROM Com_Menu_Mst cmm LEFT JOIN Com_Role_Menu_Mapping crm on crm.menuID=cmm.menuID where crm.roleID=:roleID order by cmm.menuID");
			query.setParameter("roleID", String.valueOf(roleID));
			return query.getResultList();
		} catch (Exception e) {
			log.error("Exception: ", e);
			return null;
		} catch (Throwable e) {
			log.error("Throwable: ", e);
			return null;
		}
	}

	public int checkLogin(UserModel userModel) {

		log.info("In Method of checkLogin()");
		Session session = null;
		Query query1 = null;
		Query query3 = null;
		Query query6 = null;
		List<ParameterMst> parameterList = null;
		List<FTP_USER_MST> userMstList = null;
		List<ComSecuritylogDtl> comSecurityList = null;
		DateFormat dfd = new SimpleDateFormat("yyyy-MM-dd");
		int passExpCnt = 0;
		int wrnDays = 0;
		int status = ApplicationConstants.LOGIN_SUCCESS;
		String userID = "";
		String day1 = "";
		String fromTime = "";
		String totTime = "";
		Date validUpto = null;
		String hql = "";
		String encryptedPassword="";
		String[] days = { "SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY" };
		long logfailCount = 0;

		try {

			session = entityManager.unwrap(Session.class);

			try {

				hql = "FROM ParameterMst";
				query1 = session.createQuery(hql);
				parameterList = query1.list();

				for (ParameterMst parameterMst : parameterList) {
					userModel.setBusinessDate(new java.sql.Date(new Date().getTime()));
					userModel.setCurrentTime(new java.sql.Date(new Date().getTime()));
					if (parameterMst.getPassExpCnt() != 0) {
						passExpCnt = parameterMst.getPassExpCnt();
					} else {
						passExpCnt = 31;
					}
					if (parameterMst.getWrnDays() != 0) {
						wrnDays = parameterMst.getWrnDays();
					} else {
						wrnDays = 0;
					}

				}

			} catch (Exception e) {
				log.error("Exception : ", e);
			}

			encryptedPassword = Utils.encrypt(userModel.getUserId(),userModel.getUserPassword());
			query3 = session
					.createQuery("FROM FTP_USER_MST WHERE userCd= :user_id AND statUS= 'O'");
			query3.setParameter("user_id", userModel.getUserId());

			userMstList = query3.getResultList();

			String userName;
			int loginDtDiff = 0;

			if (userMstList.size() > 0 && userMstList != null) {
				for (FTP_USER_MST fMst : userMstList) {
					userModel.setUserId(fMst.getUserCd());
					userName = fMst.getUserName();
					userModel.setUserName(userName);
					userModel.setLastLoginDate(fMst.getLastLoginDt());
					userModel.setStatus(fMst.getStatus());
					userModel.setDisabledUser(fMst.getDisabledUser());
					userModel.setInactiveUser(fMst.getINACTIVE_USER());
					userModel.setAllbranchaccess(fMst.getALL_BRANCHES_ACCESS());
					Date sys_date = dfd.parse(dfd.format(new Date()));
					Date last_password_date = fMst.getLastPasswdChangeDt();
					userModel.setLoginDateDiff((int) (TimeUnit.DAYS
							.convert((sys_date.getTime() - last_password_date.getTime()), TimeUnit.MILLISECONDS)));
					userModel.setInitializePassword(fMst.getInitializePassword());
					day1 = fMst.getDay1();
					fromTime = fMst.getFromTime();
					totTime = fMst.getToTime();
					validUpto = fMst.getValidUpto();
					if (fMst.getLastLoginDt() != null) {
						Date last_login_date = fMst.getLastLoginDt();
						loginDtDiff = (int) TimeUnit.DAYS.convert((sys_date.getTime() - last_login_date.getTime()),
								TimeUnit.MILLISECONDS);
					} else {
						loginDtDiff = (int) TimeUnit.DAYS.convert((sys_date.getTime() - sys_date.getTime()),
								TimeUnit.MILLISECONDS);
					}
					///apply incrption

					if (encryptedPassword.equals(userModel.getEncryptpassword())) {

						if (loginDtDiff >= 90) {
							status = ApplicationConstants.LOGIN_VALIDITY_EXPIRED;
							userModel.setDisabledUser("Y");
							updateLogFailCount(userModel, 0);
							return status;
						}

						if ((validUpto.compareTo(new java.util.Date())) < 0) {
							status = ApplicationConstants.LOGIN_VALIDITY_EXPIRED;
							return status;
						}

						Date d = new java.util.Date();
						int day = d.getDay();
						int hours = d.getHours();
						int min = d.getMinutes();
						int hour = 0;
						int minute = 0;
						if (fromTime != null) {
							hour = Integer.parseInt(fromTime.substring(0, 2));
							minute = Integer.parseInt(fromTime.substring(3, 5));
						}
						int hr = 0;
						int mn = 0;
						if (totTime != null) {
							hr = Integer.parseInt(totTime.substring(0, 2));
							mn = Integer.parseInt(totTime.substring(3, 5));
						}
						if (day1.contains(days[day])) {
							if (((hours >= hour) && (min >= minute)) && ((hours <= hr) && (min <= mn))) {
								log.info("Valid User and time window");
							} else {
								status = ApplicationConstants.LOGIN_INVALID_TIME_WINDOW;
								log.info("ApplicationConstants.LOGIN_INVALID_TIME_WINDOW");
								updateUserProfile();
								return status;
							}
						} else {

							status = ApplicationConstants.LOGIN_INVALID_TODAY;
							updateUserProfile();
							return status;
						}
					} else {
						if (userModel.getDisabledUser() != null && userModel.getDisabledUser().equals("Y")) {
							status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
							return status;
						} else {
							status = ApplicationConstants.LOGIN_INVALID_PASSWORD;
							logfailCount = userModel.getLoginAttempts();

							if (logfailCount + 1 >= 3) {
								if (logfailCount + 1 == 3) {
									status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED_AFTER_3_ATTEMPT;
									userModel.setDisabledUser("Y");
								} else {
									status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
								}
							}

							updateLogFailCount(userModel, logfailCount);

							return status;
						}
					}
				}
			} else {
				log.info("User ID Not Found In FTP_USER_MST");
				return ApplicationConstants.LOGIN_INVALID_USER;
			}

			if (userModel.getDisabledUser() != null && userModel.getDisabledUser().equals("Y")) {
				status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
				return status;
			}
			if (userModel.getInactiveUser() != null && userModel.getInactiveUser().equals("Y")) {
				status = ApplicationConstants.LOGIN_ACCOUNT_INACTIVE;
				return status;
			}

			if (userModel.getLoginDateDiff() >= passExpCnt || "Y".equals(userModel.getInitializePassword())) {
				status = ApplicationConstants.LOGIN_PASSWORD_EXPIRED;
				return status;
			}
			if (userModel.getLoginDateDiff() > (passExpCnt - wrnDays)) {
				status = ApplicationConstants.LOGIN_PASSWORD_ABOUT_TO_EXPIRE;
				return status;
			}

			int noOfLogins = 0;
			query6 = session
					.createQuery("SELECT Count(*) From ComSecuritylogDtl Where userid = :userid And status='O'");
			query6.setParameter("userid", userID);
			comSecurityList = query6.getResultList();
			if (comSecurityList.size() > 0) {
				noOfLogins = Integer.parseInt(String.valueOf(comSecurityList.get(0)));
			}
			if (noOfLogins > 0 && userModel.getClearLastLogin() == false) {
				status = ApplicationConstants.LOGIN_ALREADY_LOGGED;
				return status;
			}

		} catch (Exception e) {
			log.error("ERROR IN :-checkLogin ", e);
			status = ApplicationConstants.LOGIN_INVALID_USER;
		}
		return status;
	}

	public int checkLoginLDAP(UserModel userModel) {

		log.info("In checkLoginLDAP()");
		Session session = null;
		Query query = null;
		Query query6 = null;
		List<ParameterMst> paramMst = null;
		List<ComSecuritylogDtl> comSecurityList = null;
		int passExpCnt = 0;
		int wrnDays = 0;
		int status = ApplicationConstants.LOGIN_SUCCESS;
		String userID = "";
		DateFormat dfd = new SimpleDateFormat("yyyy-MM-dd");
		String day1 = "";
		String fromTime = "";
		String totTime = "";
		Date validUpto = null;
		String hql = "";
		boolean userAuth = false;
		String[] days = { "SUNDAY", "MONDAY", "TUESDAY", "WEDNESDAY", "THURSDAY", "FRIDAY", "SATURDAY", "SUNDAY" };
		long logfailCount = 0;

		try {
			session = entityManager.unwrap(Session.class);

			query = session.createQuery("From ParameterMst");
			paramMst = query.list();
			for (ParameterMst pMst : paramMst) {
				userModel.setBusinessDate(new java.sql.Date(new Date().getTime()));
				userModel.setCurrentTime(new java.sql.Date(new Date().getTime()));
				if (pMst.getPassExpCnt() != 0) {
					passExpCnt = pMst.getPassExpCnt();
				} else {
					passExpCnt = 31;
				}
				if (pMst.getWrnDays() != 0) {
					wrnDays = pMst.getWrnDays();
				} else {
					wrnDays = 0;
				}

			}
			userID = userModel.getUserId();

			try {
				String dom = getDomName();
				String urlNameProvider = getLDAP_URL_Provider();
				userAuth = adbean.authenticateUser(userID, userModel.getUserPassword(), dom,
						urlNameProvider);
				log.info("userAuth Status " + userAuth);
			} catch (Exception e) {
				log.error("msg", e);

			}
			if (userAuth) {

				int count = 0;

				hql = "Select count(1) from FTP_USER_MST where userCd=:user_id";
				query = session.createQuery(hql);
				query.setParameter("user_id", userID);
				count = ((Number) query.uniqueResult()).intValue();

				if (count == 0) {
					log.info("User ID Not Found In FTP_USER_MST");
					return ApplicationConstants.LOGIN_INVALID_USER;
				}

				hql = "from FTP_USER_MST where statUS='O' AND userCd=:user_id";

				String userName1;
				int loginDtDiff = 0;
				List<FTP_USER_MST> userMst = null;
				query = session.createQuery(hql);
				query.setParameter("user_id", userID);
				userMst = query.list();
				if (userMst.size() > 0 && userMst!=null) {
					for (FTP_USER_MST fMst : userMst) {
						userModel.setUserId(fMst.getUserCd());
						userName1 = fMst.getUserName();
						userModel.setUserName(userName1);
						userModel.setLastLoginDate(fMst.getLastLoginDt());
						userModel.setStatus(fMst.getStatus());
						userModel.setDisabledUser(fMst.getDisabledUser());
						userModel.setInactiveUser(fMst.getINACTIVE_USER());
						userModel.setAllbranchaccess(fMst.getALL_BRANCHES_ACCESS());
						Date sys_date = dfd.parse(dfd.format(new Date()));
						Date last_password_date = fMst.getLastPasswdChangeDt();
						userModel.setLoginDateDiff((int) (TimeUnit.DAYS
								.convert((sys_date.getTime() - last_password_date.getTime()), TimeUnit.MILLISECONDS)));
						userModel.setInitializePassword(fMst.getInitializePassword());
						day1 = fMst.getDay1();
						fromTime = fMst.getFromTime();
						totTime = fMst.getToTime();
						validUpto = fMst.getValidUpto();
						if (fMst.getLastLoginDt() != null) {
							Date last_login_date = fMst.getLastLoginDt();
							loginDtDiff = (int) TimeUnit.DAYS.convert((sys_date.getTime() - last_login_date.getTime()),
									TimeUnit.MILLISECONDS);
						} else {
							loginDtDiff = (int) TimeUnit.DAYS.convert((sys_date.getTime() - sys_date.getTime()),
									TimeUnit.MILLISECONDS);
						}
						if (loginDtDiff >= 90) {
							status = ApplicationConstants.LOGIN_VALIDITY_EXPIRED;
							userModel.setDisabledUser("Y");
							updateLogFailCount(userModel, 0);
							log.info("Login validity expired before " + (loginDtDiff - 90) + " Days");
							return status;
						}

						if ((validUpto.compareTo(new java.util.Date())) < 0) {
							status = ApplicationConstants.LOGIN_VALIDITY_EXPIRED;
							return status;
						}

						Date d = new java.util.Date();
						int day = d.getDay();
						int hours = d.getHours();
						int min = d.getMinutes();
						int hour = 0;
						int minute = 0;
						if (fromTime != null) {
							hour = Integer.parseInt(fromTime.substring(0, 2));
							minute = Integer.parseInt(fromTime.substring(3, 5));
						}
						int hr = 0;
						int mn = 0;
						if (totTime != null) {
							hr = Integer.parseInt(totTime.substring(0, 2));
							mn = Integer.parseInt(totTime.substring(3, 5));
						}
						if (day1.contains(days[day])) {
							if (((hours >= hour) && (min >= minute)) && ((hours <= hr) && (min <= mn))) {
								log.info("Valid User and time window");
							} else {
								status = ApplicationConstants.LOGIN_INVALID_TIME_WINDOW;
								log.info("ApplicationConstants.LOGIN_INVALID_TIME_WINDOW");
								updateUserProfile();
								return status;
							}
						} else {

							status = ApplicationConstants.LOGIN_INVALID_TODAY;
							updateUserProfile();
							return status;
						}
					}
				} else {
					log.info("User ID Not Found In FTP_USER_MST");
					return ApplicationConstants.LOGIN_INVALID_USER;
				}
				if (userModel.getDisabledUser() != null && userModel.getDisabledUser().equals("Y")) {
					status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
					return status;
				}
				if (userModel.getInactiveUser() != null && userModel.getInactiveUser().equals("Y")) {
					status = ApplicationConstants.LOGIN_ACCOUNT_INACTIVE;
					return status;
				}

				int noOfLogins = 0;
				query6 = session
						.createQuery("SELECT Count(*) From ComSecuritylogDtl Where userid=:userid And status='O'");
				query6.setParameter("userid", userID);
				comSecurityList = query6.getResultList();
				if (comSecurityList.size() > 0) {
					noOfLogins = Integer.parseInt(String.valueOf(comSecurityList.get(0)));
				}
				if (noOfLogins > 0 && userModel.getClearLastLogin() == false) {
					status = ApplicationConstants.LOGIN_ALREADY_LOGGED;
					return status;
				}

			} else {
				if (userModel.getDisabledUser() != null && userModel.getDisabledUser().equals("Y")) {
					status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
					return status;
				} else {
					status = ApplicationConstants.LOGIN_INVALID_PASSWORD;
					logfailCount = userModel.getLoginAttempts();
					// if (logfailCount > 3)
					if (logfailCount + 1 >= 3) {
						if (logfailCount + 1 == 3) {
							status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED_AFTER_3_ATTEMPT;
							userModel.setDisabledUser("Y");
						} else {
							status = ApplicationConstants.LOGIN_ACCOUNT_LOCKED;
						}
					}

					updateLogFailCount(userModel, logfailCount);

					return status;
				}
			}

		} catch (Exception e) {
			log.error("msg", e);
			status = ApplicationConstants.LOGIN_INVALID_USER;
			return status;
		}
		log.info("End of checkLoginLDAP method "+status);
		return status;
	}

	public String getDomName() {
		log.info("In getDomName()");
		String domName = "";
		Session hibernateSession = null;
		Query query = null;
		List<Com_Gen_Param_Mst> genMstList = null;
		try {

			hibernateSession = entityManager.unwrap(Session.class);
			query = hibernateSession.createQuery("from Com_Gen_Param_Mst where parameter_name= :parameter_name");
			query.setParameter("parameter_name", "LDAP_DOMAIN");
			genMstList = query.list();
			if (genMstList.size() > 0) {
				for (Com_Gen_Param_Mst obj : genMstList) {
					domName = obj.getParameterValue();
				}
			}
		} catch (Exception e) {
			log.error("Exception : ", e);
		}
		return domName;
	}

	public String getLDAP_URL_Provider() {
		log.info("In getDomName()");
		String ldapUrlName = "";

		Session hibernateSession = null;
		Query query = null;
		List<Com_Gen_Param_Mst> genMstList = null;
		try {

			hibernateSession = entityManager.unwrap(Session.class);
			query = hibernateSession.createQuery("from Com_Gen_Param_Mst where parameter_name= :parameter_name");
			query.setParameter("parameter_name", "LDAP_PROVIDER_URL");
			genMstList = query.list();
			if (genMstList.size() > 0) {
				for (Com_Gen_Param_Mst obj : genMstList) {
					ldapUrlName = obj.getParameterValue();
				}
			}

		} catch (Exception e) {
			log.error("Exception : ", e);
		}
		return ldapUrlName;
	}

	@SuppressWarnings("unchecked")
	private void updateLogFailCount(UserModel login, long logfailCount) {

		log.info("In updateLogFailCount()");
		Session hbSession = null;
		Query<FTP_USER_MST> query = null;

		try {

			hbSession = entityManager.unwrap(Session.class);
			query = hbSession.createQuery(
					"UPDATE FTP_USER_MST set loginAttempts=:loginAttempts, disabledUser =:disableFlag WHERE userCd =:userId");
			query.setParameter("loginAttempts", logfailCount + 1);
			query.setParameter("disableFlag", login.getDisabledUser().trim());
			query.setParameter("userId", login.getUserId());

			query.executeUpdate();

		} catch (Exception e) {
			log.info("ERROR", e);
		}
	}

	private void updateUserProfile() {

		log.info("In updateUserProfile()");
		Session hbSession = null;
		Query query1 = null;
		Query query3 = null;

		List<FTP_USER_MST> listquery1 = null;
		long logfailCount = 0;
		HttpSession httpsession = null;
		String userID = httpsession.getAttribute("userID").toString();
		String loginOk = httpsession.getAttribute("loginentityManagerOk").toString();

		try {
			hbSession = entityManager.unwrap(Session.class);
			query1 = hbSession.createQuery("FROM FTP_USER_MST WHERE userCd=:user_id");
			query1.setParameter("user_id", userID);
			listquery1 = query1.getResultList();
			if (listquery1.size() > 0) {
				for (FTP_USER_MST mst : listquery1) {
					logfailCount = mst.getLoginAttempts();
				}
			}

			if (loginOk.equals("Y")) {

				Object obj = hbSession.load(FTP_USER_MST.class, userID);
				Date todayDate = new Date();
				FTP_USER_MST ftpUserMst = (FTP_USER_MST) obj;
				ftpUserMst.setLastLoginDt(new Timestamp(todayDate.getTime()));
				ftpUserMst.setLoginAttempts((long) 0);
				hbSession.getTransaction().commit();

			} else {

				query3 = hbSession.createQuery(
						"UPDATE FTP_USER_MST SET loginAttempts = CASE WHEN :login_attempts 999 THEN -1 ELSE :login_attemptss END + 1 WHERE userCd=:userid");
				query3.setParameter("login_attempts", logfailCount);
				query3.setParameter("login_attemptss", logfailCount);
				query3.setParameter("userid", userID.trim());
				query3.executeUpdate();
				hbSession.getTransaction().commit();

			}

		} catch (Exception e) {
			log.error("ERROR", e);
		}
	}

	public String resetResendOtpCounter(String l_userID) {
		log.info("In resetResendOtpCounter()");
		String result = "";
		Session session = null;
		Query query1 = null;
		List list1 = null;
		List<Integer> list2 = null;

		try {
			session = entityManager.unwrap(Session.class);
			session.getTransaction().begin();
			query1 = session.createQuery("UPDATE FTP_USER_MST SET resendOtpCounter=:resendOtpCounter WHERE userCd=:userID");

			query1.setParameter("resendOtpCounter", 0);
			query1.setParameter("userID", l_userID);
			int i = query1.executeUpdate();

			if (i > 0) {
				log.info("Reset OTP counter reset sucessfully ");
				result = "SUCCESS";
			}
			session.getTransaction().commit();
		} catch (Exception e) {
			session.getTransaction().rollback();
			log.error("Exception : ", e);
		} 
		return result;
	}

	
	public String storeOtpInDB(String l_GeneratedOtp, String userID) {
		log.info("Inside storeOtpInDB of LoginDaoImpl");
		Session hbSession1 = null;
		Transaction txn = null;
		Query query1 = null;
		try {

			hbSession1 =entityManager.unwrap(Session.class);
			query1 = hbSession1.createQuery("UPDATE FTP_USER_MST set otp =:otp where userCd=:userID");

			query1.setParameter("otp", l_GeneratedOtp);
			query1.setParameter("userID", userID);
			int updateCnt = query1.executeUpdate();
			txn.commit();
			if (updateCnt > 0) {
				log.info("SUCCESS:OTP has been sent to your registered mobile number and store in DB.");
			} else {
				log.info("ERROR:Currently not able to Generate OTP. Please try again later.");
			}
		} catch (Exception e) {
			log.error("ERROR", e);
			hbSession1.getTransaction().rollback();

		} 
		return "SUCCESS";

	}

	public void resetLoginAttempt(String userId) 
	{
		log.info("In resetLoginAttempt method");
		Session session = null;
		Query query1 = null;
		try {
			session = entityManager.unwrap(Session.class);
			query1 = session.createQuery("UPDATE FTP_USER_MST SET loginAttempts='0' WHERE userCd=:userId");
			query1.setParameter("userId", userId);
			query1.executeUpdate();
		} 
		catch (Exception e) 
		{
			log.error("ERROR : ", e);
		} 

	}

	public void resetDisableflag(String userId) 
	{
		log.info("In resetDisableflag method");
		Session session = null;
		Query query1 = null;
		try {
			session = entityManager.unwrap(Session.class);
			query1 = session.createQuery("UPDATE FTP_USER_MST SET disabledUser='Y' WHERE userCd=:userId");

			query1.setParameter("userId", userId);
			query1.executeUpdate();
		} 
		catch (Exception e) 
		{
			log.error("ERROR : ", e);
		} 

	}
}
