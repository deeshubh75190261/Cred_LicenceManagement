package com.credentek.fantailp.entity;

import java.util.Date;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name="COM_PARAMETER_MST") 
public class ParameterMst {
	
	@Id
	@Column(name="WEEKLY_OFF")
	private int weekly_off;
	
	@Column(name="CURRENTDATE")
	private Date currentDate;
	
	@Column(name="PASSEXPCNT")
	private Integer passExpCnt;
	
	@Column(name="WRNDAYS")
	private Integer wrnDays;
	
	@Column(name="INVALIDLOGCNT")
	private Integer invalidLogCnt;
	
	@Column(name="KILLSESSIONALLOWEDFLAG")
	private String sessionFlag ;
	
	@Column(name="MAKEAUTHFLG")
	private String makeAutFlg;
	
	@Column(name="EOD_IN_PROGRESS")
	private String eod_progress;
	
	@Column(name="BOD_IN_PROGRESS")
	private String bod_progress;
	
	@Column(name="MANUAL_EOD_IN_PROGRESS")
	private String manual_eod_progress;
	
	@Column(name="MC_STATUS")
	private String mc_status;
	
	@Column(name="MAKERID")
	private String makerId;
	
	@Column(name="MAKER_DT")
	private Date makerDt;
	
	@Column(name="AUTHID")
	private String authId;
	
	@Column(name="AUTHOR_DT")
	private Date auther_dt;
	
	public int getWeekly_off() {
		return weekly_off;
	}
	public void setWeekly_off(int weekly_off) {
		this.weekly_off = weekly_off;
	}
	public Date getCurrentDate() {
		return currentDate;
	}
	public void setCurrentDate(Date currentDate) {
		this.currentDate = currentDate;
	}
	
	public Integer getPassExpCnt() {
		return passExpCnt;
	}
	public void setPassExpCnt(Integer passExpCnt) {
		this.passExpCnt = passExpCnt;
	}
	public Integer getWrnDays() {
		return wrnDays;
	}
	public void setWrnDays(Integer wrnDays) {
		this.wrnDays = wrnDays;
	}
	public Integer getInvalidLogCnt() {
		return invalidLogCnt;
	}
	public void setInvalidLogCnt(Integer invalidLogCnt) {
		this.invalidLogCnt = invalidLogCnt;
	}
	public String getSessionFlag() {
		return sessionFlag;
	}
	public void setSessionFlag(String sessionFlag) {
		this.sessionFlag = sessionFlag;
	}
	public String getMakeAutFlg() {
		return makeAutFlg;
	}
	public void setMakeAutFlg(String makeAutFlg) {
		this.makeAutFlg = makeAutFlg;
	}
	
	public String getBod_progress() {
		return bod_progress;
	}
	public void setBod_progress(String bod_progress) {
		this.bod_progress = bod_progress;
	}
	public String getManual_eod_progress() {
		return manual_eod_progress;
	}
	public void setManual_eod_progress(String manual_eod_progress) {
		this.manual_eod_progress = manual_eod_progress;
	}
	public String getMc_status() {
		return mc_status;
	}
	public void setMc_status(String mc_status) {
		this.mc_status = mc_status;
	}
	public String getMakerId() {
		return makerId;
	}
	public String getEod_progress() {
		return eod_progress;
	}
	public void setEod_progress(String eod_progress) {
		this.eod_progress = eod_progress;
	}
	public void setMakerId(String makerId) {
		this.makerId = makerId;
	}
	public Date getMakerDt() {
		return makerDt;
	}
	public void setMakerDt(Date makerDt) {
		this.makerDt = makerDt;
	}
	public String getAuthId() {
		return authId;
	}
	public void setAuthId(String authId) {
		this.authId = authId;
	}
	
	public Date getAuther_dt() {
		return auther_dt;
	}
	public void setAuther_dt(Date auther_dt) {
		this.auther_dt = auther_dt;
	}
	
}