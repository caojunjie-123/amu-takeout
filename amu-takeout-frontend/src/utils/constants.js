export const API_BASE_URL = import.meta.env.VITE_API_BASE_URL || 'http://localhost:8080'

export const STATUS_TEXT = {
  enabled: { 0: '禁用', 1: '启用' },
  sale: { 0: '停售', 1: '起售' },
  shop: { 0: '打烊', 1: '营业中' },
  order: {
    1: '待付款',
    2: '待接单',
    3: '已接单',
    4: '派送中',
    5: '已完成',
    6: '已取消'
  }
}

export const ORDER_STATUS_OPTIONS = [
  { label: '全部', value: '' },
  { label: '待付款', value: 1 },
  { label: '待接单', value: 2 },
  { label: '已接单', value: 3 },
  { label: '派送中', value: 4 },
  { label: '已完成', value: 5 },
  { label: '已取消', value: 6 }
]

export const FALLBACK_IMAGES = [
  'https://images.unsplash.com/photo-1565299624946-b28f40a0ae38?auto=format&fit=crop&w=420&q=80',
  'https://images.unsplash.com/photo-1546069901-ba9599a7e63c?auto=format&fit=crop&w=420&q=80',
  'https://images.unsplash.com/photo-1550547660-d9450f859349?auto=format&fit=crop&w=420&q=80',
  'https://images.unsplash.com/photo-1512621776951-a57141f2eefd?auto=format&fit=crop&w=420&q=80'
]
