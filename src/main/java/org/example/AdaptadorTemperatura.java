package org.example;

// Sistema antiguo que solo funciona con grados Fahrenheit
class SensorFahrenheit {
    // Simula un sensor viejo que devuelve temperatura corporal normal
    public double obtenerTemperatura() {
        return 98.6; // Temperatura corporal en Fahrenheit (37°C)
    }
}

// Interfaz moderna que necesitamos usar (trabaja con Celsius)
interface LectorTemperatura {
    double obtenerTemperaturaEnCelsius();
}

// PATRÓN ADAPTER: Convierte el sensor viejo para que funcione con el sistema nuevo
public class AdaptadorTemperatura implements LectorTemperatura {
    private SensorFahrenheit sensorAntiguo; // Guardamos referencia del sensor viejo
    
    // Constructor: recibe el sensor incompatible
    public AdaptadorTemperatura(SensorFahrenheit sensor) {
        this.sensorAntiguo = sensor;
    }
    
    @Override
    public double obtenerTemperaturaEnCelsius() {
        // Obtenemos temperatura en Fahrenheit del sensor viejo
        double fahrenheit = sensorAntiguo.obtenerTemperatura();
        // ADAPTAMOS: convertimos Fahrenheit a Celsius usando la fórmula matemática
        return (fahrenheit - 32) * 5.0 / 9.0;
    }
}