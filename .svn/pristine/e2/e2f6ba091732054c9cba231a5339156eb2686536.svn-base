package com.credentek.fantailp.service;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;

import org.springframework.stereotype.Service;

@Service
public class LicenseThreadConfigServiceImpl {

	private static final Logger log = LogManager.getLogger(LicenseThreadConfigServiceImpl.class);

	@PersistenceContext
	EntityManager entityManager;

	public int getCorePoolSize(String serviceName) {
		int size = 0;
		try (Session hibernateSession = entityManager.unwrap(Session.class)) {
			String sql = "select corePoolSize from Com_Thread_Mst where serviceName=:serviceName";
			Query<Integer> query = hibernateSession.createQuery(sql, Integer.class);
			query.setParameter("serviceName", serviceName);

			List<Integer> results = query.getResultList();
			if (!results.isEmpty()) {
				size = results.get(0); // Assuming you only need the first result
				log.info("getCorePoolSize:: " + size);
			} else {
				log.warn("getCorePoolSize:: No result found in the database.");
			}
//			if (result != null) {
//				size = result;
//				log.info("getCorePoolSize:: " + size);
//			} else {
//				log.warn("getCorePoolSize:: No result found in the database.");
//			}
		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		}
		return size;
	}

	public int getMaxPoolSize(String serviceName) {
		int size = 0;
		Session hibernateSession = null;
		Query query1 = null;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String sql = "select maxPoolSize from Com_Thread_Mst where serviceName=:serviceName ";
			query1 = hibernateSession.createQuery(sql);
			query1.setParameter("serviceName", serviceName);
			// size = Integer.parseInt(query1.uniqueResult().toString());
			List<Integer> results = query1.getResultList();

			if (!results.isEmpty()) {
				size = results.get(0); // Assuming you only need the first result
				log.info("getMaxPoolSize:: " + size);
			} else {
				log.warn("getMaxPoolSize:: No result found in the database.");
			}

		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return size;
	}

	public int getQueueCapacity(String serviceName) {
		int size = 0;
		Session hibernateSession = null;
		Query query1 = null;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String sql = "select queueCapacity from Com_Thread_Mst where serviceName=:serviceName ";
			query1 = hibernateSession.createQuery(sql);
			query1.setParameter("serviceName", serviceName);
			// size = Integer.parseInt(query1.uniqueResult().toString());
			List<Integer> results = query1.getResultList();

			if (!results.isEmpty()) {
				size = results.get(0); // Assuming you only need the first result
				log.info("getQueueCapacity:: " + size);
			} else {
				log.warn("getQueueCapacity:: No result found in the database.");
			}

		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return size;
	}

	public int getThreadSleepTime(String serviceName) {
		int size = 0;
		Session hibernateSession = null;
		Query query1 = null;
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			String sql = "select sleepTime from Com_Thread_Mst where serviceName=:serviceName ";
			query1 = hibernateSession.createQuery(sql);
			query1.setParameter("serviceName", serviceName);
			// size = Integer.parseInt(query1.uniqueResult().toString());
			List<Integer> results = query1.getResultList();

			if (!results.isEmpty()) {
				size = results.get(0); // Assuming you only need the first result
				log.info("getThreadSleepTime:: " + size);

			} else {
				log.warn("getThreadSleepTime:: No result found in the database.");
			}
		} catch (HibernateException ex) {
			log.error("HibernateException : ", ex);
		} catch (Exception e) {
			log.error("Exception:: ", e);
		} catch (Throwable e) {
			log.error("Throwable:: ", e);
		} finally {
			try {
				if (hibernateSession.isOpen()) {
					hibernateSession.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return size;
	}

}
