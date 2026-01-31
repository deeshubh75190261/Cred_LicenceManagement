package com.credentek.fantailp.service;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Date;
import java.util.List;
import java.util.Random;
import java.util.zip.ZipEntry;
import java.util.zip.ZipOutputStream;

import javax.persistence.Query;
import javax.servlet.ServletOutputStream;
import javax.servlet.http.HttpServletResponse;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.hibernate.Session;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.credentek.fantailp.config.Utils;
import com.credentek.fantailp.dao.FtpAgentRlsVersionDtlRepository;
import com.credentek.fantailp.dao.SecureDeployRegiMstRepository;
import com.credentek.fantailp.dao.SecureDeployRegiMstTempRepository;
import com.credentek.fantailp.entity.Ftp_Agent_Rls_Version_Dtl;
import com.credentek.fantailp.entity.Ftp_License_Pre_Allocation_Mst_Tmp;
import com.credentek.fantailp.entity.SecureDeployRegiMst;
import com.credentek.fantailp.entity.SecureDeployRegiMstTemp;
import com.credentek.fantailp.model.CustomSearchResponse;
import com.credentek.fantailp.model.SecureDeployRegiModel;

@Service
public class SecureDeployRegiService {

	protected Logger log = LogManager.getLogger(SecureDeployRegiService.class);

	@Autowired
	private JavaMailSender javaMailSender;

	@Autowired
	private SecureDeployRegiMstTempRepository securityDeployTempRepo;

	@Autowired
	private SecureDeployRegiMstRepository securityDeployRepo;

	@Autowired
	private FtpAgentRlsVersionDtlRepository ftpAgentRlsVersionDtlRepo;

	@Autowired
	private HttpServletResponse httpServletResponse;

	@Autowired
	private Environment env;

	private Random random = new Random();

	// OTP generation
	public int generateOtp() {
		int otp = 100000 + random.nextInt(900000);
		return otp;
	}

	// send OTP
	public boolean sendMail(int generatedOtp, String emailAddress) {
		try {
			SimpleMailMessage message = new SimpleMailMessage();
			message.setTo(emailAddress);
			String subjectText = "OTP Generation : ";
			message.setSubject(subjectText);
			String otpText = "Dear Sir/Madam" + "\n" + "\n" + "      Your one time OTP is " + generatedOtp + "\n"
					+ "      Your OTP will expire in 3 min." + "\n" + "      Do not share your OTP with anyone" + "\n"
					+ "\n" + "Thank you & Regards" + "\n" + "Fantail-P Team";
			message.setText(otpText);
			javaMailSender.send(message);
			return true;
		} catch (Exception ex) {
			log.info("Failed to send otp, due to exception : " + ex.getMessage());
		}
		return false;
	}

	// Maker-add
	@Transactional
	public String addSecureDeployMakerEntry(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's addSecureDeployMakerEntry method :");
		SecureDeployRegiMstTemp securityDeployObj = new SecureDeployRegiMstTemp();
		if (userModel != null) {
			List<SecureDeployRegiMstTemp> exiMakerListTmp = securityDeployTempRepo.findAll();
			List<SecureDeployRegiMst> exiMakerListMst = securityDeployRepo.findAll();

			for (SecureDeployRegiMstTemp makerElt : exiMakerListTmp) {
				if (makerElt != null && makerElt.getAgentName().equalsIgnoreCase(userModel.getAgentName())) {
					return "exists AgentName";
				}
			}
			for (SecureDeployRegiMstTemp makerElt : exiMakerListTmp) {
				if (makerElt.getHostName().equalsIgnoreCase(userModel.getHostName())
						&& makerElt.getAgentIp().equalsIgnoreCase(userModel.getAgentIp())
						&& makerElt.getAgentPort().equalsIgnoreCase(userModel.getAgentPort())) {
					return "exists";
				}
			}
			for (SecureDeployRegiMst makerEltMst : exiMakerListMst) {
				if (makerEltMst != null && makerEltMst.getAgentName().equalsIgnoreCase(userModel.getAgentName())) {
					return "exists AgentName";
				}
			}
			for (SecureDeployRegiMst makerEltMst : exiMakerListMst) {
				if (makerEltMst.getHostName().equalsIgnoreCase(userModel.getHostName())
						&& makerEltMst.getAgentIp().equalsIgnoreCase(userModel.getAgentIp())
						&& makerEltMst.getAgentPort().equalsIgnoreCase(userModel.getAgentPort())) {
					return "exists";
				}
			}
			
			securityDeployObj.setAgentName(userModel.getAgentName());
			securityDeployObj.setAgentIp(userModel.getAgentIp());
			securityDeployObj.setAgentPort(userModel.getAgentPort());
			securityDeployObj.setHostName(userModel.getHostName());
			securityDeployObj.setMakerCd(userModel.getUserId());

			if (userModel.getClientStatus() != null && userModel.getClientStatus().equals("Y")) {
				securityDeployObj.setClientName(userModel.getClientName());
				securityDeployObj.setClientMailId(userModel.getClientMailId());
				securityDeployObj.setClientMobileNumber(userModel.getClientMobileNumber());
				securityDeployObj.setClientPriIdSatus(userModel.getClientPriIdSatus());
				securityDeployObj.setRmName(userModel.getRmName());
				securityDeployObj.setRmMailId(userModel.getRmMailId());
				securityDeployObj.setRmMobileNumber(userModel.getRmMobileNumber());
				securityDeployObj.setRmPriIdSatus(userModel.getRmPriIdSatus());
				securityDeployObj.setClientStatus(1);
				securityDeployObj.setRmStatus(userModel.getRmStatus().equals("Y") ? 1 : 0);
				securityDeployObj.setClientName1(userModel.getClientName1());
				securityDeployObj.setClientMailId1(userModel.getClientMailId1());
				securityDeployObj.setClientMobileNumber1(userModel.getClientMobileNumber1());
				securityDeployObj.setClientSecIdSatus(userModel.getClientSecIdSatus());
				securityDeployObj.setRmName1(userModel.getRmName1());
				securityDeployObj.setRmMailId1(userModel.getRmMailId1());
				securityDeployObj.setRmMobileNumber1(userModel.getRmMobileNumber1());
				securityDeployObj.setRmSecIdSatus(userModel.getRmSecIdSatus());
				securityDeployTempRepo.save(securityDeployObj);
				log.info("Record saved successfully with ID=" + securityDeployObj.getSecureDeployTempId());
				return "success";
			} else if (userModel.getRmStatus() != null && userModel.getRmStatus().equals("Y")) {
				securityDeployObj.setClientName(userModel.getClientName());
				securityDeployObj.setClientMailId(userModel.getClientMailId());
				securityDeployObj.setClientMobileNumber(userModel.getClientMobileNumber());
				securityDeployObj.setClientPriIdSatus(userModel.getClientPriIdSatus());
				securityDeployObj.setRmName(userModel.getRmName());
				securityDeployObj.setRmMailId(userModel.getRmMailId());
				securityDeployObj.setRmMobileNumber(userModel.getRmMobileNumber());
				securityDeployObj.setRmPriIdSatus(userModel.getRmPriIdSatus());
				securityDeployObj.setRmStatus(1);
				securityDeployObj.setClientStatus(userModel.getClientStatus().equals("Y") ? 1 : 0);
				securityDeployObj.setClientName1(userModel.getClientName1());
				securityDeployObj.setClientMailId1(userModel.getClientMailId1());
				securityDeployObj.setClientMobileNumber1(userModel.getClientMobileNumber1());
				securityDeployObj.setClientSecIdSatus(userModel.getClientSecIdSatus());
				securityDeployObj.setRmName1(userModel.getRmName1());
				securityDeployObj.setRmMailId1(userModel.getRmMailId1());
				securityDeployObj.setRmMobileNumber1(userModel.getRmMobileNumber1());
				securityDeployObj.setRmSecIdSatus(userModel.getRmSecIdSatus());
				securityDeployTempRepo.save(securityDeployObj);
				log.info("Record saved successfully with ID=" + securityDeployObj.getSecureDeployTempId());
				return "success";
			} else if (userModel.getClientStatus() != null && userModel.getClientStatus().equals("N")) {
				securityDeployObj.setClientName(userModel.getClientName());
				securityDeployObj.setClientMailId(userModel.getClientMailId());
				securityDeployObj.setClientMobileNumber(userModel.getClientMobileNumber());
				securityDeployObj.setClientPriIdSatus(userModel.getClientPriIdSatus());
				securityDeployObj.setRmName(userModel.getRmName());
				securityDeployObj.setRmMailId(userModel.getRmMailId());
				securityDeployObj.setRmMobileNumber(userModel.getRmMobileNumber());
				securityDeployObj.setRmPriIdSatus(userModel.getRmPriIdSatus());
				securityDeployObj.setClientStatus(0);
				securityDeployObj.setRmStatus(userModel.getRmStatus().equals("Y") ? 1 : 0);
				securityDeployObj.setClientName1(userModel.getClientName1());
				securityDeployObj.setClientMailId1(userModel.getClientMailId1());
				securityDeployObj.setClientMobileNumber1(userModel.getClientMobileNumber1());
				securityDeployObj.setClientSecIdSatus(userModel.getClientSecIdSatus());
				securityDeployObj.setRmName1(userModel.getRmName1());
				securityDeployObj.setRmMailId1(userModel.getRmMailId1());
				securityDeployObj.setRmMobileNumber1(userModel.getRmMobileNumber1());
				securityDeployObj.setRmSecIdSatus(userModel.getRmSecIdSatus());
				securityDeployTempRepo.save(securityDeployObj);
				log.info("Record saved successfully with ID=" + securityDeployObj.getSecureDeployTempId());
				return "success";
			}
		}
		log.info("Failed to save.");
		return "fail";
	}

	// Maker-search
	public List<CustomSearchResponse> searchMakerDtls(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's searchMakerDtls method :");
		List<SecureDeployRegiMstTemp> list1 = new ArrayList<>();
		List<SecureDeployRegiMst> list2 = new ArrayList<>();

		if (userModel != null) {
			if (userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())) {
				list1 = securityDeployTempRepo.findByAgentNameAndAgentIpAndAgentPortAndAuthStatus(userModel.getAgentName(),
						userModel.getAgentIp(), userModel.getAgentPort(), userModel.getAuthStatus());
//				list2 = (list1.isEmpty()) ? securityDeployRepo.findByAgentNameAndAgentIpAndAgentPort(
//						userModel.getAgentName(), userModel.getAgentIp(), userModel.getAgentPort()) : list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndAuthStatusForMakerSearch(userModel.getUserId(),userModel.getAgentName(), userModel.getAgentIp(), userModel.getAgentPort(), 
						userModel.getAuthStatus());
			} else if (userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.findByAgentNameAndAgentIp(userModel.getAgentName(),
						userModel.getAgentIp());
//				list2 = (list1.isEmpty())
//						? securityDeployRepo.findByAgentNameAndAgentIp(userModel.getAgentName(), userModel.getAgentIp())
//						: list2;
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentIpForMakerSearch(userModel.getUserId(),userModel.getAgentName(), userModel.getAgentIp());
			} else if (userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.findByAgentNameAndAgentPort(userModel.getAgentName(),
						userModel.getAgentPort());
//				list2 = (list1.isEmpty()) ? securityDeployRepo.findByAgentNameAndAgentPort(userModel.getAgentName(),
//						userModel.getAgentPort()) : list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentPortForMakerSearch(userModel.getUserId(),userModel.getAgentName(),userModel.getAgentPort());
			} else if (userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.findByAgentIpAndAgentPort(userModel.getAgentIp(),
						userModel.getAgentPort());
//				list2 = (list1.isEmpty())
//						? securityDeployRepo.findByAgentIpAndAgentPort(userModel.getAgentIp(), userModel.getAgentPort())
//						: list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentIpAndAgentPortForMakerSearch(userModel.getUserId(),userModel.getAgentIp(),userModel.getAgentPort());
			} else if (userModel.getAgentName() != null && !"".equals(userModel.getAgentName())) {
				list1 = securityDeployTempRepo.findByAgentNameContainingIgnoreCase(userModel.getAgentName());
//				list2 = (list1.isEmpty())
//						? securityDeployRepo.findByAgentNameContainingIgnoreCase(userModel.getAgentName())
//						: list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentNameForMakerSearch(userModel.getUserId(),userModel.getAgentName());
			} else if (userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.findByAgentIpContaining(userModel.getAgentIp());
			//	list2 = (list1.isEmpty()) ? securityDeployRepo.findByAgentIpContaining(userModel.getAgentIp()) : list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentIpForMakerSearch(userModel.getUserId(),userModel.getAgentIp());
			} else if (userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.findByAgentPortContaining(userModel.getAgentPort());
//				list2 = (list1.isEmpty()) ? securityDeployRepo.findByAgentPortContaining(userModel.getAgentPort())
//						: list2;
				list2 =securityDeployRepo.fetchAuhorDtlsByAgentPortForMakerSearch(userModel.getUserId(),userModel.getAgentPort());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())) {
				list1 = securityDeployTempRepo.findAll();
				list2 = securityDeployRepo.fetchAuthorDetailsByUserIdForMakerSearch(userModel.getUserId());
			}
		}
		List<CustomSearchResponse> list = new ArrayList<>();
		for (SecureDeployRegiMstTemp makerElt : list1) {
			CustomSearchResponse response = new CustomSearchResponse();
			response.setSecureDeployTempId(makerElt.getSecureDeployTempId());
			response.setAgentName(makerElt.getAgentName());
			response.setAgentIp(makerElt.getAgentIp());
			response.setAgentPort(makerElt.getAgentPort());
			response.setHostName(makerElt.getHostName());
			response.setClientName(makerElt.getClientName());
			response.setClientMailId(makerElt.getClientMailId());
			response.setClientMobileNumber(makerElt.getClientMobileNumber());
			response.setClientName1(makerElt.getClientName1());
			response.setClientMailId1(makerElt.getClientMailId1());
			response.setClientMobileNumber1(makerElt.getClientMobileNumber1());
			response.setRmName(makerElt.getRmName());
			response.setRmMailId(makerElt.getRmMailId());
			response.setRmMobileNumber(makerElt.getRmMobileNumber());
			response.setRmName1(makerElt.getRmName1());
			response.setRmMailId1(makerElt.getRmMailId1());
			response.setRmMobileNumber1(makerElt.getRmMobileNumber1());
			response.setMakerCd(makerElt.getMakerCd());
			response.setMakerDt(makerElt.getMakerDt());
			response.setAuthorCd(makerElt.getAuthorCd());
			response.setAuthorDt(makerElt.getAuthorDt());
			response.setAuthStatus(makerElt.getAuthStatus());
			response.setLastChangeId(makerElt.getLastChangeId() == null ? 0 : makerElt.getLastChangeId());
			response.setClientStatus(
					makerElt.getClientStatus() == null ? "N" : makerElt.getClientStatus() == 1 ? "Y" : "N");
			response.setRmStatus(makerElt.getRmStatus() == null ? "N" : makerElt.getRmStatus() == 1 ? "Y" : "N");
			response.setClientPriIdSatus(makerElt.getClientPriIdSatus());
			response.setRmPriIdSatus(makerElt.getRmPriIdSatus());
			response.setClientSecIdSatus(makerElt.getClientSecIdSatus());
			response.setRmSecIdSatus(makerElt.getRmSecIdSatus());
			list.add(response);
		}
		for (SecureDeployRegiMst authorElt : list2) {
			CustomSearchResponse response = new CustomSearchResponse();
			response.setSecureDeployTempId(authorElt.getSecureDeployId());
			response.setAgentName(authorElt.getAgentName());
			response.setAgentIp(authorElt.getAgentIp());
			response.setAgentPort(authorElt.getAgentPort());
			response.setHostName(authorElt.getHostName());
			response.setClientName(authorElt.getClientName());
			response.setClientMailId(authorElt.getClientMailId());
			response.setClientMobileNumber(authorElt.getClientMobileNumber());
			response.setClientName1(authorElt.getClientName1());
			response.setClientMailId1(authorElt.getClientMailId1());
			response.setClientMobileNumber1(authorElt.getClientMobileNumber1());
			response.setRmName(authorElt.getRmName());
			response.setRmMailId(authorElt.getRmMailId());
			response.setRmMobileNumber(authorElt.getRmMobileNumber());
			response.setRmName1(authorElt.getRmName1());
			response.setRmMailId1(authorElt.getRmMailId1());
			response.setRmMobileNumber1(authorElt.getRmMobileNumber1());
			response.setMakerCd(authorElt.getMakerCd());
			response.setMakerDt(authorElt.getMakerDt());
			response.setAuthorCd(authorElt.getAuthorCd());
			response.setAuthorDt(authorElt.getAuthorDt());
			response.setAuthStatus(authorElt.getAuthStatus());
			response.setLastChangeId(authorElt.getLastChangeId() == null ? 0 : authorElt.getLastChangeId());
			response.setClientStatus(
					authorElt.getClientStatus() == null ? "N" : authorElt.getClientStatus() == 1 ? "Y" : "N");
			response.setRmStatus(authorElt.getRmStatus() == null ? "N" : authorElt.getRmStatus() == 1 ? "Y" : "N");
			response.setClientPriIdSatus(authorElt.getClientPriIdSatus());
			response.setRmPriIdSatus(authorElt.getRmPriIdSatus());
			response.setClientSecIdSatus(authorElt.getClientSecIdSatus());
			response.setRmSecIdSatus(authorElt.getRmSecIdSatus());
			list.add(response);
		}

		Collections.sort(list, Comparator.comparing(CustomSearchResponse::getSecureDeployTempId).reversed());
		for (int i = 1; i < list.size() - 1; i++) {
			for (int j = i + 1; j < list.size(); j++) {
				if (list.get(i).getAgentName().equals(list.get(j).getAgentName())
						&& list.get(i).getAgentIp().equals(list.get(j).getAgentIp())
						&& list.get(i).getAgentPort().equals(list.get(j).getAgentPort())
						&& list.get(i).getAuthStatus().equals("M") && list.get(j).getAuthStatus().equals("A")) {
					list.remove(j);
				}
			}
		}
		return list;
	}

	// Maker-Update
	@Transactional
	public String updateSecureDeployMakerEntry(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's updateSecureDeployMakerEntry method :");
		
		Long id = userModel.getSecureDeployTempId();
		String stringId = String.valueOf(id);
		
		
		if (userModel != null ) {
			
			if(userModel.getAuthStatus().equals("N") ) {
				
				 List<SecureDeployRegiMstTemp> exiMakerListTmp = securityDeployTempRepo.findByAgentNameAndSecureDeployTempId(userModel.getAgentName(),stringId);
				 List<SecureDeployRegiMstTemp> exiMakerListTmp1 = securityDeployTempRepo.fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndSecureDeployTempId(userModel.getHostName(),
						 userModel.getAgentIp(),userModel.getAgentPort(),stringId);

				
				if (exiMakerListTmp != null && exiMakerListTmp.size()>0) {
					return "exists AgentName";
				} else if(exiMakerListTmp1 != null && exiMakerListTmp1.size()>0) {
					return "exists";
			}

				 
			SecureDeployRegiMstTemp exiMakerDtls = securityDeployTempRepo.findById(userModel.getSecureDeployTempId())
					.orElse(null);
			
			SecureDeployRegiMst tempObj = securityDeployRepo.findById(userModel.getSecureDeployTempId())
					.orElse(null);
			if (exiMakerDtls != null) {
				exiMakerDtls.setAgentName(userModel.getAgentName());
				exiMakerDtls.setAgentIp(userModel.getAgentIp());
				exiMakerDtls.setAgentPort(userModel.getAgentPort());
				exiMakerDtls.setHostName(userModel.getHostName());
				exiMakerDtls.setClientName(userModel.getClientName());
				exiMakerDtls.setClientMailId(userModel.getClientMailId());
				exiMakerDtls.setClientMobileNumber(userModel.getClientMobileNumber());
				exiMakerDtls.setRmName(userModel.getRmName());
				exiMakerDtls.setRmMailId(userModel.getRmMailId());
				exiMakerDtls.setRmMobileNumber(userModel.getRmMobileNumber());
				exiMakerDtls.setClientName1(userModel.getClientName1());
				exiMakerDtls.setClientMailId1(userModel.getClientMailId1());
				exiMakerDtls.setClientMobileNumber1(userModel.getClientMobileNumber1());
				exiMakerDtls.setRmName1(userModel.getRmName1());
				exiMakerDtls.setRmMailId1(userModel.getRmMailId1());
				exiMakerDtls.setRmMobileNumber1(userModel.getRmMobileNumber1());
				exiMakerDtls.setClientStatus(userModel.getClientStatus().equals("Y") ? 1 : 0);
				exiMakerDtls.setRmStatus(userModel.getRmStatus().equals("Y") ? 1 : 0);
				exiMakerDtls.setClientPriIdSatus(userModel.getClientPriIdSatus());
				exiMakerDtls.setRmPriIdSatus(userModel.getRmPriIdSatus());
				exiMakerDtls.setClientSecIdSatus(userModel.getClientSecIdSatus());
				exiMakerDtls.setRmSecIdSatus(userModel.getRmSecIdSatus());
				exiMakerDtls.setMakerCd(userModel.getUserId());
				exiMakerDtls.setMakerDt(new Date());
				exiMakerDtls.setLastChangeId(
						exiMakerDtls.getLastChangeId() == null ? 1 : exiMakerDtls.getLastChangeId() + 1);
				securityDeployTempRepo.save(exiMakerDtls);
				log.info("Updated successfully with maker-ID :" + exiMakerDtls.getSecureDeployTempId());
				return "success";
			} 	
			} else if(userModel.getAuthStatus().equals("A") ) {
				 List<SecureDeployRegiMst> exiMakerListMst = securityDeployRepo.findByAgentNameAndSecureDeployTempId(userModel.getAgentName(),stringId);
				 List<SecureDeployRegiMst> exiMakerListMst1 = securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndSecureDeployTempId(userModel.getHostName(),
						 userModel.getAgentIp(),userModel.getAgentPort(),stringId);

				
				if (exiMakerListMst != null && exiMakerListMst.size()>0) {
					return "exists AgentName";
				} else if(exiMakerListMst1 != null && exiMakerListMst1.size()>0) {
					return "exists";
			}
				
				SecureDeployRegiMst authData = securityDeployRepo.findById(userModel.getSecureDeployTempId())
						.orElse(null);
				if (authData != null) {
					SecureDeployRegiMstTemp tempObj = new SecureDeployRegiMstTemp();
					tempObj.setAgentName(userModel.getAgentName());
					tempObj.setAgentIp(userModel.getAgentIp());
					tempObj.setAgentPort(userModel.getAgentPort());
					tempObj.setHostName(userModel.getHostName());
					tempObj.setClientName(userModel.getClientName());
					tempObj.setClientMailId(userModel.getClientMailId());
					tempObj.setClientMobileNumber(userModel.getClientMobileNumber());
					tempObj.setRmName(userModel.getRmName());
					tempObj.setRmMailId(userModel.getRmMailId());
					tempObj.setRmMobileNumber(userModel.getRmMobileNumber());
					tempObj.setClientName1(userModel.getClientName1());
					tempObj.setClientMailId1(userModel.getClientMailId1());
					tempObj.setClientMobileNumber1(userModel.getClientMobileNumber1());
					tempObj.setRmName1(userModel.getRmName1());
					tempObj.setRmMailId1(userModel.getRmMailId1());
					tempObj.setRmMobileNumber1(userModel.getRmMobileNumber1());
					tempObj.setClientStatus(userModel.getClientStatus().equals("Y") ? 1 : 0);
					
					tempObj.setRmStatus(userModel.getRmStatus().equals("Y") ? 1 : 0);
					
					tempObj.setClientPriIdSatus(userModel.getClientPriIdSatus());
					tempObj.setRmPriIdSatus(userModel.getRmPriIdSatus());
					tempObj.setClientSecIdSatus(userModel.getClientSecIdSatus());
					tempObj.setRmSecIdSatus(userModel.getRmSecIdSatus());
					tempObj.setAuthStatus("M");
					tempObj.setMakerCd(userModel.getUserId());
					tempObj.setMakerDt(new Date());
					tempObj.setLastChangeId(
							tempObj.getLastChangeId() == null ? 1 : tempObj.getLastChangeId() + 1);
					tempObj.setRecId(userModel.getSecureDeployTempId() == null ? 1 : userModel.getSecureDeployTempId().intValue());


					securityDeployTempRepo.save(tempObj);
					log.info("Updated successfully with author-ID :" + userModel.getSecureDeployTempId());
					return "success";
				}
				}else {
					SecureDeployRegiMstTemp exiMakerDtls = securityDeployTempRepo.findById(userModel.getSecureDeployTempId())
							.orElse(null);
					
//					SecureDeployRegiMst tempObj = securityDeployRepo.findById(userModel.getSecureDeployTempId())
//							.orElse(null);
					if (exiMakerDtls != null) {
						exiMakerDtls.setAgentName(userModel.getAgentName());
						exiMakerDtls.setAgentIp(userModel.getAgentIp());
						exiMakerDtls.setAgentPort(userModel.getAgentPort());
						exiMakerDtls.setHostName(userModel.getHostName());
						exiMakerDtls.setClientName(userModel.getClientName());
						exiMakerDtls.setClientMailId(userModel.getClientMailId());
						exiMakerDtls.setClientMobileNumber(userModel.getClientMobileNumber());
						exiMakerDtls.setRmName(userModel.getRmName());
						exiMakerDtls.setRmMailId(userModel.getRmMailId());
						exiMakerDtls.setRmMobileNumber(userModel.getRmMobileNumber());
						exiMakerDtls.setClientName1(userModel.getClientName1());
						exiMakerDtls.setClientMailId1(userModel.getClientMailId1());
						exiMakerDtls.setClientMobileNumber1(userModel.getClientMobileNumber1());
						exiMakerDtls.setRmName1(userModel.getRmName1());
						exiMakerDtls.setRmMailId1(userModel.getRmMailId1());
						exiMakerDtls.setRmMobileNumber1(userModel.getRmMobileNumber1());
						exiMakerDtls.setClientStatus(userModel.getClientStatus().equals("Y") ? 1 : 0);
						exiMakerDtls.setRmStatus(userModel.getRmStatus().equals("Y") ? 1 : 0);
						exiMakerDtls.setClientPriIdSatus(userModel.getClientPriIdSatus());
						exiMakerDtls.setRmPriIdSatus(userModel.getRmPriIdSatus());
						exiMakerDtls.setClientSecIdSatus(userModel.getClientSecIdSatus());
						exiMakerDtls.setRmSecIdSatus(userModel.getRmSecIdSatus());
						exiMakerDtls.setMakerCd(userModel.getUserId());
						exiMakerDtls.setMakerDt(new Date());
						exiMakerDtls.setLastChangeId(
								exiMakerDtls.getLastChangeId() == null ? 1 : exiMakerDtls.getLastChangeId() + 1);
						securityDeployTempRepo.save(exiMakerDtls);
						log.info("Updated successfully with maker-ID :" + exiMakerDtls.getSecureDeployTempId());
						return "success";
					
				}
			}
		}
		return "fail";
	}

	// Author-search
	public List<CustomSearchResponse> searchForAuthor(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's searchForAuthor method :");
		List<SecureDeployRegiMstTemp> list1 = new ArrayList<>();
		List<SecureDeployRegiMst> list2 = new ArrayList<>();
		if (userModel != null) {
			if (userModel.getUserId() != null && !"".equals(userModel.getUserId()) && userModel.getAgentName() != null
					&& !"".equals(userModel.getAgentName()) && userModel.getAgentIp() != null
					&& !"".equals(userModel.getAgentIp()) && userModel.getAgentPort() != null
					&& !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndAuthStatus(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentIp(), userModel.getAgentPort(), userModel.getAuthStatus());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndAuthStatusForMakerSearch(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentIp(), userModel.getAgentPort(), userModel.getAuthStatus());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentNameAndAgentIp(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentIp());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentIpForMakerSearch(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentIp());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentNameAndAgentPort(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentPort());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentNameAndAgentPortForMakerSearch(userModel.getUserId(),
						userModel.getAgentName(), userModel.getAgentPort());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentIpAndAgentPort(userModel.getUserId(),
						userModel.getAgentIp(), userModel.getAgentPort());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentIpAndAgentPortForMakerSearch(userModel.getUserId(),
						userModel.getAgentIp(), userModel.getAgentPort());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())) {
 				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentName(userModel.getUserId(),
						userModel.getAgentName());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentNameForMakerSearch(userModel.getUserId(), userModel.getAgentName());

			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentIp(userModel.getUserId(), userModel.getAgentIp());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentIpForMakerSearch(userModel.getUserId(), userModel.getAgentIp());
			} else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentPort(userModel.getUserId(),
						userModel.getAgentPort());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentPortForMakerSearch(userModel.getUserId(), userModel.getAgentPort());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatus(userModel.getUserId(),
						userModel.getAuthStatus());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusForMakerSearch(userModel.getUserId(), userModel.getAuthStatus());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatusAndAgentPort(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentPort());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusAndAgentPortForMakerSearch(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentPort());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAgentIpAndAuthStatus(userModel.getUserId(),
						userModel.getAgentIp(), userModel.getAuthStatus());
				list2 = securityDeployRepo.fetchAuhorDtlsByAgentIpAndAuthStatusForMakerSearch(userModel.getUserId(),
						userModel.getAgentIp(), userModel.getAuthStatus());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatusAndAgentName(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentName());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusAndAgentNameForMakerSearch(userModel.getUserId(),
						 userModel.getAuthStatus(),userModel.getAgentName());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentIp(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentName(),userModel.getAgentIp());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentIpForMakerSearch(userModel.getUserId(),
						 userModel.getAuthStatus(),userModel.getAgentName(),userModel.getAgentIp());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())
					&& userModel.getAgentName() != null && !"".equals(userModel.getAgentName())
					&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentPort(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentName(),userModel.getAgentPort());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentPortForMakerSearch(userModel.getUserId(),
						 userModel.getAuthStatus(),userModel.getAgentName(),userModel.getAgentPort());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())
					&& userModel.getAuthStatus() != null && !"".equals(userModel.getAuthStatus())
							&& userModel.getAgentPort() != null && !"".equals(userModel.getAgentPort())
							&& userModel.getAgentIp() != null && !"".equals(userModel.getAgentIp())) {
				list1 = securityDeployTempRepo.fetchAuhorDtlsByAuthStatusAndAgentPortAndAgentIp(userModel.getUserId(),
						userModel.getAuthStatus(), userModel.getAgentPort(),userModel.getAgentIp());
				list2 = securityDeployRepo.fetchAuhorDtlsByAuthStatusAndAgentPortAndAgentIpForMakerSearch(userModel.getUserId(),
						 userModel.getAuthStatus(),userModel.getAgentPort(),userModel.getAgentIp());
			}else if (userModel.getUserId() != null && !"".equals(userModel.getUserId())) {
 				list2 = securityDeployRepo.fetchAuthorDetailsByUserIdForMakerSearch(userModel.getUserId());
				list1 = securityDeployTempRepo.fetchAuhorDtlsByUserId(userModel.getUserId());
			}
		}
		List<CustomSearchResponse> list = new ArrayList<>();
		for (SecureDeployRegiMstTemp makerElt : list1) {
			CustomSearchResponse response = new CustomSearchResponse();
			response.setSecureDeployTempId(makerElt.getSecureDeployTempId());
			response.setAgentName(makerElt.getAgentName());
			response.setAgentIp(makerElt.getAgentIp());
			response.setAgentPort(makerElt.getAgentPort());
			response.setHostName(makerElt.getHostName());
			response.setClientName(makerElt.getClientName());
			response.setClientMailId(makerElt.getClientMailId());
			response.setClientMobileNumber(makerElt.getClientMobileNumber());
			response.setClientName1(makerElt.getClientName1());
			response.setClientMailId1(makerElt.getClientMailId1());
			response.setClientMobileNumber1(makerElt.getClientMobileNumber1());
			response.setRmName(makerElt.getRmName());
			response.setRmMailId(makerElt.getRmMailId());
			response.setRmMobileNumber(makerElt.getRmMobileNumber());
			response.setRmName1(makerElt.getRmName1());
			response.setRmMailId1(makerElt.getRmMailId1());
			response.setRmMobileNumber1(makerElt.getRmMobileNumber1());
			response.setMakerCd(makerElt.getMakerCd());
			response.setMakerDt(makerElt.getMakerDt());
			response.setAuthorCd(makerElt.getAuthorCd());
			response.setAuthorDt(makerElt.getAuthorDt());
			response.setAuthStatus(makerElt.getAuthStatus());
			response.setLastChangeId(makerElt.getLastChangeId() == null ? 0 : makerElt.getLastChangeId());
			response.setClientStatus(
					makerElt.getClientStatus() == null ? "N" : makerElt.getClientStatus() == 1 ? "Y" : "N");
			response.setRmStatus(makerElt.getRmStatus() == null ? "N" : makerElt.getRmStatus() == 1 ? "Y" : "N");
			response.setClientPriIdSatus(makerElt.getClientPriIdSatus());
			response.setRmPriIdSatus(makerElt.getRmPriIdSatus());
			response.setClientSecIdSatus(makerElt.getClientSecIdSatus());
			response.setRmSecIdSatus(makerElt.getRmSecIdSatus());
			list.add(response);
		}
		for (SecureDeployRegiMst authorElt : list2) {
			CustomSearchResponse response = new CustomSearchResponse();
			response.setSecureDeployTempId(authorElt.getSecureDeployId());
			response.setAgentName(authorElt.getAgentName());
			response.setAgentIp(authorElt.getAgentIp());
			response.setAgentPort(authorElt.getAgentPort());
			response.setHostName(authorElt.getHostName());
			response.setClientName(authorElt.getClientName());
			response.setClientMailId(authorElt.getClientMailId());
			response.setClientMobileNumber(authorElt.getClientMobileNumber());
			response.setClientName1(authorElt.getClientName1());
			response.setClientMailId1(authorElt.getClientMailId1());
			response.setClientMobileNumber1(authorElt.getClientMobileNumber1());
			response.setRmName(authorElt.getRmName());
			response.setRmMailId(authorElt.getRmMailId());
			response.setRmMobileNumber(authorElt.getRmMobileNumber());
			response.setRmName1(authorElt.getRmName1());
			response.setRmMailId1(authorElt.getRmMailId1());
			response.setRmMobileNumber1(authorElt.getRmMobileNumber1());
			response.setMakerCd(authorElt.getMakerCd());
			response.setMakerDt(authorElt.getMakerDt());
			response.setAuthorCd(authorElt.getAuthorCd());
			response.setAuthorDt(authorElt.getAuthorDt());
			response.setAuthStatus(authorElt.getAuthStatus());
			response.setLastChangeId(authorElt.getLastChangeId() == null ? 0 : authorElt.getLastChangeId());
			response.setClientStatus(
					authorElt.getClientStatus() == null ? "N" : authorElt.getClientStatus() == 1 ? "Y" : "N");
			response.setRmStatus(authorElt.getRmStatus() == null ? "N" : authorElt.getRmStatus() == 1 ? "Y" : "N");
			response.setClientPriIdSatus(authorElt.getClientPriIdSatus());
			response.setRmPriIdSatus(authorElt.getRmPriIdSatus());
			response.setClientSecIdSatus(authorElt.getClientSecIdSatus());
			response.setRmSecIdSatus(authorElt.getRmSecIdSatus());
			list.add(response);
		}

		Collections.sort(list, Comparator.comparing(CustomSearchResponse::getSecureDeployTempId).reversed());
		for (int i = 1; i < list.size() - 1; i++) {
			for (int j = i + 1; j < list.size(); j++) {
				if (list.get(i).getAgentName().equals(list.get(j).getAgentName())
						&& list.get(i).getAgentIp().equals(list.get(j).getAgentIp())
						&& list.get(i).getAgentPort().equals(list.get(j).getAgentPort())
						&& list.get(i).getAuthStatus().equals("M") && list.get(j).getAuthStatus().equals("A")) {
					list.remove(i);
				}
			}
		}
		return list;
	}

	// Author-Authorize
	
	@Transactional
	public String authorizeSecureDeployMakerEntry(SecureDeployRegiModel userModel) {
	    log.info("Inside SecureDeployRegiService's authorizeSecureDeployMakerEntry method :");
	    Session session = null;
		Query query = null;
		String sql = null;
		String response = "";
		String recId="";
		List<Ftp_License_Pre_Allocation_Mst_Tmp> list = new ArrayList<>();

	    int authorizedCount = 0;
	    if (userModel != null) {
	    	
	    
	    	List<Long> idList = userModel.getId();
	    	for (Long idElt : idList) {
	    	
		    	
	    	    SecureDeployRegiMstTemp exiMakerDtls = securityDeployTempRepo.findById(idElt).orElse(null);
	    	    if (exiMakerDtls != null && exiMakerDtls.getAuthStatus().equals("N")) {
	                        List<SecureDeployRegiMst> exiAuthorList = securityDeployRepo.findAll();
	                        for (SecureDeployRegiMst authorElt : exiAuthorList) {
	                            if (exiMakerDtls.getAgentName() != null && authorElt.getAgentName() != null
	                                    && authorElt.getAgentName().equals(exiMakerDtls.getAgentName())) {
	                                return "exists";
	                            }
	                        }
	    	    
	                        SecureDeployRegiMst authorEntryObj = new SecureDeployRegiMst();
	                        authorEntryObj.setAgentName(exiMakerDtls.getAgentName());
	                        authorEntryObj.setAgentIp(exiMakerDtls.getAgentIp());
	                        authorEntryObj.setAgentPort(exiMakerDtls.getAgentPort());
	                        authorEntryObj.setHostName(exiMakerDtls.getHostName());
	                        authorEntryObj.setClientName(exiMakerDtls.getClientName());
	                        authorEntryObj.setClientMailId(exiMakerDtls.getClientMailId());
	                        authorEntryObj.setClientMobileNumber(exiMakerDtls.getClientMobileNumber());
	                        authorEntryObj.setRmName(exiMakerDtls.getRmName());
	                        authorEntryObj.setRmMailId(exiMakerDtls.getRmMailId());
	                        authorEntryObj.setRmMobileNumber(exiMakerDtls.getRmMobileNumber());
	                        authorEntryObj.setMakerCd(exiMakerDtls.getMakerCd());
	                        authorEntryObj.setMakerDt(exiMakerDtls.getMakerDt());
	                        authorEntryObj.setAuthStatus("A");
	                        authorEntryObj.setClientName1(exiMakerDtls.getClientName1());
	                        authorEntryObj.setClientMailId1(exiMakerDtls.getClientMailId1());
	                        
	                        authorEntryObj.setClientMobileNumber1(exiMakerDtls.getClientMobileNumber1());
	                        authorEntryObj.setRmName1(exiMakerDtls.getRmName1());
	                        authorEntryObj.setRmMailId1(exiMakerDtls.getRmMailId1());
	                        authorEntryObj.setRmMobileNumber1(exiMakerDtls.getRmMobileNumber1());
	                        authorEntryObj.setClientStatus(exiMakerDtls.getClientStatus());
	                        authorEntryObj.setRmStatus(exiMakerDtls.getRmStatus());
	                        authorEntryObj.setLastChangeId(exiMakerDtls.getLastChangeId());
	                        authorEntryObj.setAuthorCd(userModel.getUserId());
	                        authorEntryObj.setAuthorDt(new Date());
	                        authorEntryObj.setClientPriIdSatus(exiMakerDtls.getClientPriIdSatus());
	                        authorEntryObj.setRmPriIdSatus(exiMakerDtls.getRmPriIdSatus());
	                        authorEntryObj.setClientSecIdSatus(exiMakerDtls.getClientSecIdSatus());
	                        authorEntryObj.setRmSecIdSatus(exiMakerDtls.getRmSecIdSatus());
	                        securityDeployRepo.save(authorEntryObj);
	                        authorizedCount++;
	                        log.info("Successfully authorized with author ID=" + authorEntryObj.getSecureDeployId());
	                        securityDeployTempRepo.deleteById(exiMakerDtls.getSecureDeployTempId());
	                    }
	        
	             else {
	            	 //List<SecureDeployRegiMstTemp> SecureDeployRegi = new ArrayList<>();
	            	 if (exiMakerDtls.getAuthStatus() != null && exiMakerDtls.getAuthStatus().equals("M")) {
	            		    String idEltString = String.valueOf(idElt);
	            		    String authStatus = exiMakerDtls.getAuthStatus();
	            		   
	            		    List<SecureDeployRegiMstTemp> allocationMstTmp = securityDeployTempRepo.findByRecIdAndAuthStatus(idEltString, authStatus);
	            		    
	            		    if (!allocationMstTmp.isEmpty()) { // Ensure that the list is not empty before processing
	            		        for (SecureDeployRegiMstTemp allocationMstTmpObj : allocationMstTmp) {
	            		          
	            		       
	    	                        String clientName=allocationMstTmpObj.getClientName();
	    	                        String clientMailId=allocationMstTmpObj.getClientMailId();
	    	                        String  clientMobileNumber=allocationMstTmpObj.getClientMobileNumber();
	    	                        String rmName=allocationMstTmpObj.getRmName();
	    	                        String rmMailId=allocationMstTmpObj.getRmMailId();
	    	                        String rmMobileNumber=allocationMstTmpObj.getRmMobileNumber();
	    	                        String makerCd=allocationMstTmpObj.getMakerCd();
	    	                        Date makerDt = allocationMstTmpObj.getMakerDt();
	    	                        String clientName1=allocationMstTmpObj.getClientName1();
	    	                        String clientMailId1=allocationMstTmpObj.getClientMailId1();
	    	                        Long id= (long)allocationMstTmpObj.getRecId();                 
	    	                        String clientMobileNumber1=exiMakerDtls.getClientMobileNumber1();
	    	                        String rmName1=exiMakerDtls.getRmName1();
	    	                        String rmMailId1=exiMakerDtls.getRmMailId1();
	    	                        
	    	                        
	    	                        String rmMobileNumber1 = exiMakerDtls.getRmMobileNumber1();
	    	                        Integer clientStatus = exiMakerDtls.getClientStatus();
	    	                        Integer rmStatus= exiMakerDtls.getRmStatus() ;
	    	                        Integer lastChangeId = exiMakerDtls.getLastChangeId();
	    	                        String authorCd= userModel.getUserId();
	    	                        Date authorDt=new Date();
	    	                        String clientPriIdSatus= exiMakerDtls.getClientPriIdSatus();
	    	                        String rmPriIdSatus= exiMakerDtls.getRmPriIdSatus();
	    	                        String clientSecIdSatus = exiMakerDtls.getClientSecIdSatus();
	    	                        String rmSecIdSatus= exiMakerDtls.getRmSecIdSatus() ;
	            		            
	            		            
	    	                       securityDeployRepo.updateSecureDeployRegiMst(clientName ,clientMailId,clientMobileNumber,
	    	                        		rmName,rmMailId,rmMobileNumber,makerCd,makerDt,clientName1,clientMailId1,clientMobileNumber1,rmName1,
	    	                        		rmMailId1,rmMobileNumber1,clientStatus,rmStatus,lastChangeId,authorCd,authorDt,clientPriIdSatus,rmPriIdSatus,
	    	                        		clientSecIdSatus,rmSecIdSatus,id);
	    	                      
	    	                       securityDeployTempRepo.deleteById(idElt);
	    	                       
	    	                       authorizedCount++;
	    	                       
	            		        }
	            		    }
	            	 }
	             }
	        if (authorizedCount > 0) {
	            return "" + authorizedCount + " Record(s) Authorized Successfully";
	        } else {
	            return "";
	        }
	            	 }
	    }
	            		    
	    return "fail";
	}

	// Author-Reject
	@Transactional
	public String rejectSecureDeployMakerEntry(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's rejectSecureDeployMakerEntry method :");
		 int rejectCount = 0;
		if (userModel != null) {
			List<Long> idList = userModel.getId();
			for (Long id : idList) {
				SecureDeployRegiMstTemp exiMakerDtls = securityDeployTempRepo.findById(id).orElse(null);
				if (exiMakerDtls != null) {
					securityDeployTempRepo.deleteById(exiMakerDtls.getSecureDeployTempId());
					log.info("Successfully rejected with maker ID=" + exiMakerDtls.getSecureDeployTempId());
				}
				rejectCount++;
				return ""+rejectCount+" Record(s) Successfully rejected";
				
			}
		}
		return "fail";
	}

	// Download Agent Pkg
	public Object getAgentPkgDownload(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's getAgentPkgDownload method :");
		byte[] byteArray = null;
		ByteArrayResource zipFile = null;
		if (userModel != null) {
			String os = userModel.getOs();
			String type = userModel.getType();
			String version = userModel.getVersion();
			if (type != null && type.equals("ACTIVE")) {
				type = "Y";
			} else if (type != null && type.equals("PASSIVE")) {
				type = "N";
			}

			List<Ftp_Agent_Rls_Version_Dtl> agentDetailsByAgentVersion = ftpAgentRlsVersionDtlRepo
					.getAgentDetailsByAgentVersion(version);
			if (agentDetailsByAgentVersion.isEmpty()) {
				return new String("version-not-exists");
			}

			String fileDetails = "";
			List<Object[]> ftpAgentRlsVersionDtls = new ArrayList<>();
			if (version != null && type != null) {
				ftpAgentRlsVersionDtls = ftpAgentRlsVersionDtlRepo.getFtpAgentRlsVersionDtlsForDownloadPkg(version,
						type, os);
			}

			if (!ftpAgentRlsVersionDtls.isEmpty()) {
				for (Object[] obj : ftpAgentRlsVersionDtls) {
					fileDetails = obj[0] + "~" + obj[1] + "~" + obj[2];
				}
			}
			File fileToDownload = null;
			String selFileName = "";
			double contentLength = 0;
			String folderName = "";
			double range = 0;

			try {
				if (!"".equals(fileDetails) && fileDetails.contains("~")) {
					String[] fetchDownloadDetailsArray = fileDetails.split("~");
					if (!fetchDownloadDetailsArray[0].equalsIgnoreCase("null")) {
						contentLength = Double.parseDouble(fetchDownloadDetailsArray[0].toString());
					}
					if (fetchDownloadDetailsArray[1] != null) {
						selFileName = fetchDownloadDetailsArray[1];
					}
					if (fetchDownloadDetailsArray[2] != null) {
						folderName = fetchDownloadDetailsArray[2];
					}
					log.info("fileName=" + selFileName + ", path=" + folderName);
					fileToDownload = new File(folderName + "/" + selFileName);

					/* byteArray= createZipFile(fileToDownload.getAbsolutePath()); */

					FileInputStream fileInputStream = new FileInputStream(fileToDownload);
					contentLength = fileToDownload.length();
					if (range > contentLength) {
						log.warn("Starting point of file is greater than actual file size");
					} else {
						ServletOutputStream servletOutputStream = httpServletResponse.getOutputStream();
						byteArray = new byte[409600];
						if (range > 0) {
							double skippedData = fileInputStream.skip((long) range);
							log.info(skippedData + " skipped.");
						}
						int readBytes = 0;
						while ((readBytes = fileInputStream.read(byteArray, 0, 409600)) != -1) {
							servletOutputStream.write(byteArray, 0, readBytes);
						}
						fileInputStream.close();
						servletOutputStream.flush();
						zipFile = getZipFile(byteArray, selFileName);
					}
				}
			} catch (FileNotFoundException e) {
				log.info("Exception : Inside SecureDeployRegiService's getAgentPkgDownload: ", e);
			} catch (IOException e) {
				log.info("Exception : Inside SecureDeployRegiService's getAgentPkgDownload: ", e);
			} catch (Exception ex) {
				log.info("Exception : Inside SecureDeployRegiService's getAgentPkgDownload: ", ex.getMessage());
			}
		}
		return zipFile;
	}

	public ByteArrayResource getZipFile(byte[] inputArray, String fileName) throws Exception {
		try (ByteArrayInputStream bis = new ByteArrayInputStream(inputArray);
				ByteArrayOutputStream bos = new ByteArrayOutputStream();
				ZipOutputStream zos = new ZipOutputStream(bos)) {
			ZipEntry zipEntry = new ZipEntry(fileName);
			zos.putNextEntry(zipEntry);
			byte[] buffer = new byte[1024];
			int bytesRead = 0;
			while ((bytesRead = bis.read(buffer)) != 1) {
				zos.write(buffer, 0, bytesRead);
			}
			zos.closeEntry();
			zos.finish();
			byte[] zipContent = bos.toByteArray();
			return new ByteArrayResource(zipContent);
		}
	}

	// send OTP
	@Transactional
	public List<Object> sendOtp(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's sendOtp method :");
		Long secureDeployId = 0l;
		if (userModel != null) {
			int clientOtp = generateOtp();
			int bankOtp = generateOtp();
			String agentName = userModel.getAgentName();
			String agentIp = userModel.getAgentIp();
			String agentPort = userModel.getAgentPort();
			String clientMailId = null;
			String rmMailId = null;

			try {
				if (agentPort != null) {
					List<SecureDeployRegiMst> exiAuthorDtlsListByPortNo = securityDeployRepo
							.findByAgentPortContaining(agentPort);
					if (exiAuthorDtlsListByPortNo.isEmpty()) {
						log.info("Failed to send otp, due to given port is not found.");
						return Arrays.asList(secureDeployId, "port-not-exists");
					}
				}
				if (agentName != null && agentIp != null && agentPort != null) {
					List<SecureDeployRegiMst> exiAuthorDtlsList = securityDeployRepo
							.findByAgentNameAndAgentIpAndAgentPort(agentName, agentIp, agentPort);
					if (exiAuthorDtlsList.isEmpty()) {
						log.info("Failed to send otp, due to user is not authorized.");
						return Arrays.asList(secureDeployId, "not-exists");
					} else {
						for (SecureDeployRegiMst masterElt : exiAuthorDtlsList) {
							if (masterElt.getClientPriIdSatus() != null
									&& masterElt.getClientPriIdSatus().equals("Y")) {
								clientMailId = masterElt.getClientMailId();
							} else if (masterElt.getClientSecIdSatus() != null
									&& masterElt.getClientSecIdSatus().equals("Y")) {
								clientMailId = masterElt.getClientMailId1();
							}
							if (masterElt.getRmPriIdSatus() != null && masterElt.getRmPriIdSatus().equals("Y")) {
								rmMailId = masterElt.getRmMailId();
							} else if (masterElt.getRmSecIdSatus() != null && masterElt.getRmSecIdSatus().equals("Y")) {
								rmMailId = masterElt.getRmMailId1();
							}
							secureDeployId = masterElt.getSecureDeployId() == null ? 0l : masterElt.getSecureDeployId();
						}
						log.info("clientMailId=" + clientMailId + ", rmMailId=" + rmMailId);
						if (sendMail(clientOtp, clientMailId) && sendMail(bankOtp, rmMailId)) {
							if (secureDeployId != 0) {
								SecureDeployRegiMst masterObj = securityDeployRepo.findById(secureDeployId)
										.orElse(null);
								if (masterObj != null) {
									String encryptedClientOtp = Utils.aes256Encrypt(String.valueOf(clientOtp));
									String encryptedBankOtp = Utils.aes256Encrypt(String.valueOf(bankOtp));
									masterObj.setClientOtp(encryptedClientOtp);
									masterObj.setRmOtp(encryptedBankOtp);
									securityDeployRepo.save(masterObj);
									log.info("OTP's saved and sent successfully.");
									return Arrays.asList(secureDeployId, "success");
								}
							}
						}
					}
				}
			} catch (Exception ex) {
				log.info("Exception occured inside SecureDeployRegiService's sendOtp method : " + ex);
			}

		}
		return Arrays.asList(secureDeployId, "fail");
	}

	// OTP verification
	@Transactional
	public String verifyOtpStatus(SecureDeployRegiModel userModel) {
		log.info("Inside SecureDeployRegiService's verifyOtpStatus method :");
		if (userModel != null) {
			String bankOtp = userModel.getBankOtp();
			String clientOtp = userModel.getClientOtp();
			Long secureDeployTempId = userModel.getSecureDeployTempId();
			try {
				if (secureDeployTempId != null && secureDeployTempId != 0) {
					SecureDeployRegiMst masterObj = securityDeployRepo.findById(secureDeployTempId).orElse(null);
					if (masterObj != null) {
						String exiClientOtp = masterObj.getClientOtp();
						String exiRmOtp = masterObj.getRmOtp();
						if (exiClientOtp != null && exiRmOtp != null) {
							String decryptedClientOtp = Utils.aes256Decrypt(exiClientOtp);
							String decryptedRmOtp = Utils.aes256Decrypt(exiRmOtp);
							if (clientOtp != null && decryptedClientOtp != null && clientOtp.equals(decryptedClientOtp)
									&& bankOtp != null && decryptedRmOtp != null && bankOtp.equals(decryptedRmOtp)) {
								masterObj.setOtpDeploymentVerificationStatus("Y");
								securityDeployRepo.save(masterObj);
								log.info("otp verified successfully.");
								return "success";
							}
						}

					}

				}
			} catch (Exception ex) {
				log.info("Exception occured inside SecureDeployRegiService's verifyOtpStatus method : " + ex);
			}
		}
		return "fail";
	}

	// download managementConsole zipFile
	public ByteArrayResource getManagementConsoleFile() {
		log.info("Inside SecureDeployRegiService's getManagementConsoleFile method :");
		byte[] byteArray = new byte[0];
		ByteArrayResource zipFile = null;
		try {
			String zipFilePath = env.getProperty("management_console_filePath");
			if (zipFilePath != null && !zipFilePath.equals("")) {
				String fileName = zipFilePath.substring(zipFilePath.lastIndexOf("/"), zipFilePath.length());
				FileInputStream fileInputStream = new FileInputStream(zipFilePath);
				ServletOutputStream servletOutputStream = httpServletResponse.getOutputStream();
				byteArray = new byte[409600];
				int readBytes = 0;
				while ((readBytes = fileInputStream.read(byteArray, 0, 409600)) != -1) {
					servletOutputStream.write(byteArray, 0, readBytes);
				}
				fileInputStream.close();
				servletOutputStream.flush();
				zipFile = getZipFile(byteArray, fileName);
			}
		} catch (FileNotFoundException e) {
			log.info("Exception : Inside SecureDeployRegiService's getManagementConsoleFile: ", e);
		} catch (IOException e) {
			log.info("Exception : Inside SecureDeployRegiService's getManagementConsoleFile: ", e);
		} catch (Exception ex) {
			log.info("Exception : Inside SecureDeployRegiService's getManagementConsoleFile: ", ex.getMessage());
		}

		return zipFile;
	}

}
