<script setup>
import { computed, onMounted, ref } from 'vue'
import { Plus } from '@lucide/vue'
import CartBar from '../../components/user/CartBar.vue'
import { listUserCategory } from '../../api/category'
import { listUserDish } from '../../api/dish'
import { listUserSetmeal, listSetmealDish } from '../../api/setmeal'
import { useCartStore } from '../../stores/cart'
import { useShopStore } from '../../stores/shop'
import { demoCategories, demoDishes, demoSetmeals } from '../../utils/mockData'
import { money } from '../../utils/format'

const shop = useShopStore()
const cart = useCartStore()
const categories = ref([])
const foods = ref([])
const activeCategory = ref(null)
const flavorVisible = ref(false)
const detailVisible = ref(false)
const currentFood = ref(null)
const currentFlavor = ref('')
const setmealDishes = ref([])

const activeFoods = computed(() => foods.value.filter((item) => !activeCategory.value || item.categoryId === activeCategory.value))

async function load() {
  await shop.fetchStatus('user')
  await cart.fetch()
  try {
    categories.value = await listUserCategory({})
  } catch {
    categories.value = demoCategories
  }
  activeCategory.value = categories.value[0]?.id
  await loadFoods()
}

async function loadFoods() {
  try {
    const [dishes, setmeals] = await Promise.all([
      listUserDish({ categoryId: activeCategory.value }),
      listUserSetmeal({ categoryId: activeCategory.value })
    ])
    foods.value = [
      ...(dishes || []).map((item) => ({ ...item, itemType: 'dish' })),
      ...(setmeals || []).map((item) => ({ ...item, itemType: 'setmeal' }))
    ]
  } catch {
    foods.value = [
      ...demoDishes.map((item) => ({ ...item, itemType: 'dish' })),
      ...demoSetmeals.map((item) => ({ ...item, itemType: 'setmeal' }))
    ]
  }
}

function selectCategory(id) {
  activeCategory.value = id
  loadFoods()
}

function add(food) {
  currentFood.value = food
  const firstFlavor = food.itemType === 'dish' ? food.flavors?.[0] : null
  if (firstFlavor) {
    currentFlavor.value = ''
    flavorVisible.value = true
  } else {
    cart.add(food)
  }
}

function confirmFlavor() {
  cart.add(currentFood.value, currentFlavor.value)
  flavorVisible.value = false
}

async function openDetail(food) {
  currentFood.value = food
  setmealDishes.value = []

  if (food.itemType === 'setmeal') {
    try {
      setmealDishes.value = await listSetmealDish(food.id)
    } catch {
      setmealDishes.value = food.setmealDishes || []
    }
  }

  detailVisible.value = true
}

onMounted(load)
</script>

<template>
  <div>
    <section class="shop-hero">
      <p class="eyebrow" style="color: #d7e6ff;">{{ shop.status === 1 ? '营业中' : '打烊中' }}</p>
      <h2>今天吃点好的</h2>
      <p>热菜、轻食、套餐都在这里</p>
    </section>

    <div class="menu-layout">
      <aside class="category-rail">
        <button v-for="item in categories" :key="item.id" :class="{ active: activeCategory === item.id }" @click="selectCategory(item.id)">
          {{ item.name }}
        </button>
      </aside>
      <section class="food-list">
        <article v-for="food in activeFoods" :key="`${food.itemType}-${food.id}`" class="food-card" @click="openDetail(food)">
          <img :src="food.image" alt="" />
          <div>
            <h3>{{ food.name }}</h3>
            <p>{{ food.description || '暂无描述' }}</p>
            <div class="food-card-footer">
              <span class="money">{{ money(food.price) }}</span>
              <van-button round size="small" type="primary" :disabled="shop.status !== 1" @click.stop="add(food)">
                <template #icon><Plus :size="16" /></template>
              </van-button>
            </div>
          </div>
        </article>
      </section>
    </div>

    <CartBar />

    <van-popup v-model:show="flavorVisible" round position="bottom">
      <div class="mobile-section">
        <h3>{{ currentFood?.name }}</h3>
        <van-field v-model="currentFlavor" label="口味" placeholder="例如：微辣" />
        <van-button block round type="primary" @click="confirmFlavor">加入购物车</van-button>
      </div>
    </van-popup>

    <van-popup v-model:show="detailVisible" round position="bottom">
      <div class="mobile-section detail-sheet">
        <img v-if="currentFood?.image" class="detail-image" :src="currentFood.image" alt="" />
        <h3>{{ currentFood?.name }}</h3>
        <p class="detail-desc">{{ currentFood?.description || '暂无描述' }}</p>
        <div class="detail-price">{{ money(currentFood?.price) }}</div>

        <div v-if="currentFood?.itemType === 'setmeal'" class="detail-dishes">
          <h4>套餐菜品</h4>
          <div v-if="setmealDishes.length">
            <div v-for="item in setmealDishes" :key="item.id || item.dishId" class="detail-dish-row">
              <span>{{ item.name }}</span>
              <span>x {{ item.copies || item.number || 1 }}</span>
            </div>
          </div>
          <p v-else class="detail-desc">暂无套餐明细</p>
        </div>

        <van-button block round type="primary" :disabled="shop.status !== 1" @click="add(currentFood)">
          加入购物车
        </van-button>
      </div>
    </van-popup>
  </div>
</template>
