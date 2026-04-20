package com.prueba.service;

public class CarritoService {

    // MÉTODO 1 (básico)
    public double calcularTotal(double precio, int cantidad) {
        double total = 0;
        if(precio<=0){
            throw new IllegalArgumentException("El precio no puede ser negativo");
        }              
        if(cantidad<=0){
            throw new IllegalArgumentException("La cantidad no puede ser negativa");
        }
        if (cantidad > 0 && precio >0) {
            total = precio * cantidad;
        }
        return total;
    }

    // MÉTODO 2 (más complejo)
    public double calcularTotalConDescuento(double precio, int cantidad, double descuento) {
        double total = precio * cantidad;
        if (descuento<=0) {
            throw new IllegalArgumentException("El descuento no puede ser negativo");
        }
        if (descuento > 0) {
            total = total - (total * descuento);
        }
        return total;
    }
}