import api from './api'

export const loginUser = async (email, password) => {

  const response = await api.post(
    '/auth/login',
    {
      email,
      password
    }
  )

  return response.data
}

export const registerUser = async (userData) => {

  const response = await api.post(
    '/user',
    userData
  )

  return response.data
}

export const logoutUser = () => {
  localStorage.removeItem('token')
  localStorage.removeItem('user')
}

export const getToken = () => {
  return localStorage.getItem('token')
}

export const isAuthenticated = () => {
  return !!localStorage.getItem('token')
}