import request from './request'

export const getAdminShopStatus = () => request.get('/admin/shop-status')
export const setAdminShopStatus = (status) => request.put('/admin/shop-status', { status })
export const getUserShopStatus = () => request.get('/user/shop-status')
