<script setup>
import { onMounted, ref } from 'vue'
import { useRoute } from 'vue-router'
import { showToast } from 'vant'
import { getUserOrderDetail, remindOrder } from '../../api/order'
import { STATUS_TEXT } from '../../utils/constants'
import { demoOrders } from '../../utils/mockData'
import { dateText, money } from '../../utils/format'

const route = useRoute()
const order = ref(null)

async function load() {
  try {
    order.value = await getUserOrderDetail(route.params.id)
  } catch {
    order.value = demoOrders.find((item) => String(item.id) === String(route.params.id)) || demoOrders[0]
  }
}

async function remind() {
  try {
    await remindOrder(order.value.id)
    showToast('已催单')
  } catch {
    showToast('后端催单接口未就绪')
  }
}

onMounted(load)
</script>

<template>
  <section v-if="order" class="mobile-section">
    <div class="mobile-card">
      <div class="toolbar" style="margin-bottom: 8px;">
        <strong>{{ STATUS_TEXT.order[order.status] }}</strong>
        <van-button size="small" plain type="primary" @click="remind">催单</van-button>
      </div>
      <p class="muted">订单号：{{ order.number }}</p>
      <p class="muted">下单时间：{{ dateText(order.orderTime) }}</p>
    </div>

    <div class="mobile-card">
      <p class="eyebrow">配送信息</p>
      <strong>{{ order.consignee }} {{ order.phone }}</strong>
      <p class="muted">{{ order.address }}</p>
    </div>

    <div class="mobile-card">
      <p class="eyebrow">商品明细</p>
      <div v-for="item in order.orderDetailList || order.orderDetails || []" :key="item.name" class="toolbar" style="margin-bottom: 8px;">
        <span>{{ item.name }} x {{ item.number }}</span>
        <strong>{{ money(item.amount) }}</strong>
      </div>
      <van-divider />
      <div class="toolbar" style="margin: 0;">
        <strong>实付</strong>
        <strong class="money">{{ money(order.amount) }}</strong>
      </div>
    </div>
  </section>
</template>
