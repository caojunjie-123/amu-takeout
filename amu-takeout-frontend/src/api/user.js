import request from './request'

export const loginUser = (data) => request.post('/user/tokens', data)
