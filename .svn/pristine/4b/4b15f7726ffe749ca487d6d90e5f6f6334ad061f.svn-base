package com.credentek.fantailp.util;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.*;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.config.Utils;

@Repository("utilSequence")
public class Sequence {

    final static Logger log = LogManager.getLogger("Sequence");
    public static HashMap<String, Long> sequenceMap = new HashMap<String, Long>();
    public static HashMap<String, String> m_domain = new HashMap<String, String>();
    public static volatile Sequence seqObject = null;
    @PersistenceContext
    EntityManager entityManager;

	public long loadAuditSequence() {
		Session hibernateSession = null;
		long l_seqNo = 0;
		String l_sql = "";
		Query l_query = null;
		List l_list = null;
		List<Object[]> listObject = null;
		long startAlertSeq = 0;
		try {
			hibernateSession = entityManager.unwrap(Session.class);

			try {
				l_sql = "SELECT parameterValue,parameterName FROM Com_Gen_Param_Mst WHERE parameterName IN ('START_SEQUENCE_ALERT')";
				l_query = hibernateSession.createQuery(l_sql);
				listObject = l_query.getResultList();
				if (listObject.size() > 0 && listObject.get(0) != null) {
					for (Object[] column : listObject) {
						startAlertSeq = Utils.safeLong(String.valueOf(column[0]));
					}
				}

			} catch (Exception e) {
				log.error("ERROR : ", e);
			}
			try {
				l_sql = "SELECT MAX(ALERT_ID) FROM Com_Process_Alert_Dtl WHERE ALERT_ID < :alert_ID";

				l_query = hibernateSession.createQuery(l_sql);
				l_query.setParameter("alert_ID", startAlertSeq);
				l_list = l_query.getResultList();

				if (l_list.size() > 0 && l_list.get(0) != null) {
					l_seqNo = Utils.safeLong(l_list.get(0));

				} else {
					l_seqNo = 0;
				}
				l_seqNo = l_seqNo + 1;
			} catch (Exception e) {
				log.error("ERROR", e);
			}
		} catch (HibernateException e1) {
			log.error("ERROR", e1);
		}

		return l_seqNo;
	}

	//
	// for ftp_service_request
	public long loadFtpServiceReqSequence() {
		Session hibernateSession = null;
		long l_seqNo = 0;
		String l_sql = "";
		Query l_query = null;
		List l_list = null;
		List<Object[]> listObject = null;
		long startSequence = 0;
		try {
			hibernateSession = entityManager.unwrap(Session.class);

			try {
				l_sql = "SELECT parameterValue,parameterName FROM Com_Gen_Param_Mst WHERE parameterName IN ('SFTP_START_SEQUENCE_NO') ";
				l_query = hibernateSession.createQuery(l_sql);
				listObject = l_query.getResultList();
				if (listObject.size() > 0 && listObject.get(0) != null) {
					for (Object[] column : listObject) {
						startSequence = Utils.safeLong(String.valueOf(column[0]));
					}
				}
			} catch (Exception e) {
				log.error("Exception : " + e);
			}
			l_sql = "SELECT MAX(REQUEST_NO) FROM FTP_SERVICE_REQUEST WHERE REQUEST_NO < :requestNo ";

			try {
				l_query = hibernateSession.createQuery(l_sql);
				l_query.setParameter("requestNo", startSequence);
				l_list = l_query.getResultList();
				if (l_list.size() > 0 && l_list.get(0) != null) {
					l_seqNo = Utils.safeLong(l_list.get(0));

				} else {
					l_seqNo = 0;
				}
				l_seqNo = l_seqNo + 1;

			} catch (Exception e) {
				log.error("", e);
			}

		} catch (HibernateException e1) {
			log.error("", e1);
		}

		return l_seqNo;
	}

	//
	public static Sequence getInstance() {

		synchronized (Sequence.class) {
			if (seqObject == null) {
				seqObject = new Sequence();
			}
		}
		return seqObject;
	}

	public  void loadAllSequence() {
		Session hibernateSession = null;
		Query l_query = null;
		List<Object[]> listObject = null;
		long startSequence = 0;
		long startAlertSeq = 0;
		String l_sql = "";
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			try {
				l_sql = "SELECT parameterValue,parameterName FROM Com_Gen_Param_Mst WHERE parameterName IN ('START_SEQUENCE_NO','START_SEQUENCE_ALERT') ";
				l_query = hibernateSession.createQuery(l_sql);
				listObject = l_query.getResultList();
				if (listObject.size() > 0 && listObject.get(0) != null) {
					for (Object[] column : listObject) {
						if ("START_SEQUENCE_NO".equals(String.valueOf(column[1]))) {
							startSequence = Utils.safeLong(String.valueOf(column[0]));
						} else {
							startAlertSeq = Utils.safeLong(String.valueOf(column[0]));
						}

					}

				}

			} catch (Exception e) {
				log.error("Exception : " + e);
			}

			String domainName = "";
			
			l_sql = "SELECT parameterValue FROM Com_Gen_Param_Mst WHERE parameterName ='DOMAIN_NAME'";
			l_query = hibernateSession.createQuery(l_sql);
			List<String> genParamList = l_query.list();
			if (genParamList.size() > 0) {
				domainName = genParamList.get(0);
				
			}
			m_domain.put("DOMAIN_NAME", domainName);
			
		} catch (Exception e) {
			log.error("Exception while Fetching Sequence. ErrMsg= ", e); 
			}

		}
		
	public String getDomain() {
		return m_domain.get("DOMAIN_NAME");
	}

	public String proxyInfo() {
		log.info("Inside proxyInfo of Sequence class");
		Session hibernateSession = null;
		String l_sql = "";
		Query l_query = null;
		List<String[]> listObject = null;
		String l_proxyInfo = "";
		try {
			hibernateSession = entityManager.unwrap(Session.class);

			try {
				l_sql = "SELECT parameterValue FROM Com_Gen_Param_Mst WHERE parameterName=:proxyHost";
				l_query = hibernateSession.createQuery(l_sql);
				l_query.setParameter("proxyHost", "PROXY_HOST");
				listObject = l_query.getResultList();
				if (listObject.size() > 0 && listObject.get(0) != null) {
					l_proxyInfo = String.valueOf(listObject.get(0));
				}
				l_sql = "";
				l_sql = "SELECT parameterValue FROM Com_Gen_Param_Mst WHERE parameterName=:proxyPort";
				l_query = hibernateSession.createQuery(l_sql);
				l_query.setParameter("proxyPort", "PROXY_PORT");
				listObject = l_query.getResultList();
				if (listObject.size() > 0 && listObject.get(0) != null) {
					l_proxyInfo += "-" + String.valueOf(listObject.get(0));
				}

			} catch (Exception e) {
				log.error("Exception : " + e);
			}

		} catch (HibernateException e1) {
			log.error("", e1);
		}

		return l_proxyInfo;
	}

	public String checkSmsIntegrationFlag() {
		log.info("In checkSmsIntegrationFlag Sequence class");
		Session hibernateSession = null;
		Query query = null;
		List<Object[]> list = null;
		String smsFlag = "";
		String l_sql = "";
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			l_sql = "SELECT parameterValue from Com_Gen_Param_Mst where parameterName=:parameter_name";
			query = hibernateSession.createQuery(l_sql);
			query.setParameter("parameter_name", "SMS_INTEGRATION");
			list = query.getResultList();

			if (list.size() > 0 && list.get(0) != null) {
				smsFlag = Utils.safeString(String.valueOf(list.get(0)));
			}
		} catch (HibernateException e) {
			log.error("HibernateException : ", e);
		} catch (Exception e) {
			log.error("Exception : ", e);
		} finally {
			try {

				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}

			} catch (Exception ex) {
				log.error(ex);
			}
		}
		return smsFlag;

	}

	public Map<String, String> fetchSmsConfigInfo() {
		log.info("In fetchSmsConfigInfo Sequence class");
		Session hibernateSession = null;
		Query query = null;
		List<Object[]> list = null;
		Map<String, String> smsInfo = new HashMap<>();
		String l_sql = "";
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			l_sql = "SELECT parameterValue from Com_Gen_Param_Mst where parameterName IN ('SMS_IP','SMS_SENDER_NAME','SMS_KEY','SMS_USERNAME')";
			query = hibernateSession.createQuery(l_sql);
			list = query.getResultList();

			if (list.size() > 0 && list.get(0) != null) {
				smsInfo.put("SMS_IP",Utils.safeString(String.valueOf(list.get(0))));
				smsInfo.put("SMS_SENDER_NAME",Utils.safeString(String.valueOf(list.get(1))));
				smsInfo.put("SMS_KEY",Utils.safeString(String.valueOf(list.get(2))));
				smsInfo.put("SMS_USERNAME",Utils.safeString(String.valueOf(list.get(3))));
			}
		} catch (HibernateException e) {
			log.error("HibernateException : ", e);
		} catch (Exception e) {
			log.error("Exception : ", e);
		} finally {
			try {

				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}

			} catch (Exception ex) {
				log.error(ex);
			}
		}
		return smsInfo;

	}
	
}