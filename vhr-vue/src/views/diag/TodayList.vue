<template>
  <div>
    <el-tabs v-model="activeName">
      <el-tab-pane label="今日任务" name="positionMana">
        <today-diag-list></today-diag-list>
      </el-tab-pane>
    </el-tabs>
  </div>
</template>

<script setup>

import {reactive, toRefs} from "vue";
import TodayDiagList from "@/components/diagnosis/TodayDiagList.vue";


const data = reactive({
  activeName: 'positionMana'
})

const {activeName} = toRefs(data);

</script>

<style scoped>

</style>
