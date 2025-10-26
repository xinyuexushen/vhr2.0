package org.javaboy.vhr.framework.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;
import org.springframework.web.bind.annotation.RequestParam;

import java.io.Serializable;
import java.util.Date;

public class DiagnosisReq {
    private String recordNo;
    private String recordType;
    private String patientName;
    private String patientAge;
    private String patientSex;
    private String reportWriter;
    private String reportWriterNo;
    private String reportReviewer;
    private String reportReviewerNo;
    private String status;
    private Date createDate;

    private Integer page = 1;
    private Integer size = 10;

    private Integer offset;

    public Integer getOffset() {
        if (page == null || size == null) {
            return null;
        }
        return (page - 1) * size;
    }

    // Getter和Setter方法

    public Integer getPage() {
        return page;
    }

    public void setPage(Integer page) {
        this.page = page;
    }

    public Integer getSize() {
        return size;
    }

    public void setSize(Integer size) {
        this.size = size;
    }

    public String getRecordNo() {
        return recordNo;
    }

    public void setRecordNo(String recordNo) {
        this.recordNo = recordNo;
    }

    public String getRecordType() {
        return recordType;
    }

    public void setRecordType(String recordType) {
        this.recordType = recordType;
    }

    public String getPatientName() {
        return patientName;
    }

    public void setPatientName(String patientName) {
        this.patientName = patientName;
    }

    public String getPatientAge() {
        return patientAge;
    }

    public void setPatientAge(String patientAge) {
        this.patientAge = patientAge;
    }

    public String getPatientSex() {
        return patientSex;
    }

    public void setPatientSex(String patientSex) {
        this.patientSex = patientSex;
    }

    public String getReportWriter() {
        return reportWriter;
    }

    public void setReportWriter(String reportWriter) {
        this.reportWriter = reportWriter;
    }

    public String getReportWriterNo() {
        return reportWriterNo;
    }

    public void setReportWriterNo(String reportWriterNo) {
        this.reportWriterNo = reportWriterNo;
    }

    public String getReportReviewer() {
        return reportReviewer;
    }

    public void setReportReviewer(String reportReviewer) {
        this.reportReviewer = reportReviewer;
    }

    public String getReportReviewerNo() {
        return reportReviewerNo;
    }

    public void setReportReviewerNo(String reportReviewerNo) {
        this.reportReviewerNo = reportReviewerNo;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public Date getCreateDate() {
        return createDate;
    }

    public void setCreateDate(Date createDate) {
        this.createDate = createDate;
    }



    @Override
    public String toString() {
        return "Diagnosis{" +
                " recordNo='" + recordNo + '\'' +
                ", recordType='" + recordType + '\'' +
                ", patientName='" + patientName + '\'' +
                ", patientAge='" + patientAge + '\'' +
                ", patientSex='" + patientSex + '\'' +
                ", reportWriter='" + reportWriter + '\'' +
                ", reportWriterNo='" + reportWriterNo + '\'' +
                ", reportReviewer='" + reportReviewer + '\'' +
                ", reportReviewerNo='" + reportReviewerNo + '\'' +
                ", status='" + status + '\'' +
                ", createDate=" + createDate +
                '}';
    }
}
