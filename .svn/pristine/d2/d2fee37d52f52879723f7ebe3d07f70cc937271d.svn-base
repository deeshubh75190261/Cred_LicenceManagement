/*******************************************************************/
/*
   COPYRIGHT NOTICE
   Copyright @ 2012 CredenTek Software & Consultancy. All rights reserved.

   These materials are confidential and proprietary to CredenTek Software and Consultancy and no part of these materials should be reproduced, published, transmitted or distributed in any form or by any means, electronic, mechanical, photocopying, recording or otherwise, or stored in any information storage or retrieval system of any nature nor should the materials be disclosed to third parties or used in any other manner for which this is not authorized, without the prior express written authorization of CredenTek Software & Consultancy Pvt Ltd. */
/*                                                                 */
/*******************************************************************/

/**********************************************************************
 *
 * Module Name         :Fantail-P Controller
 *
 * File Name           :ad_bean.Java
 *
 * Description         : ad_bean
 *                             
 *            Version Control Block
 *            ---------------------
 * Date              Version      Author               Description
 * ---------         --------   ---------------  ---------------------------
 *  July 26, 2012         1.0      Credentek Team         Base Version
 **********************************************************************/
package com.credentek.fantailp.util;

import java.util.Hashtable;
import java.util.Properties;
import java.util.StringTokenizer;
import java.util.Vector;
import javax.naming.AuthenticationException;
import javax.naming.Context;
import javax.naming.NamingEnumeration;
import javax.naming.NamingException;
import javax.naming.directory.Attribute;
import javax.naming.directory.Attributes;
import javax.naming.directory.DirContext;
import javax.naming.directory.InitialDirContext;
import javax.naming.directory.SearchControls;
import javax.naming.directory.SearchResult;
import javax.naming.ldap.InitialLdapContext;
import javax.naming.ldap.LdapContext;
import org.apache.logging.log4j.*;
import org.springframework.stereotype.Component;

@SuppressWarnings({ "unused", "rawtypes", "unchecked" })
@Component
public class ad_bean {

	private static String INITCTX = "";
	private static String URL = "";
	private static String[] URLARR = { "" };
	private static int INDVAL = 0;
	private static String USRPRNCPL = "";
	static String ret_s5 = "";
	String ret_mesg = "Welcome ";

	protected static Logger log = LogManager.getLogger(ad_bean.class);

	public ad_bean() {
	}

	public Hashtable formatResults(NamingEnumeration namingenumeration) throws Exception {
		log.info("Inside method of formatResults");
		int i = 0;
		Hashtable hashtable = null;
		try {
			while (namingenumeration.hasMore()) {
				hashtable = new Hashtable();
				SearchResult searchresult = (SearchResult) namingenumeration.next();
				formatAttributes(searchresult.getAttributes(), hashtable);
				i++;

			}

		} catch (NamingException namingexception) {
			throw new Exception("No Result Found");
		}
		return hashtable;
	}

	public Hashtable formatAttributes(Attributes attributes, Hashtable hashtable) throws Exception {
		log.info("Inside method of formatAttributes");
		if (attributes == null)
			throw new Exception("This result has no attributes");
		try {
			for (NamingEnumeration namingenumeration = attributes.getAll(); namingenumeration.hasMore();) {
				Attribute attribute = (Attribute) namingenumeration.next();
				for (NamingEnumeration namingenumeration1 = attribute.getAll(); namingenumeration1.hasMore(); hashtable
						.put(attribute.getID(), namingenumeration1.next()))
					;

			}

		} catch (NamingException namingexception) {
			throw new Exception("This result has no attributes");
		}
		return hashtable;
	}

	private Hashtable getDN(String s, String dom) throws Exception {

		log.info("Inside get distinguishedName function");
		DirContext dircontext = null;
		try {
			dircontext = getDirContext();
		} catch (Exception e) {
			throw e;
		}

		String as[] = { "mailNickName", "distinguishedName", "mail", "name", "lname", "sAMAccountName" };
		SearchControls searchcontrols = new SearchControls();
		searchcontrols.setReturningAttributes(as);
		searchcontrols.setSearchScope(2);
		String s1 = "(&(sAMAccountName=" + s + ")( distinguishedName=*))";
		NamingEnumeration namingenumeration = dircontext.search("DC=" + dom + ",DC=com", s1, searchcontrols);
		Hashtable hashtable = formatResults(namingenumeration);
		if (hashtable == null) {
			ret_mesg = "Employee No Does not Exist";

			throw new Exception("Employee No Does not Exist");
		} else {
			dircontext.close();
			log.info("Inside get distinguishedName function");
			return hashtable;
		}

	}

	public DirContext getDirContext() throws Exception {
		log.info("Inside method getDirContext");
		InitialDirContext initialdircontext = null;
		Hashtable hashtable = new Hashtable(11);
		hashtable.put("java.naming.factory.initial", INITCTX);
		hashtable.put("java.naming.provider.url", URL);
		try {
			initialdircontext = new InitialDirContext(hashtable);
		} catch (Exception exception) {
			ret_mesg = "CONNECTION ERROR";
			throw new Exception(ret_mesg);
		}
		return initialdircontext;
	}

	public boolean authenticateUser(String s, String s1, String dom, String urlProviderName) throws Exception {

		log.info("Inside ad_bean class");
		log.info("In Authenticate User Function.....1");

		// return true;
		InitialDirContext initialdircontext = null;
		Hashtable hashtable = new Hashtable(11);
		hashtable.put("java.naming.factory.initial", INITCTX);
		boolean flag = false;
		int ind = 0;
		String excep = "";
		if (dom.contains("ICICI")) {
			while ((!flag) && (ind < INDVAL)) {
				try {

					URL = URLARR[ind];
					log.info("In Authenticate User Function.....2");
					log.info("URL:" + URL);
					hashtable.put("java.naming.provider.url", URL);
					Hashtable hashtable1 = getDN(s, dom);
					String s2 = (String) hashtable1.get("distinguishedName");
					USRPRNCPL = s2;
					log.info("s2 = " + s2);
					String s4 = (String) hashtable1.get("mail");
					log.info("s4-mail = " + s4);
					String s5 = (String) hashtable1.get("name");
					String inputStr = s5;
					String patternStr = "/";
					String[] fields = inputStr.split(patternStr);
					s5 = new String(fields[0]);

					ret_s5 = new String(s5);
					ret_mesg = ret_mesg + ret_s5;
					log.info("s6-lname = " + s5);
					hashtable.put("java.naming.security.authentication", "simple");
					hashtable.put("java.naming.security.principal", USRPRNCPL);
					hashtable.put("java.naming.security.credentials", s1);
					log.info("In Authenticate User Function.....3");
					flag = true;
					log.info("In Authenticate User Function.....4");
					try {
						initialdircontext = new InitialDirContext(hashtable);
					} catch (Exception exception) {
						flag = false;
						ret_mesg = "Invalid Username/Password !!!";
					}
				} catch (Exception exception) {
					flag = false;
					ret_mesg = exception.toString();
					excep = exception.toString();
					log.error(exception);

					if (excep.equals("java.lang.Exception: INVALID USERNAME OR PASSWORD"))
						break;
				}
				++ind;
			}
		} // END OF IF LOOP.
		else if (dom.contains("yesbank")) {
			log.info("Inside else if part of YesBank AD");
			try {

				// URL=URLARR[ind];
				hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
				hashtable.put("java.naming.provider.url", urlProviderName);
				hashtable.put("java.naming.security.authentication", "simple");
				hashtable.put("java.naming.security.principal", dom.trim() + "\\" + s);
				hashtable.put("java.naming.security.credentials", s1);
				log.info("In Authenticate User Function.....3");
				flag = true;
				try {
					log.info("In Authenticate User Function.....4");
					initialdircontext = new InitialDirContext(hashtable);
				} catch (Exception exception) {
					flag = false;
					ret_mesg = "Invalid Username/Password !!!";
				}

			} catch (Exception exception) {
				flag = false;
				ret_mesg = exception.toString();
				excep = exception.toString();
				log.error(exception);
			}
		} // END OF IF LOOP.
			// for LNT
		else if (dom.contains("lntfinsvcs")) {
			log.info("Inside else if part of AD");
			LdapContext ctx = null;

			String returnResult = "";
			try {
				Hashtable<String, Object> env = new Hashtable<String, Object>();
				env.put(Context.SECURITY_AUTHENTICATION, "simple");
				env.put(Context.SECURITY_PRINCIPAL, "lntfinsvcs" + "\\" + s);
				env.put(Context.SECURITY_CREDENTIALS, s1);
				env.put(Context.INITIAL_CONTEXT_FACTORY, "com.sun.jndi.ldap.LdapCtxFactory");
				env.put(Context.PROVIDER_URL, urlProviderName);

				try {
					ctx = new InitialLdapContext(env, null);
					flag = true;
				} catch (AuthenticationException e) {
					flag = false;

				} catch (Exception exception) {
					flag = false;
					log.error("EXCEPTION", exception);
				}

			} catch (Exception e) {
				log.error("Exception" + e);
				flag = false;

			}
		}
		else if (dom.contains("dcbindia")) {
			log.info("Inside else if part of AD");
			try {

				// URL=URLARR[ind];
				hashtable.put("java.naming.factory.initial", "com.sun.jndi.ldap.LdapCtxFactory");
				hashtable.put("java.naming.provider.url", urlProviderName);
				hashtable.put("java.naming.security.authentication", "simple");
				hashtable.put("java.naming.security.principal", dom.trim() + "\\" + s);
				hashtable.put("java.naming.security.credentials", s1);
				log.info("In Authenticate User Function.....3");
				flag = true;
				try {
					log.info("In Authenticate User Function.....4");
					initialdircontext = new InitialDirContext(hashtable);
				} catch (Exception exception) {
					flag = false;
					ret_mesg = "Invalid Username/Password !!!";
					throw new Exception("INVALID USERNAME OR PASSWORD");
				}

			} catch (Exception exception) {
				flag = false;
				ret_mesg = exception.toString();
				excep = exception.toString();
				log.error(exception);

			}
		} // END OF IF LOOP.
		else {
			log.info("Inside the else Part of AD");

			while ((!flag) && (ind < INDVAL)) {
				try {

					URL = URLARR[ind];
					hashtable.put("java.naming.provider.url", URL);
					hashtable.put("java.naming.security.authentication", "simple");
					hashtable.put("java.naming.security.principal", dom.trim() + "\\" + s);
					hashtable.put("java.naming.security.credentials", s1);
					flag = true;
					try {
						initialdircontext = new InitialDirContext(hashtable);
					} catch (Exception exception) {
						flag = false;
						ret_mesg = "Invalid Username/Password !!!";
						throw new Exception("INVALID USERNAME OR PASSWORD");
					}

				} catch (Exception exception) {
					flag = false;
					ret_mesg = exception.toString();
					excep = exception.toString();
					log.error(exception);

					if (excep.equals("java.lang.Exception: INVALID USERNAME OR PASSWORD"))
						break;
				}
				++ind;
			}

		} 

		return flag;
	}
}
