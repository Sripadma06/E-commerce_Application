import { ShoppingBag, UserRound } from 'lucide-react'

function Navbar() {
  return (
    <nav className="fixed top-0 left-0 z-50 w-full px-6 py-5 md:px-10">
      <div className="mx-auto flex max-w-7xl items-center justify-between">

        {/* Logo */}
        <div className="text-xl font-black tracking-tighter">
          NEXA<span className="text-xs align-top">®</span>
        </div>

        {/* Navigation */}
        <div className="hidden items-center gap-10 text-sm font-medium md:flex">
          <a
            href="#shop"
            className="transition-opacity hover:opacity-50"
          >
            SHOP
          </a>

          <a
            href="#categories"
            className="transition-opacity hover:opacity-50"
          >
            CATEGORIES
          </a>

          <a
            href="#about"
            className="transition-opacity hover:opacity-50"
          >
            ABOUT
          </a>
        </div>

        {/* Actions */}
        <div className="flex items-center gap-4">
          <button
            className="rounded-full border border-black/20 p-2.5 transition-all hover:bg-black hover:text-white"
            aria-label="Account"
          >
            <UserRound size={18} strokeWidth={1.7} />
          </button>

          <button
            className="rounded-full border border-black/20 p-2.5 transition-all hover:bg-black hover:text-white"
            aria-label="Shopping cart"
          >
            <ShoppingBag size={18} strokeWidth={1.7} />
          </button>
        </div>

      </div>
    </nav>
  )
}

export default Navbar