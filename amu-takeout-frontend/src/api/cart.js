import request from './request'

export const addCart = (data) => request.post('/user/cart-items', data)
export const subCart = (data) => request.patch(`/user/cart-items/${data.id || data.cartItemId}/quantity`, { number: data.number ?? 0 })
export const listCart = () => request.get('/user/cart-items')
export const cleanCart = () => request.delete('/user/cart-items')
