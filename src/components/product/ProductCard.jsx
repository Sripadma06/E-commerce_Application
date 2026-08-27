import { motion } from 'framer-motion'
import { ArrowUpRight, ShoppingBag } from 'lucide-react'
import { Link } from 'react-router-dom'

function getProductImage(product) {

  const name = product.name.toLowerCase()

  if (name.includes('iphone')) {
    return 'https://images.unsplash.com/photo-1592899677977-9c10ca588bbd?auto=format&fit=crop&w=900&q=80'
  }

  if (name.includes('macbook')) {
    return 'https://images.unsplash.com/photo-1639249227523-78502e9bb8b7?auto=format&fit=crop&fm=jpg&q=80&w=900'
  }

  if (name.includes('galaxy')) {
    return 'https://images.unsplash.com/photo-1610945415295-d9bbf067e59c?auto=format&fit=crop&w=900&q=80'
  }

  if (name.includes('boat')) {
    return 'https://images.unsplash.com/photo-1505740420928-5e560c06d30e?auto=format&fit=crop&w=900&q=80'
  }

  if (name.includes('sony')) {
    return 'https://images.unsplash.com/photo-1546435770-a3e426bf472b?auto=format&fit=crop&w=900&q=80'
  }

  if (name.includes('head first')) {
    return 'https://images.unsplash.com/photo-1532012197267-da84d127e765?auto=format&fit=crop&w=900&q=80'
  }

  return 'https://images.unsplash.com/photo-1550745165-9bc0b252726f?auto=format&fit=crop&w=900&q=80'
}

function ProductCard({ product, index }) {

  const image = getProductImage(product)

  return (
    <motion.article
      initial={{
        opacity: 0,
        y: 30
      }}
      whileInView={{
        opacity: 1,
        y: 0
      }}
      viewport={{
        once: true,
        amount: 0.2
      }}
      transition={{
        duration: 0.6,
        delay: index * 0.08
      }}
      className="group"
    >

      {/* Product Image */}

      <div className="relative aspect-[4/5] overflow-hidden rounded-[2rem] bg-[#e8e5dd]">

        <Link
          to={`/product/${product.id}`}
          className="block h-full w-full"
        >

          <motion.img
            src={image}
            alt={product.name}
            className="h-full w-full object-cover"
            whileHover={{
              scale: 1.06
            }}
            transition={{
              duration: 0.5,
              ease: 'easeOut'
            }}
          />

        </Link>

        {/* Product Number */}

        <span className="absolute left-5 top-5 z-10 text-xs font-semibold tracking-widest text-black/40">
          {String(index + 1).padStart(2, '0')}
        </span>

        {/* Availability */}

        {!product.availability && (
          <span className="absolute left-5 bottom-5 rounded-full bg-black px-4 py-2 text-xs font-semibold text-white">
            OUT OF STOCK
          </span>
        )}

        {/* Arrow */}

        <Link
          to={`/product/${product.id}`}
          className="absolute right-5 top-5 rounded-full bg-white/90 p-3 opacity-0 backdrop-blur-sm transition-all duration-300 group-hover:opacity-100"
        >
          <ArrowUpRight
            size={18}
            strokeWidth={1.8}
          />
        </Link>

        {/* Cart */}

        {product.availability && product.quantity > 0 && (
          <button
            className="absolute bottom-5 right-5 rounded-full bg-black p-4 text-white shadow-xl opacity-0 transition-all duration-300 group-hover:opacity-100 hover:scale-105"
            aria-label={`Add ${product.name} to cart`}
          >
            <ShoppingBag
              size={19}
              strokeWidth={1.8}
            />
          </button>
        )}

      </div>

      {/* Product Information */}

      <div className="mt-5 flex items-start justify-between gap-4">

        <div>

          <p className="text-xs font-medium uppercase tracking-widest text-black/40">
            {product.categoryName || product.brand}
          </p>

          <h3 className="mt-1 text-lg font-semibold tracking-tight">
            {product.name}
          </h3>

          <p className="mt-1 text-xs text-black/40">
            ⭐ {product.rating}
          </p>

        </div>

        <p className="whitespace-nowrap text-sm font-semibold">
          ₹{product.price.toLocaleString('en-IN')}
        </p>

      </div>

    </motion.article>
  )
}

export default ProductCard