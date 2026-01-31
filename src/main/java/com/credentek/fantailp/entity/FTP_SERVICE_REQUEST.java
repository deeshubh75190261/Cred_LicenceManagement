package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "FTP_SERVICE_REQUEST")
public class FTP_SERVICE_REQUEST 
{
	@Id
	private Integer REQUEST_NO;

	private Integer INSTRUCTION_ID;

	private String SOURCE_MACHINE_IP;

	private String SOURCE_MACHINE_NAME;

	private String SOURCE_FOLDER;

	private String DEST_MACHINE_IP;

	private String DEST_MACHINE_NAME;

	private String DEST_FOLDER;

	private String TRANSFER_OPTION;

	private Date START_DATE;

	private String START_TIME;

	private String SPECIFIC_END_DATE;

	private Date END_DATE;

	private String FREQUENCY_TYPE;

	private Integer FREQUENCY_VALUE;

	private Integer TIMEOUT_PERIOD;

	private String FILE_OPTION;

	private String FILE_OPTION_VALUE;

	private String DEST_FILE_NAME;

	private String INCLUDE_SUB_DIRECTORIES;

	private String FILE_OVERWRITE_FLAG;

	private String MOVE_SOURCE_FILE_FLAG;

	private String MOVE_SOURCE_FILE_PATH;

	private String TRANSFER_ON_HOLIDAY;

	private String INITIAL_RESOURCE_CHECK;

	private Integer MIN_DEST_DISK_SPACE;

	private Integer MIN_NETWORK_BANDWIDTH;

	private String TRANSFER_MODE;

	private String ENCRYPT_DATA;

	private Integer NO_OF_CHUNKS;

	private Integer CHUNK_SIZE;

	private Integer MAX_THREADS;

	private Integer CHUNK_RETRY_COUNT;

	private Integer FILE_RETRY_COUNT;

	private String GENERATE_ALERT;

	private String RESOURCE_CHK_FAIL_ALERT;

	private String RESOURCE_FAIL_ALERT_TO;

	private String FILE_TRANSFER_FAIL_ALERT;

	private String FILE_TRF_FAIL_ALERT_TO;

	private String TRANSFER_TIMEOUT_ALERT;

	private String TRANSFER_TIMEOUT_ALERT_TO;

	private String FILE_TRANSFER_SUCCESS_ALERT;

	private String FILE_TRF_SUCCESS_ALERT_TO;

	private String EMPTY_FILE_TRF_FLAG;

	private Date REQUEST_EXECUTION_TIME;

	private Date PROCESSING_START_TIME;

	private Date PROCESSING_END_TIME;

	private String PROCESSING_STATUS;

	private String EXCEPTION_CD;

	private String EXCEPTION_DESC;

	private String HASH_TOTAL;

	private String BANK_ID;

	private Integer THREAD_ID;

	private String ENCRYPT_FLAG;

	private String MAKER_TIME;

	private Integer FILE_SIZE;

	private Date LAST_UPDATE_TIME;

	private String USER_ID;

	private String FILE_RETRY_FAIL_ALERT;

	private String FILE_RETRY_FAIL_ALERT_TO;

	private Integer FTP_DEST_CAN_ID;

	private String RETRY_IN_PROGRESS;

	private String RETRY_OPTION;

	private Integer ORIGINAL_REQUEST_NO;

	private String SOURCE_FILE_NAME;

	private Integer REQUEST_RETRIED_COUNT;

	private String STAT_IN_PROCESS;

	private String POST_SCRIPT;

	private String PRE_SCRIPT;

	private String PRE_SCRIPT_EXECUTION_STATUS;

	private String PRE_SCRIPT_RESPONSE;

	private Integer STAT_RETRIED_COUNT;

	private String REMARKS;

	private Integer PRTCL_TIMEOUT;

	private String MANAGER_ID;

	private String RESP_FILE_NAME;

	private Integer RESP_FILE_COUNT;

	private Integer RESP_FILE_SIZE;

	private String ENC_AT_REST_PUBLIC_KEY;

	private String ENC_AT_REST_PRIVATE_KEY;

	private String ENC_AT_REST_PASSPHRASE;

	private String ENC_AT_REST_TYPE;

	private String PRESCRIPT_CHECKSUM;

	private String POSTSCRIPT_CHECKSUM;

	private String DECRYPT_AT_REST_FLAG;

	private String ENCRYPT_AT_REST_FLAG;

	private String FILE_ENCRYPT_PATTERN;

	private String SIGN_KEY;

	private String VERIFY_KEY;

	private String ENC_AT_REST_SIGN_FLAG;

	@Column(name = "INCREMENTAL_FLAG", length = 1)
	private String INCREMENTAL_FLAG;

	private String REJECT_FILE_COUNT;

	public Integer getREQUEST_NO() {
		return REQUEST_NO;
	}

	public void setREQUEST_NO(Integer rEQUEST_NO) {
		REQUEST_NO = rEQUEST_NO;
	}

	public Integer getINSTRUCTION_ID() {
		return INSTRUCTION_ID;
	}

	public void setINSTRUCTION_ID(Integer iNSTRUCTION_ID) {
		INSTRUCTION_ID = iNSTRUCTION_ID;
	}

	public String getSOURCE_MACHINE_IP() {
		return SOURCE_MACHINE_IP;
	}

	public void setSOURCE_MACHINE_IP(String sOURCE_MACHINE_IP) {
		SOURCE_MACHINE_IP = sOURCE_MACHINE_IP;
	}

	public String getSOURCE_MACHINE_NAME() {
		return SOURCE_MACHINE_NAME;
	}

	public void setSOURCE_MACHINE_NAME(String sOURCE_MACHINE_NAME) {
		SOURCE_MACHINE_NAME = sOURCE_MACHINE_NAME;
	}

	public String getSOURCE_FOLDER() {
		return SOURCE_FOLDER;
	}

	public void setSOURCE_FOLDER(String sOURCE_FOLDER) {
		SOURCE_FOLDER = sOURCE_FOLDER;
	}

	public String getDEST_MACHINE_IP() {
		return DEST_MACHINE_IP;
	}

	public void setDEST_MACHINE_IP(String dEST_MACHINE_IP) {
		DEST_MACHINE_IP = dEST_MACHINE_IP;
	}

	public String getDEST_MACHINE_NAME() {
		return DEST_MACHINE_NAME;
	}

	public void setDEST_MACHINE_NAME(String dEST_MACHINE_NAME) {
		DEST_MACHINE_NAME = dEST_MACHINE_NAME;
	}

	public String getDEST_FOLDER() {
		return DEST_FOLDER;
	}

	public void setDEST_FOLDER(String dEST_FOLDER) {
		DEST_FOLDER = dEST_FOLDER;
	}

	public String getTRANSFER_OPTION() {
		return TRANSFER_OPTION;
	}

	public void setTRANSFER_OPTION(String tRANSFER_OPTION) {
		TRANSFER_OPTION = tRANSFER_OPTION;
	}

	public Date getSTART_DATE() {
		return START_DATE;
	}

	public void setSTART_DATE(Date sTART_DATE) {
		START_DATE = sTART_DATE;
	}

	public String getSTART_TIME() {
		return START_TIME;
	}

	public void setSTART_TIME(String sTART_TIME) {
		START_TIME = sTART_TIME;
	}

	public String getSPECIFIC_END_DATE() {
		return SPECIFIC_END_DATE;
	}

	public void setSPECIFIC_END_DATE(String sPECIFIC_END_DATE) {
		SPECIFIC_END_DATE = sPECIFIC_END_DATE;
	}

	public Date getEND_DATE() {
		return END_DATE;
	}

	public void setEND_DATE(Date eND_DATE) {
		END_DATE = eND_DATE;
	}

	public String getFREQUENCY_TYPE() {
		return FREQUENCY_TYPE;
	}

	public void setFREQUENCY_TYPE(String fREQUENCY_TYPE) {
		FREQUENCY_TYPE = fREQUENCY_TYPE;
	}

	public Integer getFREQUENCY_VALUE() {
		return FREQUENCY_VALUE;
	}

	public void setFREQUENCY_VALUE(Integer fREQUENCY_VALUE) {
		FREQUENCY_VALUE = fREQUENCY_VALUE;
	}

	public Integer getTIMEOUT_PERIOD() {
		return TIMEOUT_PERIOD;
	}

	public void setTIMEOUT_PERIOD(Integer tIMEOUT_PERIOD) {
		TIMEOUT_PERIOD = tIMEOUT_PERIOD;
	}

	public String getFILE_OPTION() {
		return FILE_OPTION;
	}

	public void setFILE_OPTION(String fILE_OPTION) {
		FILE_OPTION = fILE_OPTION;
	}

	public String getFILE_OPTION_VALUE() {
		return FILE_OPTION_VALUE;
	}

	public void setFILE_OPTION_VALUE(String fILE_OPTION_VALUE) {
		FILE_OPTION_VALUE = fILE_OPTION_VALUE;
	}

	public String getDEST_FILE_NAME() {
		return DEST_FILE_NAME;
	}

	public void setDEST_FILE_NAME(String dEST_FILE_NAME) {
		DEST_FILE_NAME = dEST_FILE_NAME;
	}

	public String getINCLUDE_SUB_DIRECTORIES() {
		return INCLUDE_SUB_DIRECTORIES;
	}

	public void setINCLUDE_SUB_DIRECTORIES(String iNCLUDE_SUB_DIRECTORIES) {
		INCLUDE_SUB_DIRECTORIES = iNCLUDE_SUB_DIRECTORIES;
	}

	public String getFILE_OVERWRITE_FLAG() {
		return FILE_OVERWRITE_FLAG;
	}

	public void setFILE_OVERWRITE_FLAG(String fILE_OVERWRITE_FLAG) {
		FILE_OVERWRITE_FLAG = fILE_OVERWRITE_FLAG;
	}

	public String getMOVE_SOURCE_FILE_FLAG() {
		return MOVE_SOURCE_FILE_FLAG;
	}

	public void setMOVE_SOURCE_FILE_FLAG(String mOVE_SOURCE_FILE_FLAG) {
		MOVE_SOURCE_FILE_FLAG = mOVE_SOURCE_FILE_FLAG;
	}

	public String getMOVE_SOURCE_FILE_PATH() {
		return MOVE_SOURCE_FILE_PATH;
	}

	public void setMOVE_SOURCE_FILE_PATH(String mOVE_SOURCE_FILE_PATH) {
		MOVE_SOURCE_FILE_PATH = mOVE_SOURCE_FILE_PATH;
	}

	public String getTRANSFER_ON_HOLIDAY() {
		return TRANSFER_ON_HOLIDAY;
	}

	public void setTRANSFER_ON_HOLIDAY(String tRANSFER_ON_HOLIDAY) {
		TRANSFER_ON_HOLIDAY = tRANSFER_ON_HOLIDAY;
	}

	public String getINITIAL_RESOURCE_CHECK() {
		return INITIAL_RESOURCE_CHECK;
	}

	public void setINITIAL_RESOURCE_CHECK(String iNITIAL_RESOURCE_CHECK) {
		INITIAL_RESOURCE_CHECK = iNITIAL_RESOURCE_CHECK;
	}

	public Integer getMIN_DEST_DISK_SPACE() {
		return MIN_DEST_DISK_SPACE;
	}

	public void setMIN_DEST_DISK_SPACE(Integer mIN_DEST_DISK_SPACE) {
		MIN_DEST_DISK_SPACE = mIN_DEST_DISK_SPACE;
	}

	public Integer getMIN_NETWORK_BANDWIDTH() {
		return MIN_NETWORK_BANDWIDTH;
	}

	public void setMIN_NETWORK_BANDWIDTH(Integer mIN_NETWORK_BANDWIDTH) {
		MIN_NETWORK_BANDWIDTH = mIN_NETWORK_BANDWIDTH;
	}

	public String getTRANSFER_MODE() {
		return TRANSFER_MODE;
	}

	public void setTRANSFER_MODE(String tRANSFER_MODE) {
		TRANSFER_MODE = tRANSFER_MODE;
	}

	public String getENCRYPT_DATA() {
		return ENCRYPT_DATA;
	}

	public void setENCRYPT_DATA(String eNCRYPT_DATA) {
		ENCRYPT_DATA = eNCRYPT_DATA;
	}

	public Integer getNO_OF_CHUNKS() {
		return NO_OF_CHUNKS;
	}

	public void setNO_OF_CHUNKS(Integer nO_OF_CHUNKS) {
		NO_OF_CHUNKS = nO_OF_CHUNKS;
	}

	public Integer getCHUNK_SIZE() {
		return CHUNK_SIZE;
	}

	public void setCHUNK_SIZE(Integer cHUNK_SIZE) {
		CHUNK_SIZE = cHUNK_SIZE;
	}

	public Integer getMAX_THREADS() {
		return MAX_THREADS;
	}

	public void setMAX_THREADS(Integer mAX_THREADS) {
		MAX_THREADS = mAX_THREADS;
	}

	public Integer getCHUNK_RETRY_COUNT() {
		return CHUNK_RETRY_COUNT;
	}

	public void setCHUNK_RETRY_COUNT(Integer cHUNK_RETRY_COUNT) {
		CHUNK_RETRY_COUNT = cHUNK_RETRY_COUNT;
	}

	public Integer getFILE_RETRY_COUNT() {
		return FILE_RETRY_COUNT;
	}

	public void setFILE_RETRY_COUNT(Integer fILE_RETRY_COUNT) {
		FILE_RETRY_COUNT = fILE_RETRY_COUNT;
	}

	public String getGENERATE_ALERT() {
		return GENERATE_ALERT;
	}

	public void setGENERATE_ALERT(String gENERATE_ALERT) {
		GENERATE_ALERT = gENERATE_ALERT;
	}

	public String getRESOURCE_CHK_FAIL_ALERT() {
		return RESOURCE_CHK_FAIL_ALERT;
	}

	public void setRESOURCE_CHK_FAIL_ALERT(String rESOURCE_CHK_FAIL_ALERT) {
		RESOURCE_CHK_FAIL_ALERT = rESOURCE_CHK_FAIL_ALERT;
	}

	public String getRESOURCE_FAIL_ALERT_TO() {
		return RESOURCE_FAIL_ALERT_TO;
	}

	public void setRESOURCE_FAIL_ALERT_TO(String rESOURCE_FAIL_ALERT_TO) {
		RESOURCE_FAIL_ALERT_TO = rESOURCE_FAIL_ALERT_TO;
	}

	public String getFILE_TRANSFER_FAIL_ALERT() {
		return FILE_TRANSFER_FAIL_ALERT;
	}

	public void setFILE_TRANSFER_FAIL_ALERT(String fILE_TRANSFER_FAIL_ALERT) {
		FILE_TRANSFER_FAIL_ALERT = fILE_TRANSFER_FAIL_ALERT;
	}

	public String getFILE_TRF_FAIL_ALERT_TO() {
		return FILE_TRF_FAIL_ALERT_TO;
	}

	public void setFILE_TRF_FAIL_ALERT_TO(String fILE_TRF_FAIL_ALERT_TO) {
		FILE_TRF_FAIL_ALERT_TO = fILE_TRF_FAIL_ALERT_TO;
	}

	public String getTRANSFER_TIMEOUT_ALERT() {
		return TRANSFER_TIMEOUT_ALERT;
	}

	public void setTRANSFER_TIMEOUT_ALERT(String tRANSFER_TIMEOUT_ALERT) {
		TRANSFER_TIMEOUT_ALERT = tRANSFER_TIMEOUT_ALERT;
	}

	public String getTRANSFER_TIMEOUT_ALERT_TO() {
		return TRANSFER_TIMEOUT_ALERT_TO;
	}

	public void setTRANSFER_TIMEOUT_ALERT_TO(String tRANSFER_TIMEOUT_ALERT_TO) {
		TRANSFER_TIMEOUT_ALERT_TO = tRANSFER_TIMEOUT_ALERT_TO;
	}

	public String getFILE_TRANSFER_SUCCESS_ALERT() {
		return FILE_TRANSFER_SUCCESS_ALERT;
	}

	public void setFILE_TRANSFER_SUCCESS_ALERT(String fILE_TRANSFER_SUCCESS_ALERT) {
		FILE_TRANSFER_SUCCESS_ALERT = fILE_TRANSFER_SUCCESS_ALERT;
	}

	public String getFILE_TRF_SUCCESS_ALERT_TO() {
		return FILE_TRF_SUCCESS_ALERT_TO;
	}

	public void setFILE_TRF_SUCCESS_ALERT_TO(String fILE_TRF_SUCCESS_ALERT_TO) {
		FILE_TRF_SUCCESS_ALERT_TO = fILE_TRF_SUCCESS_ALERT_TO;
	}

	public String getEMPTY_FILE_TRF_FLAG() {
		return EMPTY_FILE_TRF_FLAG;
	}

	public void setEMPTY_FILE_TRF_FLAG(String eMPTY_FILE_TRF_FLAG) {
		EMPTY_FILE_TRF_FLAG = eMPTY_FILE_TRF_FLAG;
	}

	public Date getREQUEST_EXECUTION_TIME() {
		return REQUEST_EXECUTION_TIME;
	}

	public void setREQUEST_EXECUTION_TIME(Date rEQUEST_EXECUTION_TIME) {
		REQUEST_EXECUTION_TIME = rEQUEST_EXECUTION_TIME;
	}

	public Date getPROCESSING_START_TIME() {
		return PROCESSING_START_TIME;
	}

	public void setPROCESSING_START_TIME(Date pROCESSING_START_TIME) {
		PROCESSING_START_TIME = pROCESSING_START_TIME;
	}

	public Date getPROCESSING_END_TIME() {
		return PROCESSING_END_TIME;
	}

	public void setPROCESSING_END_TIME(Date pROCESSING_END_TIME) {
		PROCESSING_END_TIME = pROCESSING_END_TIME;
	}

	public String getPROCESSING_STATUS() {
		return PROCESSING_STATUS;
	}

	public void setPROCESSING_STATUS(String pROCESSING_STATUS) {
		PROCESSING_STATUS = pROCESSING_STATUS;
	}

	public String getEXCEPTION_CD() {
		return EXCEPTION_CD;
	}

	public void setEXCEPTION_CD(String eXCEPTION_CD) {
		EXCEPTION_CD = eXCEPTION_CD;
	}

	public String getEXCEPTION_DESC() {
		return EXCEPTION_DESC;
	}

	public void setEXCEPTION_DESC(String eXCEPTION_DESC) {
		EXCEPTION_DESC = eXCEPTION_DESC;
	}

	public String getHASH_TOTAL() {
		return HASH_TOTAL;
	}

	public void setHASH_TOTAL(String hASH_TOTAL) {
		HASH_TOTAL = hASH_TOTAL;
	}

	public String getBANK_ID() {
		return BANK_ID;
	}

	public void setBANK_ID(String bANK_ID) {
		BANK_ID = bANK_ID;
	}

	public Integer getTHREAD_ID() {
		return THREAD_ID;
	}

	public void setTHREAD_ID(Integer tHREAD_ID) {
		THREAD_ID = tHREAD_ID;
	}

	public String getENCRYPT_FLAG() {
		return ENCRYPT_FLAG;
	}

	public void setENCRYPT_FLAG(String eNCRYPT_FLAG) {
		ENCRYPT_FLAG = eNCRYPT_FLAG;
	}

	public String getMAKER_TIME() {
		return MAKER_TIME;
	}

	public void setMAKER_TIME(String mAKER_TIME) {
		MAKER_TIME = mAKER_TIME;
	}

	public Integer getFILE_SIZE() {
		return FILE_SIZE;
	}

	public void setFILE_SIZE(Integer fILE_SIZE) {
		FILE_SIZE = fILE_SIZE;
	}

	public Date getLAST_UPDATE_TIME() {
		return LAST_UPDATE_TIME;
	}

	public void setLAST_UPDATE_TIME(Date lAST_UPDATE_TIME) {
		LAST_UPDATE_TIME = lAST_UPDATE_TIME;
	}

	public String getUSER_ID() {
		return USER_ID;
	}

	public void setUSER_ID(String uSER_ID) {
		USER_ID = uSER_ID;
	}

	public String getFILE_RETRY_FAIL_ALERT() {
		return FILE_RETRY_FAIL_ALERT;
	}

	public void setFILE_RETRY_FAIL_ALERT(String fILE_RETRY_FAIL_ALERT) {
		FILE_RETRY_FAIL_ALERT = fILE_RETRY_FAIL_ALERT;
	}

	public String getFILE_RETRY_FAIL_ALERT_TO() {
		return FILE_RETRY_FAIL_ALERT_TO;
	}

	public void setFILE_RETRY_FAIL_ALERT_TO(String fILE_RETRY_FAIL_ALERT_TO) {
		FILE_RETRY_FAIL_ALERT_TO = fILE_RETRY_FAIL_ALERT_TO;
	}

	public Integer getFTP_DEST_CAN_ID() {
		return FTP_DEST_CAN_ID;
	}

	public void setFTP_DEST_CAN_ID(Integer fTP_DEST_CAN_ID) {
		FTP_DEST_CAN_ID = fTP_DEST_CAN_ID;
	}

	public String getRETRY_IN_PROGRESS() {
		return RETRY_IN_PROGRESS;
	}

	public void setRETRY_IN_PROGRESS(String rETRY_IN_PROGRESS) {
		RETRY_IN_PROGRESS = rETRY_IN_PROGRESS;
	}

	public String getRETRY_OPTION() {
		return RETRY_OPTION;
	}

	public void setRETRY_OPTION(String rETRY_OPTION) {
		RETRY_OPTION = rETRY_OPTION;
	}

	public Integer getORIGINAL_REQUEST_NO() {
		return ORIGINAL_REQUEST_NO;
	}

	public void setORIGINAL_REQUEST_NO(Integer oRIGINAL_REQUEST_NO) {
		ORIGINAL_REQUEST_NO = oRIGINAL_REQUEST_NO;
	}

	public String getSOURCE_FILE_NAME() {
		return SOURCE_FILE_NAME;
	}

	public void setSOURCE_FILE_NAME(String sOURCE_FILE_NAME) {
		SOURCE_FILE_NAME = sOURCE_FILE_NAME;
	}

	public Integer getREQUEST_RETRIED_COUNT() {
		return REQUEST_RETRIED_COUNT;
	}

	public void setREQUEST_RETRIED_COUNT(Integer rEQUEST_RETRIED_COUNT) {
		REQUEST_RETRIED_COUNT = rEQUEST_RETRIED_COUNT;
	}

	public String getSTAT_IN_PROCESS() {
		return STAT_IN_PROCESS;
	}

	public void setSTAT_IN_PROCESS(String sTAT_IN_PROCESS) {
		STAT_IN_PROCESS = sTAT_IN_PROCESS;
	}

	public String getPOST_SCRIPT() {
		return POST_SCRIPT;
	}

	public void setPOST_SCRIPT(String pOST_SCRIPT) {
		POST_SCRIPT = pOST_SCRIPT;
	}

	public String getPRE_SCRIPT() {
		return PRE_SCRIPT;
	}

	public void setPRE_SCRIPT(String pRE_SCRIPT) {
		PRE_SCRIPT = pRE_SCRIPT;
	}

	public String getPRE_SCRIPT_EXECUTION_STATUS() {
		return PRE_SCRIPT_EXECUTION_STATUS;
	}

	public void setPRE_SCRIPT_EXECUTION_STATUS(String pRE_SCRIPT_EXECUTION_STATUS) {
		PRE_SCRIPT_EXECUTION_STATUS = pRE_SCRIPT_EXECUTION_STATUS;
	}

	public String getPRE_SCRIPT_RESPONSE() {
		return PRE_SCRIPT_RESPONSE;
	}

	public void setPRE_SCRIPT_RESPONSE(String pRE_SCRIPT_RESPONSE) {
		PRE_SCRIPT_RESPONSE = pRE_SCRIPT_RESPONSE;
	}

	public Integer getSTAT_RETRIED_COUNT() {
		return STAT_RETRIED_COUNT;
	}

	public void setSTAT_RETRIED_COUNT(Integer sTAT_RETRIED_COUNT) {
		STAT_RETRIED_COUNT = sTAT_RETRIED_COUNT;
	}

	public String getREMARKS() {
		return REMARKS;
	}

	public void setREMARKS(String rEMARKS) {
		REMARKS = rEMARKS;
	}

	public Integer getPRTCL_TIMEOUT() {
		return PRTCL_TIMEOUT;
	}

	public void setPRTCL_TIMEOUT(Integer pRTCL_TIMEOUT) {
		PRTCL_TIMEOUT = pRTCL_TIMEOUT;
	}

	public String getMANAGER_ID() {
		return MANAGER_ID;
	}

	public void setMANAGER_ID(String mANAGER_ID) {
		MANAGER_ID = mANAGER_ID;
	}

	public String getRESP_FILE_NAME() {
		return RESP_FILE_NAME;
	}

	public void setRESP_FILE_NAME(String rESP_FILE_NAME) {
		RESP_FILE_NAME = rESP_FILE_NAME;
	}

	public Integer getRESP_FILE_COUNT() {
		return RESP_FILE_COUNT;
	}

	public void setRESP_FILE_COUNT(Integer rESP_FILE_COUNT) {
		RESP_FILE_COUNT = rESP_FILE_COUNT;
	}

	public Integer getRESP_FILE_SIZE() {
		return RESP_FILE_SIZE;
	}

	public void setRESP_FILE_SIZE(Integer rESP_FILE_SIZE) {
		RESP_FILE_SIZE = rESP_FILE_SIZE;
	}

	public String getENC_AT_REST_PUBLIC_KEY() {
		return ENC_AT_REST_PUBLIC_KEY;
	}

	public void setENC_AT_REST_PUBLIC_KEY(String eNC_AT_REST_PUBLIC_KEY) {
		ENC_AT_REST_PUBLIC_KEY = eNC_AT_REST_PUBLIC_KEY;
	}

	public String getENC_AT_REST_PRIVATE_KEY() {
		return ENC_AT_REST_PRIVATE_KEY;
	}

	public void setENC_AT_REST_PRIVATE_KEY(String eNC_AT_REST_PRIVATE_KEY) {
		ENC_AT_REST_PRIVATE_KEY = eNC_AT_REST_PRIVATE_KEY;
	}

	public String getENC_AT_REST_PASSPHRASE() {
		return ENC_AT_REST_PASSPHRASE;
	}

	public void setENC_AT_REST_PASSPHRASE(String eNC_AT_REST_PASSPHRASE) {
		ENC_AT_REST_PASSPHRASE = eNC_AT_REST_PASSPHRASE;
	}

	public String getENC_AT_REST_TYPE() {
		return ENC_AT_REST_TYPE;
	}

	public void setENC_AT_REST_TYPE(String eNC_AT_REST_TYPE) {
		ENC_AT_REST_TYPE = eNC_AT_REST_TYPE;
	}

	public String getPRESCRIPT_CHECKSUM() {
		return PRESCRIPT_CHECKSUM;
	}

	public void setPRESCRIPT_CHECKSUM(String pRESCRIPT_CHECKSUM) {
		PRESCRIPT_CHECKSUM = pRESCRIPT_CHECKSUM;
	}

	public String getPOSTSCRIPT_CHECKSUM() {
		return POSTSCRIPT_CHECKSUM;
	}

	public void setPOSTSCRIPT_CHECKSUM(String pOSTSCRIPT_CHECKSUM) {
		POSTSCRIPT_CHECKSUM = pOSTSCRIPT_CHECKSUM;
	}

	public String getDECRYPT_AT_REST_FLAG() {
		return DECRYPT_AT_REST_FLAG;
	}

	public void setDECRYPT_AT_REST_FLAG(String dECRYPT_AT_REST_FLAG) {
		DECRYPT_AT_REST_FLAG = dECRYPT_AT_REST_FLAG;
	}

	public String getENCRYPT_AT_REST_FLAG() {
		return ENCRYPT_AT_REST_FLAG;
	}

	public void setENCRYPT_AT_REST_FLAG(String eNCRYPT_AT_REST_FLAG) {
		ENCRYPT_AT_REST_FLAG = eNCRYPT_AT_REST_FLAG;
	}

	public String getFILE_ENCRYPT_PATTERN() {
		return FILE_ENCRYPT_PATTERN;
	}

	public void setFILE_ENCRYPT_PATTERN(String fILE_ENCRYPT_PATTERN) {
		FILE_ENCRYPT_PATTERN = fILE_ENCRYPT_PATTERN;
	}

	public String getSIGN_KEY() {
		return SIGN_KEY;
	}

	public void setSIGN_KEY(String sIGN_KEY) {
		SIGN_KEY = sIGN_KEY;
	}

	public String getVERIFY_KEY() {
		return VERIFY_KEY;
	}

	public void setVERIFY_KEY(String vERIFY_KEY) {
		VERIFY_KEY = vERIFY_KEY;
	}

	public String getENC_AT_REST_SIGN_FLAG() {
		return ENC_AT_REST_SIGN_FLAG;
	}

	public void setENC_AT_REST_SIGN_FLAG(String eNC_AT_REST_SIGN_FLAG) {
		ENC_AT_REST_SIGN_FLAG = eNC_AT_REST_SIGN_FLAG;
	}

	public String getINCREMENTAL_FLAG() {
		return INCREMENTAL_FLAG;
	}

	public void setINCREMENTAL_FLAG(String iNCREMENTAL_FLAG) {
		INCREMENTAL_FLAG = iNCREMENTAL_FLAG;
	}

	public String getREJECT_FILE_COUNT() {
		return REJECT_FILE_COUNT;
	}

	public void setREJECT_FILE_COUNT(String rEJECT_FILE_COUNT) {
		REJECT_FILE_COUNT = rEJECT_FILE_COUNT;
	}



	
}
