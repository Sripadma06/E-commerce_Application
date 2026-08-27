import { useEffect, useState } from 'react'
import { Link } from 'react-router-dom'
import { ArrowLeft, Minus, Plus, Trash2, ShoppingBag } from 'lucide-react'

import {
  getCart,
  getCartItems,
  updateCartItemQuantity,
  removeCartItem
} from '../services/cartService'

function Cart() {

  const [cart, setCart] = useState(null)
  const [cartItems, setCartItems] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  const user = JSON.parse(
    localStorage.getItem('user')
  )

  useEffect(() => {
    loadCart()
  }, [])

  const loadCart = async () => {

    try {

      setLoading(true)
      setError('')

      if (!user?.userId) {
        setError('Please login to view your cart')
        return
      }

      // Get cart belonging to logged-in user
      const cartResponse =
        await getCart(user.userId)

      console.log(
        'CART RESPONSE:',
        cartResponse
      )

      /*
       * Adjust this if your backend wraps
       * the actual cart differently.
       */
      const cartData =
        cartResponse.data || cartResponse

      setCart(cartData)

      // Get items belonging to this cart
      const itemsResponse =
        await getCartItems(cartData.id)

      console.log(
        'CART ITEMS RESPONSE:',
        itemsResponse
      )

      const itemsData =
        itemsResponse.data || itemsResponse

      setCartItems(
        Array.isArray(itemsData)
          ? itemsData
          : []
      )

    } catch (err) {

      console.error(
        'Failed to load cart:',
        err
      )

      setError(
        err.response?.data?.message ||
        'Unable to load cart'
      )

    } finally {

      setLoading(false)

    }
  }

  const increaseQuantity = async (item) => {

    try {

      const newQuantity =
        item.quantity + 1

      await updateCartItemQuantity(
        item.id,
        newQuantity
      )

      await loadCart()

    } catch (err) {

      console.error(
        'Failed to increase quantity:',
        err
      )

    }
  }

  const decreaseQuantity = async (item) => {

    if (item.quantity <= 1) {
      return
    }

    try {

      const newQuantity =
        item.quantity - 1

      await updateCartItemQuantity(
        item.id,
        newQuantity
      )

      await loadCart()

    } catch (err) {

      console.error(
        'Failed to decrease quantity:',
        err
      )

    }
  }

  const handleRemove = async (item) => {

    try {

      await removeCartItem(item.id)

      await loadCart()

    } catch (err) {

      console.error(
        'Failed to remove item:',
        err
      )

    }
  }

  const getProduct =
    (item) => item.product || item.productDetails || {}

  const calculateSubtotal = () => {

    return cartItems.reduce(
      (total, item) => {

        const product =
          getProduct(item)

        const price =
          Number(product.price || item.price || 0)

        const quantity =
          Number(item.quantity || 0)

        return total + price * quantity

      },
      0
    )
  }

  if (loading) {

    return (
      <div className="min-h-screen flex items-center justify-center">
        <p>Loading cart...</p>
      </div>
    )

  }

  if (!user?.userId) {

    return (
      <div className="min-h-screen bg-[#f5f3ee] flex flex-col items-center justify-center">

        <ShoppingBag size={48} />

        <h1 className="mt-6 text-3xl font-black">
          LOGIN REQUIRED
        </h1>

        <Link
          to="/login"
          className="mt-6 rounded-full bg-black px-8 py-4 text-white"
        >
          LOGIN
        </Link>

      </div>
    )

  }

  return (

    <main className="min-h-screen bg-[#f5f3ee] text-[#111111]">

      {/* NAVBAR */}

      <nav className="flex items-center justify-between px-6 py-6 md:px-10">

        <Link
          to="/shop"
          className="flex items-center gap-2 text-sm font-semibold"
        >
          <ArrowLeft size={18} />
          CONTINUE SHOPPING
        </Link>

        <div className="text-xl font-black tracking-tighter">
          NEXA
          <span className="text-xs align-top">
            ®
          </span>
        </div>

        <div className="w-16" />

      </nav>


      {/* CONTENT */}

      <section className="mx-auto max-w-6xl px-6 py-12">

        <div className="mb-12">

          <p className="text-xs font-semibold uppercase tracking-[0.3em] text-black/40">
            YOUR SHOPPING BAG
          </p>

          <h1 className="mt-3 text-6xl font-black tracking-[-0.06em]">
            CART
          </h1>

        </div>


        {/* ERROR */}

        {error && (

          <div className="mb-6 rounded-2xl bg-red-50 px-5 py-4 text-red-600">
            {error}
          </div>

        )}


        {/* EMPTY CART */}

        {!error && cartItems.length === 0 && (

          <div className="rounded-3xl bg-white p-16 text-center">

            <ShoppingBag
              size={50}
              className="mx-auto"
            />

            <h2 className="mt-6 text-3xl font-black">
              YOUR CART IS EMPTY
            </h2>

            <p className="mt-3 text-black/50">
              Add some products to get started.
            </p>

            <Link
              to="/shop"
              className="mt-8 inline-block rounded-full bg-black px-8 py-4 text-white"
            >
              SHOP NOW
            </Link>

          </div>

        )}


        {/* CART */}

        {cartItems.length > 0 && (

          <div className="grid gap-8 lg:grid-cols-[1fr_360px]">

            {/* ITEMS */}

            <div className="space-y-4">

              {cartItems.map((item) => {

                const product =
                  getProduct(item)

                const price =
                  Number(
                    product.price ||
                    item.price ||
                    0
                  )

                return (

                  <div
                    key={item.id}
                    className="flex gap-6 rounded-3xl bg-white p-5"
                  >

                    {/* IMAGE */}

                    <div className="h-32 w-32 shrink-0 overflow-hidden rounded-2xl bg-[#f5f3ee]">

                      {product.imageUrl ? (

                        <img
                          src={product.imageUrl}
                          alt={product.name}
                          className="h-full w-full object-cover"
                        />

                      ) : product.image ? (

                        <img
                          src={product.image}
                          alt={product.name}
                          className="h-full w-full object-cover"
                        />

                      ) : (

                        <div className="flex h-full items-center justify-center text-xs text-black/30">
                          NO IMAGE
                        </div>

                      )}

                    </div>


                    {/* DETAILS */}

                    <div className="flex min-w-0 flex-1 flex-col justify-between">

                      <div>

                        <h2 className="text-xl font-bold">
                          {product.name || 'Product'}
                        </h2>

                        <p className="mt-2 text-black/50">
                          ₹{price.toFixed(2)}
                        </p>

                      </div>


                      <div className="flex items-center justify-between">

                        {/* QUANTITY */}

                        <div className="flex items-center gap-4 rounded-full border border-black/10 px-3 py-2">

                          <button
                            onClick={() =>
                              decreaseQuantity(item)
                            }
                            disabled={item.quantity <= 1}
                            className="disabled:opacity-30"
                          >
                            <Minus size={16} />
                          </button>

                          <span className="min-w-5 text-center font-semibold">
                            {item.quantity}
                          </span>

                          <button
                            onClick={() =>
                              increaseQuantity(item)
                            }
                          >
                            <Plus size={16} />
                          </button>

                        </div>


                        {/* REMOVE */}

                        <button
                          onClick={() =>
                            handleRemove(item)
                          }
                          className="text-black/40 transition hover:text-red-600"
                        >
                          <Trash2 size={19} />
                        </button>

                      </div>

                    </div>

                  </div>

                )

              })}

            </div>


            {/* SUMMARY */}

            <aside className="h-fit rounded-3xl bg-white p-7">

              <h2 className="text-2xl font-black">
                ORDER SUMMARY
              </h2>

              <div className="mt-8 space-y-4">

                <div className="flex justify-between text-sm">

                  <span className="text-black/50">
                    Subtotal
                  </span>

                  <span className="font-semibold">
                    ₹{calculateSubtotal().toFixed(2)}
                  </span>

                </div>

                <div className="flex justify-between border-t border-black/10 pt-4">

                  <span className="font-bold">
                    TOTAL
                  </span>

                  <span className="font-black">
                    ₹{calculateSubtotal().toFixed(2)}
                  </span>

                </div>

              </div>


              <Link
                to="/checkout"
                className="mt-8 flex w-full items-center justify-center rounded-full bg-black px-6 py-4 text-sm font-semibold text-white"
              >
                PROCEED TO CHECKOUT
              </Link>

            </aside>

          </div>

        )}

      </section>

    </main>

  )
}

export default Cart