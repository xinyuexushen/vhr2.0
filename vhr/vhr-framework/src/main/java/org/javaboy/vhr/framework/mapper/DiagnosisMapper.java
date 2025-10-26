package org.javaboy.vhr.framework.mapper;

import com.baomidou.mybatisplus.core.mapper.BaseMapper;
import org.javaboy.vhr.framework.entity.Diagnosis;
import org.javaboy.vhr.framework.entity.DiagnosisReq;

import java.util.List;

public interface DiagnosisMapper extends BaseMapper<Diagnosis> {

    List<Diagnosis> queryDiagnosisList(DiagnosisReq diagnosisReq);

    Integer queryDiagnosisCount(DiagnosisReq diagnosisReq);

    int insert(Diagnosis diagnosis);
}
