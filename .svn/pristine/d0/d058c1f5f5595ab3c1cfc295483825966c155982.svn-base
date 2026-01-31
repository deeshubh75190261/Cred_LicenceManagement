package com.credentek.fantailp.dao;

import java.time.LocalDate;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Date;
import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;

@Service
public class DashBoardDaoImpl implements DashBoardDao {

	public static final Logger log = LogManager.getLogger(DashBoardDaoImpl.class);
	@PersistenceContext
	EntityManager entityManager;

	@Override
	public List<Object[]> licenceByRequest1(LocalDate startDate, LocalDate endDateTmp) {
		log.info("Inside licenceByRequest");
		Session session = null;
		Query query = null;
		session = entityManager.unwrap(Session.class);
		List<Object[]> resultList = new ArrayList<>();

		try {

			Date formattedStartDate = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(endDateTmp.atStartOfDay(ZoneId.systemDefault()).toInstant());

			Calendar startCal = Calendar.getInstance();
			startCal.setTime(formattedStartDate);
			startCal.set(Calendar.HOUR_OF_DAY, 0);
			startCal.set(Calendar.MINUTE, 0);
			startCal.set(Calendar.SECOND, 0);
			formattedStartDate = startCal.getTime();

			Calendar endCal = Calendar.getInstance();
			endCal.setTime(formattedEndDate);
			endCal.set(Calendar.HOUR_OF_DAY, 23);
			endCal.set(Calendar.MINUTE, 59);
			endCal.set(Calendar.SECOND, 59);
			formattedEndDate = endCal.getTime();

			query = session.createQuery(
					"SELECT SUM(CASE WHEN LICENCE_FLAG = 'N' THEN 1 ELSE 0 END),SUM(CASE WHEN LICENCE_FLAG = 'F' THEN 1 ELSE 0 END),TRUNC(INSERT_DATE) FROM Ftp_License_Component_Mst "
							+ "WHERE INSERT_DATE between :startDate AND :endDate GROUP BY TRUNC(INSERT_DATE) ORDER BY TRUNC(INSERT_DATE)");

			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();
			log.info("List size on input : " + resultList.size());
		} catch (Exception e) {
			log.info("Exception in licenseFlagRecords : " + e);
		}
		log.info(" Exit from licenseFlagRecords method List size : [" + resultList.size() + "]");
		return resultList;
	}

	@Override
	public List<Object[]> sumofAgentByRequest(String request) {

		Session session = null;
		List<Object[]> resultList = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

//			String hql = "SELECT SUM(flm.noLicense) FROM Ftp_License_Mst flm";
			String hql = "SELECT (SUM(noLicense) - SUM(noLicenseAllocation)) AS license_difference,SUM(noLicense) FROM  Ftp_License_Mst";


			Query query = session.createQuery(hql);

			resultList = query.getResultList();
		} catch (Exception e) {
			log.error("Error executing HQL query", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return resultList;
	}

	@Override
	public List<Object[]> unallocatedByRequest(String request) {
		Query query = null;
		Session session = entityManager.unwrap(Session.class);

		List<Object[]> resultList = new ArrayList<>();
		try {
			query = session.createQuery("SELECT  COUNT(*) AS Total FROM  Ftp_License_Pre_Allocation_Mst where allocationFlag = 'N'");

			resultList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR in unallocatedByRequest :", e);
		}

		return resultList;
	}
	
	@Override
	public List<Object[]> authorizationPendingtotal(String request) {
		Query query = null;
		Session session = entityManager.unwrap(Session.class);

		List<Object[]> resultList = new ArrayList<>();
		try {
			query = session.createQuery("SELECT  COUNT(*) AS Total FROM  Ftp_License_Pre_Allocation_Mst_Tmp where authStatus = 'N'");

			resultList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR in unallocatedByRequest :", e);
		}

		return resultList;
	}
	
	@Override
	public List<Object[]> dashboardTotal(String request) {
		Query query = null;
		Session session = entityManager.unwrap(Session.class);

		List<Object[]> combinedResultList = new ArrayList<>();
		try {

			// Execute the second query
			query = session.createQuery(
					"SELECT COUNT(*),SUM(CASE WHEN LICENCE_FLAG = 'N' THEN 1 ELSE 0 END),SUM(CASE WHEN LICENCE_FLAG = 'F' THEN 1 ELSE 0 END) FROM Ftp_License_Component_Mst");
			combinedResultList = query.getResultList();
		} catch (Exception e) {
			log.info("ERROR in unallocatedByRequest :", e);
		}
		return combinedResultList;
	}

	@Override
	public List<Object[]> licenseFlagRecords(String noOfDays) {

		log.info(" Inside licenseFlagRecords method : ");

		List<Object[]> resultList = new ArrayList<>();
		Session session = null;
		Query query = null;

		Long days = Long.valueOf(noOfDays);

		try {
			session = entityManager.unwrap(Session.class);
			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = null;

			if ("90".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(2);
			} else if ("180".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(5);
			} else if ("360".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(11);
			} else {
				newEndDate = LocalDate.now();
				newStartDate = newEndDate.minusDays(days - 1);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			query = session.createQuery(
					"SELECT COUNT(*), LICENCE_FLAG, startDate  FROM Ftp_License_Component_Mst WHERE EXPIRED_FLAG = 'Y' AND startDate IS NOT NULL AND LICENCE_FLAG "
							+ "IS NOT NULL AND  startDate between :startDate AND :endDate GROUP BY LICENCE_FLAG, startDate ORDER BY startDate DESC");
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();
			log.info("List size on input : " + resultList.size());

		} catch (Exception e) {
			log.info("Exception in licenseFlagRecords : " + e);
		}
		log.info(" Exit from licenseFlagRecords method List size : [" + resultList.size() + "]");
		return resultList;
	}

	@Override
	public List<Object[]> licenseFlagRecordsForGrid(String noOfDays) {

		log.info(" Inside licenseFlagRecords method : ");

		List<Object[]> resultList = new ArrayList<>();
		Session session = null;
		Query query = null;

		Long days = Long.valueOf(noOfDays);

		try {
			session = entityManager.unwrap(Session.class);
			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = null;

			if ("90".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(2);
			} else if ("180".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(5);
			} else if ("360".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(11);
			} else {
				newEndDate = LocalDate.now();
				newStartDate = newEndDate.minusDays(days - 1);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			query = session.createQuery(
					"SELECT COMPONENT_CODE,COMPONENT_NAME,MACHINE_IP,MACHINE_NAME,activeFlag,LICENCE_FLAG, endDate,startDate  FROM Ftp_License_Component_Mst WHERE activeFlag = 'Y' AND startDate between :beginDate AND :endDate AND startDate IS NOT NULL AND LICENCE_FLAG is not null");

//			log.info("Begin Date:"+formattedStartDate+" End Date:"+formattedEndDate);

			query.setParameter("beginDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();
			log.info("List size on detailed records : " + resultList.size());

		} catch (Exception e) {
			log.info("Exception in licenseFlagRecords : " + e);
		}
		log.info(" Exit from licenseFlagRecords method List size : [" + resultList.size() + "]");
		return resultList;
	}

	@Override
	public List<Object[]> unallocatedNamed(String noOfDays) {

		log.info(" Inside unallocatedNamed dao : ");

		List<Object[]> unallocationNamedRecordsList = new ArrayList<>();
		Session session = null;
		Query query = null;
		String sql = null;
		Long days = Long.valueOf(noOfDays);
		try {

			session = entityManager.unwrap(Session.class);
			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = null;

			if ("90".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(2);
			} else if ("180".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(5);
			} else if ("360".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(11);
			} else {
				newEndDate = LocalDate.now();
				newStartDate = newEndDate.minusDays(days - 1);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql="SELECT userId,authStatus,hostname,ip,componentCode,agentName,insertDate,startDate,endDate,port FROM Ftp_License_Pre_Allocation_Mst WHERE allocationFlag = 'N'AND startDate between :beginDate AND :endDate AND startDate IS NOT NULL";
			query = session.createQuery(sql);
			query.setParameter("beginDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			unallocationNamedRecordsList = query.getResultList();

			log.info("Result list size : " + unallocationNamedRecordsList.size());

		} catch (Exception e) {
			log.info("ERROR : In unallocatedNamed : " + e);
		}

		return unallocationNamedRecordsList;
	}

	@Override
	public List<Object[]> fetchComponentCodeDetails(LocalDate newStartDate, LocalDate newEndDate, String licenseType) {
		// log.info("Inside fetchComponentCodeDetails : ");
		Session session = null;
		List<Object[]> respLst = new ArrayList<Object[]>();
		String[] response = new String[9];
		try {
			session = entityManager.unwrap(Session.class);
			Date formattedStartDate = Date.from(newStartDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(newEndDate.atStartOfDay(ZoneId.systemDefault()).toInstant());

			Calendar startCal = Calendar.getInstance();
			startCal.setTime(formattedStartDate);
			startCal.set(Calendar.HOUR_OF_DAY, 0);
			startCal.set(Calendar.MINUTE, 0);
			startCal.set(Calendar.SECOND, 0);
			formattedStartDate = startCal.getTime();

			Calendar endCal = Calendar.getInstance();
			endCal.setTime(formattedEndDate);
			endCal.set(Calendar.HOUR_OF_DAY, 23);
			endCal.set(Calendar.MINUTE, 59);
			endCal.set(Calendar.SECOND, 59);
			formattedEndDate = endCal.getTime();

			String hql = "SELECT COUNT(*), COMPONENT_CODE FROM Ftp_License_Component_Mst "
		            + "WHERE INSERT_DATE BETWEEN :startDate AND :endDate AND LICENCE_FLAG=:licenseFlag "
		            + "GROUP BY COMPONENT_CODE";
			
			Query query = session.createQuery(hql);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("licenseFlag", licenseType);

			respLst = query.getResultList();
		} catch (Exception e) {
			log.error("ERROR: Inside fetchComponentCodeDetails :", e);
		}
		return respLst;
	}

	@Override
	public List<Object[]> fetchComponentMstByDate(LocalDate startDate, LocalDate endDateTmp, String licenseType) {
		List<Object[]> respLst = new ArrayList<>();
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			Date formattedStartDate = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(endDateTmp.atStartOfDay(ZoneId.systemDefault()).toInstant());

			Calendar startCal = Calendar.getInstance();
			startCal.setTime(formattedStartDate);
			startCal.set(Calendar.HOUR_OF_DAY, 0);
			startCal.set(Calendar.MINUTE, 0);
			startCal.set(Calendar.SECOND, 0);
			formattedStartDate = startCal.getTime();

			Calendar endCal = Calendar.getInstance();
			endCal.setTime(formattedEndDate);
			endCal.set(Calendar.HOUR_OF_DAY, 23);
			endCal.set(Calendar.MINUTE, 59);
			endCal.set(Calendar.SECOND, 59);
			formattedEndDate = endCal.getTime();

			String hql = "SELECT COMPONENT_CODE,COMPONENT_NAME,DCDR_FLAG,CURRENT_LCN_KEY,FUTURE_LCN_KEY,MACHINE_IP,PRIMARY_FLAG,MACHINE_NAME,MAC_ADD,HOSTNAME,"
					+ "startDate,endDate,EXPIRED_FLAG,LICENCE_FLAG,INSERT_DATE,PORT FROM Ftp_License_Component_Mst "
					+ "WHERE INSERT_DATE BETWEEN :startDate AND :endDate AND LICENCE_FLAG=:licenseFlag ORDER BY INSERT_DATE";

			Query query = session.createQuery(hql);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			query.setParameter("licenseFlag", licenseType);
			respLst = query.getResultList();

		} catch (Exception e) {
			log.error("ERROR: Inside fetchComponentMstByDate :", e);
		}
		return respLst;
	}

	@Override
	public List<Object[]> licenceByRequest(LocalDate startDate, LocalDate endDateTmp) {
		List<Object[]> respLst = new ArrayList<>();
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(startDate);
			String formattedEndDateString = formatter.format(endDateTmp);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());

			String hql = "SELECT SUM(CASE WHEN LICENCE_FLAG = 'N' THEN 1 ELSE 0 END),SUM(CASE WHEN LICENCE_FLAG = 'F' THEN 1 ELSE 0 END),startDate FROM Ftp_License_Component_Mst WHERE startDate between :startDate AND :endDate GROUP BY startDate ORDER BY startDate DESC";

			Query query = session.createQuery(hql);
			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			respLst = query.getResultList();
			System.out.println(respLst);
		} catch (Exception e) {
			log.error("ERROR: Inside fetchComponentMstByDate :", e);
		}
		return respLst;
	}

	@Override
	public List<Object[]> licenceByMonths(LocalDate startDate, LocalDate endDateTmp) {
		log.info("Inside licenceByRequest");
		Session session = null;
		Query query = null;
		session = entityManager.unwrap(Session.class);
		List<Object[]> resultList = new ArrayList<>();

		try {

			Date formattedStartDate = Date.from(startDate.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(endDateTmp.atStartOfDay(ZoneId.systemDefault()).toInstant());

			Calendar startCal = Calendar.getInstance();
			startCal.setTime(formattedStartDate);
			startCal.set(Calendar.HOUR_OF_DAY, 0);
			startCal.set(Calendar.MINUTE, 0);
			startCal.set(Calendar.SECOND, 0);
			formattedStartDate = startCal.getTime();

			Calendar endCal = Calendar.getInstance();
			endCal.setTime(formattedEndDate);
			endCal.set(Calendar.HOUR_OF_DAY, 23);
			endCal.set(Calendar.MINUTE, 59);
			endCal.set(Calendar.SECOND, 59);
			formattedEndDate = endCal.getTime();

			query = session.createQuery(
					"SELECT SUM(CASE WHEN LICENCE_FLAG = 'N' THEN 1 ELSE 0 END),SUM(CASE WHEN LICENCE_FLAG = 'F' THEN 1 ELSE 0 END) FROM Ftp_License_Component_Mst "
							+ "WHERE INSERT_DATE between :startDate AND :endDate ORDER BY INSERT_DATE");

			query.setParameter("startDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);

			resultList = query.getResultList();
			log.info("List size on input : " + resultList.size());
		} catch (Exception e) {
			log.info("Exception in licenseFlagRecords : " + e);
		}
		log.info(" Exit from licenseFlagRecords method List size : [" + resultList.size() + "]");
		return resultList;
	}

	@Override
	public List<Object[]> authorizationPending(String noOfDays) {

		log.info(" Inside authorizationPending dao : ");

		List<Object[]> unauthorizationPendingRecordsList = new ArrayList<>();
		Session session = null;
		Query query = null;
		String sql = null;
		Long days = Long.valueOf(noOfDays);
		try {

			session = entityManager.unwrap(Session.class);
			LocalDate newEndDate = LocalDate.now();
			LocalDate newStartDate = null;

			if ("90".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(2);
			} else if ("180".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(5);
			} else if ("360".equals(noOfDays)) {
				newStartDate = newEndDate.minusMonths(11);
			} else {
				newEndDate = LocalDate.now();
				newStartDate = newEndDate.minusDays(days - 1);
			}

			DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd-MM-yy");
			String formattedStartDateString = formatter.format(newStartDate);
			String formattedEndDateString = formatter.format(newEndDate);

			Date formattedStartDate = Date.from(LocalDate.parse(formattedStartDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());
			Date formattedEndDate = Date.from(LocalDate.parse(formattedEndDateString, formatter)
					.atStartOfDay(ZoneId.systemDefault()).toInstant());

			
			sql="SELECT userId,authStatus,hostname,ip,componentCode,agentName,startDate,endDate,port FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE authStatus = 'N'AND startDate between :beginDate AND :endDate AND startDate IS NOT NULL";
			query = session.createQuery(sql);
			query.setParameter("beginDate", formattedStartDate);
			query.setParameter("endDate", formattedEndDate);
			unauthorizationPendingRecordsList = query.getResultList();

			log.info("Result list size : " + unauthorizationPendingRecordsList.size());

		} catch (Exception e) {
			log.info("ERROR : In unallocatedNamed : " + e);
		}

		return unauthorizationPendingRecordsList;
	}
	
	
}
