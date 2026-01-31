package com.credentek.fantailp.core;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.apache.logging.log4j.LogManager;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.apache.logging.log4j.Logger;
import org.springframework.context.annotation.Scope;
import org.springframework.stereotype.Component;

@Component
@Scope("prototype")
public class ComGenParamMst {

	private static final Logger log = LogManager.getLogger(ComGenParamMst.class);

	@PersistenceContext
	EntityManager entityManager;

	public ComGenParamMst() {
		super();
	}

	public Map<String, String> getParameterValue() {
		Map<String, String> hp = new HashMap<>();
		String sql = "";
		Session hibernateSession = null;
		Query query1 = null;
		List<Object[]> listquery1 = new ArrayList<>();
		try {
			hibernateSession = entityManager.unwrap(Session.class);
			sql = "SELECT parameterName,parameterValue FROM Com_Gen_Param_Mst WHERE activeFlag='Y'";
			query1 = hibernateSession.createQuery(sql);
			listquery1 = query1.getResultList();
			for (Object[] column : listquery1) {
				hp.put(String.valueOf(column[0]), String.valueOf(column[1]));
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
					entityManager.close();
				}
			} catch (Exception ex) {
				log.error("Exception:: ", ex);
			}
		}
		return hp;
	}
}