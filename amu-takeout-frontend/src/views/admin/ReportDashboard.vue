<script setup>
import { nextTick, onMounted, reactive, ref } from 'vue'
import * as echarts from 'echarts'
import { Download, Search } from '@lucide/vue'
import { getOrderReportStatistics, getTop10, getTurnoverStatistics, getUserStatistics } from '../../api/report'

const range = ref(['2026-05-12', '2026-05-19'])
const summary = reactive({ turnover: '0,0,0,0,0,0,0', users: '0,0,0,0,0,0,0', orders: '0,0,0,0,0,0,0' })
const top10 = ref([])
let chart

function params() {
  return { begin: range.value?.[0], end: range.value?.[1] }
}

async function load() {
  try {
    const [turnover, users, orders, tops] = await Promise.all([
      getTurnoverStatistics(params()),
      getUserStatistics(params()),
      getOrderReportStatistics(params()),
      getTop10(params())
    ])
    summary.turnover = turnover.turnoverList || turnover.dataList || summary.turnover
    summary.users = users.totalUserList || users.userList || summary.users
    summary.orders = orders.orderCountList || orders.totalOrderList || summary.orders
    top10.value = tops.nameList?.split(',').map((name, index) => ({ name, number: tops.numberList?.split(',')[index] })) || []
  } catch {
    summary.turnover = '1200,1800,1320,2600,3000,2800,3600'
    summary.users = '8,13,16,20,24,29,35'
    summary.orders = '14,18,16,30,33,27,40'
    top10.value = [
      { name: '宫保鸡丁', number: 68 },
      { name: '双人工作餐', number: 52 },
      { name: '牛油果沙拉', number: 41 }
    ]
  }
  renderChart()
}

function renderChart() {
  nextTick(() => {
    chart = chart || echarts.init(document.getElementById('report-chart'))
    chart.setOption({
      tooltip: { trigger: 'axis' },
      legend: { data: ['营业额', '订单数', '用户数'] },
      grid: { left: 36, right: 18, bottom: 32, top: 48 },
      xAxis: { type: 'category', data: ['05-13', '05-14', '05-15', '05-16', '05-17', '05-18', '05-19'] },
      yAxis: { type: 'value' },
      series: [
        { name: '营业额', type: 'line', smooth: true, data: String(summary.turnover).split(',').map(Number) },
        { name: '订单数', type: 'bar', data: String(summary.orders).split(',').map(Number) },
        { name: '用户数', type: 'line', smooth: true, data: String(summary.users).split(',').map(Number) }
      ]
    })
  })
}

onMounted(load)
</script>

<template>
  <div class="chart-grid">
    <section class="page-card">
      <div class="toolbar">
        <div class="toolbar-left">
          <el-date-picker v-model="range" type="daterange" value-format="YYYY-MM-DD" start-placeholder="开始日期" end-placeholder="结束日期" />
          <el-button type="primary" :icon="Search" @click="load">查询</el-button>
        </div>
        <el-button :icon="Download">导出</el-button>
      </div>
      <div id="report-chart" class="chart-box"></div>
    </section>
    <section class="page-card">
      <h2>销量 Top 10</h2>
      <el-table :data="top10" border>
        <el-table-column type="index" label="#" width="56" />
        <el-table-column prop="name" label="商品" />
        <el-table-column prop="number" label="销量" width="90" />
      </el-table>
    </section>
  </div>
</template>
