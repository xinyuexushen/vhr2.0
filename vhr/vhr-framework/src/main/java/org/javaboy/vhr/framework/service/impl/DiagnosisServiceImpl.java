package org.javaboy.vhr.framework.service.impl;


import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import org.javaboy.vhr.framework.entity.Diagnosis;
import org.javaboy.vhr.framework.entity.DiagnosisReq;
import org.javaboy.vhr.framework.entity.RespBean;
import org.javaboy.vhr.framework.entity.RespPageBean;
import org.javaboy.vhr.framework.mapper.DiagnosisMapper;
import org.javaboy.vhr.framework.service.IDiagnosisService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DiagnosisServiceImpl extends ServiceImpl<DiagnosisMapper, Diagnosis> implements IDiagnosisService {

    @Autowired
    DiagnosisMapper diagnosisMapper;

    @Override
    public RespPageBean queryDiagnosisList(DiagnosisReq diagnosisReq) {
        long total = diagnosisMapper.queryDiagnosisCount(diagnosisReq);
        List<Diagnosis> diagnosisList = new ArrayList<>();
        if (total > 0) {
            diagnosisList = diagnosisMapper.queryDiagnosisList(diagnosisReq);
        }
        /*Diagnosis diagnosisReqObject = new Diagnosis();
        diagnosisReqObject.setRecordNo("100003");
        diagnosisReqObject.setPatientName("王某某" + total);
        diagnosisReqObject.setPatientSex("W");
        diagnosisReqObject.setPatientAge("28");
        diagnosisReqObject.setStatus("intal");
        diagnosisReqObject.setRecordType("MR");
        diagnosisReqObject.setReportReviewer("陈主任");
        diagnosisReqObject.setReportReviewerNo("R001");
        diagnosisReqObject.setReportWriter("李医生");
        diagnosisReqObject.setReportWriterNo("D002");
        diagnosisMapper.insert(diagnosisReqObject);*/

        return new RespPageBean(total, diagnosisList);
    }

    @Override
    public RespBean addDiagnosis(Diagnosis diagnosis) {
        int count = diagnosisMapper.insert(diagnosis);
        return count == 1 ? RespBean.ok("添加成功") : RespBean.error("添加失败");
    }
}
