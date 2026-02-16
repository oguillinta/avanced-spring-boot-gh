package com.iogui.apps.loans.evaluation.application.common.pagination;


import com.iogui.apps.loans.evaluation.domain.vo.SortDirection;

public class PagedRequest {
    private final int pageNumber;
    private final int pageSize;
    private final String sortBy;
    private final SortDirection sortDirection;

    public PagedRequest(int pageNumber, int pageSize) {
        this(pageNumber, pageSize, null, SortDirection.ASC);
    }

    public PagedRequest(int pageNumber, int pageSize, String sortBy, SortDirection sortDirection) {
        if (pageNumber < 0) {
            throw new IllegalArgumentException("Page number must be >= 0");
        }
        if (pageSize < 1 || pageSize > 100) {
            throw new IllegalArgumentException("Page size must be between 1 and 100");
        }

        this.pageNumber = pageNumber - 1;
        this.pageSize = pageSize;
        this.sortBy = sortBy;
        this.sortDirection = sortDirection;
    }

    // Getters
    public int getPageNumber() { return pageNumber; }
    public int getPageSize() { return pageSize; }
    public String getSortBy() { return sortBy; }
    public SortDirection getSortDirection() { return sortDirection; }

    public int getOffset() {
        return pageNumber * pageSize;
    }
}

