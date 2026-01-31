package com.credentek.fantailp.service;

import java.sql.Timestamp;
import java.util.Date;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.credentek.fantailp.core.Sequence;
import com.credentek.fantailp.entity.Com_Process_Alert_Dtl;

@Service
public class CommonServiceImpl implements CommonService{
	
	private static final Logger log = LogManager.getLogger(CommonServiceImpl.class);
	
	@PersistenceContext
	EntityManager entityManager;
	
	@Autowired
	private Sequence mSequnce;
	
	protected String mMsg = "";

	@Override
	@Transactional
	public synchronized void processAlertDtl(Map<String, String> alertDataMap) {
	
		log.info("Inside processAlertDtl : ");
		
		Session hibernateSession = null;
		
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String bankID=alertDataMap.get("bankId");
			long seqNo = 0;
			seqNo = mSequnce.getSequence("ALERT_ID");
			Com_Process_Alert_Dtl comProcessDtl = new Com_Process_Alert_Dtl();
			comProcessDtl.setALERT_ID(seqNo);// ALERT_ID,
			if (!"".equals(bankID) || "null".equals(bankID) && bankID != null) {
				comProcessDtl.setBANK_ID(bankID);// BANK_ID,
			} else {
				comProcessDtl.setBANK_ID("1");
			}
			comProcessDtl.setAPPLICATION_ID(1);// APPLICATION_ID,
			comProcessDtl.setEVENT_ID(alertDataMap.get("eventId"));// EVENT_ID
			comProcessDtl.setEVENT_RAISED_TIME(new Timestamp(new Date().getTime()));// EVENT_RAISED_TIME
			comProcessDtl.setALERT_RAISED_TIME(new Timestamp(new Date().getTime())); // ALERT_RAISED_TIME
			comProcessDtl.setALERT_PROCESSING_TIME_SMS(new Timestamp(new Date().getTime())); // ALERT_PROCESSING_TIME_SMS
			comProcessDtl.setALERT_PROCESSING_TIME_EMAIL(new Timestamp(new Date().getTime()));// ALERT_PROCESSING_TIME_EMAIL
			comProcessDtl.setALERT_STATUS_SMS("I"); // ALERT_STATUS_SMS
			comProcessDtl.setALERT_STATUS_EMAIL("I");// ALERT_STATUS_EMAIL
			comProcessDtl.setMACHINE_ID(alertDataMap.get("machineId"));// MACHINE_ID
			comProcessDtl.setALERT_DATA(alertDataMap.get("alertData"));// ALERT_DATA
			comProcessDtl.setREMARKS(alertDataMap.get("remarks")); // REMARKS
			comProcessDtl.setDECRYPT_ALERT_FLAG("N");
			comProcessDtl.setALERT_STATUS_PUSH_NOTIFICATION(alertDataMap.get("mobileApiNotification"));
			hibernateSession.save(comProcessDtl);
			log.info("comProcessDtl : "+comProcessDtl.getALERT_ID());
			//entityManager.persist(comProcessDtl);
		} catch (HibernateException he) {
			mMsg = String.format("Exception while Updating Entries at table COM_PROCESS_ALERT_DTL. ErrMsg=%s . ", he.getMessage());
			log.error(mMsg); 
		} catch (Exception e) {
			mMsg = String.format("Exception while Updating Entries at table COM_PROCESS_ALERT_DTL. ErrMsg=%s .. ", e.getMessage());
			log.error(mMsg);
		} catch (Throwable te) {
			mMsg = String.format("Exception while Updating Entries at table COM_PROCESS_ALERT_DTL. ErrMsg=%s ... ", te.getMessage());
			log.error(mMsg);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
					entityManager.close();
				} 
			} catch (Exception ex) {
				mMsg = String.format("Exception while Updating Entries at table COM_PROCESS_ALERT_DTL error=%s..... ", ex.getMessage());
				log.error(mMsg);
			}
		}
	}
	

}
