package com.credentek.fantailp.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.credentek.fantailp.entity.Ftp_Agent_Rls_Version_Dtl;

@Repository
public interface FtpAgentRlsVersionDtlRepository extends JpaRepository<Ftp_Agent_Rls_Version_Dtl, Long> {

	@Query(value = "SELECT a FROM Ftp_Agent_Rls_Version_Dtl a WHERE a.NEW_AGENT_VERSION=:agentVersion")
	public List<Ftp_Agent_Rls_Version_Dtl> getAgentDetailsByAgentVersion(@Param("agentVersion") String agentVersion);

	@Query(value = "SELECT a.FILE_BYTE_SIZE,a.FILE_NAME,a.SOURCE_FILE_PATH FROM Ftp_Agent_Rls_Version_Dtl a WHERE a.NEW_AGENT_VERSION =:NEW_VER AND a.AP_FLAG=:AP_FLAG AND a.OS_TYPE=:OS_TYPE")
	public List<Object[]> getFtpAgentRlsVersionDtlsForDownloadPkg(@Param("NEW_VER") String NEW_VER,
			@Param("AP_FLAG") String AP_FLAG, @Param("OS_TYPE") String OS_TYPE);

}
