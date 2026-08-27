import { useState } from 'react'
import { Link, useNavigate } from 'react-router-dom'
import { ArrowLeft, Eye, EyeOff, LogIn } from 'lucide-react'

import { loginUser } from '../services/authService'

function Login() {

  const navigate = useNavigate()

  const [email, setEmail] = useState('')
  const [password, setPassword] = useState('')

  const [showPassword, setShowPassword] = useState(false)

  const [loading, setLoading] = useState(false)

  const [error, setError] = useState('')


  const handleLogin = async (e) => {
    e.preventDefault()

    try {
      setLoading(true)
      setError('')

      const loginData = await loginUser(
        email,
        password
      )

      console.log('LOGIN RESPONSE:', loginData)

      // Save JWT
      localStorage.setItem(
        'token',
        loginData.token
      )

      // Save user information
      localStorage.setItem(
        'user',
        JSON.stringify({
          userId: loginData.userId,
          email: loginData.email,
          role: loginData.role
        })
      )

      // Go to shop
      navigate('/shop')

    } catch (error) {

      console.error(
        'Login failed:',
        error
      )

      setError(
        error.response?.data?.message ||
        'Invalid email or password'
      )

    } finally {

      setLoading(false)

    }
  }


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



      {/* ================= LOGIN ================= */}

      <section className="flex min-h-[80vh] items-center justify-center px-6">

        <div className="w-full max-w-md">


          {/* Heading */}

          <div className="mb-10 text-center">

            <p className="text-xs font-semibold uppercase tracking-[0.3em] text-black/40">

              WELCOME BACK

            </p>


            <h1 className="mt-4 text-6xl font-black tracking-[-0.06em]">

              LOGIN

            </h1>


            <p className="mt-4 text-sm text-black/50">

              Sign in to continue shopping.

            </p>

          </div>



          {/* Form */}

          <form
            onSubmit={handleLogin}
            className="space-y-6"
          >


            {/* EMAIL */}

            <div>

              <label className="mb-2 block text-xs font-semibold uppercase tracking-widest text-black/50">

                Email

              </label>


              <input
                type="email"
                value={email}
                onChange={(e) =>
                  setEmail(e.target.value)
                }
                placeholder="Enter your email"
                required
                className="w-full rounded-2xl border border-black/10 bg-white px-5 py-4 outline-none transition focus:border-black"
              />

            </div>



            {/* PASSWORD */}

            <div>

              <label className="mb-2 block text-xs font-semibold uppercase tracking-widest text-black/50">

                Password

              </label>


              <div className="relative">

                <input
                  type={
                    showPassword
                      ? 'text'
                      : 'password'
                  }
                  value={password}
                  onChange={(e) =>
                    setPassword(e.target.value)
                  }
                  placeholder="Enter your password"
                  required
                  className="w-full rounded-2xl border border-black/10 bg-white px-5 py-4 pr-12 outline-none transition focus:border-black"
                />


                <button
                  type="button"
                  onClick={() =>
                    setShowPassword(
                      current => !current
                    )
                  }
                  className="absolute right-4 top-1/2 -translate-y-1/2 text-black/40 hover:text-black"
                >

                  {showPassword
                    ? <EyeOff size={19} />
                    : <Eye size={19} />
                  }

                </button>

              </div>

            </div>



            {/* ERROR */}

            {error && (

              <div className="rounded-2xl bg-red-50 px-5 py-4 text-sm font-medium text-red-600">

                {error}

              </div>

            )}



            {/* LOGIN BUTTON */}

            <button
              type="submit"
              disabled={loading}
              className="flex w-full items-center justify-center gap-3 rounded-full bg-black px-8 py-5 text-sm font-semibold text-white transition hover:scale-[1.01] disabled:cursor-not-allowed disabled:opacity-50"
            >

              <LogIn size={18} />

              {loading
                ? 'LOGGING IN...'
                : 'LOGIN'}

            </button>

          </form>



          {/* REGISTER */}

          <p className="mt-8 text-center text-sm text-black/50">

            Don't have an account?

            {' '}

            <Link
              to="/register"
              className="font-semibold text-black underline"
            >

              Create one

            </Link>

          </p>

        </div>

      </section>

    </main>

  )

}

export default Login