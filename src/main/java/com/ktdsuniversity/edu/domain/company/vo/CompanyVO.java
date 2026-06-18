package com.ktdsuniversity.edu.domain.company.vo;

public class CompanyVO {
    private String companyNumber;
    private String companyName;
    private String companyRepresentativeName;
    private String envCompanyIndustry;
    private String createDate;

    public String getCompanyNumber() {
        return companyNumber;
    }

    public void setCompanyNumber(String companyNumber) {
        this.companyNumber = companyNumber;
    }

    public String getCompanyName() {
        return companyName;
    }

    public void setCompanyName(String companyName) {
        this.companyName = companyName;
    }

    public String getCompanyRepresentativeName() {
        return companyRepresentativeName;
    }

    public void setCompanyRepresentativeName(String companyRepresentativeName) {
        this.companyRepresentativeName = companyRepresentativeName;
    }

    public String getEnvCompanyIndustry() {
        return envCompanyIndustry;
    }

    public void setEnvCompanyIndustry(String envCompanyIndustry) {
        this.envCompanyIndustry = envCompanyIndustry;
    }

    public String getCreateDate() {
        return createDate;
    }

    public void setCreateDate(String createDate) {
        this.createDate = createDate;
    }
}
