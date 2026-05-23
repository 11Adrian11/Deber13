public class Telefono {
    private String marca;
    private String modelo;
    private double precio;

    public Telefono(String marca, String modelo, double precio) {
        this.marca = marca;
        this.modelo = modelo;
        setPrecio(precio); // Usamos el setter para validar
    }

    public String getMarca() { return marca; }
    public String getModelo() { return modelo; }
    public double getPrecio() { return precio; }

    public void setPrecio(double precio) {
        if (precio >= 0) {
            this.precio = precio;
        } else {
            System.out.println("Error: El precio no puede ser negativo.");
        }
    }

    public void mostrarInfo() {
        System.out.println("Teléfono: " + marca + " " + modelo + " | Precio: $" + precio);
    }
}