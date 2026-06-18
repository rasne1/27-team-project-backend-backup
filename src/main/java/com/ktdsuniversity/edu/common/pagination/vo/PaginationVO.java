package com.ktdsuniversity.edu.common.pagination.vo;

public class PaginationVO {
    private int currentPage = 1;
    private int pageSize = 10;
    private int totalCount;
    private int totalPages;
    private int startRow;
    private int startPage;
    private int endPage;
    private boolean hasPrevPage;
    private boolean hasNextPage;

    public int getCurrentPage() {
        return this.currentPage;
    }

    public void setCurrentPage(int currentPage) {
        this.currentPage = currentPage;
    }

    public int getPageSize() {
        return this.pageSize;
    }

    public void setPageSize(int pageSize) {
        this.pageSize = pageSize;
    }

    public int getTotalCount() {
        return this.totalCount;
    }

    public void setTotalCount(int totalCount) {
        this.totalCount = totalCount;
    }

    public int getTotalPages() {
        return this.totalPages;
    }

    public void setTotalPages(int totalPages) {
        this.totalPages = totalPages;
    }

    public int getStartRow() {
        return this.startRow;
    }

    public void setStartRow(int startRow) {
        this.startRow = startRow;
    }

    public int getStartPage() {
        return this.startPage;
    }

    public void setStartPage(int startPage) {
        this.startPage = startPage;
    }

    public int getEndPage() {
        return this.endPage;
    }

    public void setEndPage(int endPage) {
        this.endPage = endPage;
    }

    public boolean isHasPrevPage() {
        return this.hasPrevPage;
    }

    public boolean getHasPrevPage() {
        return this.hasPrevPage;
    }

    public void setHasPrevPage(boolean hasPrevPage) {
        this.hasPrevPage = hasPrevPage;
    }

    public boolean isHasNextPage() {
        return this.hasNextPage;
    }

    public boolean getHasNextPage() {
        return this.hasNextPage;
    }

    public void setHasNextPage(boolean hasNextPage) {
        this.hasNextPage = hasNextPage;
    }

    public void computePagination(int totalCount) {
        this.totalCount = totalCount;
        this.currentPage = Math.max(this.currentPage, 1);
        this.pageSize = this.pageSize <= 0 ? 10 : this.pageSize;
        this.totalPages = (int) Math.ceil((double) totalCount / this.pageSize);

        if (this.totalPages > 0 && this.currentPage > this.totalPages) {
            this.currentPage = this.totalPages;
        }

        this.startRow = (this.currentPage - 1) * this.pageSize;
        this.startPage = this.totalPages == 0 ? 0 : ((this.currentPage - 1) / 10) * 10 + 1;
        this.endPage = Math.min(this.startPage + 9, this.totalPages);
        this.hasPrevPage = this.currentPage > 1;
        this.hasNextPage = this.currentPage < this.totalPages;
    }
}
