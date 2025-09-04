package vehiculos

fun sistemaVehiculos() {
    println("🎯 === SISTEMA DE GESTIÓN DE VEHÍCULOS ===\n")

    // ========== 1. CONSTRUCTORES Y PROPIEDADES ==========
    println("🏗️ --- CREANDO GARAGES ---")

    // Constructor por defecto
    val garage1 = Garage()
    garage1.mostrarEstado()

    // Constructor con parámetros
    val garage2 = Garage("Garage Norte", 15, 5)
    garage2.mostrarEstado()

    // Simulando constructor secundario con función
    val garageTaller = crearGarageParaTaller(4)
    garageTaller.mostrarEstado()

    // ========== 2. HERENCIA ==========
    println("\n⚡ --- GARAGE ELÉCTRICO ---")
    val garageElectrico = GarageElectrico("EcoGarage", 12)
    garageElectrico.mostrarEstado()
    garageElectrico.agregarEstaciones(3)

    // ========== 3. GETTERS Y SETTERS ==========
    println("\n⚙️ --- PROBANDO PROPIEDADES CALCULADAS ---")
    println("Espacios libres en garage1: ${garage1.espaciosLibres}")
    garage1.espaciosLibres = 3  // Usando setter
    println("Después de establecer espacios libres a 3:")
    garage1.mostrarEstado()

    // ========== 4. CLASES ABSTRACTAS E INTERFACES ==========
    println("\n🚗 --- CREANDO VEHÍCULOS ---")

    val auto1 = Auto("Toyota", "Corolla")
    val auto2 = Auto("Honda", "Civic")
    val moto1 = Motocicleta("Yamaha", "FZ16")
    val moto2 = Motocicleta("Honda", "CBR")

    // Mostrar información usando método de clase abstracta
    println("\n📋 Lista de vehículos:")
    auto1.mostrarInfo()
    auto2.mostrarInfo()
    moto1.mostrarInfo()
    moto2.mostrarInfo()

    // ========== 5. USANDO INTERFACES ==========
    println("\n🚦 --- PROBANDO VEHÍCULOS ---")

    // Encender vehículos
    auto1.encender()
    moto1.encender()

    // Acelerar
    println("\n🚀 Acelerando:")
    auto1.acelerar()
    auto1.acelerar()
    moto1.acelerar()

    // Intentar acelerar sin encender
    auto2.acelerar()  // Debería mostrar error

    // Mostrar velocidades actuales
    println("\n📊 Velocidades actuales:")
    auto1.mostrarInfo()
    auto2.mostrarInfo()
    moto1.mostrarInfo()

    // Frenar
    println("\n🛑 Frenando:")
    auto1.frenar()
    moto1.frenar()
    moto1.frenar()  // Debería llegar a 0

    // Estado final
    println("\n📋 Estado final de vehículos:")
    auto1.mostrarInfo()
    auto2.mostrarInfo()
    moto1.mostrarInfo()
    moto2.mostrarInfo()

    // ========== 6. POLIMORFISMO ==========
    println("\n🎭 --- DEMOSTRANDO POLIMORFISMO ---")

    val flota: List<Vehiculo> = listOf(auto1, auto2, moto1, moto2)
    val vehiculosConducibles: List<Conducible> = listOf(auto1, auto2, moto1, moto2)

    println("🚗 Todos los vehículos de la flota:")
    flota.forEach { it.mostrarInfo() }

    println("\n🔑 Encendiendo todos los vehículos:")
    vehiculosConducibles.forEach { it.encender() }

    println("\n🚀 Acelerando todos los vehículos:")
    vehiculosConducibles.forEach { it.acelerar() }

    println("\n📊 Estado final de la flota:")
    flota.forEach { it.mostrarInfo() }

    println("\n🎉 ¡Sistema de vehículos funcionando correctamente!")
}

fun main() {
    sistemaVehiculos()
}