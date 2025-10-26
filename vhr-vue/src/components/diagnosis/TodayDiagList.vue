<template>
  <div>
    <div>
      <el-button type="primary" @click="handleAdd">
        添加登记记录
        <el-icon class="el-icon--right">
          <Plus/>
        </el-icon>
      </el-button>
    </div>
    <div style="margin-top: 10px">
      <el-table :data="diagnosisData" border stripe style="width: 100%">
        <el-table-column prop="id" label="编号" width="100"/>
        <el-table-column prop="recordNo" label="登记编号" width="150"/>
        <el-table-column prop="recordType" label="登记类型" width="100"/>
        <el-table-column prop="patientName" label="患者名称" width="100"/>
        <el-table-column prop="createDate" label="登记时间" width="180"/>
        <el-table-column prop="reportWriter" label="写报告医生" width="180"/>
        <el-table-column prop="reportReviewer" label="审报告医生" width="180"/>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button size="small" @click="handleEdit(scope.$index, scope.row)"
            >编辑
            </el-button
            >
            <el-button
                size="small"
                type="danger"
                @click="handleDelete(scope.$index, scope.row)"
            >删除
            </el-button
            >
          </template>
        </el-table-column>
      </el-table>
      <div style="display: flex;justify-content: flex-end">
        <el-pagination background
                       @change="diagnosisChange"
                       :page-sizes="[5,10,20,30,50,100]"
                       layout="sizes,prev, pager, next, jumper, ->, total" :total="total"/>
      </div>
    </div>
    <el-dialog
        v-model="dialogVisible"
        title="登记详情"
        width="60%"
    >
      <div>
        <el-form :model="updatePos" label-width="100px">
          <div class="form-columns">
            <div class="form-left">
              <el-form-item label="登记编号：">
                <el-input v-model="updatePos.recordNo" placeholder="请输入登记编号"/>
              </el-form-item>
              
              <el-form-item label="登记类型：">
                <el-select v-model="updatePos.recordType" placeholder="请选择登记类型" style="width: 100%">
                  <el-option label="CT" value="CT"/>
                  <el-option label="MR" value="MR"/>
                </el-select>
              </el-form-item>
              
              <el-form-item label="患者姓名：">
                <el-input v-model="updatePos.patientName" placeholder="请输入患者姓名"/>
              </el-form-item>
            </div>
            
            <div class="form-right">
              <el-form-item label="患者年龄：">
                <el-input v-model="updatePos.patientAge" placeholder="请输入患者年龄"/>
              </el-form-item>
              
              <el-form-item label="患者性别：">
                <el-select v-model="updatePos.patientSex" placeholder="请选择患者性别" style="width: 100%">
                  <el-option label="男" value="M"/>
                  <el-option label="女" value="W"/>
                </el-select>
              </el-form-item>
              
              <el-form-item label="状态：">
                <el-input v-model="updatePos.status" placeholder="请输入状态"/>
              </el-form-item>
            </div>
          </div>
          
          <!-- 医生信息单独一行 -->
          <div class="doctor-info-row">
            <el-form-item label="写报告医生：">
              <el-select v-model="updatePos.reportWriterNo" placeholder="请选择写报告医生" style="width: 100%">
                <el-option 
                  v-for="doctor in reportWriters" 
                  :key="doctor.reportWriterNo"
                  :label="doctor.reportWriter" 
                  :value="doctor.reportWriterNo"
                />
              </el-select>
            </el-form-item>
            
            <el-form-item label="报告审核人：">
              <el-select v-model="updatePos.reportReviewerNo" placeholder="请选择报告审核人" style="width: 100%">
                <el-option 
                  v-for="reviewer in reportReviewers" 
                  :key="reviewer.reportReviewerNo"
                  :label="reviewer.reportReviewer" 
                  :value="reviewer.reportReviewerNo"
                />
              </el-select>
            </el-form-item>
          </div>
        </el-form>
      </div>
      <template #footer>
        <span class="dialog-footer">
          <el-button @click="dialogVisible = false">取消</el-button>
          <el-button type="primary" @click="handleUpdate()">
            确认
          </el-button>
        </span>
      </template>
    </el-dialog>
  </div>
</template>

<script setup>
import {reactive, toRefs, onMounted} from "vue";
import {
  updatePosition,
  getPositionById,
  addPosition,
  deletePositionById
} from "@/api/system/position.js";
import {loadAllDiagnosis, addDiagnosis} from "@/api/diagnosis/diagnosis.js";
import {Plus} from '@element-plus/icons-vue'
import {ElMessage, ElMessageBox} from "element-plus";

const data = reactive({
  diagnosisData: [],
  total: 0,
  page: 1,
  size: 10,
  optionType: 'add',
  dialogVisible: false,
  updatePos: {
    recordNo: '',
    recordType: '',
    patientName: '',
    patientAge: '',
    patientSex: '',
    reportWriterNo: '',
    reportReviewerNo: '',
    reportWriter: '',
    reportReviewer: '',
    status: ''
  },
  queryPos: {
    recordNo: null,
    recordType: null,
    patientName: null,
    status: null
  },
  addPos: {name: ''},
  // 写报告医生桩数据
  reportWriters: [
    { reportWriter: '徐迎', reportWriterNo: '100009' },
    { reportWriter: '张医生', reportWriterNo: 'D001' },
    { reportWriter: '李医生', reportWriterNo: 'D002' },
    { reportWriter: '王医生', reportWriterNo: 'D003' },
    { reportWriter: '赵医生', reportWriterNo: 'D004' }
  ],
  // 报告审核人桩数据
  reportReviewers: [
    { reportReviewer: '梁老师', reportReviewerNo: '100001' },
    { reportReviewer: '陈主任', reportReviewerNo: 'R001' },
    { reportReviewer: '刘主任', reportReviewerNo: 'R002' },
    { reportReviewer: '杨主任', reportReviewerNo: 'R003' }
  ]
})

const {diagnosisData, total, page, size, updatePos, queryPos, dialogVisible, addPos, reportWriters, reportReviewers} = toRefs(data);

function handleAdd() {
  data.optionType = 'add';
  dialogVisible.value = true;
  
}

function handleEdit(index, row) {
  data.optionType === 'update'
  dialogVisible.value = true;
  // 深拷贝数据，避免直接修改原数据
  updatePos.value = {...row};
}

function handleUpdate() {
  const selectedWriter = reportWriters.value.find(doctor => doctor.reportWriterNo === data.updatePos.reportWriterNo);
  const selectedReviewer = reportReviewers.value.find(reviewer => reviewer.reportReviewerNo === data.updatePos.reportReviewerNo);

  if (selectedWriter) {
    data.updatePos.reportWriter = selectedWriter.reportWriter;
  }
  if (selectedReviewer) {
    data.updatePos.reportReviewer = selectedReviewer.reportReviewer;
  }

  if(data.optionType === 'add'){
    addDiagnosis(data.updatePos).then(res => {
      diagnosisList();
      dialogVisible.value = false;
    })
  } else if(data.optionType === 'update') {

  }
  

  // 重置表单数据
  data.updatePos = {
    recordNo: null,
    recordType: null,
    patientName: null,
    patientAge: null,
    patientSex: null,
    reportWriterNo: null,
    reportReviewerNo: null,
    reportWriter: null,
    reportReviewer: null,
    status: null
  };
}

function diagnosisChange(newPage, newSize) {
  data.page = newPage;
  data.size = newSize;
  diagnosisList();
}

function diagnosisList() {
  data.queryPos.page = data.page;
  data.queryPos.size = data.size;

  loadAllDiagnosis(data.queryPos).then(res => {
    diagnosisData.value = res.data;
    total.value = res.total;
  }).catch(error => {
    ElMessage.error('加载数据失败');
  });
}

function handleDelete(index, row) {
  ElMessageBox.confirm(
      '此操作将删除【' + row.patientName + '】的登记记录，是否继续?',
      'Warning',
      {
        confirmButtonText: '确定',
        cancelButtonText: '取消',
        type: 'warning',
      }
  )
      .then(() => {
        // TODO 删除接口待补充

      })
      .catch(() => {
        ElMessage({
          type: 'info',
          message: '取消删除',
        })
      })
}

onMounted(() => {
  diagnosisList();
});
</script>

<style scoped>
.form-columns {
  display: flex;
  gap: 30px;
  margin-bottom: 10px;
}

.form-left,
.form-right {
  flex: 1;
}

.doctor-info-row {
  display: flex;
  gap: 30px;
  border-top: 1px solid #e8e8e8;
  padding-top: 18px;
  margin-top: 10px;
}

.doctor-info-row .el-form-item {
  flex: 1;
  margin-bottom: 0;
}

.el-form-item {
  margin-bottom: 18px;
}

:deep(.el-form-item__label) {
  font-weight: normal;
}

:deep(.el-input) {
  width: 100%;
}

:deep(.el-select) {
  width: 100%;
}
</style>