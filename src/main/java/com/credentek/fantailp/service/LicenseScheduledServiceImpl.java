package com.credentek.fantailp.service;

import java.text.SimpleDateFormat;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.temporal.ChronoUnit;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.core.ComGenParamMst;
import com.credentek.fantailp.core.Sequence;
import com.credentek.fantailp.dao.AuthorDao;
import com.credentek.fantailp.entity.ComBankMst;
import com.credentek.fantailp.entity.Ftp_License_Component_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;

@Service
public class LicenseScheduledServiceImpl {

	private static final Logger log = LogManager.getLogger(LicenseScheduledServiceImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	private ComGenParamMst comGenParamMst;

	@Autowired
	private AuthorDao authorDao;

	@Autowired
	private CommonService commonService;

	@Autowired
	private Sequence mSequnce;

	private long mThreadID;

	protected String mMsg = "";

	Map<String, String> genParamMap = new HashMap<>();

	@Autowired
	public LicenseScheduledServiceImpl(ComGenParamMst comGenParamMst) {
		this.comGenParamMst = comGenParamMst;
		genParamMap = comGenParamMst.getParameterValue();
	}

	public List<Ftp_License_Pre_Allocation_Mst> findNamedPoolRecords() {
		log.info("Inside findNamedPoolRecords() ");

		Session session = null;
		Query query = null;
		String sql = "";
		List<Ftp_License_Pre_Allocation_Mst> list = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);
			sql = "FROM Ftp_License_Pre_Allocation_Mst WHERE activeFlag = 'Y' AND authStatus = 'A'";
			query = session.createQuery(sql);
			list = query.getResultList();
			log.info("Found a list size for the named pool license : " + list.size());

		} catch (Exception e) {
			log.error("TID[%d] In findNamedPoolRecords error=%s", mThreadID, e);
		} finally {
			if (session.isOpen()) {
				session.close();
				entityManager.close();
			}
		}

		return list;
	}

	public List<Ftp_License_Component_Mst> findLicenseExpiredRecords() {
		log.info("Inside findLicenseExpiredRecords() ");

		Session session = null;
		Query query = null;
		String sql = "";
		List<Ftp_License_Component_Mst> list = new ArrayList<>();

		try {

			session = entityManager.unwrap(Session.class);
			sql = "FROM Ftp_License_Component_Mst WHERE endDate <= :todayDate";
			query = session.createQuery(sql);
			query.setParameter("todayDate", new Date());
			list = query.getResultList();
			log.info("Found a list size for the named license expired records : " + list.size());
			
			

		} catch (Exception e) {
			log.error("TID[%d] In findLicenseExpiredRecords error=%s", mThreadID, e);
		}
		return list;
	}

//	public List<Ftp_License_Mst> findLicenseWillExpiredRecords() {
//
//		log.info("Inside findLicenseWillExpiredRecords() ");
//
//		Session session = null;
//		Query query = null;
//		String sql = null;
//		List<Ftp_License_Mst> licenseList = new ArrayList<>();
//		LocalDate currentDate = LocalDate.now();
//
//		// Get the date from 10 days ago
//		LocalDate dateTenDaysAgo = currentDate.minusDays(10);
//		try {
//			session = entityManager.unwrap(Session.class);
//			sql = "FROM Ftp_License_Mst WHERE endDate >= :tenDaysAgo";
//			query = session.createQuery(sql);
//			query.setParameter("tenDaysAgo",
//					Date.from(dateTenDaysAgo.atStartOfDay(ZoneId.systemDefault()).toInstant()));
//			licenseList = query.getResultList();
//			log.info("Result list size :" + licenseList.size());
//
//		} catch (Exception e) {
//			log.info("TID[%d] : findLicenseWillExpiredRecords error=%s", mThreadID, e);
//		}
//		return licenseList;
//	}
	
	

//	public List<Ftp_License_Component_Mst> findLicenseWillExpiredRecords() {
//	    log.info("Inside findLicenseWillExpiredRecords()");
//	    Session session = null;
//	    Query query = null;
//	    String sql = null;
//	    List<Ftp_License_Component_Mst> licenseList = new ArrayList<>();
//	   
//	    try {
//			DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yy");
//
//			String currentDateStr = LocalDate.now().format(dateFormatter);
//
//			LocalDate currentDate = LocalDate.parse(currentDateStr, dateFormatter);
//
//			String dateTenDaysLaterStr = currentDate.plusDays(10).format(dateFormatter);
//
//			LocalDate dateTenDaysLater = LocalDate.parse(dateTenDaysLaterStr, dateFormatter);
//	        session = entityManager.unwrap(Session.class);
//	       // sql = "FROM Ftp_License_Component_Mst WHERE EXPIRED_FLAG='N' AND endDate BETWEEN :currentDate AND :dateTenDaysLater";
//	        sql = "FROM Ftp_License_Component_Mst WHERE EXPIRED_FLAG='N' AND LICENCE_FLAG='N' AND endDate BETWEEN :currentDate AND :dateTenDaysLater";
//	        query = session.createQuery(sql);
//	        
//	        // Convert LocalDate to Date
//	        Date formattedCurrentDate = Date.from(currentDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
//	        Date formattedDateTenDaysLater = Date.from(dateTenDaysLater.atStartOfDay(ZoneId.systemDefault()).toInstant());
//	        
//	        Calendar startCal = Calendar.getInstance();
//			startCal.setTime(formattedCurrentDate);
//			startCal.set(Calendar.HOUR_OF_DAY, 0);
//			startCal.set(Calendar.MINUTE, 0);
//			startCal.set(Calendar.SECOND, 0);
//			formattedCurrentDate = startCal.getTime();
//
//			Calendar endCal = Calendar.getInstance();
//			endCal.setTime(formattedDateTenDaysLater);
//			endCal.set(Calendar.HOUR_OF_DAY, 23);
//			endCal.set(Calendar.MINUTE, 59);
//			endCal.set(Calendar.SECOND, 59);
//			formattedDateTenDaysLater = endCal.getTime();
//	        
//	        query.setParameter("currentDate", formattedCurrentDate);
//	        query.setParameter("dateTenDaysLater", formattedDateTenDaysLater);
//	        
//	        licenseList = query.getResultList();
//	        
//	        for(Ftp_License_Component_Mst a:licenseList) {
//	        	log.info("machine Name -"+ a.getMACHINE_NAME());
//	        }
//	        
//	        log.info("Result list size: " + licenseList.size());
//	    } catch (Exception e) {
//	        log.info("TID[%d] : findLicenseWillExpiredRecords error=%s", mThreadID, e);
//	    }
//	    return licenseList;
//	}
	

	public List<Object[]> findLicenseWillExpiredRecords() {
	    log.info("Inside findLicenseWillExpiredRecords()");
	    Session session = null;
	    Query query = null;
	    String sql = null;
	   // List<Ftp_License_Component_Mst> licenseList = new ArrayList<>();
	    List<Object[]> licenseList = new ArrayList<>();
	   
	    try {
	        session = entityManager.unwrap(Session.class);
	        
	        String hql = "SELECT MACHINE_NAME,MACHINE_IP,endDate,COMPONENT_CODE FROM Ftp_License_Component_Mst WHERE EXPIRED_FLAG='N' AND LICENCE_FLAG='N' AND "
	        		+ "endDate BETWEEN :currentDate AND :dateTenDaysLater";

	        query = session.createQuery(hql);
	        
	        // Convert LocalDate to Date
	        LocalDate currentDate = LocalDate.now();
	        LocalDate dateTenDaysLater = currentDate.plusDays(10);
	        
	        Date formattedCurrentDate = Date.from(currentDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
	        Date formattedDateTenDaysLater = Date.from(dateTenDaysLater.atStartOfDay(ZoneId.systemDefault()).toInstant());
	        
	        
	        query.setParameter("currentDate", formattedCurrentDate);
	        query.setParameter("dateTenDaysLater", formattedDateTenDaysLater);
	        
	        licenseList = query.getResultList();
	        
	       
	        
	        log.info("Result list size: " + licenseList.size());
	    } catch (Exception e) {
	        log.info("TID[%d] : findLicenseWillExpiredRecords error=%s", e);
	    }
	    return licenseList;
	}



	@Async("threadPoolLicenseReleaseExecutor")
	public void resetPoolSize(Ftp_License_Pre_Allocation_Mst singleObject) {

		log.info("Inside resetPoolSize() : ");

		mThreadID = Thread.currentThread().getId();

		try {

			String machineIp = (singleObject.getIp() != null && !singleObject.getIp().isEmpty()) ? singleObject.getIp()
					: "0";
			String componentCd = (singleObject.getComponentCode() != null && !singleObject.getComponentCode().isEmpty())
					? singleObject.getComponentCode()
					: "0";
			String machineName = (singleObject.getAgentName() != null && !singleObject.getAgentName().isEmpty())
					? singleObject.getAgentName()
					: "0";

			Date issueDate = (Date) singleObject.getIssueDate();
			long differenceInDays = dateDifference(issueDate);

			log.info("Days difference : " + differenceInDays);

			if (differenceInDays > Long.parseLong(genParamMap.get("LICENSE_ISSUE_PERIOD"))) {

				Map<String, String> licenseMstMap = new HashMap<>();
				licenseMstMap = findLicenseMstData(machineIp, machineName, componentCd);
				long noLicenseAllocation = Utils.safeLong(licenseMstMap.get("noLicenseAlloaction"));

				if (Long.parseLong(licenseMstMap.get("noLicense")) >= noLicenseAllocation) {
					// Reset pool size
					updatePoolSize(machineIp, machineName, componentCd, noLicenseAllocation);
				}
			}
		} catch (Exception e) {
			log.error("TID[%d] resetPoolSize error=%s", mThreadID, e);
		}
	}

	@Async("threadPoolLicenseRenewExecutor")
	public void licenseRenewProcess(Ftp_License_Component_Mst singleObject) {

		log.info("Inside licenseRenewProcess() : ");
		mThreadID = Thread.currentThread().getId();
		String licenseKey = "";
		Date endDate = null;
		Date startDate = null;
		try {

		

			List<Ftp_License_Pre_Allocation_Mst> preAllMstLst = fetchPreAllocationMst(singleObject);

			if(!preAllMstLst.isEmpty() && !preAllMstLst.equals(0)) {
				for (Ftp_License_Pre_Allocation_Mst preAllMst : preAllMstLst) {
					if (!"0".equals(preAllMst.getRenewalFrequency())) {
					LocalDate	today = LocalDate.now();
					
					LocalDate endDateAfter = today.plusDays(Utils.safeLong(preAllMst.getRenewalFrequency()));
					endDate = Date.from(endDateAfter.atStartOfDay(ZoneId.systemDefault()).toInstant());
					startDate = Date.from(today.atStartOfDay(ZoneId.systemDefault()).toInstant());
				
				
					
					List<ComBankMst> combankMstLst = authorDao.fetchComBankMst();

					String bankName = "";

					for (ComBankMst bankMst : combankMstLst) {
						bankName = bankMst.getBankName();
					}

					String dateFormate = "yyyyMMdd";

					if ("AGW".equals(singleObject.getCOMPONENT_CODE())
							|| "AGU".equals(singleObject.getCOMPONENT_CODE())) {
						dateFormate = authorDao.getValueGenParamMst("LICENSE_KEY_DATE_FORMATE");
					}

					licenseKey = Utils.generateLicenseKey(bankName, Utils.convertDateFormat(startDate, dateFormate),
							Utils.convertDateFormat(endDate, dateFormate), singleObject.getCOMPONENT_CODE(),
							singleObject.getHOSTNAME(), 1);

					authorDao.updatePreAllocationMst(singleObject, licenseKey, startDate, endDate);
					authorDao.updateCompMst(singleObject, licenseKey, startDate, endDate);
					
					
					Map<String, String> alertDataMap = new HashMap<>();
					alertDataMap.put("alertData", preAllMst.getAgentName());
					alertDataMap.put("remarks", " License Key Renewable Successfully Done.");
					alertDataMap.put("eventId", "EXP-444");
					alertDataMap.put("machineId", preAllMst.getIp());
					alertDataMap.put("bankId", "");
					alertDataMap.put("mobileApiNotification", "I");

                    commonService.processAlertDtl(alertDataMap);
				}else {

				List<Ftp_License_Mst> licenseMstLst = authorDao.fetchFtpLiceseMst(singleObject.getCOMPONENT_CODE());
				for (Ftp_License_Mst licMst : licenseMstLst) {
					startDate = new Date();
					endDate = licMst.getEndDate();

					List<ComBankMst> combankMstLst = authorDao.fetchComBankMst();

					String bankName = "";

					for (ComBankMst bankMst : combankMstLst) {
						bankName = bankMst.getBankName();
					}

					String dateFormate = "yyyyMMdd";

					if ("AGW".equals(singleObject.getCOMPONENT_CODE())
							|| "AGU".equals(singleObject.getCOMPONENT_CODE())) {
						dateFormate = authorDao.getValueGenParamMst("LICENSE_KEY_DATE_FORMATE");
					}

					licenseKey = Utils.generateLicenseKey(bankName, Utils.convertDateFormat(startDate, dateFormate),
							Utils.convertDateFormat(endDate, dateFormate), singleObject.getCOMPONENT_CODE(),
							singleObject.getHOSTNAME(), 1);
					
					authorDao.updatePreAllocationMst(singleObject, licenseKey, startDate, endDate);
					authorDao.updateCompMst(singleObject, licenseKey, startDate, endDate);
					
					Map<String, String> alertDataMap = new HashMap<>();
					alertDataMap.put("alertData", preAllMst.getAgentName());
					alertDataMap.put("remarks", " License Key Renewable Successfully Done.");
					alertDataMap.put("eventId", "EXP-444");
					alertDataMap.put("machineId", preAllMst.getIp());
					alertDataMap.put("bankId", "");
					alertDataMap.put("mobileApiNotification", "I");

                    commonService.processAlertDtl(alertDataMap);
				}
			}
			
				}
			}else {
				log.error("No data for licenseRenew");
			}

		} catch (Exception e) {
			log.error("TID[%d] licenseRenewProcess error=%s", mThreadID, e);
		} catch (Throwable e) {
			log.error("TID[%d] licenseRenewProcess error=%s", mThreadID, e);
		}
	}

	private List<Ftp_License_Pre_Allocation_Mst> fetchPreAllocationMst(Ftp_License_Component_Mst singleObject) {
		List<Ftp_License_Pre_Allocation_Mst> respLst = new ArrayList<>();
		Session session = null;
		try {

			session = entityManager.unwrap(Session.class);
			String hql = " FROM Ftp_License_Pre_Allocation_Mst WHERE componentCode=:componentCode AND agentName=:agentName AND hostname=:hostname AND ip=:ip AND renewalFlag='Y' ";

			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				hql += " AND port=:port";
			}

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", singleObject.getCOMPONENT_CODE());
			query.setParameter("agentName", singleObject.getMACHINE_NAME());
			query.setParameter("hostname", singleObject.getHOSTNAME());
			query.setParameter("ip", singleObject.getMACHINE_IP());

			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				query.setParameter("port", singleObject.getPORT());
			}

			respLst = query.getResultList();

		} catch (Exception e) {
			log.error("TID[%d] fetchPreAllocationMst error=%s", mThreadID, e);
		}

		return respLst;
	}

	//@Async("threadPoolLicenseExpiredAlertExecutor")
	public void licenseWillExpiredRecordsAddInComProcessAlertDtl(Object[] singleExpiredRecord) {

		log.info("Inside licenseWillExpiredRecordsAddInComProcessAlertDtl() :");
	
		mThreadID = Thread.currentThread().getId();

		Map<String, String> alertDataMap = new HashMap<>();

		try {
			if (singleExpiredRecord != null) {

				Date endDate = (Date) Utils.toDate(singleExpiredRecord[2].toString(), "yyyy-MM-dd hh:mm:ss.S");
				long differenceInDays = dateDifference(endDate);
				log.info("differenceInDays: "+ differenceInDays);
				if (differenceInDays >= 0 && differenceInDays < 1L) {
					authorDao.updateExpireFlagInComponetMst(singleExpiredRecord);
				} else {
					alertDataMap = getProcessAlertData(singleExpiredRecord, differenceInDays);
					log.info("alertDataMap: "+ alertDataMap.size() + " -- "+ alertDataMap.get("alertData"));
					
					commonService.processAlertDtl(alertDataMap);
				}

			}
			alertDataMap.clear();
		} catch (Exception e) {
			log.error("TID[%d] : licenseWillExpiredRecordsAddInComProcessAlertDtl error=%s", mThreadID, e);
		}

	}

	

	

	@Async("threadUnAssignedLicenseReleaseExecutor")
	public void deleteUnAssignedRecords(Ftp_License_Pre_Allocation_Mst singleObject) {

		log.info("Inside deleteUnAssignedRecords() : ");

		mThreadID = Thread.currentThread().getId();

		try {

			Date authorDate = singleObject.getAuthorDate() == null ? singleObject.getInsertDate()
					: singleObject.getAuthorDate();

			long differenceInDays = daysDifference(authorDate);

			log.info("Days difference : " + differenceInDays);

			Long licenseDeletePeriod = Long.parseLong(genParamMap.get("UN-ASSIGNED_LICENSE_DELETE_PERIOD"));

			if (differenceInDays >= licenseDeletePeriod) {
				List<Ftp_License_Mst> licMstLst = authorDao.fetchFtpLiceseMst(singleObject.getComponentCode());

				if (licMstLst != null && !licMstLst.isEmpty()) {
					authorDao.reducePoolSize(singleObject.getComponentCode(),
							licMstLst.get(0).getNoLicenseAllocation());
				}
				authorDao.saveReleaseLicenseMst(singleObject);
				authorDao.deleteUnAssignedLicense(singleObject);

			}
		} catch (Exception e) {
			log.error("TID[%d] deleteUnAssignedRecords error=%s", mThreadID, e);
		}
	}

	private boolean getPreAllocationMstRecordAvailability(String machineIp, String machineName, String componentCode) {

		log.info("Inside getPreAllocationMstRecordAvailability() : ");

		Session session = null;
		Query query = null;
		String sql = null;
		List<Object[]> list = new ArrayList<>();
		boolean availFlag = false;
		try {
			session = entityManager.unwrap(Session.class);
			sql = "FROM Ftp_License_Pre_Allocation_Mst WHERE activeFlag='Y' AND authStatus='A' AND ip =: machineIp AND agentName =:machineName AND componentCode =: componentCode";
			query = session.createQuery(sql);
			query.setParameter("machineIp", machineIp);
			query.setParameter("machineName", machineName);
			query.setParameter("componentCode", componentCode);
			list = query.getResultList();
			if (!list.isEmpty()) {
				availFlag = true;
			}

			log.info("Found a list size for preAllocationMSt records : " + list.size());

		} catch (Exception e) {
			log.error("TID[%d] in getPreAllocationMstRecordAvailability :", mThreadID, e);
		}

		return availFlag;
	}

	private void updatePoolSize(String machineIp, String machineName, String componentCode, long noAgentAllocation) {

		log.info("Inside updatePoolSize() : ");

		Session session = null;
		Query query = null;
		String sql = null;

		try {
			session = entityManager.unwrap(Session.class);
			sql = "UPDATE Ftp_License_Mst SET noLicenseAllocation =: noLicenseAllocation WHERE machineIp =: machineIp AND machineName =: machineName AND componentCode =: componentCode ";
			query = session.createQuery(sql);
			query.setParameter("noLicenseAllocation", noAgentAllocation + 1);
			query.setParameter("machineIp", machineIp);
			query.setParameter("machineName", machineName);
			query.setParameter("componentCode", componentCode);
			query.executeUpdate();

		} catch (Exception e) {
			log.error("TID[%d] in updatePoolSize :", mThreadID, e);
		}
	}

	private boolean updateCompMstFlag(String machineIp, String machineName, String componentCode) {
		log.info("Inside updateCompMstFlag(): ");

		Session session = null;
		Query query = null;
		String sql = null;
		int rowsAffected = 0;
		boolean updateFlag = true; // Initialize the flag
		try {
			session = entityManager.unwrap(Session.class);
			sql = "UPDATE Ftp_License_Component_Mst SET activeFlag = 'N' WHERE MACHINE_IP = :machineIp AND MACHINE_NAME = :machineName AND COMPONENT_CODE = :componentCode";
			query = session.createQuery(sql);
			query.setParameter("machineIp", machineIp);
			query.setParameter("machineName", machineName);
			query.setParameter("componentCode", componentCode);
			query.executeUpdate();

		} catch (Exception e) {
			log.error(String.format("TID[%d] in updateCompMstFlag : %s", mThreadID, e.getMessage()), e);

		}
		return updateFlag;
	}

	private long dateDifference(Date inputDate) {

		log.info("Inside dateDifference() : " + inputDate);
		long differenceInDays = 0L;
		try {

			SimpleDateFormat dateFormat = new SimpleDateFormat("dd-MM-yyyy");
			String formattedDate = dateFormat.format(inputDate);
			DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
			LocalDate endDate = LocalDate.parse(formattedDate, dateFormatter);
			LocalDate startDate = LocalDate.now();
			differenceInDays = ChronoUnit.DAYS.between(startDate, endDate);

		} catch (Exception e) {
			log.error("TID[%d] in dateDifference :", mThreadID, e);
		}
		return differenceInDays;
	}

	private long daysDifference(Date inputDate) {
		log.info("Inside daysDifference() : " + inputDate);
		long differenceInDays = 0;
		try {
			Calendar cal2 = Calendar.getInstance();
			Date date2 = cal2.getTime();

			long differenceInMillis = date2.getTime() - inputDate.getTime();

			differenceInDays = differenceInMillis / (1000 * 60 * 60 * 24);

		} catch (Exception e) {
			log.error("TID[%d] in daysDifference :", mThreadID, e);
		}
		return differenceInDays;
	}

	private Map<String, String> getProcessAlertData(Object[] singleExpiredRecord, long differenceInDays) {

		log.info("Inside getProcessAlertData() : ");

		Map<String, String> alertDataMAp = new HashMap<>();
		String remarks = "";

		try {
			switch (singleExpiredRecord[3].toString()) {
			case "MGR":
				remarks = String.format("Manager License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-702");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "3CD":
				remarks = String.format("Controller License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-801");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "USR":
				remarks = String.format("User License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-601");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "TFE":
				remarks = String.format("Transformation Engine License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-801");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "WBP":
				remarks = String.format("Web Portal License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-802");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "AGW":
				remarks = String.format("Agent For Windows License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-601");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "AGU":
				remarks = String.format("Agent For Unix License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-601");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			case "AGJ":
				remarks = String.format("Agent For Java License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-601");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			default:
				remarks = String.format("License Key Expiry In [%d] days.", differenceInDays);
				alertDataMAp.put("alertData", singleExpiredRecord[0].toString());
				alertDataMAp.put("remarks", remarks);
				alertDataMAp.put("eventId", "EXP-601");
				alertDataMAp.put("machineId", singleExpiredRecord[1].toString());
				alertDataMAp.put("bankId", "");
				alertDataMAp.put("mobileApiNotification", "I");

				break;
			}

		} catch (Exception e) {
			log.info("TID[%d] : getProcessAlertData  error=%s", mThreadID, e);
		}

		return alertDataMAp;
	}

	private Map<String, String> findLicenseMstData(String machineIp, String componentCd, String machineName) {

		log.info("Inside findLicenseMstData : ");

		Session session = null;
		Query query = null;
		String sql = "";
		List<Object[]> list = new ArrayList<>();
		Map<String, String> licenseMstMap = new HashMap<>();

		try {
			session = entityManager.unwrap(Session.class);
			sql = "SELECT poolType,noLicense,noLicenseAllocation,autoRenewFrequency FROM Ftp_License_Mst WHERE machineIp =:machineIp AND componentCode =:componentCode AND machineName =:machineName";
			query = session.createQuery(sql);
			query.setParameter("machineIp", machineIp);
			query.setParameter("componentCode", componentCd);
			query.setParameter("machineName", machineName);
			list = query.getResultList();

			if (list != null && !list.isEmpty()) {
				// Map<String, String> licenseMstMap = new HashMap<>();
				Object[] row = (Object[]) list.get(0); // Assuming each element of the list is an Object array
				licenseMstMap.put("poolType", Utils.safeString(row[0]));
				licenseMstMap.put("noLicense", Utils.safeString(row[1]));
				licenseMstMap.put("noLicenseAllocation", Utils.safeString(row[2]));
				licenseMstMap.put("autoRenewFrequency", Utils.safeString(row[3]));
			}

		} catch (Exception e) {
			log.error("TID[%d] : findLicenseMstData errorMsg=%s", mThreadID, e);
		}

		return licenseMstMap;
	}

	public List<Ftp_License_Pre_Allocation_Mst> findUnAssignedLicenseRecords() {
		log.info("Inside findUnAssignedLicenseRecords ");

		Session session = null;
		Query query = null;
		String sql = "";
		List<Ftp_License_Pre_Allocation_Mst> list = new ArrayList<>();

		try {
			session = entityManager.unwrap(Session.class);
			sql = "FROM Ftp_License_Pre_Allocation_Mst WHERE allocationFlag='N'";
			query = session.createQuery(sql);
			list = query.getResultList();
			// log.info("Found a list size for the named pool license : " + list.size());

		} catch (Exception e) {
			log.error("TID[%d] In findUnAssignedLicenseRecords error=%s", mThreadID, e);
		} finally {
			if (session.isOpen()) {
				session.close();
				entityManager.close();
			}
		}

		return list;
	}
//   @Transactional
//	private void updateExpireFlagInComponetMst(Object[] licMstObj) {
//	    log.info("Inside updateExpireFlagInComponetMst() : ");
//
//	    Session session = null;
//	    Query query = null;
//	    String sql = null;
//	    
//	    try {
//	        session = entityManager.unwrap(Session.class);
//	       
//	        sql = "UPDATE Ftp_License_Component_Mst SET EXPIRED_FLAG='Y' WHERE EXPIRED_FLAG='N' AND MACHINE_NAME =:machineName AND COMPONENT_CODE =:componentCode";
//	        query = session.createQuery(sql);
//	        query.setParameter("machineName", licMstObj[0]);
//	        query.setParameter("componentCode", licMstObj[3]);
//	        int rowsUpdated = query.executeUpdate();
//
//	        log.info("Number of records expired successfully: " + rowsUpdated);
//	    } catch (Exception e) {
//	        log.error("Error in updateExpireFlagInComponetMst: {}", e.getMessage());
//	    } finally {
//	        if (session != null) {
//	            session.close();
//	        }
//	    }
//	}

}
