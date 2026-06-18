package com.ktdsuniversity.edu.domain.user.vo;

import java.time.LocalDateTime;

public class IpVO {

	private String ipIp;
	private int ipLoginFailCount;
	private String ipLoginBlockYn;
	private LocalDateTime ipLoginFailDate;
	private int ipPasswordFindFailCount;
	private String ipPasswordFindBlockYn;
	private LocalDateTime ipPasswordFindFailDate;

	public String getIpIp() {
		return ipIp;
	}

	public void setIpIp(String ipIp) {
		this.ipIp = ipIp;
	}

	public int getIpLoginFailCount() {
		return ipLoginFailCount;
	}

	public void setIpLoginFailCount(int ipLoginFailCount) {
		this.ipLoginFailCount = ipLoginFailCount;
	}

	public String getIpLoginBlockYn() {
		return ipLoginBlockYn;
	}

	public void setIpLoginBlockYn(String ipLoginBlockYn) {
		this.ipLoginBlockYn = ipLoginBlockYn;
	}
	
	public LocalDateTime getIpLoginFailDate() {
		return ipLoginFailDate;
	}

	public void setIpLoginFailDate(LocalDateTime ipLoginFailDate) {
		this.ipLoginFailDate = ipLoginFailDate;
	}

	public int getIpPasswordFindFailCount() {
		return ipPasswordFindFailCount;
	}

	public void setIpPasswordFindFailCount(int ipPasswordFindFailCount) {
		this.ipPasswordFindFailCount = ipPasswordFindFailCount;
	}

	public String getIpPasswordFindBlockYn() {
		return ipPasswordFindBlockYn;
	}

	public void setIpPasswordFindBlockYn(String ipPasswordFindBlockYn) {
		this.ipPasswordFindBlockYn = ipPasswordFindBlockYn;
	}

	public LocalDateTime getIpPasswordFindFailDate() {
		return ipPasswordFindFailDate;
	}

	public void setIpPasswordFindFailDate(LocalDateTime ipPasswordFindFailDate) {
		this.ipPasswordFindFailDate = ipPasswordFindFailDate;
	}
}
