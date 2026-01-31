package com.credentek.fantailp.config;

import java.io.Serializable;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import javax.persistence.EntityManager;
import javax.transaction.Transactional;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.HibernateException;
import org.hibernate.Session;
import org.hibernate.query.Query;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.stereotype.Component;

import com.credentek.fantailp.entity.JwtToken;
import com.credentek.fantailp.model.UserDetals;
import com.credentek.fantailp.model.UserModel;

import io.jsonwebtoken.Claims;
import io.jsonwebtoken.ExpiredJwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;

@Transactional
@Component
public class TokenManager implements Serializable {

	private static final Logger logger = LogManager.getLogger(TokenManager.class);
	@Autowired
	EntityManager entitymanager;
	Session hibernateSession = null;

	private static final long serialVersionUID = 7008375124389347049L;
	
	@Value("${server.servlet.session.timeout}")
	private int TOKEN_VALIDITY;
	
	@Value("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}")
	private String jwtSecret;

	@Transactional
	public String generateJwtToken(UserDetails userDetails, UserDetals login) {
		try {
			UUID uniqueId = UUID.randomUUID();
			String jti = uniqueId.toString();
			long l_seqNoTmp = 0;
			Date date = new Date(System.currentTimeMillis());
			String userName = userDetails.getUsername();
			Map<String, Object> claims = new HashMap<>();
			claims.put("UserName", userName);
			claims.put("userID", login.getUserId());
			claims.put("bankID", login.getBankId());

			String token = Jwts.builder().setClaims(claims).setSubject(userDetails.getUsername()).setId(jti)
					.setIssuer("FanTail-P").setIssuedAt(date)
					.signWith(SignatureAlgorithm.HS256, jwtSecret).compact();
			Session hibernateSession = entitymanager.unwrap(Session.class);
			;
			Query l_query = null;
			List l_list = null;
			String l_sql = "SELECT MAX(id) from JwtToken";
			try {
				l_query = hibernateSession.createQuery(l_sql);
				l_list = l_query.getResultList();

				if (l_list.size() > 0 && l_list.get(0) != null) {
					l_seqNoTmp = 1 + Utils.safeLong(l_list.get(0));
				}

			} catch (Exception e) {
				logger.error("ERROR", e);
			}
			JwtToken jwtToken = new JwtToken();
			jwtToken.setId(l_seqNoTmp);
			jwtToken.setUser_Name(userName);
			jwtToken.setToken(token);
			jwtToken.setActive_Flag("Y");
			jwtToken.setToken_Id(jti);
			jwtToken.setIssure("FanTail-P");

			hibernateSession.save(jwtToken);

			return token;
		} catch (Exception ex) {
			logger.error("Exception occurred while generating JWT token", ex);
			return null;
		}
	}

	public boolean validateJwtToken(String token) {
		logger.info("Inside method of validateJwtToken");
		Session hibernateSession = null;
		try {
			Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody();
			String id = claims.getId();
			String userName = claims.get("UserName").toString();

			hibernateSession = entitymanager.unwrap(Session.class);
			Query query = hibernateSession.createQuery("SELECT active_Flag FROM JwtToken WHERE token_Id = :ID");
			query.setParameter("ID", id);
			String activeFlag = (String) query.getSingleResult();
			if (activeFlag != null) {
//	            String activeFlag = (String) result[0];
				Date expiration = claims.getExpiration();
				if ("Y".equalsIgnoreCase(activeFlag) && expiration.after(new Date())) {
					return true;
				}
			}
		} catch (ExpiredJwtException ex) {
			logger.error("JWT token expired");
		} catch (Exception ex) {
			logger.error("Error validating and refreshing JWT token");
		} finally {
			if (hibernateSession != null && hibernateSession.isOpen()) {
				hibernateSession.close();
			}
		}
		return false; // Token is not valid or expired
	}

	public String getUsernameFromToken(String token) {
		final Claims claims = Jwts.parser().setSigningKey(jwtSecret).parseClaimsJws(token).getBody();
		return claims.getSubject();
	}

	public String invalidateJwtToken(String token, String userName) {
		logger.info("Inside method of invalidateJwtToken");
		Query query1 = null;
		List listquery1 = null;
		String message = "";
		Claims claims = Jwts.parser().setSigningKey("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}")
				.parseClaimsJws(token).getBody();
		String id = claims.getId();
		try {

			hibernateSession = entitymanager.unwrap(Session.class);

			query1 = hibernateSession.createQuery("DELETE FROM JwtToken WHERE token_Id = :ID");

			query1.setParameter("ID", id);
			int l_result = query1.executeUpdate();
			if (l_result > 0) {
				message = "Update Query Successfully..";
				logger.info("[" + userName + "]" + " :Update Query Successfully.........");
			} else {
				message = "Not Update Query Successfully...";
				logger.info("[" + userName + "]" + " :Not Update Query Successfully.........");
			}
		} catch (HibernateException ex) {
			logger.info("Exception" + ex);
		} catch (Exception ex) {
			logger.info("Exception" + ex);
		}

		return message;
	}

	public String updateJWTToken(String token) {
		logger.info("Inside method of updateJWTToken");
		Map<String, Object> claims = new HashMap<>();
		Session hibernateSession = null;

		Query l_query = null;
		List l_list = null;
		long l_seqNoTmp = 0;

		Claims claim = Jwts.parser().setSigningKey("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}")
				.parseClaimsJws(token).getBody();
		String tokenId = claim.getId();
		String userName = claim.get("userID").toString();
		Query query1 = null;
		List listquery1 = null;
		String message = "";
		try {

			hibernateSession = entitymanager.unwrap(Session.class);
			query1 = hibernateSession.createQuery(
					"UPDATE JwtToken SET  token = :token, user_Name =: User_Name  WHERE  token_Id =:TokenId");
			query1.setParameter("User_Name", userName);
			query1.setParameter("token", token);
			query1.setParameter("TokenId", tokenId);
			int l_result = query1.executeUpdate();
			if (l_result > 0) {
				message = "Update Query Successfully..";
				logger.info("[" + userName + "]" + " :Update Query Successfully.........");
			} else {
				message = "Not Update Query Successfully...";
				logger.info("[" + userName + "]" + " :Not Update Query Successfully.........");
				return "ERROR";
			}
		} catch (HibernateException ex) {
			logger.info("Exception" + ex);
		} catch (Exception ex) {
			logger.info("Exception" + ex);
		}

		return "SUCCESS";

	}

	public String getJwtToken(String token) {
		logger.info("Inside method of getJwtToken");

		Claims claims = Jwts.parser().setSigningKey("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}")
				.parseClaimsJws(token).getBody();
		String tokenId = claims.getId();

		Map<String, Object> claims1 = new HashMap<>();
		Session hibernateSession = null;
		Query query1 = null;
		List listquery1 = null;

		String TOKEN = "";

		try {

			hibernateSession = entitymanager.unwrap(Session.class);
			query1 = hibernateSession
					.createQuery("SELECT token FROM JwtToken WHERE  active_Flag = Y and token_Id =:TokenId");

			query1.setParameter("TokenId", tokenId);
			listquery1 = query1.getResultList();
			if (listquery1.size() > 0) {
				TOKEN = Utils.safeString(String.valueOf(listquery1.get(0)));
			}
		} catch (HibernateException ex) {
			logger.info("ERROR" + ex);
		} catch (Exception ex) {
			logger.info("ERROR" + ex);
		}

		return TOKEN;
	}

	public String saveJwtToken(String token) {
		logger.info("Inside method of saveJwtToken");
		Map<String, Object> claims = new HashMap<>();
		Session hibernateSession = null;

		Query l_query = null;
		List l_list = null;
		long l_seqNoTmp = 0;

		Claims claim = Jwts.parser().setSigningKey("{CzyRCDX2pcU7v9V+wjElKWah7e8GkATAkL1xkF5DmgA=}")
				.parseClaimsJws(token).getBody();
		String tokenId = claim.getId();
		String userName = claim.get("userID").toString();

		try {
			hibernateSession = entitymanager.unwrap(Session.class);

			String l_sql = "SELECT MAX(id) from JwtToken";
			try {
				l_query = hibernateSession.createQuery(l_sql);
				l_list = l_query.getResultList();

				if (l_list.size() > 0 && l_list.get(0) != null) {
					l_seqNoTmp = 1 + Utils.safeLong(l_list.get(0));
				}

			} catch (Exception e) {
				logger.error("ERROR", e);
			}

			JwtToken jwtToken = new JwtToken();
			jwtToken.setId(l_seqNoTmp);
			jwtToken.setUser_Name(userName);
			jwtToken.setToken(token);
			jwtToken.setActive_Flag("Y");
			jwtToken.setToken_Id(tokenId);
			jwtToken.setIssure("FanTail-P");

			hibernateSession.save(jwtToken);
		}

		catch (Exception ex) {
			logger.info("Exception" + ex);
		}

		return token;
	}

	public String invalidateLastLogin(String userName) {
		logger.info("Inside method of invalidateLastLogin");
		Session hibernateSession = null;
		Query query1 = null;
		List listquery1 = null;
		String message = "";

		try {

			hibernateSession = entitymanager.unwrap(Session.class);
			query1 = hibernateSession.createQuery(
					"UPDATE JwtToken SET active_Flag= :ActiveFlag, token ='null' WHERE  user_Name = :userName");
			query1.setParameter("ActiveFlag", "N");
			query1.setParameter("userName", userName);
			int l_result = query1.executeUpdate();
			if (l_result > 0) {
				message = "Update Query Successfully..";
				logger.info("[" + userName + "]" + " :Update Query Successfully.........");
			} else {
				message = "Not Update Query Successfully...";
				logger.info("[" + userName + "]" + " :Not Update Query Successfully.........");
			}
		} catch (HibernateException ex) {
			logger.info("Exception" + ex);
		} catch (Exception ex) {
			logger.info("Exception" + ex);
		}

		return message;
	}

	@Transactional
	public String generateJwtToken(UserDetails userDetails, UserModel login) {
		try (Session hibernateSession = entitymanager.unwrap(Session.class)) {

			Query l_query = null;
			List l_list = null;
			long l_seqNoTmp = 0;

			UUID uniqueId = UUID.randomUUID();
			String jti = uniqueId.toString();

			Date date = new Date(System.currentTimeMillis());
			String userName = userDetails.getUsername();

			Map<String, Object> claims = new HashMap<>();
			claims.put("UserName", userName);
			claims.put("userID", login.getUserId());
			claims.put("bankID", login.getBankId());

			String token = Jwts.builder().setClaims(claims).setSubject(userDetails.getUsername()).setId(jti)
					.setIssuer("FanTail-P").setIssuedAt(date)
					.setExpiration(new Date(System.currentTimeMillis() + TOKEN_VALIDITY * 1000)) // Adjust TOKEN_VALIDITY as needed
					.signWith(SignatureAlgorithm.HS256, jwtSecret).compact();

//			String l_sql = "SELECT MAX(id) from JwtToken";
//			try {
//				l_query = hibernateSession.createQuery(l_sql);
//				l_list = l_query.getResultList();
//
//				if (l_list.size() > 0 && l_list.get(0) != null) {
//					l_seqNoTmp = 1 + Utils.safeLong(l_list.get(0));
//				}
//
//			} catch (Exception e) {
//				logger.error("", e);
//			}
//			String l_sql1 ="SELECT MAX(id) from JwtToken WHERE user_Name =:userName";
//			l_query = hibernateSession.createQuery(l_sql1);
//			l_query.setParameter("userName", userName);
//			l_list = l_query.getResultList();
//			if (l_list.size() > 0 && l_list.get(0) != null) {
//				l_seqNoTmp = Utils.safeLong(l_list.get(0));
//			
//			
//			JwtToken jwtToken = new JwtToken();
//			jwtToken.setUser_Name(userName);
//			jwtToken.setToken(token);
//			jwtToken.setActive_Flag("Y");
//			jwtToken.setToken_Id(jti);
//			jwtToken.setIssure("FanTail-P");
//			jwtToken.setId(l_seqNoTmp);
//			hibernateSession.save(jwtToken);
//			}
			String l_sql1 ="SELECT MAX(id) from JwtToken WHERE user_Name =:userName";
			l_query = hibernateSession.createQuery(l_sql1);
			l_query.setParameter("userName", userName);
			l_list = l_query.getResultList();
			if (l_list.size() > 0 && l_list.get(0) != null) {
			   l_seqNoTmp = Utils.safeLong(l_list.get(0));

			   if (l_seqNoTmp != 0) {
			        JwtToken jwtToken = hibernateSession.get(JwtToken.class, l_seqNoTmp);
			        if (jwtToken != null) {
			            jwtToken.setToken(token);
			            jwtToken.setActive_Flag("Y");
			            jwtToken.setToken_Id(jti);
			            jwtToken.setIssure("FanTail-P");
			            hibernateSession.merge(jwtToken);
			        } else {			      
			        	logger.info("JwtToken with ID " + l_seqNoTmp + " not found.");
			        }
			    } else {
			    	logger.info("No ID found for user " + userName);
			    }
			}
			return token;
		} catch (Exception ex) {
			logger.error("Exception occurred while generating JWT token", ex);
			return null;
		}
	}

	@Transactional
	public String generateThirdPartyJwtToken(String userName) {
		try (Session hibernateSession = entitymanager.unwrap(Session.class)) {

			Query l_query = null;
			List l_list = null;
			long l_seqNoTmp = 0;

			UUID uniqueId = UUID.randomUUID();
			String jti = uniqueId.toString();

			Date date = new Date(System.currentTimeMillis());

			Map<String, Object> claims = new HashMap<>();
			claims.put("UserName", userName);

			String token = Jwts.builder().setClaims(claims).setSubject(userName).setId(jti)
					.setIssuer("FanTail-P").setIssuedAt(date)
					.setExpiration(new Date(System.currentTimeMillis() + TOKEN_VALIDITY * 1000))
					.signWith(SignatureAlgorithm.HS256, jwtSecret).compact();

			String l_sql = "SELECT MAX(id) from JwtToken";
			try {
				l_query = hibernateSession.createQuery(l_sql);
				l_list = l_query.getResultList();

				if (l_list.size() > 0 && l_list.get(0) != null) {
					l_seqNoTmp = 1 + Utils.safeLong(l_list.get(0));
				}

			} catch (Exception e) {
				logger.error("", e);
			}

			JwtToken jwtToken = new JwtToken();
			jwtToken.setUser_Name(userName);
			jwtToken.setToken(token);
			jwtToken.setActive_Flag("Y");
			jwtToken.setToken_Id(jti);
			jwtToken.setIssure("FanTail-P");
			jwtToken.setId(l_seqNoTmp);
			hibernateSession.save(jwtToken);

			return token;
		} catch (Exception ex) {
			logger.error("Exception occurred while generating JWT token", ex);
			return null;
		}
	}
}