//package com.credentek.fantailp.config;
//
//import java.io.IOException;
//import java.util.ArrayList;
//import java.util.Arrays;
//import java.util.Date;
//import java.util.List;
//
//import javax.servlet.FilterChain;
//import javax.servlet.ServletException;
//import javax.servlet.http.HttpServletRequest;
//import javax.servlet.http.HttpServletResponse;
//
//import org.apache.logging.log4j.LogManager;
//import org.apache.logging.log4j.Logger;
//import org.springframework.beans.factory.annotation.Autowired;
//import org.springframework.web.filter.OncePerRequestFilter;
//
//import com.credentek.fantailp.dao.AuthorDao;
//import com.credentek.fantailp.entity.Com_Gen_Param_Mst;
//import com.credentek.fantailp.listener.LicenseListener;
//
//public class HostFilter extends OncePerRequestFilter {
//	
//	@Autowired
//	private AuthorDao authorDao;
//
//	private static final Logger log = LogManager.getLogger(LicenseListener.class);
//	
//   private static final List<String> ALLOWED_DOMAINS = Arrays.asList("example.com", "example2.com","http://192.168.0.153:3000/#","192.168.0.145:8070");
//	// private static final List<String> ALLOWED_DOMAINS = new ArrayList<>();
//   //private static final List<String> ALLOWED_DOMAINS = authorDao.fetchDominName();
//
//	  
//	  public void dominRecords(Com_Gen_Param_Mst singleObject) {
//
//			try {
//				List<Com_Gen_Param_Mst> licMstLst = authorDao.fetchDominName();
//
//				for (Com_Gen_Param_Mst record : licMstLst) {
//					
//					String domainName = record.getParameterValue();
//					if (!ALLOWED_DOMAINS.contains(domainName)) {
//						ALLOWED_DOMAINS.add(domainName);
//					}
//				}
//
//			} catch (Exception e) {
//				log.error("TID[%d] deleteUnAssignedRecords error=%s", e);
//			}
//	} 
//	  
//	  
//	  
//	  
//	  
//    @Override
//    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
//        String host = request.getHeader("Host");
//
//        if (!isValidHost(host)) {
//            response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
//            response.getWriter().write("Invalid Host header");
//            return;
//        }
//
//        filterChain.doFilter(request, response);
//    }
//
//    private boolean isValidHost(String host) {
//        if (host == null || host.isEmpty()) {
//            return false;
//        }
//        // Check if the host is in the allowed list
//        return ALLOWED_DOMAINS.contains(host);
//    }
//
//	
//
//}
package com.credentek.fantailp.config;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;
import com.credentek.fantailp.dao.AuthorDao;
import com.credentek.fantailp.listener.LicenseListener;

@Component
public class HostFilter extends OncePerRequestFilter {
	@Autowired
	private AuthorDao authorDao;
	
	private static final Logger log = LogManager.getLogger(LicenseListener.class);
	private static final List<String> ALLOWED_DOMAINS = new ArrayList<>(/*
																		 * * Arrays.asList("example.com",
																		 * "example2.com", *
																		 * "http://192.168.0.153:3000/#", *
																		 * "192.168.0.145:8070", "192.168.0.102:8070")
																		 */);

	@Bean
	public List<String> dominRecords() {
		try {
			List<String> licMstLst = authorDao.fetchDominName();
			for (String record : licMstLst) {
				String[] domainName = record.split(",");
				for (int i = 0; i < domainName.length; i++) {
					ALLOWED_DOMAINS.add(domainName[i]);
				}
			}
		} catch (Exception e) {
			log.error("TID[%d] deleteUnAssignedRecords error=%s", e);
		}
		return ALLOWED_DOMAINS;
	}

	@Override
	protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
	    String host = request.getHeader("Host");
	    String corsOrigin = request.getHeader("Origin");

	    if (!isValidHost(host)) {
	        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        response.getWriter().write("Invalid Host header");
	        return;
	    }

	    if (!isValidHost(corsOrigin)) {
	        response.setStatus(HttpServletResponse.SC_BAD_REQUEST);
	        response.getWriter().write("Invalid Origin header");
	        return;
	    }

	    // If both host and CORS origin are valid, proceed with the request
	    filterChain.doFilter(request, response);
	}

	private boolean isValidHost(String host) { 
		if (host == null || host.isEmpty()) { 
			return false; 
			} 
		return ALLOWED_DOMAINS.contains(host); 
		}
	}
	
