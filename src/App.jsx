import { BrowserRouter, Routes, Route } from 'react-router-dom'

import Home from './pages/Home'
import ProductDetails from './pages/ProductDetails'
import Login from './pages/Login'
import ProductGrid from './components/product/ProductGrid'
import Cart from './pages/Cart'

function App() {
  return (
    <BrowserRouter>

	<Routes>

	  <Route
	    path="/"
	    element={<Home />}
	  />

	  <Route
	    path="/shop"
	    element={<ProductGrid />}
	  />

	  <Route
	    path="/product/:id"
	    element={<ProductDetails />}
	  />

	  <Route
	    path="/login"
	    element={<Login />}
	  />

	  <Route
	    path="/cart"
	    element={<Cart />}
	  />

	</Routes>
	
    </BrowserRouter>
  )
}

export default App