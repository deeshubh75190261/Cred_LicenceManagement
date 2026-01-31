package com.credentek.fantailp.entity;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

@Entity
@Table(name = "JWT_TOKEN")
@SequenceGenerator(name = "token_id_seq", sequenceName = "token_id_seq", allocationSize = 1)
public class JwtToken {
	@Id
	@Column(name="ID")
//	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id ;
	
	@Column(name="USER_NAME")
	private String user_Name ;
 
	@Column(name="TOKEN")
	private String token ;

	@Column(name="ACTIVE_FLAG")
	private String active_Flag ;
	
	@Column(name="TOKEN_ID")
	private String token_Id;
	
	@Column(name="ISSUER")
	private String issure;
	

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getUser_Name() {
		return user_Name;
	}

	public void setUser_Name(String user_Name) {
		this.user_Name = user_Name;
	}

	public String getToken() {
		return token;
	}

	public void setToken(String token) {
		this.token = token;
	}

	public String getActive_Flag() {
		return active_Flag;
	}

	public void setActive_Flag(String active_Flag) {
		this.active_Flag = active_Flag;
	}

	public String getToken_Id() {
		return token_Id;
	}

	public void setToken_Id(String token_Id) {
		this.token_Id = token_Id;
	}

	public String getIssure() {
		return issure;
	}

	public void setIssure(String issure) {
		this.issure = issure;
	}
	
//	@Column(name="ISSUEDAT")
//	private java.util.Date ISSUEDAT;
}
	