package vehiculos

// ====== INTERFAZ ======
interface Conducible {
    fun encender()
    fun acelerar()
    fun frenar()
}

// ====== CLASE ABSTRACTA ======
abstract class Vehiculo {
    abstract val marca: String
    abstract val modelo: String
    abstract var velocidadActual: Int

    fun mostrarInfo() {
        println("🚗 $marca $modelo - Velocidad: $velocidadActual km/h")
    }
}

// ====== CLASE PRINCIPAL CON CONSTRUCTORES ======
open class Garage(
    open var nombre: String = "Garage Central",
    open var capacidadMaxima: Int = 10,
    open var vehiculosActuales: Int = 0
) {

    init {
        println("🏢 Creando garage: $nombre")
    }

    init {
        println("📊 Capacidad: $capacidadMaxima vehículos")
    }

    // Getter y Setter personalizado
    open var espaciosLibres: Int
        get() = capacidadMaxima - vehiculosActuales
        set(valor) {
            vehiculosActuales = capacidadMaxima - valor
        }

    open val tipo = "convencional"

    fun mostrarEstado() {
        println("\n🏢 === ESTADO DEL GARAGE ===")
        println("📍 Nombre: $nombre")
        println("🏗️ Tipo: $tipo")
        println("🚗 Capacidad máxima: $capacidadMaxima")
        println("🚙 Vehículos actuales: $vehiculosActuales")
        println("🆓 Espacios libres: $espaciosLibres")
        println("📈 Ocupación: ${(vehiculosActuales * 100 / capacidadMaxima)}%")
    }
}

// ====== SUBCLASE (HERENCIA) ======
class GarageElectrico(
    override var nombre: String,
    capacidad: Int
) : Garage(nombre, capacidad, 0) {

    override val tipo = "eléctrico"
    var estacionesCarga = capacidad / 2

    fun agregarEstaciones(nuevas: Int) {
        estacionesCarga += nuevas
        println("⚡ Agregadas $nuevas estaciones de carga. Total: $estacionesCarga")
    }
}

// ====== IMPLEMENTACIÓN DE CLASES CON INTERFAZ ======
class Auto(
    override val marca: String,
    override val modelo: String
) : Vehiculo(), Conducible {

    override var velocidadActual: Int = 0
    private var encendido = false

    override fun encender() {
        if (!encendido) {
            encendido = true
            println("🔑 $marca $modelo encendido")
        } else {
            println("⚠️ $marca $modelo ya está encendido")
        }
    }

    override fun acelerar() {
        if (encendido) {
            velocidadActual += 20
            println("🚀 $marca $modelo acelerando a $velocidadActual km/h")
        } else {
            println("❌ Debe encender el $marca $modelo primero")
        }
    }

    override fun frenar() {
        if (velocidadActual > 0) {
            velocidadActual -= 15
            if (velocidadActual < 0) velocidadActual = 0
            println("🛑 $marca $modelo frenando a $velocidadActual km/h")
        } else {
            println("⏹️ $marca $modelo ya está detenido")
        }
    }
}

class Motocicleta(
    override val marca: String,
    override val modelo: String
) : Vehiculo(), Conducible {

    override var velocidadActual: Int = 0
    private var encendida = false

    override fun encender() {
        if (!encendida) {
            encendida = true
            println("🔑 Motocicleta $marca $modelo encendida")
        } else {
            println("⚠️ Motocicleta $marca $modelo ya está encendida")
        }
    }

    override fun acelerar() {
        if (encendida) {
            velocidadActual += 30
            println("🏍️ $marca $modelo acelerando a $velocidadActual km/h")
        } else {
            println("❌ Debe encender la motocicleta primero")
        }
    }

    override fun frenar() {
        if (velocidadActual > 0) {
            velocidadActual -= 25
            if (velocidadActual < 0) velocidadActual = 0
            println("🛑 $marca $modelo frenando a $velocidadActual km/h")
        } else {
            println("⏹️ $marca $modelo ya está detenida")
        }
    }
}

// Función para simular constructor secundario
fun crearGarageParaTaller(numeroMecanicos: Int): Garage {
    val capacidad = numeroMecanicos * 3
    println("🔧 Creando garage para taller con $numeroMecanicos mecánicos")
    return Garage("Garage Taller", capacidad, 0)
}