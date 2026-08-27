import { motion } from 'framer-motion'
import Navbar from '../components/layout/Navbar'
import HeroScene from '../components/3d/HeroScene'
import ProductGrid from '../components/product/ProductGrid'

function Home() {
  return (
    <main className="min-h-screen overflow-hidden bg-[#f5f3ee] text-[#111111]">

      <Navbar />

      {/* ================= HERO ================= */}

      <section className="relative flex min-h-screen items-center px-6 pt-20 md:px-10">

        {/* Hero Text */}

        <div className="relative z-10 mx-auto w-full max-w-7xl">

          <motion.div
            initial={{ opacity: 0, y: 40 }}
            animate={{ opacity: 1, y: 0 }}
            transition={{
              duration: 0.9,
              ease: 'easeOut'
            }}
            className="max-w-4xl"
          >

            <p className="mb-6 text-xs font-semibold tracking-[0.35em] text-black/50">
              THE NEW STANDARD
            </p>

            <h1 className="text-[15vw] font-black leading-[0.78] tracking-[-0.07em] md:text-[10vw]">
              EVERYTHING
              <br />
              YOU WANT.
            </h1>

            <p className="mt-10 max-w-md text-base leading-relaxed text-black/60 md:text-lg">
              Discover objects designed for everyday life,
              brought together in one unconventional collection.
            </p>

            <motion.a
              href="#shop"
              whileHover={{
                scale: 1.04
              }}
              whileTap={{
                scale: 0.97
              }}
              className="mt-8 inline-flex items-center rounded-full bg-black px-7 py-4 text-sm font-semibold tracking-wide text-white"
            >
              EXPLORE COLLECTION
            </motion.a>

          </motion.div>

        </div>

        {/* 3D Scene */}

        <div className="absolute right-[-10%] top-[12%] h-[75vh] w-[65vw] md:right-[-5%] md:w-[55vw]">

          <HeroScene />

        </div>

        {/* Decorative Text */}

        <div className="absolute bottom-8 left-6 text-[10px] font-semibold tracking-[0.3em] text-black/40 md:left-10">
          SCROLL TO DISCOVER
        </div>

        <div className="absolute bottom-8 right-6 text-[10px] font-semibold tracking-[0.3em] text-black/40 md:right-10">
          2026 — COLLECTION 01
        </div>

      </section>

      {/* ================= MARQUEE ================= */}

      <section className="overflow-hidden border-y border-black/10 py-5">

        <motion.div
          animate={{
            x: ['0%', '-50%']
          }}
          transition={{
            duration: 18,
            repeat: Infinity,
            ease: 'linear'
          }}
          className="flex w-max gap-12 whitespace-nowrap text-3xl font-black tracking-tight md:text-5xl"
        >

          <span>DESIGNED DIFFERENTLY ✦</span>
          <span>DESIGNED DIFFERENTLY ✦</span>
          <span>DESIGNED DIFFERENTLY ✦</span>
          <span>DESIGNED DIFFERENTLY ✦</span>

        </motion.div>

      </section>
	  
	  {/* ================= FEATURED PRODUCTS ================= */}

	  <section
	    id="shop"
	    className="mx-auto max-w-7xl px-6 py-32 md:px-10"
	  >
	    <div className="mb-16 flex flex-col justify-between gap-6 md:flex-row md:items-end">

	      <div>
	        <p className="mb-4 text-xs font-semibold tracking-[0.35em] text-black/40">
	          FEATURED COLLECTION
	        </p>

	        <h2 className="text-5xl font-black tracking-[-0.05em] md:text-7xl">
	          PICK YOUR
	          <br />
	          FAVORITE.
	        </h2>
	      </div>

	      <a
	        href="#shop"
	        className="w-fit border-b border-black pb-1 text-sm font-semibold tracking-wide"
	      >
	        VIEW ALL PRODUCTS →
	      </a>

	    </div>

	    <ProductGrid />
	  </section>

      {/* ================= INTRO ================= */}

      <section
        id="about"
        className="mx-auto max-w-7xl px-6 py-32 md:px-10"
      >

        <div className="grid gap-12 md:grid-cols-2">

          <h2 className="text-5xl font-black leading-[0.9] tracking-[-0.05em] md:text-7xl">
            ORDINARY
            <br />
            IS NOT
            <br />
            ENOUGH.
          </h2>

          <div className="flex items-end">

            <p className="max-w-lg text-lg leading-relaxed text-black/60">
              NEXA brings together technology, design and everyday
              objects with a focus on things that feel as good as
              they look.
            </p>

          </div>

        </div>

      </section>

    </main>
  )
}

export default Home