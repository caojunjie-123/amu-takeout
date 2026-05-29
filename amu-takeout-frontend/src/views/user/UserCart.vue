<script setup>
import { onMounted } from 'vue'
import { useRouter } from 'vue-router'
import { Minus, Plus, Trash2 } from '@lucide/vue'
import { useCartStore } from '../../stores/cart'
import { money } from '../../utils/format'

const router = useRouter()
const cart = useCartStore()
onMounted(cart.fetch)
</script>

<template>
  <section class="mobile-section">
    <div class="toolbar">
      <h3>购物车</h3>
      <van-button size="small" plain type="danger" :disabled="!cart.items.length" @click="cart.clean">
        <template #icon><Trash2 :size="14" /></template>
        清空
      </van-button>
    </div>

    <van-empty v-if="!cart.items.length" description="购物车还是空的" />
    <article v-for="item in cart.items" :key="item.key || item.id" class="mobile-card">
      <div style="display: flex; gap: 10px;">
        <img v-if="item.image" :src="item.image" alt="" style="width: 64px; height: 64px; border-radius: 8px; object-fit: cover;" />
        <div style="flex: 1;">
          <strong>{{ item.name }}</strong>
          <p class="muted">{{ item.dishFlavor || '标准' }}</p>
          <div class="toolbar" style="margin: 0;">
            <span class="money">{{ money(item.amount || item.price) }}</span>
            <div>
              <van-button round size="mini" @click="cart.sub(item)"><Minus :size="13" /></van-button>
              <span style="display:inline-block; min-width: 28px; text-align: center;">{{ item.number }}</span>
              <van-button round size="mini" type="primary" @click="cart.add(item, item.dishFlavor)"><Plus :size="13" /></van-button>
            </div>
          </div>
        </div>
      </div>
    </article>

    <div class="mobile-card">
      <div class="toolbar" style="margin: 0;">
        <strong>合计 {{ money(cart.totalAmount) }}</strong>
        <van-button round type="primary" :disabled="!cart.totalCount" @click="router.push('/user/checkout')">去结算</van-button>
      </div>
    </div>
  </section>
</template>
