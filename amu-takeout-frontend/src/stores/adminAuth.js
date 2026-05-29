import { defineStore } from 'pinia'
import { loginEmployee, logoutEmployee } from '../api/employee'

export const useAdminAuthStore = defineStore('adminAuth', {
  state: () => ({
    token: localStorage.getItem('admin_token') || '',
    employee: JSON.parse(localStorage.getItem('admin_employee') || 'null')
  }),
  getters: {
    isLoggedIn: (state) => Boolean(state.token)
  },
  actions: {
    async login(form) {
      const data = await loginEmployee(form)
      this.token = data.token
      this.employee = data
      localStorage.setItem('admin_token', data.token)
      localStorage.setItem('admin_employee', JSON.stringify(data))
      return data
    },
    async logout() {
      try {
        await logoutEmployee()
      } catch {
        // Token cleanup should still happen when the backend is not ready.
      }
      this.token = ''
      this.employee = null
      localStorage.removeItem('admin_token')
      localStorage.removeItem('admin_employee')
    }
  }
})
