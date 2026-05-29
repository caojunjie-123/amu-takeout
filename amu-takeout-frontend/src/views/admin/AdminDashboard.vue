<script setup>
import { onMounted, ref } from 'vue'
import { ElMessage } from 'element-plus'
import { ClipboardList, Clock3, Store, Truck } from '@lucide/vue'
import { getOrderStatistics } from '../../api/order'
import { useShopStore } from '../../stores/shop'

const shop = useShopStore()
const metrics = ref({ toBeConfirmed: 0, confirmed: 0, deliveryInProgress: 0, completed: 0 })

async function load() {
  await shop.fetchStatus('admin')
  try {
    metrics.value = { ...metrics.value, ...(await getOrderStatistics()) }
  } catch {
    metrics.value = { toBeConfirmed: 4, confirmed: 7, deliveryInProgress: 2, completed: 35 }
  }
}

async function changeShopStatus(value) {
  try {
    await shop.updateStatus(value ? 1 : 0)
    ElMessage.success(value ? '店铺已营业' : '店铺已打烊')
  } catch {
    shop.status = value ? 1 : 0
    localStorage.setItem('shop_status', String(shop.status))
    ElMessage.warning('后端营业状态接口未就绪，已保存到本地预览')
  }
}

onMounted(load)
</script>

<template>
  <div>
    <div class="dashboard-grid">
      <article class="metric-card">
        <p class="eyebrow">营业状态</p>
        <el-switch :model-value="shop.status === 1" active-text="营业中" inactive-text="打烊" @change="changeShopStatus" />
        <strong><Store :size="24" /> {{ shop.status === 1 ? '营业中' : '打烊' }}</strong>
      </article>
      <article class="metric-card">
        <p class="eyebrow">待接单</p>
        <strong><Clock3 :size="24" /> {{ metrics.toBeConfirmed || 0 }}</strong>
      </article>
      <article class="metric-card">
        <p class="eyebrow">派送中</p>
        <strong><Truck :size="24" /> {{ metrics.deliveryInProgress || 0 }}</strong>
      </article>
      <article class="metric-card">
        <p class="eyebrow">今日完成</p>
        <strong><ClipboardList :size="24" /> {{ metrics.completed || 0 }}</strong>
      </article>
    </div>

    <section class="page-card">
      <div class="toolbar">
        <div>
          <h2>今日工作</h2>
          <p class="muted">先完成商品维护和订单流转，后续再接入 WebSocket 实时提醒。</p>
        </div>
        <div class="toolbar-right">
          <el-button type="primary" @click="$router.push('/admin/orders')">处理订单</el-button>
          <el-button @click="$router.push('/admin/dishes')">维护菜品</el-button>
        </div>
      </div>
      <el-alert title="前端已按真实接口封装。后端接口未完成时，部分页面会使用本地预览数据保证你能先看界面。" type="info" show-icon :closable="false" />
    </section>
  </div>
</template>
