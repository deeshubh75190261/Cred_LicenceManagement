package com.credentek.fantailp.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.EmbeddedId;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;


@Entity
@Table(name = "COM_ROLE_MENU_MAPPING")
public class ComRoleMenuMapping {

	@EmbeddedId
	private ComRoleMenuMappingId id;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "ROLE_ID", referencedColumnName = "ROLE_ID", insertable = false, updatable = false)
	private ComRoleMst role;

	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "MENU_ID", referencedColumnName = "MENU_ID", insertable = false, updatable = false)
	private ComMenuMst menu;

	@Column(name = "MAKER_CD", length = 15)
	private String makerCode;

	@Column(name = "MAKER_DT")
	private Date makerDate;

	@Column(name = "AUTHOR_CD", length = 15)
	private String authorCode;

	@Column(name = "AUTHOR_DT")
	private Date authorDate;

	@Column(name = "ACTIVE_FLAG", insertable = false, updatable = false)
	private String activeFlag;

	public ComRoleMenuMappingId getId() {
		return id;
	}

	public void setId(ComRoleMenuMappingId id) {
		this.id = id;
	}

	public ComRoleMst getRole() {
		return role;
	}

	public void setRole(ComRoleMst role) {
		this.role = role;
	}

	public ComMenuMst getMenu() {
		return menu;
	}

	public void setMenu(ComMenuMst menu) {
		this.menu = menu;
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

	public String getActiveFlag() {
		return activeFlag;
	}

	public void setActiveFlag(String activeFlag) {
		this.activeFlag = activeFlag;
	}

}
