package org.javaboy.vhr.controller.diagnosis;

import org.javaboy.vhr.framework.entity.Diagnosis;
import org.javaboy.vhr.framework.entity.DiagnosisReq;
import org.javaboy.vhr.framework.entity.RespBean;
import org.javaboy.vhr.framework.entity.RespPageBean;
import org.javaboy.vhr.framework.service.IDiagnosisService;
import org.javaboy.vhr.framework.service.IMenuService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

/**
 * @author：江南一点雨
 * @site：http://www.javaboy.org
 * @微信公众号：江南一点雨
 * @github：https://github.com/lenve
 * @gitee：https://gitee.com/lenve
 */
@RestController
public class DiagnosisController {

    @Autowired
    IDiagnosisService diagnosisService;

    @PostMapping("/diag/list")
    public RespPageBean queryDiagnosisList(@RequestBody DiagnosisReq diagnosisReq) {
        return diagnosisService.queryDiagnosisList(diagnosisReq);
    }

    @PostMapping("/diag/add-diagnosis")
    public RespBean addDiagnosis(@RequestBody Diagnosis diagnosis) {
        return diagnosisService.addDiagnosis(diagnosis);
    }
}
