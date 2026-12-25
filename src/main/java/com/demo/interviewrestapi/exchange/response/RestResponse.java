package com.demo.interviewrestapi.exchange.response;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@RequiredArgsConstructor
public class RestResponse<T> {
    protected final T data;
    protected long currentPage;
    protected long pageSize;
    protected long totalPages;
}
