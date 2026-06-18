package com.ktdsuniversity.edu.domain.survey.target.vo;

import com.ktdsuniversity.edu.common.pagination.vo.PaginationVO;

public class TargetVO extends PaginationVO{

	private String trgtId;
	private String trgtYn;
	private String svId;
	private String usrId;
	private String usrPkId;

	public String getUsrPkId() {
		return usrPkId;
	}

	public void setUsrPkId(String usrPkId) {
		this.usrPkId = usrPkId;
	}

	public String getTrgtId() {
		return trgtId;
	}

	public void setTrgtId(String trgtId) {
		this.trgtId = trgtId;
	}

	public String getTrgtYn() {
		return trgtYn;
	}

	public void setTrgtYn(String trgtYn) {
		this.trgtYn = trgtYn;
	}

	public String getSvId() {
		return svId;
	}

	public void setSvId(String svId) {
		this.svId = svId;
	}

	public String getUsrId() {
		return usrId;
	}

	public void setUsrId(String usrId) {
		this.usrId = usrId;
	}

}
