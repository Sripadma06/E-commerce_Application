import { Canvas } from '@react-three/fiber'
import {
  Float,
  MeshDistortMaterial,
  Environment
} from '@react-three/drei'

function LiquidObject() {
  return (
    <Float
      speed={2}
      rotationIntensity={0.8}
      floatIntensity={1.5}
    >
      <mesh scale={2.2}>

        <sphereGeometry args={[1, 64, 64]} />

        <MeshDistortMaterial
          color="#111111"
          distort={0.45}
          speed={2}
          roughness={0.15}
          metalness={0.2}
        />

      </mesh>
    </Float>
  )
}

function HeroScene() {
  return (
    <Canvas
      camera={{
        position: [0, 0, 6],
        fov: 45
      }}
      dpr={[1, 2]}
    >

      <ambientLight intensity={1.5} />

      <directionalLight
        position={[4, 5, 5]}
        intensity={2}
      />

      <LiquidObject />

      <Environment preset="studio" />

    </Canvas>
  )
}

export default HeroScene