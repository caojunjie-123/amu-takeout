import axios from 'axios'
import { ElMessage } from 'element-plus'
import { showToast } from 'vant'
import router from '../router'
import { API_BASE_URL } from '../utils/constants'

const request = axios.create({
  baseURL: API_BASE_URL,
  timeout: 10000
})

request.interceptors.request.use((config) => {
  const adminToken = localStorage.getItem('admin_token')
  const userToken = localStorage.getItem('user_token')
  const token = config.url?.startsWith('/admin') ? adminToken : userToken

  if (token) {
    config.headers.Authorization = `Bearer ${token}`
    config.headers.token = token
  }
  return config
})

request.interceptors.response.use(
  (response) => {
    const body = response.data
    if (body && typeof body === 'object' && 'code' in body) {
      if (body.code === 1 || body.code === 200 || body.code === '200') {
        return body.data
      }
      const message = body.msg || body.message || '请求失败'
      notify(message)
      return Promise.reject(new Error(message))
    }
    return body
  },
  (error) => {
    const status = error.response?.status
    const message = error.response?.data?.msg || error.response?.data?.message || error.message || '网络请求失败'
    if (status === 401) {
      localStorage.removeItem('admin_token')
      localStorage.removeItem('user_token')
      router.push('/admin/login')
    }
    notify(message)
    return Promise.reject(error)
  }
)

function notify(message) {
  if (window.innerWidth <= 640) {
    showToast(message)
  } else {
    ElMessage.error(message)
  }
}

export default request
