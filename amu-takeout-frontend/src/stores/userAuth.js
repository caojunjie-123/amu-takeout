import { defineStore } from 'pinia'
import { loginUser } from '../api/user'

export const useUserAuthStore = defineStore('userAuth', {
  state: () => ({
    token: localStorage.getItem('user_token') || '',
    user: JSON.parse(localStorage.getItem('user_info') || 'null')
  }),
  getters: {
    isLoggedIn: (state) => Boolean(state.token)
  },
  actions: {
    async login(code = `mock-${Date.now()}`) {
      const data = await loginUser({ code })
      this.token = data.token
      this.user = data
      localStorage.setItem('user_token', data.token)
      localStorage.setItem('user_info', JSON.stringify(data))
      return data
    },
    mockLogin() {
      const data = { id: 10, openid: 'mock-openid', token: `mock-user-token-${Date.now()}` }
      this.token = data.token
      this.user = data
      localStorage.setItem('user_token', data.token)
      localStorage.setItem('user_info', JSON.stringify(data))
    },
    logout() {
      this.token = ''
      this.user = null
      localStorage.removeItem('user_token')
      localStorage.removeItem('user_info')
    }
  }
})
