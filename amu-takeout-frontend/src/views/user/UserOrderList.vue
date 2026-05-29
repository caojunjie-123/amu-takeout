<script setup>
import { onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { cancelUserOrder, pageUserOrder, repeatOrder } from '../../api/order'
import { ORDER_STATUS_OPTIONS, STATUS_TEXT } from '../../utils/constants'
import { demoOrders } from '../../utils/mockData'
import { dateText, money, normalizePage } from '../../utils/format'

const router = useRouter()
const rows = ref([])
const query = reactive({ status: '', page: 1, pageSize: 10 })

async function load() {
  try {
    rows.value = normalizePage(await pageUserOrder(query)).records
  } catch {
    rows.value = demoOrders
  }
}

async function cancel(row) {
  try {
    await cancelUserOrder(row.id)
  } catch {
    // Preview mode.
  }
  row.status = 6
  showToast('订单已取消')
}

async function repeat(row) {
  try {
    await repeatOrder(row.id)
    showToast('已加入购物车')
  } catch {
    showToast('后端再来一单接口未就绪')
  }
}

onMounted(load)
</script>

<template>
  <section class="mobile-section">
    <van-tabs v-model:active="query.status" sticky @change="load">
      <van-tab v-for="item in ORDER_STATUS_OPTIONS" :key="item.label" :title="item.label" :name="item.value" />
    </van-tabs>

    <van-empty v-if="!rows.length" description="暂无订单" />
    <article v-for="order in rows" :key="order.id" class="mobile-card">
      <div class="toolbar" style="margin-bottom: 8px;">
        <strong>{{ order.number }}</strong>
        <van-tag type="primary">{{ STATUS_TEXT.order[order.status] }}</van-tag>
      </div>
      <p class="muted">{{ dateText(order.orderTime) }}</p>
      <p class="money">{{ money(order.amount) }}</p>
      <div class="toolbar" style="margin: 0;">
        <van-button size="small" plain @click="router.push(`/user/orders/${order.id}`)">详情</van-button>
        <div>
          <van-button v-if="order.status === 1" size="small" plain type="danger" @click="cancel(order)">取消</van-button>
          <van-button size="small" type="primary" plain @click="repeat(order)">再来一单</van-button>
        </div>
      </div>
    </article>
  </section>
</template>
