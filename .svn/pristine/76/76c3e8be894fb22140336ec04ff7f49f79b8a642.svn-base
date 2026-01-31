package com.credentek.fantailp.dao;

import java.util.Date;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.entity.SecureDeployRegiMst;


@Repository
public interface SecureDeployRegiMstRepository extends JpaRepository<SecureDeployRegiMst, Long>{
	
	List<SecureDeployRegiMst> findByAgentNameContainingIgnoreCase(String agentName);
	
	List<SecureDeployRegiMst> findByAgentIpContaining(String agentIp);
	
	List<SecureDeployRegiMst> findByAgentPortContaining(String agentPort);
	
	List<SecureDeployRegiMst> findByAgentNameAndAgentIp(String agentName,String agentIp);
	
	List<SecureDeployRegiMst> findByAgentNameAndAgentPort(String agentName,String agentPort);
	
	List<SecureDeployRegiMst> findByAgentIpAndAgentPort(String agentIp,String agentPort);
	
	List<SecureDeployRegiMst> findByAgentNameAndAgentIpAndAgentPort(String agentName,String agentIp,String agentPort);

	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName")
//	@Query(nativeQuery =true,value ="SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID WHERE t.REC_ID IS NULL AND m.MAKER_CD !=:userName;")
//	public List<SecureDeployRegiMst> fetchAuhorDtlsByUserIdForMakerSearch(@Param("userName") String userName);
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName")
	public List<SecureDeployRegiMst> fetchAuthorDetailsByUserIdForMakerSearch(@Param("userName") String userName);

	
	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_NAME=:agentName AND AGENT_IP=:agentIp AND AGENT_PORT=:agentPort")AUTH_STATUS
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_NAME LIKE '%' || :agentName || '%' AND m.AGENT_IP LIKE '%' || :agentIp || '%' AND m.AGENT_PORT LIKE '%' || :agentPort || '%' AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' ")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndAuthStatusForMakerSearch(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort,@Param("authStatus") String authStatus);
	
	//List<SecureDeployRegiMst> findByMakerCdNotAndAgentNameContainingIgnoreCase(String userName,String agentName);
	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD!=:userName AND AGENT_NAME=:agentName")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_NAME LIKE '%' || :agentName || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentNameForMakerSearch(@Param("userName") String userName, @Param("agentName") String agentName);
	
	
	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_IP=:agentIp")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentIpForMakerSearch(@Param("userName") String userName, @Param("agentIp") String agentIp);
	
	
	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_PORT=:agentPort")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentPortForMakerSearch(@Param("userName") String userName, @Param("agentPort") String agentPort);

	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_NAME=:agentName AND AGENT_IP=:agentIp")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_NAME LIKE '%' || :agentName || '%' AND m.AGENT_IP  LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentNameAndAgentIpForMakerSearch(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentIp") String agentIp);
	
	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_NAME=:agentName AND AGENT_PORT=:agentPort")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_NAME LIKE '%' || :agentName || '%' AND m.AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentNameAndAgentPortForMakerSearch(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentPort") String agentPort);

	//@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE Author_CD=:userName AND AGENT_IP=:agentIp AND AGENT_PORT=:agentPort")
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_NAME=:agentName AND m.AGENT_PORT LIKE '%' || :agentPort || '%' AND m.AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentIpAndAgentPortForMakerSearch(@Param("userName") String userName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE AGENT_NAME =:agentName AND ID !=:idString")
	public List<SecureDeployRegiMst> findByAgentNameAndSecureDeployTempId(@Param("agentName")String agentName,@Param("idString") String idString);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST WHERE HOST_NAME =:hostName AND AGENT_IP =:agentIp AND AGENT_PORT =:agentPort AND ID !=:stringId")
	List<SecureDeployRegiMst> fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndSecureDeployTempId(@Param("hostName")String hostName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort,@Param("stringId") String stringId);

	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AUTH_STATUS LIKE '%' || :authStatus || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus);

	
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName  AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' AND m.AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusAndAgentPortForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentPort") String agentPort);

	
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName AND m.AGENT_IP LIKE '%' || :agentIp || '%' AND m.AUTH_STATUS LIKE '%' || :authStatus || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAgentIpAndAuthStatusForMakerSearch(@Param("userName") String userName, @Param("agentIp") String agentIp, @Param("authStatus") String authStatus);


	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName  AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' AND m.AGENT_NAME LIKE '%' || :agentName || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusAndAgentNameForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName);

	
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName  AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' AND m.AGENT_NAME LIKE '%' || :agentName || '%' AND m.AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentIpForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName, @Param("agentIp") String agentIp);

	
	
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName  AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' AND m.AGENT_NAME LIKE '%' || :agentName || '%' AND m.AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentPortForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName, @Param("agentPort") String agentPort);

	
	
	@Query(nativeQuery = true, value = "SELECT m.* FROM SECURE_DEPLOY_REGISTRATION_MST m " +
	        "LEFT JOIN SECURE_DEPLOY_REGISTRATION_MST_TMP t ON m.ID = t.REC_ID " +
	        "WHERE t.REC_ID IS NULL AND m.MAKER_CD != :userName  AND m.AUTH_STATUS LIKE '%' || :authStatus || '%' AND m.AGENT_PORT LIKE '%' || :agentPort || '%' AND m.AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMst> fetchAuhorDtlsByAuthStatusAndAgentPortAndAgentIpForMakerSearch(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentPort") String agentPort, @Param("agentIp") String agentIp);

	
	
	
    @Modifying
    @Query(nativeQuery = true, value = "UPDATE SECURE_DEPLOY_REGISTRATION_MST " +
            "SET \n" +
            "    CLIENT_NAME = :clientName, CLIENT_EMAIL_ID = :clientMailId,\n" +
            "    CLIENT_MOBILE_NO = :clientMobileNumber, RM_NAME = :rmName, RM_EMAIL_ID = :rmMailId, RM_MOBILE_NO = :rmMobileNumber, MAKER_CD = :makerCd, MAKER_DT = :formattedDate,\n" +
            "    CLIENT_NAME1 = :clientName1, CLIENT_EMAIL_ID1 = :clientMailId1, CLIENT_MOBILE_NO1 = :clientMobileNumber1, RM_NAME1 = :rmName1, RM_EMAIL_ID1 = :rmMailId1, RM_MOBILE_NO1 = :rmMobileNumber1,\n" +
            "    CLIENT_STATUS = :clientStatus, RM_STATUS = :rmStatus, LAST_CHANGE_ID = :lastChangeId, AUTHOR_CD = :authorCd, AUTHOR_DT = :authorDt,CLIENT_PRI_ID_STATUS = :clientPriIdSatus, RM_PRI_ID_STATUS = :rmPriIdSatus,\n" +
            "    CLIENT_SEC_ID_STATUS = :clientSecIdSatus,RM_SEC_ID_STATUS = :rmSecIdSatus\n" +
            "WHERE ID = :id")
    void updateSecureDeployRegiMst(@Param("clientName") String clientName,
                                   @Param("clientMailId") String clientMailId,
                                   @Param("clientMobileNumber") String clientMobileNumber,
                                   @Param("rmName") String rmName,
                                   @Param("rmMailId") String rmMailId,
                                   @Param("rmMobileNumber") String rmMobileNumber,
                                   @Param("makerCd") String makerCd,
                                   @Param("formattedDate") Date formattedDate,
                                   @Param("clientName1") String clientName1,
                                   @Param("clientMailId1") String clientMailId1,
                                   @Param("clientMobileNumber1") String clientMobileNumber1,
                                   @Param("rmName1") String rmName1,
                                   @Param("rmMailId1") String rmMailId1,
                                   @Param("rmMobileNumber1") String rmMobileNumber1,
                                   @Param("clientStatus") Integer clientStatus,
                                   @Param("rmStatus") Integer rmStatus,
                                   @Param("lastChangeId") Integer lastChangeId,
                                   @Param("authorCd") String authorCd,
                                   @Param("authorDt") Date authorDt,
                                   @Param("clientPriIdSatus") String clientPriIdSatus,
                                   @Param("rmPriIdSatus") String rmPriIdSatus,
                                   @Param("clientSecIdSatus") String clientSecIdSatus,
                                   @Param("rmSecIdSatus") String rmSecIdSatus,
                                   @Param("id") Long id);

	

	

	
	
	

	


}
