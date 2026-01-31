package com.credentek.fantailp.entity;

import java.time.LocalDateTime;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;


@Entity
@Table(name = "COM_USER_ROLE_MST")
public class ComRoleMst {
	@Id
	@Column(name = "ROLE_ID")
	private Long roleId;

	@Column(name = "ROLE_DESC")
	private String roleDesc;

	@Column(name = "AUTH_STATUS")
	private String authStatus;

	@Column(name = "ACTIVE_FLAG")
	private String activeFlag;

	@Column(name = "LAST_CHANGE_ID")
	private Long lastChangeId;
	
    @Column(name = "MAKER_CD", length = 15)
    private String makerCode;

    @Column(name = "MAKER_DT")
    private Date makerDate;

    @Column(name = "MAKER_CAL_DT")
    private Date makerCalendarDate;

    @Column(name = "AUTHOR_CD", length = 15)
    private String authorCode;

    @Column(name = "AUTHOR_DT")
    private Date authorDate;

    @Column(name = "AUTHOR_CAL_DT")
    private Date authorCalendarDate;

    @Column(name = "TFA_FLG", length = 1)
    private String tfaFlag;

    @Column(name = "OTP_EXPIRATION")
    private LocalDateTime otpExpiration;

   /* @Column(name = "OTP", length = 6)
    private String otp;

    @Column(name = "ID")
    private Long id;

    @Column(name = "LOGIN_ATTEMPTS")
    private Integer loginAttempts;*/


	@OneToMany(mappedBy = "role", fetch = FetchType.LAZY)
	private Set<ComRoleMenuMapping> roleMenuMappings = new HashSet<>();

	public Long getRoleId() {
		return roleId;
	}

	public void setRoleId(Long roleId) {
		this.roleId = roleId;
	}

	public String getRoleDesc() {
		return roleDesc;
	}

	public void setRoleDesc(String roleDesc) {
		this.roleDesc = roleDesc;
	}

	public String getAuthStatus() {
		return authStatus;
	}

	public void setAuthStatus(String authStatus) {
		this.authStatus = authStatus;
	}

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}

	public Long getLastChangeId() {
		return lastChangeId;
	}

	public void setLastChangeId(Long lastChangeId) {
		this.lastChangeId = lastChangeId;
	}
	
	

	public String getMakerCode() {
		return makerCode;
	}

	public void setMakerCode(String makerCode) {
		this.makerCode = makerCode;
	}

	public Date getMakerDate() {
		return makerDate;
	}

	public void setMakerDate(Date makerDate) {
		this.makerDate = makerDate;
	}

	public Date getMakerCalendarDate() {
		return makerCalendarDate;
	}

	public void setMakerCalendarDate(Date makerCalendarDate) {
		this.makerCalendarDate = makerCalendarDate;
	}

	public String getAuthorCode() {
		return authorCode;
	}

	public void setAuthorCode(String authorCode) {
		this.authorCode = authorCode;
	}

	public Date getAuthorDate() {
		return authorDate;
	}

	public void setAuthorDate(Date authorDate) {
		this.authorDate = authorDate;
	}

	public Date getAuthorCalendarDate() {
		return authorCalendarDate;
	}

	public void setAuthorCalendarDate(Date authorCalendarDate) {
		this.authorCalendarDate = authorCalendarDate;
	}

	public String getTfaFlag() {
		return tfaFlag;
	}

	public void setTfaFlag(String tfaFlag) {
		this.tfaFlag = tfaFlag;
	}

	public LocalDateTime getOtpExpiration() {
		return otpExpiration;
	}

	public void setOtpExpiration(LocalDateTime otpExpiration) {
		this.otpExpiration = otpExpiration;
	}

	/*public String getOtp() {
		return otp;
	}

	public void setOtp(String otp) {
		this.otp = otp;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public Integer getLoginAttempts() {
		return loginAttempts;
	}

	public void setLoginAttempts(Integer loginAttempts) {
		this.loginAttempts = loginAttempts;
	}*/

	public Set<ComRoleMenuMapping> getRoleMenuMappings() {
		return roleMenuMappings;
	}

	public void setRoleMenuMappings(Set<ComRoleMenuMapping> roleMenuMappings) {
		this.roleMenuMappings = roleMenuMappings;
	}

}
