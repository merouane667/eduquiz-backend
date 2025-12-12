package com.eduquiz.dto;

public class RatingSummaryResponse {
    private Double average;
    private Long count;

    public RatingSummaryResponse() {}
    public RatingSummaryResponse(Double average, Long count) {
        this.average = average;
        this.count = count;
    }

    public Double getAverage() { return average; }
    public void setAverage(Double average) { this.average = average; }

    public Long getCount() { return count; }
    public void setCount(Long count) { this.count = count; }
}