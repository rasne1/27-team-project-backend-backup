package com.ktdsuniversity.edu.domain.admin.vo.response;

import java.util.List;

public class AdminSearchListResultVO {
    private List<AdminSearchResultVO> AdminList;
    private int SearchCount;

    public List<AdminSearchResultVO> getAdminList() {
        return AdminList;
    }

    public void setAdminList(List<AdminSearchResultVO> adminList) {
        AdminList = adminList;
    }

    public int getSearchCount() {
        return SearchCount;
    }

    public void setSearchCount(int searchCount) {
        SearchCount = searchCount;
    }
}
