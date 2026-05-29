import { FALLBACK_IMAGES } from './constants'

export const demoEmployees = [
  { id: 1, username: 'admin', name: '管理员', phone: '13800138000', gender: 1, idNumber: '110101199001011234', image: FALLBACK_IMAGES[0], status: 1, createTime: '2026-05-19 08:30:00', updateTime: '2026-05-19 09:00:00' },
  { id: 2, username: 'chef01', name: '后厨员工', phone: '13800138001', gender: 1, idNumber: '110101199202022345', image: FALLBACK_IMAGES[1], status: 1, createTime: '2026-05-18 13:40:00', updateTime: '2026-05-18 14:20:00' }
]

export const demoCategories = [
  { id: 11, name: '热销菜品', type: 1, sort: 1, status: 1 },
  { id: 12, name: '清爽轻食', type: 1, sort: 2, status: 1 },
  { id: 21, name: '单人套餐', type: 2, sort: 3, status: 1 }
]

export const demoDishes = [
  { id: 100, name: '宫保鸡丁', categoryId: 11, categoryName: '热销菜品', price: 28, image: FALLBACK_IMAGES[0], description: '经典家常口味，微辣下饭', status: 1, flavors: [{ name: '辣度', value: '["不辣","微辣","中辣"]' }] },
  { id: 101, name: '牛油果沙拉', categoryId: 12, categoryName: '清爽轻食', price: 32, image: FALLBACK_IMAGES[1], description: '轻盈清爽，适合午餐', status: 1, flavors: [{ name: '酱汁', value: '["油醋汁","芝麻酱"]' }] },
  { id: 102, name: '芝士汉堡', categoryId: 11, categoryName: '热销菜品', price: 26, image: FALLBACK_IMAGES[2], description: '肉香浓郁，搭配芝士', status: 0, flavors: [] }
]

export const demoSetmeals = [
  { id: 200, name: '双人工作餐', categoryId: 21, categoryName: '单人套餐', price: 58, image: FALLBACK_IMAGES[3], description: '两荤一素一汤', status: 1, setmealDishes: [{ dishId: 100, name: '宫保鸡丁', price: 28, copies: 1 }] }
]

export const demoOrders = [
  { id: 501, number: '202605190001', status: 2, phone: '13900139000', consignee: '李四', address: '北京市东城区幸福路 100 号', amount: 60, orderTime: '2026-05-19 12:10:00', orderDetailList: [{ name: '宫保鸡丁', number: 1, amount: 28 }, { name: '牛油果沙拉', number: 1, amount: 32 }] },
  { id: 502, number: '202605180009', status: 5, phone: '13900139001', consignee: '王五', address: '北京市朝阳区阳光路 8 号', amount: 58, orderTime: '2026-05-18 18:20:00', orderDetailList: [{ name: '双人工作餐', number: 1, amount: 58 }] }
]

export const demoAddresses = [
  { id: 1, consignee: '李四', sex: '1', phone: '13900139000', detail: '幸福路 100 号 8 层', label: '公司', isDefault: 1 },
  { id: 2, consignee: '李四', sex: '1', phone: '13900139000', detail: '春风小区 3 号楼 1201', label: '家', isDefault: 0 }
]
