import { defineStore } from 'pinia'
import { addCart, cleanCart, listCart, subCart } from '../api/cart'

export const useCartStore = defineStore('cart', {
  state: () => ({
    items: JSON.parse(localStorage.getItem('cart_items') || '[]')
  }),
  getters: {
    totalCount: (state) => state.items.reduce((sum, item) => sum + Number(item.number || 0), 0),
    totalAmount: (state) => state.items.reduce((sum, item) => sum + Number(item.amount || item.price || 0) * Number(item.number || 0), 0)
  },
  actions: {
    persist() {
      localStorage.setItem('cart_items', JSON.stringify(this.items))
    },
    async fetch() {
      try {
        const data = await listCart()
        this.items = data || []
        this.persist()
      } catch {
        this.items = JSON.parse(localStorage.getItem('cart_items') || '[]')
      }
    },
    async add(product, flavor = '') {
      const isSetmeal = product.itemType === 'setmeal' || Boolean(product.setmealDishes)
      const payload = {
        dishId: isSetmeal ? null : product.id,
        setmealId: isSetmeal ? product.id : null,
        dishFlavor: flavor
      }
      try {
        await addCart(payload)
        await this.fetch()
      } catch {
        const key = `${payload.dishId || ''}-${payload.setmealId || ''}-${flavor}`
        const current = this.items.find((item) => item.key === key)
        if (current) {
          current.number += 1
        } else {
          this.items.push({
            key,
            name: product.name,
            image: product.image,
            amount: product.price,
            price: product.price,
            dishId: payload.dishId,
            setmealId: payload.setmealId,
            dishFlavor: flavor,
            number: 1
          })
        }
        this.persist()
      }
    },
    async sub(item) {
      try {
        await subCart({ dishId: item.dishId, setmealId: item.setmealId, dishFlavor: item.dishFlavor })
        await this.fetch()
      } catch {
        const current = this.items.find((row) => row.key === item.key)
        if (!current) return
        current.number -= 1
        this.items = this.items.filter((row) => row.number > 0)
        this.persist()
      }
    },
    async clean() {
      try {
        await cleanCart()
      } catch {
        // Local cleanup is still useful while the backend is being built.
      }
      this.items = []
      this.persist()
    }
  }
})
