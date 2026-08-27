import { useEffect, useState } from 'react'
import { getAllProducts } from '../../services/productService'
import ProductCard from './ProductCard'

function ProductGrid() {

  const [products, setProducts] = useState([])
  const [loading, setLoading] = useState(true)
  const [error, setError] = useState('')

  useEffect(() => {
    loadProducts()
  }, [])

  const loadProducts = async () => {
    try {
      setLoading(true)

      const data = await getAllProducts()

      setProducts(data)

    } catch (error) {
      console.error('Failed to load products:', error)

      setError('Unable to load products')
    } finally {
      setLoading(false)
    }
  }

  if (loading) {
    return (
      <div className="py-20 text-center">
        <p className="text-sm font-medium tracking-widest text-black/40">
          LOADING PRODUCTS...
        </p>
      </div>
    )
  }

  if (error) {
    return (
      <div className="py-20 text-center">
        <p className="text-sm font-medium text-red-500">
          {error}
        </p>
      </div>
    )
  }

  if (products.length === 0) {
    return (
      <div className="py-20 text-center">
        <p className="text-sm font-medium tracking-widest text-black/40">
          NO PRODUCTS AVAILABLE
        </p>
      </div>
    )
  }

  return (
    <div className="grid gap-x-6 gap-y-14 sm:grid-cols-2 lg:grid-cols-4">

      {products.map((product, index) => (
        <ProductCard
          key={product.id}
          product={product}
          index={index}
        />
      ))}

    </div>
  )
}

export default ProductGrid