import { defineStore } from 'pinia'
import { getAdminShopStatus, getUserShopStatus, setAdminShopStatus } from '../api/shop'

export const useShopStore = defineStore('shop', {
  state: () => ({
    status: Number(localStorage.getItem('shop_status') || 1)
  }),
  actions: {
    async fetchStatus(source = 'admin') {
      try {
        const data = source === 'admin' ? await getAdminShopStatus() : await getUserShopStatus()
        this.status = Number(data ?? 1)
        localStorage.setItem('shop_status', String(this.status))
      } catch {
        this.status = Number(localStorage.getItem('shop_status') || 1)
      }
    },
    async updateStatus(status) {
      await setAdminShopStatus(status)
      this.status = Number(status)
      localStorage.setItem('shop_status', String(status))
    }
  }
})
