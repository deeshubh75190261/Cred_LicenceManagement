package com.credentek.fantailp.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.hibernate.Session;
import org.hibernate.query.Query;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.config.Utils;

@Component
@Scope("prototype")
public class Sequence {

	private static final Logger log = LogManager.getLogger(Sequence.class);
	protected static final Map<String, Long> sequen = new HashMap<>();

	@PersistenceContext
	EntityManager entityManager;
	
	
	
	
	public Long getAlertLicenseId() {
	    Session session = null;
	    Long alertId = null; // Initialize as null, not as an empty string
	    
	    try {
	        session = entityManager.unwrap(Session.class);

	        String hql = "select parameterValue from Com_Gen_Param_Mst where parameterName = :paramName";

	        Query<String> query = session.createQuery(hql, String.class);
	        query.setParameter("paramName", "SFTP_START_SEQUENCE_ALERT_LICENSE");

	        String alertIdStr = query.getSingleResult(); // Retrieve as string
	        if (alertIdStr != null && !alertIdStr.isEmpty()) {
	            alertId = Long.parseLong(alertIdStr); // Convert string to Long
	        }
	    } catch (Exception e) {
	        log.error("Error occurred while fetching alert license ID: ", e);
	    } finally {
	        if (session != null && session.isOpen()) {
	            session.close();
	        }
	    }

	    return alertId;
	}




	public void loadAllSeq() {
	    Session hibernateSession = null;
	    try {
	        hibernateSession = entityManager.unwrap(Session.class);
	        Query query = null;
	        List<Long> list = new ArrayList<>();
	        long alertSequnce = 0;
	        long seqNo = 0;
	        String sql = "";

	        seqNo = 0;
	        sql = "SELECT MAX(ALERT_ID) FROM Com_Process_Alert_Dtl WHERE ALERT_ID > :alert ";

	        query = hibernateSession.createQuery(sql);
	        query.setParameter("alert", getAlertLicenseId());
	        list = query.getResultList();

	        if (!list.isEmpty() && list.get(0) != null) {
	            seqNo = Utils.safeLong(list.get(0));
	        }

	        if (seqNo < alertSequnce) {
	            seqNo = alertSequnce;
	        }

	        sequen.put("ALERT_ID", seqNo);

	    } catch (Exception e) {
	        log.error("Exception while Fetching Sequence: ", e);
	    } finally {
	        if (hibernateSession != null && hibernateSession.isOpen()) {
	            hibernateSession.close();
	        }
	    }
	}


	public synchronized long getSequence(String key) {
		long seq = 0;

		seq = sequen.get(key);

		seq = seq + 1;

		sequen.put(key, seq);

		return seq;
	}

}
