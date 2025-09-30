package org.example;

// Subsistema complejo 1: Procesador
class Procesador {
    public void iniciar() { 
        System.out.println("🔄 Procesador iniciado correctamente"); 
    }
    
    public void ejecutarProcesos() { 
        System.out.println("⚡ Procesador ejecutando tareas del sistema"); 
    }
}

// Subsistema complejo 2: Memoria RAM
class MemoriaRAM {
    public void cargarDatos() { 
        System.out.println("📦 Memoria RAM cargando datos del sistema"); 
    }
    
    public void asignarEspacio() { 
        System.out.println("🗂️  Memoria RAM asignando espacio para programas"); 
    }
}

// Subsistema complejo 3: Disco Duro
class DiscoDuro {
    public void arrancar() { 
        System.out.println("💾 Disco duro iniciando secuencia de arranque"); 
    }
    
    public void leerInformacion() { 
        System.out.println("📖 Disco duro leyendo archivos del sistema operativo"); 
    }
}

// PATRÓN FACADE: Simplifica la interacción con múltiples subsistemas complejos
public class SistemaComputadora {
    // Referencias a todos los subsistemas complejos
    private Procesador procesador;
    private MemoriaRAM memoria;
    private DiscoDuro disco;
    
    // Constructor: inicializa todos los componentes internos
    public SistemaComputadora() {
        this.procesador = new Procesador();
        this.memoria = new MemoriaRAM();
        this.disco = new DiscoDuro();
    }
    
    // INTERFAZ SIMPLIFICADA: Una sola operación coordina todo el arranque
    public void encenderComputadora() {
        System.out.println("🖥️  === INICIANDO SISTEMA COMPUTADORA ===");
        // El facade coordina el orden correcto de operaciones complejas
        disco.arrancar();           // Primero el disco
        memoria.cargarDatos();      // Luego la memoria
        procesador.iniciar();       // Después el procesador
        disco.leerInformacion();    // Cargar sistema operativo
        memoria.asignarEspacio();   // Preparar memoria para programas
        procesador.ejecutarProcesos(); // Finalmente ejecutar procesos
        System.out.println("✅ === COMPUTADORA LISTA PARA USAR ===");
    }
    
    // Operación simplificada para apagar
    public void apagarComputadora() {
        System.out.println("⚠️  === APAGANDO SISTEMA COMPUTADORA ===");
        System.out.println("💤 Sistema apagado de forma segura");
    }
}