import request from "@/utils/request.js";

export function loadAllDiagnosis(data) {
    return request({
        url: '/api/diag/list',
        method: 'post',
        data: data
    })
}

export function addDiagnosis(data) {
    return request({
        url: '/api/diag/add-diagnosis',
        method: 'post',
        data: data
    })
}
