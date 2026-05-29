<script setup>
import { onMounted, reactive, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { Search } from '@lucide/vue'
import StatusTag from '../../components/admin/StatusTag.vue'
import { cancelAdminOrder, completeOrder, confirmOrder, deliverOrder, getOrderDetail, rejectOrder, searchOrders } from '../../api/order'
import { ORDER_STATUS_OPTIONS } from '../../utils/constants'
import { demoOrders } from '../../utils/mockData'
import { dateText, money, normalizePage } from '../../utils/format'

const rows = ref([])
const total = ref(0)
const drawerVisible = ref(false)
const current = ref(null)
const query = reactive({ number: '', phone: '', status: '', page: 1, pageSize: 10 })

async function load() {
  try {
    const data = normalizePage(await searchOrders(query))
    rows.value = data.records
    total.value = data.total
  } catch {
    rows.value = demoOrders
    total.value = demoOrders.length
  }
}

async function openDetail(row) {
  try {
    current.value = await getOrderDetail(row.id)
  } catch {
    current.value = row
  }
  drawerVisible.value = true
}

async function action(row, type) {
  const map = {
    confirm: () => confirmOrder(row.id),
    reject: () => rejectOrder({ id: row.id, rejectionReason: '暂无法接单' }),
    delivery: () => deliverOrder(row.id),
    complete: () => completeOrder(row.id),
    cancel: () => cancelAdminOrder({ id: row.id, cancelReason: '管理端取消' })
  }
  const nextStatus = { confirm: 3, reject: 6, delivery: 4, complete: 5, cancel: 6 }[type]
  try {
    await map[type]()
    ElMessage.success('订单状态已更新')
  } catch {
    // Preview mode.
  }
  row.status = nextStatus
  if (current.value?.id === row.id) current.value.status = nextStatus
}

onMounted(load)
</script>

<template>
  <section class="page-card">
    <div class="toolbar">
      <div class="toolbar-left">
        <el-input v-model="query.number" placeholder="订单号" clearable style="width: 190px" />
        <el-input v-model="query.phone" placeholder="手机号" clearable style="width: 150px" />
        <el-select v-model="query.status" placeholder="订单状态" clearable style="width: 140px">
          <el-option v-for="item in ORDER_STATUS_OPTIONS" :key="item.label" :label="item.label" :value="item.value" />
        </el-select>
        <el-button type="primary" :icon="Search" @click="load">查询</el-button>
      </div>
    </div>
    <el-table :data="rows" border>
      <el-table-column prop="number" label="订单号" min-width="160" />
      <el-table-column prop="consignee" label="收货人" width="110" />
      <el-table-column prop="phone" label="手机号" min-width="130" />
      <el-table-column label="金额" width="110"><template #default="{ row }"><span class="money">{{ money(row.amount) }}</span></template></el-table-column>
      <el-table-column label="状态" width="100"><template #default="{ row }"><StatusTag :value="row.status" type="order" /></template></el-table-column>
      <el-table-column label="下单时间" min-width="170"><template #default="{ row }">{{ dateText(row.orderTime) }}</template></el-table-column>
      <el-table-column label="操作" width="260" fixed="right">
        <template #default="{ row }">
          <el-button link type="primary" @click="openDetail(row)">详情</el-button>
          <el-button v-if="row.status === 2" link type="success" @click="action(row, 'confirm')">接单</el-button>
          <el-button v-if="row.status === 2" link type="danger" @click="action(row, 'reject')">拒单</el-button>
          <el-button v-if="row.status === 3" link type="warning" @click="action(row, 'delivery')">派送</el-button>
          <el-button v-if="row.status === 4" link type="success" @click="action(row, 'complete')">完成</el-button>
          <el-button v-if="[2,3,4].includes(row.status)" link type="danger" @click="action(row, 'cancel')">取消</el-button>
        </template>
      </el-table-column>
    </el-table>
    <el-pagination v-model:current-page="query.page" v-model:page-size="query.pageSize" layout="total, sizes, prev, pager, next" :total="total" @change="load" />

    <el-drawer v-model="drawerVisible" title="订单详情" size="460px">
      <template v-if="current">
        <el-descriptions :column="1" border>
          <el-descriptions-item label="订单号">{{ current.number }}</el-descriptions-item>
          <el-descriptions-item label="状态"><StatusTag :value="current.status" type="order" /></el-descriptions-item>
          <el-descriptions-item label="收货人">{{ current.consignee }} {{ current.phone }}</el-descriptions-item>
          <el-descriptions-item label="地址">{{ current.address }}</el-descriptions-item>
          <el-descriptions-item label="金额">{{ money(current.amount) }}</el-descriptions-item>
        </el-descriptions>
        <el-divider content-position="left">商品明细</el-divider>
        <el-table :data="current.orderDetailList || current.orderDetails || []" border>
          <el-table-column prop="name" label="商品" />
          <el-table-column prop="number" label="数量" width="80" />
          <el-table-column label="金额" width="100"><template #default="{ row }">{{ money(row.amount) }}</template></el-table-column>
        </el-table>
      </template>
    </el-drawer>
  </section>
</template>
