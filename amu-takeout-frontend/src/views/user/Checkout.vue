<script setup>
import { computed, onMounted, reactive, ref } from 'vue'
import { useRouter } from 'vue-router'
import { showToast } from 'vant'
import { submitOrder, payOrder } from '../../api/order'
import { getDefaultAddress } from '../../api/address'
import { useCartStore } from '../../stores/cart'
import { demoAddresses } from '../../utils/mockData'
import { money } from '../../utils/format'

const router = useRouter()
const cart = useCartStore()
const address = ref(null)
const form = reactive({ remark: '', tablewareNumber: 1 })
const amount = computed(() => cart.totalAmount)

async function load() {
  await cart.fetch()
  try {
    address.value = await getDefaultAddress()
  } catch {
    address.value = demoAddresses.find((item) => item.isDefault) || demoAddresses[0]
  }
}

async function submit() {
  if (!cart.totalCount) return showToast('购物车为空')
  if (!address.value) return showToast('请选择地址')
  try {
    const data = await submitOrder({
      addressId: address.value.id,
      payMethod: 1,
      remark: form.remark,
      tablewareNumber: form.tablewareNumber,
      amount: amount.value
    })
    await payOrder({ id: data.id, orderNumber: data.orderNumber || data.number })
    showToast('下单成功')
  } catch {
    showToast('后端订单接口未就绪，已完成前端流程预览')
  }
  await cart.clean()
  router.push('/user/orders')
}

onMounted(load)
</script>

<template>
  <section class="mobile-section">
    <div class="mobile-card" @click="router.push('/user/addresses')">
      <p class="eyebrow">配送地址</p>
      <template v-if="address">
        <strong>{{ address.consignee }} {{ address.phone }}</strong>
        <p class="muted">{{ address.detail }}</p>
      </template>
      <p v-else class="muted">请选择收货地址</p>
    </div>

    <div class="mobile-card">
      <p class="eyebrow">商品明细</p>
      <div v-for="item in cart.items" :key="item.key || item.id" class="toolbar" style="margin-bottom: 8px;">
        <span>{{ item.name }} x {{ item.number }}</span>
        <strong>{{ money((item.amount || item.price) * item.number) }}</strong>
      </div>
    </div>

    <div class="mobile-card">
      <van-field v-model="form.remark" label="备注" placeholder="口味、餐具等要求" />
      <van-stepper v-model="form.tablewareNumber" min="1" integer />
    </div>

    <div class="mobile-card">
      <div class="toolbar" style="margin: 0;">
        <strong>应付 {{ money(amount) }}</strong>
        <van-button round type="primary" @click="submit">提交订单</van-button>
      </div>
    </div>
  </section>
</template>
