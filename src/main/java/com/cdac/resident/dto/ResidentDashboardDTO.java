package com.cdac.resident.dto;

public class ResidentDashboardDTO {

    private String residentName;
    private String flatNumber;
    private long openComplaints;
    private long latestNotices;

    public ResidentDashboardDTO() {
    }

    public ResidentDashboardDTO(String residentName, String flatNumber,
            long openComplaints, long latestNotices) {
        this.residentName = residentName;
        this.flatNumber = flatNumber;
        this.openComplaints = openComplaints;
        this.latestNotices = latestNotices;
    }

    public String getResidentName() {
        return residentName;
    }

    public String getFlatNumber() {
        return flatNumber;
    }

    public long getOpenComplaints() {
        return openComplaints;
    }

    public long getLatestNotices() {
        return latestNotices;
    }
}