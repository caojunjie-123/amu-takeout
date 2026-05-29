<script setup>
import { ShoppingCart } from '@lucide/vue'
import { storeToRefs } from 'pinia'
import { useRouter } from 'vue-router'
import { useCartStore } from '../../stores/cart'
import { money } from '../../utils/format'

const router = useRouter()
const cart = useCartStore()
const { totalAmount, totalCount } = storeToRefs(cart)
</script>

<template>
  <div class="cart-bar">
    <div class="cart-summary" @click="router.push('/user/cart')">
      <div class="cart-icon"><ShoppingCart :size="24" /></div>
      <div>
        <strong>{{ money(totalAmount) }}</strong>
        <span>{{ totalCount }} 件商品</span>
      </div>
    </div>
    <van-button round type="primary" :disabled="!totalCount" @click="router.push('/user/checkout')">去结算</van-button>
  </div>
</template>
