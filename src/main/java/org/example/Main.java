package org.example;

public class Main {
    public static void main(String[] args) {
        System.out.println("🎯 === DEMOSTRACIÓN DE PATRONES DE DISEÑO ===\n");
        
        // ========== EJEMPLO DEL PATRÓN ADAPTER ==========
        System.out.println("🔧 1. PATRÓN ADAPTER - Adaptando sensor incompatible:");
        System.out.println("   Problema: Tenemos un sensor viejo que solo funciona en Fahrenheit");
        System.out.println("   Solución: Creamos un adaptador que convierte a Celsius\n");
        
        // Creamos el sensor antiguo (incompatible)
        SensorFahrenheit sensorViejo = new SensorFahrenheit();
        
        // Creamos el ADAPTER para hacerlo compatible
        AdaptadorTemperatura adaptador = new AdaptadorTemperatura(sensorViejo);
        
        // Mostramos como funciona la adaptación
        System.out.println("   📊 Temperatura original (°F): " + sensorViejo.obtenerTemperatura());
        System.out.println("   🔄 Temperatura adaptada (°C): " + 
            String.format("%.1f", adaptador.obtenerTemperaturaEnCelsius()));
        System.out.println("   ✅ ¡Adaptación exitosa! Sensor viejo ahora funciona con sistema nuevo");
        
        System.out.println("\n" + "=".repeat(70) + "\n");
        
        // ========== EJEMPLO DEL PATRÓN FACADE ==========
        System.out.println("🏗️  2. PATRÓN FACADE - Simplificando sistema complejo:");
        System.out.println("   Problema: Encender una computadora requiere coordinar muchos subsistemas");
        System.out.println("   Solución: Un facade ofrece una interfaz simple para operación compleja\n");
        
        // Creamos el FACADE que simplifica todo
        SistemaComputadora computadora = new SistemaComputadora();
        
        // Una sola llamada maneja toda la complejidad interna
        computadora.encenderComputadora();
        
        System.out.println("\n📱 --- El usuario puede usar la computadora fácilmente ---");
        
        // Operación simplificada de apagado
        computadora.apagarComputadora();
        
        System.out.println("\n🎉 ¡Ambos patrones demostrados exitosamente!");
    }
}