import api from './api'

export const addToCart = async (
  cartId,
  productId,
  quantity
) => {

  const response = await api.post(
    '/cart-item',
    {
      cartId,
      productId,
      quantity
    }
  )

  return response.data
}


export const getCart = async (userId) => {

  const response = await api.get(
    `/cart/user/${userId}`
  )

  return response.data
}


export const getCartItems = async (cartId) => {

  const response = await api.get(
    `/cart-item/cart/${cartId}`
  )

  return response.data
}


export const updateCartItemQuantity = async (
  cartItemId,
  quantity
) => {

  const response = await api.patch(
    `/cart-item/${cartItemId}/${quantity}`
  )

  return response.data
}


export const removeCartItem = async (
  cartItemId
) => {

  const response = await api.delete(
    `/cart-item/${cartItemId}`
  )

  return response.data
}