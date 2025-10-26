package org.javaboy.vhr.framework.entity;

import com.baomidou.mybatisplus.annotation.IdType;
import com.baomidou.mybatisplus.annotation.TableId;

import java.io.Serializable;
import java.util.Date;

public class Diagnosis  implements Serializable {
    private static final long serialVersionUID = 1L;

    @TableId(value = "id", type = IdType.AUTO)
    private Integer id;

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
    private Date updateDate;

    // Getter和Setter方法
    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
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

    public Date getUpdateDate() {
        return updateDate;
    }

    public void setUpdateDate(Date updateDate) {
        this.updateDate = updateDate;
    }

    @Override
    public String toString() {
        return "Diagnosis{" +
                "id=" + id +
                ", recordNo='" + recordNo + '\'' +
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
                ", updateDate=" + updateDate +
                '}';
    }
}
