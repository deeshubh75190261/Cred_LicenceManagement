package com.credentek.fantailp.dao;
import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.entity.SecureDeployRegiMstTemp;
import com.credentek.fantailp.model.SecureDeployRegiModel;

@Repository
public interface SecureDeployRegiMstTempRepository extends JpaRepository<SecureDeployRegiMstTemp, Long>{

	List<SecureDeployRegiMstTemp> findByAgentNameContainingIgnoreCase(String agentName);
	
	List<SecureDeployRegiMstTemp> findByAgentIpContaining(String agentIp);
	
	List<SecureDeployRegiMstTemp> findByAgentPortContaining(String agentPort);
	
	List<SecureDeployRegiMstTemp> findByAgentNameAndAgentIp(String agentName,String agentIp);
	
	List<SecureDeployRegiMstTemp> findByAgentNameAndAgentPort(String agentName,String agentPort);
	
	List<SecureDeployRegiMstTemp> findByAgentIpAndAgentPort(String agentIp,String agentPort);
	
	List<SecureDeployRegiMstTemp> findByAgentNameAndAgentIpAndAgentPortAndAuthStatus(String agentName,String agentIp,String agentPort,String authStatus);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_NAME LIKE '%' || :agentName || '%' AND AGENT_IP LIKE '%' || :agentIp || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%' AND AUTH_STATUS LIKE '%' || :authStatus || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndAuthStatus(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort, @Param("authStatus") String authStatus);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_NAME LIKE '%' || :agentName || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentName(@Param("userName") String userName, @Param("agentName") String agentName);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentIp(@Param("userName") String userName, @Param("agentIp") String agentIp);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentPort(@Param("userName") String userName, @Param("agentPort") String agentPort);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_NAME LIKE '%' || :agentName || '%' AND AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentNameAndAgentIp(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentIp") String agentIp);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_NAME LIKE '%' || :agentName || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentNameAndAgentPort(@Param("userName") String userName, @Param("agentName") String agentName, @Param("agentPort") String agentPort);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_IP LIKE '%' || :agentIp || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentIpAndAgentPort(@Param("userName") String userName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort);


	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByUserId(@Param("userName") String userName);

	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE Agent_Name = :agentName AND ID !=:stringId")
	public List<SecureDeployRegiMstTemp> findByAgentNameAndSecureDeployTempId(@Param("agentName")String agentName,@Param("stringId") String stringId);
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE Host_Name = :hostName AND Agent_Ip =:agentIp AND Agent_Port =:agentPort AND ID !=:stringId")
	List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentNameAndAgentIpAndAgentPortAndSecureDeployTempId(@Param("hostName")String hostName, @Param("agentIp") String agentIp, @Param("agentPort") String agentPort,@Param("stringId") String stringId);
	
	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE Id = :recId AND AUTH_STATUS = :authStatus")
	List<SecureDeployRegiMstTemp> findByRecIdAndAuthStatus(@Param("recId")String idEltString,@Param("authStatus") String authStatus);

	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatus(@Param("userName") String userName, @Param("authStatus") String authStatus);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatusAndAgentPort(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentPort") String agentPort);

	
	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AGENT_IP LIKE '%' || :agentIp || '%' AND AUTH_STATUS LIKE '%' || :authStatus || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAgentIpAndAuthStatus(@Param("userName") String userName,  @Param("agentIp") String agentPort,@Param("authStatus") String authStatus);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%' AND AGENT_NAME LIKE '%' || :agentName || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatusAndAgentName(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%' AND AGENT_NAME LIKE '%' || :agentName || '%' AND AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentIp(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName, @Param("agentIp") String agentIp);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%' AND AGENT_NAME LIKE '%' || :agentName || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatusAndAgentNameAndAgentPort(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentName") String agentName, @Param("agentPort") String agentPort);

	@Query(nativeQuery=true, value = "SELECT * FROM SECURE_DEPLOY_REGISTRATION_MST_TMP WHERE MAKER_CD!=:userName AND AUTH_STATUS LIKE '%' || :authStatus || '%' AND AGENT_PORT LIKE '%' || :agentPort || '%'AND AGENT_IP LIKE '%' || :agentIp || '%'")
	public List<SecureDeployRegiMstTemp> fetchAuhorDtlsByAuthStatusAndAgentPortAndAgentIp(@Param("userName") String userName, @Param("authStatus") String authStatus, @Param("agentPort") String agentPort, @Param("agentIp") String agentIp);

	
	

	

}
