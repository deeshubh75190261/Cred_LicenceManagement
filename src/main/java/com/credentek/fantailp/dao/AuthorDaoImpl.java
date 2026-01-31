package com.credentek.fantailp.dao;

import java.time.LocalDate;
import java.time.ZoneId;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;
import javax.servlet.http.HttpServletRequest;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.entity.Audit_Trail;
import com.credentek.fantailp.entity.ComBankMst;
import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
import com.credentek.fantailp.entity.FTP_USER_MST;
import com.credentek.fantailp.entity.Ftp_License_Component_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst;
import com.credentek.fantailp.entity.Ftp_License_Mst_Temp;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.entity.ReleaseLicenseMst;
import com.credentek.fantailp.model.Ftp_License_Mst_Model;
import com.credentek.fantailp.model.Ftp_Pre_Allocation_Model;
import com.credentek.fantailp.model.LicenseAllocationModel;
import com.credentek.fantailp.model.UserDetals;

@Repository
@Transactional
public class AuthorDaoImpl implements AuthorDao {

	private static final Logger log = LogManager.getLogger(AuthorDaoImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	@Autowired
	private HttpServletRequest request;

	@Override
	public String deleteRecordFromLicPreAllocMstTmp(String id, String authStatus, String recId) {
		log.info("Inside deleteRecordFromLicPreAllocMstTmp()");

		Session session = null;
		Query query = null;
		String sql = "";
		String response = "";
		int deleteCount = 0; // Variable to keep track of the count of deleted records
		try {
			session = entityManager.unwrap(Session.class);
			sql = "DELETE FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE id = :id AND authStatus = :authStatus";
			query = session.createQuery(sql);
			query.setParameter("id", Long.parseLong(id));
			query.setParameter("authStatus", authStatus);
			deleteCount += query.executeUpdate(); // Increment the delete count by the number of records deleted
			response = deleteCount + " Record(s) Delete Successfully.";
		} catch (Exception e) {
			log.error("Error: deleteRecordFromLicPreAllocMstTmp", e);
			response = "ERROR";
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	@Override
	public String modifyFlagChangeFromLicPreAllocMst(String recId) {

		log.info("Inside modifyFlagChangeFromLicPreAllocMst() : ");

		Session session = null;
		Query query = null;
		String sql = "";
		String response = "";
		try {

			session = entityManager.unwrap(Session.class);
			sql = "UPDATE FROM Ftp_License_Pre_Allocation_Mst SET modifyFlag = 'N' WHERE activeFlag = 'Y' AND authStatus ='A' AND id =:id  ";
			query = session.createQuery(sql);
			query.setParameter("id", Long.parseLong(recId));
			query.executeUpdate();

			response = "SUCCESS";

		} catch (Exception e) {
			log.error("Error: modifyFlagChangeFromLicPreAllocMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	@SuppressWarnings({ "unchecked", "unlikely-arg-type" })
	@Override
	public String recordAddOrUpdateIntoPreAlloLicenMstTable(String id, String authStatus, String recId, String userId) {

		log.info("Inside recordAddIntoPreAlloLicenMstTable() ");

		Session session = null;
		Query query = null;
		String sql = null;
		String response = "";
		List<Ftp_License_Pre_Allocation_Mst_Tmp> list = new ArrayList<>();

		try {

			session = entityManager.unwrap(Session.class);

			if ("N".equals(authStatus)) {
				sql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE id =: id  AND authStatus =: authStatus ";
			} else if ("M".equals(authStatus)) {
				sql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE recId =: recId AND  authStatus =: authStatus ";
			}
			query = session.createQuery(sql);
			if ("N".equals(authStatus)) {
				query.setParameter("id", Long.parseLong(id));
			} else if ("M".equals(authStatus)) {
				query.setParameter("recId", Long.parseLong(recId));
			}
			// query.setParameter("userId", userId);
			query.setParameter("authStatus", authStatus);
			list = query.getResultList();

			if (!list.isEmpty()) {

				if ("N".equals(authStatus)) {

					for (Ftp_License_Pre_Allocation_Mst_Tmp allocationMstTmpObj : list) {

						Ftp_License_Pre_Allocation_Mst lic = new Ftp_License_Pre_Allocation_Mst();

						lic.setCustomerName(allocationMstTmpObj.getCustomerName());
						lic.setStartDate(allocationMstTmpObj.getStartDate());
						lic.setEndDate(allocationMstTmpObj.getEndDate());
						lic.setUserId(allocationMstTmpObj.getUserId());
						lic.setIp(allocationMstTmpObj.getIp());
						lic.setPort(allocationMstTmpObj.getPort());
						lic.setOperatingSystem(allocationMstTmpObj.getOperatingSystem());
						lic.setHostname(allocationMstTmpObj.getHostname());
						lic.setLicenseKey(allocationMstTmpObj.getLicenseKey());
						lic.setIssueDate(allocationMstTmpObj.getIssueDate());
						lic.setAssignDate(allocationMstTmpObj.getAssignDate());
						lic.setActiveFlag(allocationMstTmpObj.getActiveFlag());
						lic.setMakerCode(allocationMstTmpObj.getMakerCode());
						lic.setMakerDate(allocationMstTmpObj.getMakerDate());
						lic.setAuthorCode(userId);
						lic.setAuthorDate(new Date());
						lic.setAuthStatus("A");
						lic.setComponentCode(allocationMstTmpObj.getComponentCode());
						lic.setAgentName(allocationMstTmpObj.getAgentName());
						lic.setModifyFlag("N");
						lic.setEmailId(allocationMstTmpObj.getEmailId());
						lic.setAutoRenewal(allocationMstTmpObj.getAutoRenewal());
						lic.setAllocationNotification(allocationMstTmpObj.getAllocationNotification());
						lic.setExpiryNotification(allocationMstTmpObj.getExpiryNotification());
						lic.setRenewNotification(allocationMstTmpObj.getRenewNotification());
						lic.setRenewalFlag(allocationMstTmpObj.getRenewalFlag());
						lic.setRenewalFrequency(allocationMstTmpObj.getRenewalFrequency());
						lic.setAllocationFlag("N");
						lic.setInsertDate(new Date());
						session.saveOrUpdate(lic);

						response = "SUCCESS";
						log.info("Customer Name - " + allocationMstTmpObj.getCustomerName() + " Component Code "
								+ allocationMstTmpObj.getComponentCode() + " successfully authorized.");
					}

				} else if ("M".equals(authStatus)) {

					sql = "UPDATE Ftp_License_Pre_Allocation_Mst SET bankName =:bankName, activeFlag =: activeFlag, hostname =: hostname, userId =: userId,  ip =: ip, "
							+ "licenseKey =:licenseKey, authorCode =:authorCode, authorDate =:authorDate, operatingSystem =:operatingSystem, port =: port, "
							+ "componentCode =: componentCode, modifyFlag =: modifyFlag, autoRenewal =:autoRenewal, emailId =:emailId, "
							+ "allocationNotification =:allocationNotification, expiryNotification =:expiryNotification, renewNotification =:renewNotification, "
							+ "allocationFlag=:allocationFlag WHERE id =: id AND authStatus =: authStatus ";
					query = session.createQuery(sql);

					for (Ftp_License_Pre_Allocation_Mst_Tmp allocationMstTmpObj : list) {

						query.setParameter("bankName", allocationMstTmpObj.getCustomerName());
						query.setParameter("activeFlag", allocationMstTmpObj.getActiveFlag());
						query.setParameter("hostname", allocationMstTmpObj.getUserId());
						query.setParameter("userId", allocationMstTmpObj.getHostname());
						query.setParameter("ip", allocationMstTmpObj.getIp());
						query.setParameter("licenseKey", allocationMstTmpObj.getLicenseKey());
						query.setParameter("operatingSystem", allocationMstTmpObj.getOperatingSystem());
						query.setParameter("port", allocationMstTmpObj.getPort());
						query.setParameter("componentCode", allocationMstTmpObj.getComponentCode());
						query.setParameter("authorCode", allocationMstTmpObj.getUserId());
						query.setParameter("authorDate", new Date());
						query.setParameter("modifyFlag", "N");
						query.setParameter("id", Long.parseLong(recId));
						query.setParameter("authStatus", "A");
						query.setParameter("autoRenewal", allocationMstTmpObj.getAutoRenewal());
						query.setParameter("emailId", allocationMstTmpObj.getEmailId());
						query.setParameter("allocationNotification", allocationMstTmpObj.getAllocationNotification());
						query.setParameter("expiryNotification", allocationMstTmpObj.getExpiryNotification());
						query.setParameter("renewNotification", allocationMstTmpObj.getRenewNotification());
						query.setParameter("allocationFlag", "N");

						query.executeUpdate();

						response = "Record(s) Authorize Successfully.";
					}
				}
			}

		} catch (Exception e) {
			log.error("Error : recordAddIntoPreAlloLicenMstTable ", e);
			response = "ERROR";
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	@Override
	public List<Ftp_License_Pre_Allocation_Mst_Tmp> getFtpLicAlctnMstTemp(Ftp_Pre_Allocation_Model licPreAlloMst) {
		log.info("Inside getFtpLicAlctnMstTemp() ");

		Session session = null;
		Query query = null;
		List<Ftp_License_Pre_Allocation_Mst_Tmp> list = new ArrayList<>();
		String hql = "";
		try {

			session = entityManager.unwrap(Session.class);

			hql = " FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE";

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				hql += "  bankName LIKE '%' || :bankName || '%' AND";
			}
			if (licPreAlloMst.getStartDate() != null) {
				hql += "  startDate = :startDate  AND";
			}
			if (licPreAlloMst.getEndDate() != null) {
				hql += "  endDate = :endDate  AND";
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				hql += "   UPPER(hostname) LIKE '%' ||  UPPER(:hostname) || '%' AND";
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				hql += "  ip LIKE '%' || :ip || '%' AND";
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				hql += "  operatingSystem LIKE '%' || :operatingSystem || '%' AND";
			}
			if (licPreAlloMst.getIssueDate() != null) {
				hql += "  issueDate LIKE '%' || :issueDate || '%' AND";
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				hql += "  componentCode LIKE '%' || :componentCode || '%' AND";
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				hql += "   UPPER(agentName) LIKE '%' || UPPER(:agentName) || '%' AND";
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				hql += "  port LIKE '%' || :port || '%' AND";
			}
			if (licPreAlloMst.getAuthStatus() != null && !"".equals(licPreAlloMst.getAuthStatus())) {
				hql += "  authStatus LIKE '%' || :authStatus || '%' AND";
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				hql += " userId <> :userName AND makerCode <> : makerCode";
			}

			if (hql.endsWith("WHERE"))
				hql = hql.substring(0, hql.indexOf("WHERE"));
			else if (hql.endsWith("AND"))
				hql = hql.substring(0, hql.lastIndexOf("AND"));

			query = session.createQuery(hql);

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				query.setParameter("bankName", licPreAlloMst.getCustomerName());
			}
			if (licPreAlloMst.getStartDate() != null) {
				query.setParameter("startDate", licPreAlloMst.getStartDate());
			}
			if (licPreAlloMst.getEndDate() != null) {
				query.setParameter("endDate", licPreAlloMst.getEndDate());
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				query.setParameter("hostname", licPreAlloMst.getHostname());
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				query.setParameter("ip", licPreAlloMst.getIp());
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				query.setParameter("operatingSystem", licPreAlloMst.getOperatingSystem());
			}
			if (licPreAlloMst.getIssueDate() != null) {
				query.setParameter("issueDate", licPreAlloMst.getIssueDate());
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				query.setParameter("componentCode", licPreAlloMst.getComponentCode());
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				query.setParameter("agentName", licPreAlloMst.getAgentName());
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				query.setParameter("port", licPreAlloMst.getPort());
			}
			if (licPreAlloMst.getAuthStatus()!= null && !"".equals(licPreAlloMst.getAuthStatus())) {
				query.setParameter("authStatus", licPreAlloMst.getAuthStatus());
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				query.setParameter("userName", licPreAlloMst.getUserId());
				query.setParameter("makerCode", licPreAlloMst.getUserId());
			}

			list = query.getResultList();

		} catch (Exception e) {
			log.error("Error : getFtpLicAlctnMstTemp ", e);
		} catch (Throwable e) {
			log.error("Error : getFtpLicAlctnMstTemp ", e);
		}

		return list;
	}

	@Override
	public void saveLicenseKey(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.info("Inside saveLicenseKey() ");
		try {
			entityManager.persist(inputData);
		} catch (Exception e) {
			log.error("Error : saveLicenseKey ", e);
		} catch (Throwable e) {
			log.error("Error : saveLicenseKey ", e);
		}
	}

	@Override
	public String updaterecordtmp(Ftp_Pre_Allocation_Model model) {
		log.info("Inside updaterecord");

		Session session = null;
		session = entityManager.unwrap(Session.class);
		Query query = null;
		String sql = null;
		String response = "";

		try {

			String authStatus = model.getAuthStatus();

			if ("A".equals(authStatus) && !authStatus.isEmpty()) {
				String modifyFlag = model.getModifyFlag();
				Long id = model.getId();

				if ("N".equals(modifyFlag)) {
					sql = "UPDATE Ftp_License_Pre_Allocation_Mst SET modifyFlag = 'Y' WHERE id = :id";
					query = session.createQuery(sql);
					query.setParameter("id", id);
					int rowCount = query.executeUpdate();
				}

				Ftp_License_Pre_Allocation_Mst_Tmp existingRecord = new Ftp_License_Pre_Allocation_Mst_Tmp();

				existingRecord.setUserId(model.getUserId());
				existingRecord.setCustomerName(model.getCustomerName());
				existingRecord.setAuthorCode(model.getUserId());
				existingRecord.setIp(model.getIp());
				existingRecord.setPort(model.getPort());
				existingRecord.setOperatingSystem(model.getOperatingSystem());
				existingRecord.setHostname(model.getHostname());
				existingRecord.setLicenseKey(model.getLicenseKey());
				existingRecord.setComponentCode(model.getComponentCode());
				existingRecord.setActiveFlag(model.getActiveFlag());
				existingRecord.setMakerCode(model.getMakerCode());
				existingRecord.setMakerDate(model.getMakerDate());
				existingRecord.setAuthorDate(model.getAuthorDate());
				existingRecord.setAuthStatus("M"); // Set AuthStatus to M
				existingRecord.setAgentName(model.getAgentName());
				existingRecord.setStartDate(model.getStartDate());
				existingRecord.setEndDate(model.getEndDate());
				existingRecord.setAllocationNotification(model.getAllocationNotification());
				existingRecord.setRenewNotification(model.getRenewNotification());
				existingRecord.setExpiryNotification(model.getExpiryNotification());
				existingRecord.setRenewalfrequency(model.getRenewalFrequency());
				existingRecord.setRenewalFlag(model.getRenewalFlag());
				if (model.getRecId() != null) {
					existingRecord.setRecId(model.getRecId());
				} else {
					log.info("recId is null");
				}

				session.saveOrUpdate(existingRecord);

			} else {

				String hql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE id = :id";
				query = session.createQuery(hql);
				query.setParameter("id", model.getId());

				List<Ftp_License_Pre_Allocation_Mst_Tmp> lst = query.getResultList();

				for (Ftp_License_Pre_Allocation_Mst_Tmp existingRecord : lst) {

					existingRecord.setUserId(model.getUserId());
					existingRecord.setCustomerName(model.getCustomerName());
					existingRecord.setAuthorCode(model.getAuthorCode());
					existingRecord.setIp(model.getIp());
					existingRecord.setPort(model.getPort());
					existingRecord.setOperatingSystem(model.getOperatingSystem());
					existingRecord.setHostname(model.getHostname());
					existingRecord.setLicenseKey(model.getLicenseKey());
					existingRecord.setComponentCode(model.getComponentCode());
					existingRecord.setActiveFlag(model.getActiveFlag());
					existingRecord.setMakerCode(model.getMakerCode());
					existingRecord.setMakerDate(model.getMakerDate());
					// existingRecord.setAuthorDate(dateFormat.parse(authorDateSring));
					existingRecord.setAgentName(model.getAgentName());
					existingRecord.setStartDate(model.getStartDate());
					existingRecord.setEndDate(model.getEndDate());
					existingRecord.setAllocationNotification(model.getAllocationNotification());
					existingRecord.setRenewNotification(model.getRenewNotification());
					existingRecord.setExpiryNotification(model.getExpiryNotification());
					existingRecord.setRenewalfrequency(model.getRenewalFrequency());
					existingRecord.setRenewalFlag(model.getRenewalFlag());
					session.saveOrUpdate(existingRecord);

				}
			}
			response = "SUCCESS";

		} catch (Exception e) {
			log.error("Error: updaterecord", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return response;
	}

	@SuppressWarnings("unchecked")
	@Override
	public String updaterecord(Long id, String authStatus) {
		log.info("Inside updaterecord");

		Session session = null;
		String response = "ERROR";

		try {
			session = entityManager.unwrap(Session.class);

			Ftp_License_Pre_Allocation_Mst existingRecord = session.get(Ftp_License_Pre_Allocation_Mst.class, id);

			if (existingRecord != null) {

				existingRecord.setActiveFlag("Y");
				existingRecord.setAuthorCode(existingRecord.getUserId());
				existingRecord.setAuthorDate(new Date());

				session.update(existingRecord);

				response = "SUCCESS";
			} else {
				log.error("Record not found for id: " + id);
			}

		} catch (Exception e) {
			log.error("Error: updaterecord", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return response;
	}

	@Override
	public String getPoolTypeByCompCode(String componentCode) {
		log.info("Inside getPoolTypeByCompCode");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		String poolType = "";

		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst WHERE componentCode=:componentCode";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", componentCode);

			lst = query.getResultList();

			for (Ftp_License_Mst lic : lst) {
				poolType = lic.getPoolType();
			}

		} catch (Exception e) {
			log.error("Error: getPoolTypeByCompCode", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return poolType;
	}

//	@Override
//	public void saveFtpLicenseCompMst(LicenseAllocationModel licModel, String licenseKeys, String licenseType) {
//		log.info("Inside saveFtpLicenseCompMst");
//		Session session = null;
//		try {
//			session = entityManager.unwrap(Session.class);
//			Ftp_License_Component_Mst comp = new Ftp_License_Component_Mst();
//
//			comp.setCOMPONENT_CODE(licModel.getComponentCode());
//			comp.setCOMPONENT_NAME(Utils.getComponentName(licModel.getComponentCode()));
//			comp.setCURRENT_LCN_KEY(licenseKeys);// add parameter
//			comp.setDCDR_FLAG("Y");
//			comp.setFUTURE_LCN_KEY("");
//			comp.setHOSTNAME(licModel.getHostName());
//			comp.setMACHINE_IP(licModel.getIpOrFQDR());
//			comp.setMACHINE_NAME(licModel.getAgentName());
//			comp.setPRIMARY_FLAG("");
//			comp.setActiveFlag("Y");
//			
////			if (licModel.getStartDateString().isEmpty()&&licModel.getStartDateString().length() == 4) {
////				comp.setStartDate(Utils.toDate(licModel.getStartDateString(), "yyMM"));
////			} else {
////				comp.setStartDate(Utils.toDate(licModel.getStartDateString(), "yyyyMMdd"));
////			}
////
////			if (licModel.getEndDateString().isEmpty()&&licModel.getEndDateString().length() == 4) {
////				comp.setEndDate(Utils.toDate(licModel.getEndDateString(), "yyMM"));
////			} else {
////				comp.setEndDate(Utils.toDate(licModel.getEndDateString(), "yyyyMMdd"));
////			}
//
//			comp.setLICENCE_FLAG(licenseType);
//			comp.setINSERT_DATE(new Date());
//			comp.setPORT(licModel.getPort());
//
//			session.save(comp);
//
//		} catch (Exception e) {
//			log.error("Error: saveFtpLicenseCompMst", e);
//		} finally {
//			if (session != null) {
//				session.close();
//			}
//		}
//	}
//	@Override
//	public void saveFtpLicenseCompMst(LicenseAllocationModel licModel, String licenseKeys, String licenseType) {
//	    log.info("Inside saveFtpLicenseCompMst");
//	    Session session = null;
//	    Transaction tx = null;
//	    try {
//	        session = entityManager.unwrap(Session.class);
//	        tx = session.beginTransaction();
//
//	        Query query = session.createQuery("FROM Ftp_License_Component_Mst WHERE MACHINE_NAME = :machineName AND MACHINE_IP = :machineIp AND PORT =:port ");
//	        query.setParameter("machineName", licModel.getAgentName());
//	        query.setParameter("machineIp", licModel.getIpOrFQDR());
//	        query.setParameter("port", licModel.getPort());
//	        Ftp_License_Component_Mst comp = (Ftp_License_Component_Mst) ((org.hibernate.query.Query) query).uniqueResult();
//
//	        if (comp != null) {
//	            
//	           	sql = "UPDATE Ftp_License_Pre_Allocation_Mst SET CURRENT_LCN_KEY =:key";
//	        	query = session.createQuery(sql);
//	            query.setParameter("key", licenseKeys);
//	            // Create a new record
////	            Ftp_License_Component_Mst newComp = new Ftp_License_Component_Mst();
////	            newComp.setCOMPONENT_NAME(Utils.getComponentName(licModel.getComponentCode()));
////	            newComp.setCURRENT_LCN_KEY(licenseKeys);
////	            newComp.setDCDR_FLAG("Y");
////	            newComp.setFUTURE_LCN_KEY("");
////	            newComp.setHOSTNAME(licModel.getHostName());
////	            newComp.setMACHINE_IP(licModel.getIpOrFQDR());
////	            newComp.setMACHINE_NAME(licModel.getAgentName());
////	            newComp.setPRIMARY_FLAG("");
////	            newComp.setActiveFlag("Y");
////	            newComp.setLICENCE_FLAG(licenseType);
////	            newComp.setINSERT_DATE(new Date());
////	            newComp.setPORT(licModel.getPort());
////
////	            session.save(newComp); // Save the new record in the database
//	        
//	        }
//	        tx.commit();
//	    } catch (Exception e) {
//	        if (tx != null) {
//	            tx.rollback();
//	        }
//	        log.error("Error: saveFtpLicenseCompMst", e);
//	    } finally {
//	        if (session != null) {
//	            session.close();
//	        }
//	    }
//	}
//	@Override
//	@Transactional
//	public void saveFtpLicenseCompMst(LicenseAllocationModel licModel, String licenseKeys, String licenseType) {
//	    log.info("Inside saveFtpLicenseCompMst");
//	    Session session = null;
//	    try {
//	        session = entityManager.unwrap(Session.class);
//
//	        // Query to update the record
//	        String sql = "UPDATE Ftp_License_Component_Mst SET CURRENT_LCN_KEY = :key WHERE MACHINE_NAME = :machineName AND MACHINE_IP = :machineIp";
//	        Query query = session.createQuery(sql);
//	        query.setParameter("machineName", licModel.getAgentName());
//	        query.setParameter("machineIp", licModel.getIpOrFQDR());
//	        query.setParameter("key", licenseKeys);
//	       
//	        query.executeUpdate();
//	    } catch (Exception e) {
//	        log.error("Error: saveFtpLicenseCompMst", e);
//	    } finally {
//	        if (session != null) {
//	            session.close();
//	        }
//	    }
//	}

	@Override
	public void saveFtpLicenseCompMst(LicenseAllocationModel licModel, String licenseKeys, String licenseType) {
		log.info("Inside saveFtpLicenseCompMst");
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);
			Ftp_License_Component_Mst comp = new Ftp_License_Component_Mst();

			comp.setCOMPONENT_CODE(licModel.getComponentCode());
			comp.setCOMPONENT_NAME(Utils.getComponentName(licModel.getComponentCode()));
			comp.setCURRENT_LCN_KEY(licenseKeys);// add parameter
			comp.setDCDR_FLAG("Y");
			comp.setFUTURE_LCN_KEY("");
			comp.setHOSTNAME(licModel.getHostName());
			comp.setMACHINE_IP(licModel.getIpOrFQDR());
			comp.setMACHINE_NAME(licModel.getAgentName());
			comp.setPRIMARY_FLAG("");
			comp.setEXPIRED_FLAG("N");
			if (licModel.getStartDateString().length() == 4) {
				comp.setStartDate(Utils.toDate(licModel.getStartDateString(), "yyMM"));
			} else {
				comp.setStartDate(Utils.toDate(licModel.getStartDateString(), "yyyyMMdd"));
			}

			if (licModel.getEndDateString().length() == 4) {
				comp.setEndDate(Utils.toDate(licModel.getEndDateString(), "yyMM"));
			} else {
				comp.setEndDate(Utils.toDate(licModel.getEndDateString(), "yyyyMMdd"));
			}

			comp.setLICENCE_FLAG(licenseType);
			comp.setINSERT_DATE(new Date());
			comp.setPORT(licModel.getPort());

			session.save(comp);

		} catch (Exception e) {
			log.error("Error: saveFtpLicenseCompMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}

	@Override
	public List<Ftp_License_Mst> fetchFtpLiceseMst(String compCode) {
		log.info("Inside fetchFtpLiceseMst");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst WHERE componentCode=:componentCode ";// AND activeFlag='Y'";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", compCode);

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;
	}

	public UserDetals getUserDetals(String userId) {

		Session hibernateSession = null;
		Query query = null;
		List<Ftp_License_Pre_Allocation_Mst> bankList = null;

//		PasswordPolicy passwordPolicy = new PasswordPolicy();
		UserDetals userDetals = new UserDetals();
		boolean isDataAvbl = false;
		try {

			hibernateSession = entityManager.unwrap(Session.class);
			// String hql="FROM Com_Bank_Mst where bankID=?";
			// COM_BANK_MST_SELECT_NEW_BY_BANK=FROM Com_Bank_Mst where bankID=?

			query = hibernateSession.createQuery("FROM Ftp_License_Pre_Allocation_Mst WHERE userId = :userId");
			query.setParameter("userId", userId);

			bankList = query.getResultList();

			if (bankList.size() > 0) {

				for (Ftp_License_Pre_Allocation_Mst comMstObj : bankList) {
					userDetals.setUser_id(comMstObj.getUserId());
					userDetals.setUser_name(comMstObj.getUserId());
//				String decrypt = Utils.decrypt(comMstObj.getUser_id(), comMstObj.getEncrypted_passwd());
					// userDetals.setUser_pass(comMstObj.getEncryptedPasswd());
				}
			}

		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);

		} catch (Exception e) {
			log.error("Exception : ", e);
		}

		log.info("end of the checkMpassFlag()");
//		return passwordPolicy;

		return userDetals;

	}

	@Override
	public List<Ftp_License_Pre_Allocation_Mst> getAuthorizedRecord(Ftp_License_Pre_Allocation_Mst licPreAlloMst) {
		log.info("Inside getAuthorizedRecord() ");

		Session session = null;
		Query query = null;
		List<Ftp_License_Pre_Allocation_Mst> list = new ArrayList<>();
		String hql = "";
		try {

			session = entityManager.unwrap(Session.class);

			hql = " FROM Ftp_License_Pre_Allocation_Mst WHERE";

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				hql += " bankName LIKE '%' || :bankName || '%'";
			}
			if (licPreAlloMst.getStartDate() != null) {
				hql += " startDate = :startDate ";
			}
			if (licPreAlloMst.getEndDate() != null) {
				hql += " endDate = :endDate ";
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				hql += " hostname LIKE '%' || :hostname || '%'";
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				hql += " ip LIKE '%' || :ip || '%'";
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				hql += " operatingSystem LIKE '%' || :operatingSystem || '%'";
			}
			if (licPreAlloMst.getIssueDate() != null) {
				hql += " issueDate LIKE '%' || :issueDate || '%'";
			}

			query = session.createQuery(hql);

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				query.setParameter("bankName", licPreAlloMst.getCustomerName());
			}
			if (licPreAlloMst.getStartDate() != null) {
				query.setParameter("startDate", licPreAlloMst.getStartDate());
			}
			if (licPreAlloMst.getEndDate() != null) {
				query.setParameter("endDate", licPreAlloMst.getEndDate());
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				query.setParameter("hostname", licPreAlloMst.getHostname());
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				query.setParameter("ip", licPreAlloMst.getIp());
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				query.setParameter("operatingSystem", licPreAlloMst.getOperatingSystem());
			}
			if (licPreAlloMst.getIssueDate() != null) {
				query.setParameter("issueDate", licPreAlloMst.getIssueDate());
			}

			list = query.getResultList();

		} catch (Exception e) {
			log.error("Error : getAuthorizedRecord ", e);
		} catch (Throwable e) {
			log.error("Error : getAuthorizedRecord ", e);
		}

		return list;
	}

	@Transactional
	@Override
	public List<Ftp_License_Pre_Allocation_Mst> getFtpLicAlctnMst(Ftp_Pre_Allocation_Model licPreAlloMst) {
		log.info("Inside getFtpLicAlctnMst() ");

		Session session = null;
		Query query = null;
		List<Ftp_License_Pre_Allocation_Mst> list = new ArrayList<>();
		String hql = "";
		try {

			session = entityManager.unwrap(Session.class);

			hql = " FROM Ftp_License_Pre_Allocation_Mst WHERE modifyFlag='N' AND";

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				hql += " bankName LIKE '%' || :bankName || '%' AND";
			}
			if (licPreAlloMst.getStartDate() != null) {
				hql += " startDate = :startDate  AND";
			}
			if (licPreAlloMst.getEndDate() != null) {
				hql += " endDate = :endDate  AND";
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				hql += " ip LIKE '%' || :ip || '%' AND";
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				hql += " operatingSystem LIKE '%' || :operatingSystem || '%' AND";
			}
			if (licPreAlloMst.getIssueDate() != null) {
				hql += " issueDate LIKE '%' || :issueDate || '%' AND";
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				hql += " componentCode LIKE '%' || :componentCode || '%' AND";
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				hql += " UPPER(hostname) LIKE '%' || UPPER(:hostname) || '%'AND";
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				hql += "  UPPER(agentName) LIKE '%' ||  UPPER(:agentName) || '%' AND";
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				hql += " port LIKE '%' || :port || '%' AND";
			}
			if (licPreAlloMst.getAuthStatus() != null && !"".equals(licPreAlloMst.getAuthStatus())) {
				hql += " authStatus LIKE '%' || :authStatus || '%' AND";
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				hql += " userId <> :userName AND makerCode <> : makerCode ";
			}

			if (hql.endsWith("WHERE"))
				hql = hql.substring(0, hql.indexOf("WHERE"));
			else if (hql.endsWith("AND"))
				hql = hql.substring(0, hql.lastIndexOf("AND"));

			hql += " ORDER BY insertDate DESC";

			query = session.createQuery(hql);

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				query.setParameter("bankName", licPreAlloMst.getCustomerName());
			}
			if (licPreAlloMst.getStartDate() != null) {
				query.setParameter("startDate", licPreAlloMst.getStartDate());
			}
			if (licPreAlloMst.getEndDate() != null) {
				query.setParameter("endDate", licPreAlloMst.getEndDate());
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				query.setParameter("hostname", licPreAlloMst.getHostname());
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				query.setParameter("ip", licPreAlloMst.getIp());
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				query.setParameter("operatingSystem", licPreAlloMst.getOperatingSystem());
			}
			if (licPreAlloMst.getIssueDate() != null) {
				query.setParameter("issueDate", licPreAlloMst.getIssueDate());
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				query.setParameter("componentCode", licPreAlloMst.getComponentCode());
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				query.setParameter("agentName", licPreAlloMst.getAgentName());
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				query.setParameter("port", licPreAlloMst.getPort());
			}
			if (licPreAlloMst.getAuthStatus() != null && !"".equals(licPreAlloMst.getAuthStatus())) {
				query.setParameter("authStatus", licPreAlloMst.getAuthStatus());
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				query.setParameter("userName", licPreAlloMst.getUserId());
				query.setParameter("makerCode", licPreAlloMst.getUserId());
			}
			list = query.getResultList();

		} catch (Exception e) {
			log.error("Error : getFtpLicAlctnMst ", e);
		} catch (Throwable e) {
			log.error("Error : getFtpLicAlctnMst ", e);
		}

		return list;
	}

	@Override
	public List<Ftp_License_Mst> getFtpLicMst(Ftp_License_Mst_Model licMst) {
		log.info("Inside fetchFtpLiceseMst");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
	
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst WHERE ";

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				hql += "componentCode LIKE '%' || :componentCode || '%' AND ";
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				hql += "startDate =:startDate AND ";
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				hql += "endDate = :endDate  AND ";
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				hql += "noLicense = :noAgent  AND ";
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				
				hql += "authStatus LIKE '%' || :authStatus || '%' AND ";
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				hql += " MAKER_CD <> :makerCode";
			}

			if (hql.endsWith("WHERE ")) {
				hql = hql.substring(0, hql.indexOf("WHERE"));
			} else if (hql.endsWith("AND ")) {
				hql = hql.substring(0, hql.lastIndexOf("AND"));
			}

			Query query = session.createQuery(hql);

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				query.setParameter("componentCode", licMst.getComponentCode());
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				query.setParameter("startDate", Utils.toDate(licMst.getStartDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				query.setParameter("endDate", Utils.toDate(licMst.getEndDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				query.setParameter("noAgent", Utils.safeLong(licMst.getNoAgent()));
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				query.setParameter("authStatus", licMst.getAuthStatus());
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				query.setParameter("makerCode", licMst.getMakerCode());
			}

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;
	}

	@Override
	public String saveFtpLicMstTemp(Ftp_License_Mst_Temp licMst) {
		log.info("Inside fetchFtpLiceseMst");
		String response = "ERROR";
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			session.save(licMst);
			response = "SUCCESS";
		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	public UserDetals getUserDetals1(String userId) {

		Session hibernateSession = null;
		Query query = null;
		List<FTP_USER_MST> bankList = null;
		UserDetals userDetals = new UserDetals();
		boolean isDataAvbl = false;
		try {

			hibernateSession = entityManager.unwrap(Session.class);

			query = hibernateSession.createQuery("FROM FTP_USER_MST where userCd=:userCd");
			query.setParameter("userCd", userId);
			bankList = ((org.hibernate.query.Query) query).list();
			if (bankList.size() > 0) {

				for (FTP_USER_MST comMstObj : bankList) {
					userDetals.setUser_id(comMstObj.getUserCd());
					userDetals.setUser_name(comMstObj.getUserName());
//				String decrypt = Utils.decrypt(comMstObj.getUser_id(), comMstObj.getEncrypted_passwd());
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

	@Override
	public List<Ftp_License_Mst_Temp> getFtpLicMstTemp(Ftp_License_Mst_Model licMst) {
		log.info("Inside fetchFtpLiceseMstTemp");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst_Temp> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst_Temp WHERE ";

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				hql += "componentCode LIKE '%' || :componentCode || '%' AND ";
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				hql += "startDate = :startDate  AND ";
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				hql += "endDate = :endDate  AND ";
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				hql += "noLicense = :noAgent  AND ";
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				hql += "authStatus LIKE '%' || :authStatus || '%' AND ";
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				hql += " MAKER_CD <> :makerCode";
			}

			if (hql.endsWith("WHERE ")) {
				hql = hql.substring(0, hql.indexOf("WHERE"));
			} else if (hql.endsWith("AND ")) {
				hql = hql.substring(0, hql.lastIndexOf("AND"));
			}

			Query query = session.createQuery(hql);

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				query.setParameter("componentCode", licMst.getComponentCode());
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				query.setParameter("startDate", Utils.toDate(licMst.getStartDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				query.setParameter("endDate", Utils.toDate(licMst.getEndDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				query.setParameter("noAgent", Utils.safeLong(licMst.getNoAgent()));
				
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				query.setParameter("authStatus", licMst.getAuthStatus());
			}
			
			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				query.setParameter("makerCode", licMst.getMakerCode());
			}

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMstTemp", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;
	}

	@Override
	public String deleteFtpLicenseMstTempRec(Long id) {

		log.info("Inside deleteFtpLicenseMstTempRec() : ");

		Session session = null;
		Query query = null;
		String sql = "";
		String response = "";
		try {

			session = entityManager.unwrap(Session.class);
			sql = "DELETE FROM Ftp_License_Mst_Temp WHERE id =: id";
			query = session.createQuery(sql);
			query.setParameter("id", id);
			query.executeUpdate();

			response = "SUCCESS";

		} catch (Exception e) {
			log.error("Error: deleteFtpLicenseMstTempRec", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	@Override
	public String saveFtpLicMst(Ftp_License_Mst licMst) {
		log.info("Inside fetchFtpLiceseMst");
		String response = "ERROR";
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			session.save(licMst);
			response = "SUCCESS";
		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return response;
	}

	@Override
	public List<Ftp_License_Mst> getFtpLicMstByCompCode(String compCode) {
		log.info("Inside fetchFtpLiceseMstTemp");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst WHERE componentCode=:componentCode";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", compCode);

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMstTemp", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;
	}

	@Override
	public List<Ftp_License_Pre_Allocation_Mst> getPreAllocationMst(LicenseAllocationModel licModel) {

		log.info("Inside getPreAllocationMst");
		String hql = "";
		Session session = null;
		List<Ftp_License_Pre_Allocation_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Pre_Allocation_Mst WHERE UPPER(hostname)=:hostname AND ip=:ip AND componentCode=:componentCode";

			if ("AGW".equals(licModel.getComponentCode()) || "AGU".equals(licModel.getComponentCode())) {
				hql += " AND port=:port";
			}

			Query query = session.createQuery(hql);

			query.setParameter("hostname", licModel.getHostName().toUpperCase());
			query.setParameter("ip", licModel.getIpOrFQDR());
			query.setParameter("componentCode", licModel.getComponentCode());

			if ("AGW".equals(licModel.getComponentCode()) || "AGU".equals(licModel.getComponentCode())) {
				query.setParameter("port", licModel.getPort());
			}

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: getPreAllocationMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;

	}

	@Override
	public void addAgentAllocation(String componentCode, long agentAllocation) {
		log.info("Inside addAgentAllocation: " + componentCode);
		String hql = "";
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			hql = "UPDATE Ftp_License_Mst SET noLicenseAllocation=:noAgentAllocation  WHERE componentCode=:componentCode";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", componentCode);
			query.setParameter("noAgentAllocation", agentAllocation + 1);

			query.executeUpdate();

		} catch (Exception e) {
			log.error("Error: addAgentAllocation", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}

	@Override
	public boolean checkComponentCodeExist(String componentCode) {

		boolean response = false;
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "FROM Ftp_License_Mst WHERE componentCode=:componentCode";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", componentCode);

			lst = query.getResultList();

			if (!lst.isEmpty()) {
				response = true;
			}

		} catch (Exception e) {
			log.error("Error: addAgentAllocation", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return response;
	}

	@Override
	public Map<String, String> getUserList() {
		String tokenHeader = request.getHeader("Authorization");

		log.info("In getUserList() ");

		Map<String, String> userList = new HashMap<>();

		Session hibernateSession = null;
		Query query = null;
		String hql = "";
		List<Object[]> list = null;

		try {
			// Fetch records from the first table
			hibernateSession = entityManager.unwrap(Session.class);
			hql = "SELECT userID , userName FROM Com_Address_Book ORDER BY userName";
			query = hibernateSession.createQuery(hql);
			list = query.getResultList();

			for (Object[] column : list) {
				userList.put(String.valueOf(column[0]), String.valueOf(column[1]));
			}

			// Fetch records from the second table
			hql = "SELECT userID , userName FROM Com_Address_Book_Tmp ORDER BY userName";
			query = hibernateSession.createQuery(hql);
			list = query.getResultList();

			for (Object[] column : list) {
				userList.put(String.valueOf(column[0]), String.valueOf(column[1]));
			}

		} catch (HibernateException he) {
			log.error("HibernateException : ", he);
		} catch (Exception e) {
			log.error("Exception : ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Error: getUserList", ex);
			}
		}

		// Sort the map by keys
		Map<String, String> sortedMap = new TreeMap<>(userList);
		return sortedMap;
	}

	public Map<String, String> getComponentList(String screenType) {
		Map<String, String> userList = new HashMap<>();

		Session hibernateSession = null;
		Query query = null;
		String hql = "";
		List<Object[]> list = null;
		try {
			// Fetch records from the first table
			hibernateSession = entityManager.unwrap(Session.class);

			hql = " SELECT componentCode , componentName FROM Ftp_License_Mst ORDER BY componentCode";
			query = hibernateSession.createQuery(hql);
			list = query.getResultList();

			for (Object[] column : list) {
				userList.put(String.valueOf(column[0]), String.valueOf(column[1]));
			}

			list.clear();

			if (!"PreAllocation".equals(screenType)) {
				hql = " SELECT componentCode , componentName FROM Ftp_License_Mst_Temp ORDER BY componentCode";
				query = hibernateSession.createQuery(hql);
				list = query.getResultList();

				for (Object[] column : list) {
					userList.put(String.valueOf(column[0]), String.valueOf(column[1]));
				}
			}

		} catch (Exception e) {
			log.error("Error: fetchComponentCode", e);
		}

		Map<String, String> sortedMap = new TreeMap<>(userList);
		return sortedMap;
	}

	@Override
	public void reducePoolSize(String componentCode, Long noAgentAllocation) {
		log.info("Inside reducePoolSize: " + componentCode);
		String hql = "";
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			hql = "UPDATE Ftp_License_Mst SET noLicenseAllocation=:noAgentAllocation  WHERE componentCode=:componentCode";

			Query query = session.createQuery(hql);

			query.setParameter("componentCode", componentCode);
			query.setParameter("noAgentAllocation", noAgentAllocation - 1);

			query.executeUpdate();

		} catch (Exception e) {
			log.error("Error: reducePoolSize", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
	}

	@Override
	public List<Object[]> getPreAllocationMstTmp(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		Session hibernateSession = null;
		Query query = null;
		List<Object[]> getPreAllocationMstTmp = new ArrayList<>();
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String hql = "SELECT agentName, ip, port, startDate, endDate,hostname FROM Ftp_License_Pre_Allocation_Mst_Tmp";
			query = hibernateSession.createQuery(hql);
			getPreAllocationMstTmp = query.getResultList();
		} catch (Exception e) {
			log.error("Error fetching preAllocationMstTmp details", e);
		} finally {
			if (hibernateSession != null) {
				hibernateSession.close();
			}
		}
		return getPreAllocationMstTmp;
	}

	@Override
	public List<Object[]> getPreAllocationMst(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		Session hibernateSession = null;
		Query query = null;
		List<Object[]> getPreAllocationMst = new ArrayList<>();
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String hql = "SELECT agentName,hostname, ip, port, startDate, endDate FROM Ftp_License_Pre_Allocation_Mst";
			query = hibernateSession.createQuery(hql);
			getPreAllocationMst = query.getResultList();
		} catch (Exception e) {
			log.error("Error fetching preAllocationMst details", e);
		} finally {
			if (hibernateSession != null) {
				hibernateSession.close();
			}
		}
		return getPreAllocationMst;
	}

	@Override
	public boolean findExistingRecord(String componentCode) {
		Session hibernateSession = null;
		Query query = null;
		String hql = "";
		List<Object[]> list = null;
		try {
			// Fetch records from the first table
			hibernateSession = entityManager.unwrap(Session.class);
			hql = " SELECT count(*) FROM Ftp_License_Mst where componentCode=:componentCode";
			query = hibernateSession.createQuery(hql);
			query.setParameter("componentCode", componentCode);
			long count = (long) query.getSingleResult();
			if (count >= 1) {
				return true;
			}

			hql = " SELECT count(*) FROM Ftp_License_Mst_Temp where componentCode=:componentCode";
			query = hibernateSession.createQuery(hql);
			query.setParameter("componentCode", componentCode);
			count = (long) query.getSingleResult();
			if (count >= 1) {
				return true;
			}
		} catch (Exception e) {
			log.error("Error: fetchComponentCode", e);
		}
		return false;

	}

	@Override
	public boolean checkTokenActive(String decryptedUserName) {
		log.error("Inside checkTokenActive : userName=" + decryptedUserName);
		boolean response = false;
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "FROM JwtToken WHERE user_Name=:userName";

			Query query = session.createQuery(hql);

			query.setParameter("userName", decryptedUserName);

			lst = query.getResultList();

			if (!lst.isEmpty()) {
				response = true;
			}

		} catch (Exception e) {
			log.error("Error: checkTokenActive", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}

		return response;
	}

	@Override
	public List<Ftp_License_Component_Mst> getFtpCompMstLst(LicenseAllocationModel licModel) {

		log.info("Inside getPreAllocationMst");
		String hql = "";
		Session session = null;
		List<Ftp_License_Component_Mst> lst = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Component_Mst WHERE UPPER(HOSTNAME)=:hostname AND MACHINE_IP=:ip AND COMPONENT_CODE=:componentCode";

			if ("AGW".equals(licModel.getComponentCode()) || "AGU".equals(licModel.getComponentCode())) {
				hql += " AND PORT=:port";
			}

			Query query = session.createQuery(hql);

			query.setParameter("hostname", licModel.getHostName().toUpperCase());
			query.setParameter("ip", licModel.getIpOrFQDR());
			query.setParameter("componentCode", licModel.getComponentCode());

			if ("AGW".equals(licModel.getComponentCode()) || "AGU".equals(licModel.getComponentCode())) {
				query.setParameter("port", licModel.getPort());
			}

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: getPreAllocationMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;

	}

	@Override
	public String getValueGenParamMst(String parameterName) {
		log.info("In getValueGenParamMst : " + parameterName);
		String value = "";
		Session hibernateSession = null;
		Query query = null;
		List<Com_Gen_Param_Mst> genMstList = null;
		try {

			hibernateSession = entityManager.unwrap(Session.class);
			query = hibernateSession.createQuery("from Com_Gen_Param_Mst where parameterName= :parameterName");
			query.setParameter("parameterName", parameterName);
			genMstList = query.getResultList();
			if (genMstList.size() > 0) {
				for (Com_Gen_Param_Mst obj : genMstList) {
					value = obj.getParameterValue();
				}
			}

		} catch (Exception e) {
			log.error("Exception : ", e);
		}
		return value;
	}

	public List<Ftp_License_Pre_Allocation_Mst_Tmp> verifyRecordAuthorTemp(Long id) {
		log.info("Inside verifyRecordAuthor");
		List<Ftp_License_Pre_Allocation_Mst_Tmp> results = new ArrayList<>();
		Session session = null;

		try {
			session = entityManager.unwrap(Session.class);

			String hql = " FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE id = :id";
			Query query = session.createQuery(hql);
			query.setParameter("id", id);

			results = query.getResultList();

		} catch (Exception e) {
			log.error("Error: verifyRecordAuthor", e);
		}

		return results;
	}

	@Override
	public String saveChangesToAuditTrail(List<Audit_Trail> auditTrailEntries) {
		log.info("Inside saveChangesToAuditTrail");
		String response = "ERROR";
		Session session = null;
		int count = 0;
		try {
			session = entityManager.unwrap(Session.class);

			for (Audit_Trail auditEntry : auditTrailEntries) {

				session.save(auditEntry);

				count++;

				response = "SUCCESS";

			}

		} catch (Exception e) {
			log.error("Error: saveChangesToAuditTrail", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		log.info("Total changes saved to audit trail: " + count);
		return response;
	}

	@Override
	public void setAllocationFlag(Ftp_License_Pre_Allocation_Mst preAllMst) {
		log.info("Inside setAllocationFlag: IP-" + preAllMst.getIp());
		try {
			Session session = null;
			session = entityManager.unwrap(Session.class);

			Query query = session.createQuery(
					"UPDATE Ftp_License_Pre_Allocation_Mst SET allocationFlag='Y' WHERE hostname=:hostname AND ip=:ip "
							+ "AND componentCode=:componentCode AND agentName=:agentName");

			query.setParameter("hostname", preAllMst.getHostname());
			query.setParameter("ip", preAllMst.getIp());
			query.setParameter("componentCode", preAllMst.getComponentCode());
			query.setParameter("agentName", preAllMst.getAgentName());

			query.executeUpdate();

		} catch (Exception e) {
			log.error("Error: setAllocationFlag IP -" + preAllMst.getIp(), e);
		}
	}

	@Override
	public void deleteUnAssignedLicense(Ftp_License_Pre_Allocation_Mst singleObject) {
		Session session = null;
		Query query = null;
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "DELETE FROM Ftp_License_Pre_Allocation_Mst WHERE id=:id";

			query = session.createQuery(hql);

			query.setParameter("id", singleObject.getId());
			
			query.executeUpdate();

		} catch (Exception e) {
			log.error("TID[%d] deleteUnAssignedRecords error=%s", e);
		}

	}

	@Override
	public void saveReleaseLicenseMst(Ftp_License_Pre_Allocation_Mst preAllMst) {
		log.info("Inside saveReleaseLicenseMst: AgentName-" + preAllMst.getAgentName());
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			ReleaseLicenseMst releaseMst = new ReleaseLicenseMst();

			releaseMst.setActiveFlag(preAllMst.getActiveFlag());
			releaseMst.setAgentName(preAllMst.getAgentName());
			releaseMst.setAllocationFlag(preAllMst.getAllocationFlag());
			releaseMst.setAllocationNotification(preAllMst.getAllocationNotification());
			releaseMst.setAssignDate(preAllMst.getAssignDate());
			releaseMst.setAuthorCode(preAllMst.getAuthorCode());
			releaseMst.setAuthorDate(preAllMst.getAuthorDate());
			releaseMst.setAuthStatus(preAllMst.getAuthStatus());
			releaseMst.setAutoRenewal(preAllMst.getAutoRenewal());
			releaseMst.setComponentCode(preAllMst.getComponentCode());
			releaseMst.setCustomerName(preAllMst.getCustomerName());
			releaseMst.setEmailId(preAllMst.getEmailId());
			releaseMst.setEndDate(preAllMst.getEndDate());
			releaseMst.setExpiryNotification(preAllMst.getExpiryNotification());
			releaseMst.setHostname(preAllMst.getHostname());
			releaseMst.setId(preAllMst.getId());
			releaseMst.setInsertDate(preAllMst.getInsertDate());
			releaseMst.setIp(preAllMst.getIp());
			releaseMst.setIssueDate(preAllMst.getIssueDate());
			releaseMst.setLicenseKey(preAllMst.getLicenseKey());
			releaseMst.setMakerCode(preAllMst.getMakerCode());
			releaseMst.setMakerDate(preAllMst.getMakerDate());
			releaseMst.setModifyFlag(preAllMst.getModifyFlag());
			releaseMst.setOperatingSystem(preAllMst.getOperatingSystem());
			releaseMst.setPort(preAllMst.getPort());
			releaseMst.setRenewalFlag(preAllMst.getRenewalFlag());
			releaseMst.setRenewalfrequency(preAllMst.getRenewalFrequency());
			releaseMst.setRenewNotification(preAllMst.getRenewNotification());
			releaseMst.setStartDate(preAllMst.getStartDate());
			releaseMst.setUserId(preAllMst.getUserId());

			session.save(releaseMst);

		} catch (Exception e) {
			log.error("ERROR : saveReleaseLicenseMst :", e);
		}

	}

	@Override
	public List<Ftp_License_Pre_Allocation_Mst> getMakerAuthorizedRecords(Ftp_Pre_Allocation_Model licPreAlloMst) {
		log.info("Inside getFtpLicAlctnMst() ");

		Session session = null;
		Query query = null;
		List<Ftp_License_Pre_Allocation_Mst> list = new ArrayList<>();
		String hql = "";
		try {

			session = entityManager.unwrap(Session.class);

			hql = " FROM Ftp_License_Pre_Allocation_Mst WHERE modifyFlag='N' AND authStatus='A' AND";

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				hql += " bankName LIKE '%' || :bankName || '%' AND";
			}
			if (licPreAlloMst.getStartDate() != null) {
				hql += " startDate = :startDate  AND";
			}
			if (licPreAlloMst.getEndDate() != null) {
				hql += " endDate = :endDate  AND";
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				hql += " ip LIKE '%' || :ip || '%' AND";
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				hql += " operatingSystem LIKE '%' || :operatingSystem || '%' AND";
			}
			if (licPreAlloMst.getIssueDate() != null) {
				hql += " issueDate LIKE '%' || :issueDate || '%' AND";
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				hql += " componentCode LIKE '%' || :componentCode || '%' AND";
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				hql += " UPPER(hostname) LIKE '%' || UPPER(:hostname) || '%' AND";
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				hql += " UPPER(agentName) LIKE '%' || UPPER(:agentName) || '%' AND";
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				hql += " port LIKE '%' || :port || '%' AND";
			}
			if (licPreAlloMst.getAuthStatus() != null && !"".equals(licPreAlloMst.getAuthStatus())) {
				hql += " authStatus LIKE '%' || :authStatus || '%' AND";
			}
			

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				hql += " userId =:userName AND makerCode = : makerCode ";
			}

			if (hql.endsWith("WHERE"))
				hql = hql.substring(0, hql.indexOf("WHERE"));
			else if (hql.endsWith("AND"))
				hql = hql.substring(0, hql.lastIndexOf("AND"));

			hql += " ORDER BY insertDate DESC";

			query = session.createQuery(hql);

			if (licPreAlloMst.getCustomerName() != null && !"".equals(licPreAlloMst.getCustomerName())) {
				query.setParameter("bankName", licPreAlloMst.getCustomerName());
			}
			if (licPreAlloMst.getStartDate() != null) {
				query.setParameter("startDate", licPreAlloMst.getStartDate());
			}
			if (licPreAlloMst.getEndDate() != null) {
				query.setParameter("endDate", licPreAlloMst.getEndDate());
			}
			if (licPreAlloMst.getHostname() != null && !"".equals(licPreAlloMst.getHostname())) {
				query.setParameter("hostname", licPreAlloMst.getHostname());
			}
			if (licPreAlloMst.getIp() != null && !"".equals(licPreAlloMst.getIp())) {
				query.setParameter("ip", licPreAlloMst.getIp());
			}
			if (licPreAlloMst.getOperatingSystem() != null && !"".equals(licPreAlloMst.getOperatingSystem())) {
				query.setParameter("operatingSystem", licPreAlloMst.getOperatingSystem());
			}
			if (licPreAlloMst.getIssueDate() != null) {
				query.setParameter("issueDate", licPreAlloMst.getIssueDate());
			}
			if (licPreAlloMst.getComponentCode() != null && !"".equals(licPreAlloMst.getComponentCode())) {
				query.setParameter("componentCode", licPreAlloMst.getComponentCode());
			}
			if (licPreAlloMst.getAgentName() != null && !"".equals(licPreAlloMst.getAgentName())) {
				query.setParameter("agentName", licPreAlloMst.getAgentName());
			}
			if (licPreAlloMst.getPort() != null && !"".equals(licPreAlloMst.getPort())) {
				query.setParameter("port", licPreAlloMst.getPort());
			}
			if (licPreAlloMst.getAuthStatus() != null && !"".equals(licPreAlloMst.getAuthStatus())) {
				query.setParameter("authStatus", licPreAlloMst.getAuthStatus());
			}

			if ("AUTHOR".equalsIgnoreCase(licPreAlloMst.getScreenType())) {
				query.setParameter("userName", licPreAlloMst.getUserId());
				query.setParameter("makerCode", licPreAlloMst.getUserId());
			}

			list = query.getResultList();
		} catch (Exception e) {
			log.error("Error : getFtpLicAlctnMst ", e);
		} catch (Throwable e) {
			log.error("Error : getFtpLicAlctnMst ", e);
		}

		return list;
	}

	@Override
	public List<Ftp_License_Mst> getmakerAuthorizedRecord(Ftp_License_Mst_Model licMst) {
		log.info("Inside fetchFtpLiceseMst");
		String hql = "";
		Session session = null;
		List<Ftp_License_Mst> lst = new ArrayList<>();
		String authStatus = "";
		try {
			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Mst WHERE AUTH_STATUS='Y' AND ";

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				hql += "componentCode LIKE '%' || :componentCode || '%' AND ";
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				hql += "startDate = :startDate  AND ";
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				hql += "endDate = :endDate AND ";
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				hql += "noLicense = :noAgent  AND ";
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				hql += "authStatus LIKE '%' || :authStatus || '%' AND ";
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				hql += " MAKER_CD LIKE '%' || :makerCode || '%'";
			}

			if (hql.endsWith("WHERE ")) {
				hql = hql.substring(0, hql.indexOf("WHERE"));
			} else if (hql.endsWith("AND ")) {
				hql = hql.substring(0, hql.lastIndexOf("AND"));
			}

			Query query = session.createQuery(hql);

			if (licMst.getComponentCode() != null && !"".equals(licMst.getComponentCode())) {
				query.setParameter("componentCode", licMst.getComponentCode());
			}
			if (licMst.getStartDate() != null && !"".equals(licMst.getStartDate())) {
				query.setParameter("startDate", Utils.toDate(licMst.getStartDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getEndDate() != null && !"".equals(licMst.getEndDate())) {
				query.setParameter("endDate", Utils.toDate(licMst.getEndDate(), "yyyy-MM-dd'T'HH:mm:ssXXX"));
			}
			if (licMst.getNoAgent() != null && !"".equals(licMst.getNoAgent())) {
				query.setParameter("noAgent", Utils.safeLong(licMst.getNoAgent()));
			}
			if (licMst.getAuthStatus() != null && !"".equals(licMst.getAuthStatus())) {
				query.setParameter("authStatus", licMst.getAuthStatus());
			}

			if ("AUTHOR".equalsIgnoreCase(licMst.getScreenType())) {
				query.setParameter("makerCode", licMst.getMakerCode());
			}

			lst = query.getResultList();

		} catch (Exception e) {
			log.error("Error: fetchFtpLiceseMst", e);
		} finally {
			if (session != null) {
				session.close();
			}
		}
		return lst;
	}

	@Override
	public List<ComBankMst> fetchComBankMst() {
		Session session = null;
		Query query = null;
		List<ComBankMst> list = new ArrayList<>();
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "FROM ComBankMst";

			query = session.createQuery(hql);

			query.setMaxResults(1);
			list = query.getResultList();

		} catch (Exception e) {
			log.error("TID[%d] deleteUnAssignedRecords error=%s", e);
		}

		return list;
	}

	@Override
	public boolean getPreAllocationMstTmp(Ftp_Pre_Allocation_Model model) {
		Session hibernateSession = null;
		Query query = null;
		List<Object[]> getPreAllocationMstTmp = new ArrayList<>();
		String hql = "";
		boolean isRecordExist = false;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			hql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE  agentName=:agentName";
			if (model.getId() != null && !"".equals(model.getId())) {
				hql += " AND id <>:id";
			}
			query = hibernateSession.createQuery(hql);

			query.setParameter("agentName", model.getAgentName());
			if (model.getId() != null && !"".equals(model.getId())) {
				query.setParameter("id", model.getId());
			}

			getPreAllocationMstTmp = query.getResultList();

			if (getPreAllocationMstTmp != null && !getPreAllocationMstTmp.isEmpty()) {
				isRecordExist = true;
			}

			hql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE ip=:ip AND port=:port AND startDate=:startDate AND endDate=:endDate AND hostname=:hostname  AND id <>:id";

			query = hibernateSession.createQuery(hql);

			query.setParameter("ip", model.getIp());
			query.setParameter("port", model.getPort());
			query.setParameter("startDate", model.getStartDate());
			query.setParameter("endDate", model.getEndDate());
			query.setParameter("hostname", model.getHostname());
			query.setParameter("id", model.getId());

			getPreAllocationMstTmp = query.getResultList();

			if (getPreAllocationMstTmp != null && !getPreAllocationMstTmp.isEmpty()) {
				isRecordExist = true;
			}
		} catch (Exception e) {
			log.error("Error fetching preAllocationMstTmp details", e);
		} finally {
			if (hibernateSession != null) {
				hibernateSession.close();
			}
		}
		return isRecordExist;
	}

	@Override
	public boolean checkRecordExist(Ftp_License_Pre_Allocation_Mst_Tmp inputData) {
		log.info("Inside checkRecordExist");
		boolean result = false;
		Session session = null;
		Query query = null;
		String hql = "";
		List<Ftp_License_Component_Mst> compMstList = new ArrayList<>();
		List<Ftp_License_Pre_Allocation_Mst> preAllMstLst = new ArrayList<>();
		List<Ftp_License_Pre_Allocation_Mst_Tmp> preAllMstTmpLst = new ArrayList<>();
		try {

			session = entityManager.unwrap(Session.class);

			hql = "FROM Ftp_License_Component_Mst WHERE MACHINE_NAME=:agentName";

			query = session.createQuery(hql);
			query.setParameter("agentName", inputData.getAgentName());

			compMstList = query.getResultList();
			if (compMstList != null && !compMstList.isEmpty()) {
				result = true;
				log.info("Record find in Component Mst Table by machineName");
				return result;
			}

			hql = "FROM Ftp_License_Component_Mst WHERE MACHINE_IP=:ip AND PORT=:port AND startDate=:startDate AND endDate=:endDate AND HOSTNAME =:hostName";

			query = session.createQuery(hql);

			query.setParameter("ip", inputData.getIp());
			query.setParameter("port", inputData.getPort());
			query.setParameter("startDate", inputData.getStartDate());
			query.setParameter("endDate", inputData.getEndDate());
			query.setParameter("hostName", inputData.getHostname());

			compMstList = query.getResultList();
			if (compMstList != null && !compMstList.isEmpty()) {
				result = true;
				log.info("Record find in Component Mst Table");
				return result;
			}

			hql = "FROM Ftp_License_Pre_Allocation_Mst WHERE agentName=:agentName";

			query = session.createQuery(hql);
			query.setParameter("agentName", inputData.getAgentName());

			preAllMstLst = query.getResultList();
			if (preAllMstLst != null && !preAllMstLst.isEmpty()) {
				result = true;
				log.info("Record find in Pre-Allocation Mst Table by MachineName");
				return result;
			}

			hql = "FROM Ftp_License_Pre_Allocation_Mst WHERE ip=:ip AND port=:port AND startDate=:startDate AND endDate=:endDate AND hostname =:hostName";

			query = session.createQuery(hql);

			query.setParameter("ip", inputData.getIp());
			query.setParameter("port", inputData.getPort());
			query.setParameter("startDate", inputData.getStartDate());
			query.setParameter("endDate", inputData.getEndDate());
			query.setParameter("hostName", inputData.getHostname());

			preAllMstLst = query.getResultList();
			if (preAllMstLst != null && !preAllMstLst.isEmpty()) {
				result = true;
				log.info("Record find in Pre-Allocation Mst Table");
				return result;
			}

			hql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE agentName=:agentName";

			query = session.createQuery(hql);
			query.setParameter("agentName", inputData.getAgentName());

			preAllMstTmpLst = query.getResultList();
			if (preAllMstTmpLst != null && !preAllMstTmpLst.isEmpty()) {
				result = true;
				log.info("Record find in Pre-Allocation Temp Table by MachineName");
				return result;
			}

			hql = "FROM Ftp_License_Pre_Allocation_Mst_Tmp WHERE ip=:ip AND port=:port AND startDate=:startDate AND endDate=:endDate AND hostname =:hostName";

			query = session.createQuery(hql);

			query.setParameter("ip", inputData.getIp());
			query.setParameter("port", inputData.getPort());
			query.setParameter("startDate", inputData.getStartDate());
			query.setParameter("endDate", inputData.getEndDate());
			query.setParameter("hostName", inputData.getHostname());

			preAllMstTmpLst = query.getResultList();
			if (preAllMstTmpLst != null && !preAllMstTmpLst.isEmpty()) {
				result = true;
				log.info("Record find in Pre-Allocation Temp Table");
				return result;
			}

		} catch (Exception e) {
			log.error("ERROR : checkRecordExist :", e);
		}
		return result;
	}

	@Override
	public void updatePreAllocationMst(Ftp_License_Component_Mst singleObject, String licenseKey, Date startDate,
			Date endDate) {
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "UPDATE Ftp_License_Pre_Allocation_Mst SET licenseKey=:licenseKey , endDate=:endDate , startDate=:startDate WHERE "
					+ "hostname=:hostname AND ip=:ip AND componentCode=:componentCode AND agentName=:agentName ";
			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				hql += " AND port=:port";
			}

			Query query = session.createQuery(hql);

			query.setParameter("licenseKey", licenseKey);
			query.setParameter("endDate", endDate);
			query.setParameter("startDate", startDate);
			query.setParameter("hostname", singleObject.getHOSTNAME());
			query.setParameter("ip", singleObject.getMACHINE_IP());
			query.setParameter("componentCode", singleObject.getCOMPONENT_CODE());
			query.setParameter("agentName", singleObject.getMACHINE_NAME());
			
			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				query.setParameter("port", singleObject.getPORT());
			}
			
			query.executeUpdate();

		} catch (Exception e) {
			log.error("ERROR updatePreAllocationMst :", e);
		}

	}

	@Override
	public void updateCompMst(Ftp_License_Component_Mst singleObject, String licenseKey, Date startDate, Date endDate) {
		Session session = null;
		try {
			session = entityManager.unwrap(Session.class);

			String hql = "UPDATE Ftp_License_Component_Mst SET CURRENT_LCN_KEY=:licenseKey , endDate=:endDate , startDate=:startDate WHERE "
					+ "HOSTNAME=:hostname AND MACHINE_IP=:ip AND COMPONENT_CODE=:componentCode AND MACHINE_NAME=:agentName ";
			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				hql += " AND PORT=:port";
			}

			Query query = session.createQuery(hql);

			query.setParameter("licenseKey", licenseKey);
			query.setParameter("endDate", endDate);
			query.setParameter("startDate", startDate);
			query.setParameter("hostname", singleObject.getHOSTNAME());
			query.setParameter("ip", singleObject.getMACHINE_IP());
			query.setParameter("componentCode", singleObject.getCOMPONENT_CODE());
			query.setParameter("agentName", singleObject.getMACHINE_NAME());
			
			if (singleObject.getPORT() != null && !"".equals(singleObject.getPORT())) {
				query.setParameter("port", singleObject.getPORT());
			}
			
			query.executeUpdate();

		} catch (Exception e) {
			log.error("ERROR updateCompMst :", e);
		}

	}

	@Override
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

	@Override
	public void updateExpireFlagInComponetMst(Object[] licMstObj) {

	    log.info("Inside updateExpireFlagInComponetMst() : ");

	    Session session = null;
	    Query query = null;
	    String sql = null;
	    
	    try {
	        session = entityManager.unwrap(Session.class);
	       
	        sql = "UPDATE Ftp_License_Component_Mst SET EXPIRED_FLAG='Y' WHERE EXPIRED_FLAG='N' AND MACHINE_NAME =:machineName AND COMPONENT_CODE =:componentCode";
	        query = session.createQuery(sql);
	        query.setParameter("machineName", licMstObj[0]);
	        query.setParameter("componentCode", licMstObj[3]);
	        int rowsUpdated = query.executeUpdate();

	        log.info("Number of records expired successfully: " + rowsUpdated);
	    } catch (Exception e) {
	        log.error("Error in updateExpireFlagInComponetMst: {}", e.getMessage());
	    } finally {
	        if (session != null) {
	            session.close();
	        }
	    }
	
		
	}

	@Override
	public List<String> fetchDominName() {
	    Session session = null;
	    Query query = null;
	    List<String> domainNames = new ArrayList<>();
	    try {
	        session = entityManager.unwrap(Session.class);

	        String hql = "select parameterValue from Com_Gen_Param_Mst where parameterName = 'DOMAIN_NAME'";

	        query = session.createQuery(hql, String.class);

	        domainNames = query.getResultList();

	    } catch (Exception e) {
	        log.error("Error occurred while fetching domain names: ", e);
	    }
	   
	   

	    return domainNames;
	}

	

}
