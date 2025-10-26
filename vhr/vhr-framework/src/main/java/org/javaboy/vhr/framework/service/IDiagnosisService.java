package org.javaboy.vhr.framework.service;

import com.baomidou.mybatisplus.extension.service.IService;
import org.javaboy.vhr.framework.entity.Diagnosis;
import org.javaboy.vhr.framework.entity.DiagnosisReq;
import org.javaboy.vhr.framework.entity.RespBean;
import org.javaboy.vhr.framework.entity.RespPageBean;

public interface IDiagnosisService  extends IService<Diagnosis> {

    RespPageBean queryDiagnosisList(DiagnosisReq diagnosisReq);

    RespBean addDiagnosis(Diagnosis diagnosis);
}
