package com.ktdsuniversity.edu.domain.environment.vo;

public class EnvironmentVO {

	private String envId;
	private String envName;
	private String envParentId;
	private String usrCreateId;
	private String envCreateDate;
	private String usrModifyId;
	private String envModifyDate;
	private Integer envOrder;
	private String envLogicName;
	private String envRole;
	private String envHeaderYn;

	public String getEnvId() {
		return envId;
	}

	public void setEnvId(String envId) {
		this.envId = envId;
	}

	public String getEnvName() {
		return envName;
	}

	public void setEnvName(String envName) {
		this.envName = envName;
	}

	public String getEnvParentId() {
		return envParentId;
	}

	public void setEnvParentId(String envParentId) {
		this.envParentId = envParentId;
	}

	public String getUsrCreateId() {
		return this.usrCreateId;
	}

	public void setUsrCreateId(String usrCreateId) {
		this.usrCreateId = usrCreateId;
	}

	public String getUsrModifyId() {
		return this.usrModifyId;
	}

	public void setUsrModifyId(String usrModifyId) {
		this.usrModifyId = usrModifyId;
	}

	public String getEnvCreateDate() {
		return envCreateDate;
	}

	public void setEnvCreateDate(String envCreateDate) {
		this.envCreateDate = envCreateDate;
	}

	public String getEnvModifyDate() {
		return envModifyDate;
	}

	public void setEnvModifyDate(String envModifyDate) {
		this.envModifyDate = envModifyDate;
	}

	public Integer getEnvOrder() {
		return envOrder;
	}

	public void setEnvOrder(Integer envOrder) {
		this.envOrder = envOrder;
	}
	
	public String getEnvLogicName() {
	    return envLogicName;
	}

	public void setEnvLogicName(String envLogicName) {
	    this.envLogicName = envLogicName;
	}

	public String getEnvRole() {
		return envRole;
	}

	public void setEnvRole(String envRole) {
		this.envRole = envRole;
	}

	public String getEnvHeaderYn() {
		return envHeaderYn;
	}

	public void setEnvHeaderYn(String envHeaderYn) {
		this.envHeaderYn = envHeaderYn;
	}
}
