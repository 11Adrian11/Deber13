public class App {
    public static void main(String[] args) {
        // Prueba Ejercicio 1
        Mascota m1 = new Mascota("Firulais", "Perro", 3);
        Mascota m2 = new Mascota("Michi", "Gato", 2);
        m1.mostrarInfo();
        m2.mostrarInfo();

        // Prueba Ejercicio 2
        Telefono t1 = new Telefono("Samsung", "S24", 250.0);
        t1.mostrarInfo();
        
        System.out.println("Actualizando precio...");
        t1.setPrecio(220.0); // Cambio válido
        t1.setPrecio(-50.0); // Cambio inválido
        t1.mostrarInfo();
    }
}