import { useEffect, useState } from 'react'
import { motion } from 'framer-motion'
import {
  ArrowLeft,
  Minus,
  Plus,
  ShoppingBag
} from 'lucide-react'
import {
  Link,
  useParams
} from 'react-router-dom'

import { getProductById } from '../services/productService'
import { addToCart } from '../services/cartService'


// ================= PRODUCT IMAGE =================

function getProductImage(product) {

  const name = product.name.toLowerCase()

  if (name.includes('iphone')) {
    return 'https://images.unsplash.com/photo-1592899677977-9c10ca588bbd?auto=format&fit=crop&w=1200&q=80'
  }

  if (name.includes('macbook')) {
    return 'https://images.unsplash.com/photo-1639249227523-78502e9bb8b7?auto=format&fit=crop&fm=jpg&q=80&w=1200'
  }

  if (name.includes('galaxy')) {
    return 'https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?auto=format&fit=crop&w=1200&q=80'
  }

  if (name.includes('boat')) {
    return 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=1200&q=80'
  }

  if (name.includes('sony')) {
    return 'https://images.unsplash.com/photo-1546435770-a3e426bf472b?auto=format&fit=crop&w=1200&q=80'
  }

  if (name.includes('head first')) {
    return 'https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=1200&q=80'
  }

  return 'https://images.unsplash.com/photo-1550745165-9bc0b252726f?auto=format&fit=crop&w=1200&q=80'
}


// ================= PRODUCT DETAILS =================

function ProductDetails() {

  const { id } = useParams()


  // ================= STATE =================

  const [product, setProduct] = useState(null)

  const [quantity, setQuantity] = useState(1)

  const [loading, setLoading] = useState(true)

  const [error, setError] = useState('')

  const [cartLoading, setCartLoading] = useState(false)

  const [cartMessage, setCartMessage] = useState('')

  const [cartError, setCartError] = useState('')


  // ================= LOAD PRODUCT =================

  useEffect(() => {

    loadProduct()

  }, [id])


  const loadProduct = async () => {

    try {

      setLoading(true)

      setError('')

      const data = await getProductById(id)

      console.log('PRODUCT FROM API:', data)

      setProduct(data)

    } catch (error) {

      console.error(
        'Failed to load product:',
        error
      )

      setError('Unable to load product')

    } finally {

      setLoading(false)

    }
  }


  // ================= INCREASE QUANTITY =================

  const increaseQuantity = () => {

    if (
      product &&
      quantity < product.quantity
    ) {

      setQuantity(
        current => current + 1
      )

    }
  }


  // ================= DECREASE QUANTITY =================

  const decreaseQuantity = () => {

    setQuantity(
      current =>
        current > 1
          ? current - 1
          : 1
    )

  }


  // ================= ADD TO CART =================

  const handleAddToCart = async () => {

    try {

      setCartLoading(true)

      setCartMessage('')

      setCartError('')


      // TEMPORARY CART ID
      // Later this will come from logged-in user

      const cartId = 1


      const response = await addToCart(
        cartId,
        product.id,
        quantity
      )


      console.log(
        'ADD TO CART RESPONSE:',
        response
      )


      setCartMessage(
        response.message ||
        'Product added to cart successfully'
      )

    } catch (error) {

      console.error(
        'Failed to add product to cart:',
        error
      )


      setCartError(
        error.response?.data?.message ||
        'Unable to add product to cart'
      )

    } finally {

      setCartLoading(false)

    }

  }


  // ================= LOADING =================

  if (loading) {

    return (

      <main className="flex min-h-screen items-center justify-center bg-[#f5f3ee]">

        <p className="text-xs font-semibold tracking-[0.3em] text-black/40">

          LOADING PRODUCT...

        </p>

      </main>

    )

  }


  // ================= ERROR =================

  if (error || !product) {

    return (

      <main className="flex min-h-screen items-center justify-center bg-[#f5f3ee]">

        <div className="text-center">

          <h1 className="text-5xl font-black tracking-tight">

            PRODUCT NOT FOUND

          </h1>


          <p className="mt-4 text-black/50">

            {error}

          </p>


          <Link
            to="/"
            className="mt-8 inline-block rounded-full bg-black px-7 py-4 text-sm font-semibold text-white"
          >

            BACK HOME

          </Link>

        </div>

      </main>

    )

  }


  const image = getProductImage(product)


  // ================= MAIN UI =================

  return (

    <main className="min-h-screen bg-[#f5f3ee] text-[#111111]">


      {/* ================= NAVBAR ================= */}

      <nav className="flex items-center justify-between px-6 py-6 md:px-10">

        <Link
          to="/"
          className="flex items-center gap-2 text-sm font-semibold"
        >

          <ArrowLeft size={18} />

          BACK

        </Link>


        <div className="text-xl font-black tracking-tighter">

          NEXA

          <span className="text-xs align-top">

            ®

          </span>

        </div>


        <div className="w-16" />

      </nav>



      {/* ================= PRODUCT SECTION ================= */}

      <section className="mx-auto grid max-w-7xl gap-12 px-6 py-12 md:grid-cols-2 md:px-10 md:py-20">


        {/* ================= IMAGE ================= */}

        <motion.div

          initial={{
            opacity: 0,
            x: -30
          }}

          animate={{
            opacity: 1,
            x: 0
          }}

          transition={{
            duration: 0.7
          }}

          className="relative aspect-square overflow-hidden rounded-[2.5rem] bg-[#e8e5dd]"
        >

          <motion.img

            src={image}

            alt={product.name}

            className="h-full w-full object-cover"

            initial={{
              scale: 1.05
            }}

            animate={{
              scale: 1
            }}

            whileHover={{
              scale: 1.04
            }}

            transition={{
              duration: 0.6
            }}

          />


          {!product.availability && (

            <div className="absolute bottom-6 left-6 rounded-full bg-black px-5 py-3 text-xs font-semibold text-white">

              OUT OF STOCK

            </div>

          )}

        </motion.div>



        {/* ================= PRODUCT INFORMATION ================= */}

        <motion.div

          initial={{
            opacity: 0,
            x: 30
          }}

          animate={{
            opacity: 1,
            x: 0
          }}

          transition={{
            duration: 0.7,
            delay: 0.1
          }}

          className="flex flex-col justify-center"
        >


          {/* CATEGORY */}

          <p className="text-xs font-semibold uppercase tracking-[0.3em] text-black/40">

            {product.categoryName || product.brand}

          </p>


          {/* PRODUCT NAME */}

          <h1 className="mt-5 text-6xl font-black leading-[0.9] tracking-[-0.06em] md:text-8xl">

            {product.name}

          </h1>


          {/* BRAND */}

          <p className="mt-6 text-sm font-medium text-black/50">

            {product.brand}

          </p>


          {/* DESCRIPTION */}

          <p className="mt-6 max-w-lg text-lg leading-relaxed text-black/60">

            {product.description}

          </p>


          {/* RATING */}

          <div className="mt-6 flex items-center gap-2 text-sm">

            <span>
              ⭐
            </span>

            <span className="font-semibold">

              {product.rating}

            </span>

            <span className="text-black/40">

              / 5

            </span>

          </div>


          {/* PRICE */}

          <p className="mt-8 text-2xl font-bold">

            ₹{product.price.toLocaleString('en-IN')}

          </p>



          {/* ================= QUANTITY ================= */}

          {product.availability &&
            product.quantity > 0 && (

              <div className="mt-10 flex items-center gap-6">

                <span className="text-xs font-semibold uppercase tracking-widest text-black/40">

                  Quantity

                </span>


                <div className="flex items-center rounded-full border border-black/15">

                  <button

                    onClick={decreaseQuantity}

                    className="p-3 transition-opacity hover:opacity-50"
                  >

                    <Minus size={16} />

                  </button>


                  <span className="w-10 text-center text-sm font-semibold">

                    {quantity}

                  </span>


                  <button

                    onClick={increaseQuantity}

                    className="p-3 transition-opacity hover:opacity-50"
                  >

                    <Plus size={16} />

                  </button>

                </div>


                <span className="text-xs text-black/40">

                  {product.quantity} available

                </span>

              </div>

            )}



          {/* ================= ADD TO CART ================= */}

          <motion.button

            onClick={handleAddToCart}

            whileHover={{
              scale:
                product.availability &&
                product.quantity > 0
                  ? 1.02
                  : 1
            }}

            whileTap={{
              scale:
                product.availability &&
                product.quantity > 0
                  ? 0.98
                  : 1
            }}

            disabled={
              !product.availability ||
              product.quantity <= 0 ||
              cartLoading
            }

            className={`mt-8 flex w-full items-center justify-center gap-3 rounded-full px-8 py-5 text-sm font-semibold md:w-fit ${
              product.availability &&
              product.quantity > 0
                ? 'bg-black text-white'
                : 'cursor-not-allowed bg-black/10 text-black/40'
            }`}
          >

            <ShoppingBag size={19} />


            {!product.availability ||
            product.quantity <= 0

              ? 'OUT OF STOCK'

              : cartLoading

                ? 'ADDING...'

                : 'ADD TO CART'

            }

          </motion.button>



          {/* ================= CART SUCCESS ================= */}

          {cartMessage && (

            <p className="mt-4 text-sm font-medium text-green-700">

              {cartMessage}

            </p>

          )}



          {/* ================= CART ERROR ================= */}

          {cartError && (

            <p className="mt-4 text-sm font-medium text-red-600">

              {cartError}

            </p>

          )}



          {/* ================= PRODUCT INFORMATION ================= */}

          <div className="mt-12 border-t border-black/10 pt-6">


            <div className="flex justify-between py-3 text-sm">

              <span className="text-black/50">

                Availability

              </span>


              <span className="font-medium">

                {product.availability
                  ? 'In Stock'
                  : 'Out of Stock'}

              </span>

            </div>



            <div className="flex justify-between border-t border-black/10 py-3 text-sm">

              <span className="text-black/50">

                Stock

              </span>


              <span className="font-medium">

                {product.quantity}

              </span>

            </div>



            <div className="flex justify-between border-t border-black/10 py-3 text-sm">

              <span className="text-black/50">

                Brand

              </span>


              <span className="font-medium">

                {product.brand}

              </span>

            </div>


          </div>


        </motion.div>

      </section>

    </main>

  )

}


export default ProductDetails