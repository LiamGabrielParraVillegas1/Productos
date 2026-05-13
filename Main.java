public class Main {
    public static void main(String[] args) {

        Producto producto1 = new Producto("Laptop", 12000, 5);
        Producto producto2 = new Producto("Mouse", 250, 10);
        Producto producto3 = new Producto("Teclado", 600, 0);

        System.out.println("INFORMACION ANTES DEL DESCUENTO");

        producto1.mostrarInfo();


        producto2.mostrarInfo();


        producto3.mostrarInfo();

        producto1.aplicarDescuento(10);
        producto2.aplicarDescuento(15);
        producto3.aplicarDescuento(20);

        System.out.println("INFORMACION DESPUES DEL DESCUENTO");
        producto1.mostrarInfo();
        producto2.mostrarInfo();
        producto3.mostrarInfo();

        System.out.println("DISPONIBILIDAD");

        if (producto1.hayDisponibilidad()) {
            System.out.println(producto1.nombre + " tiene disponibilidad");
        } else {
            System.out.println(producto1.nombre + " no tiene disponibilidad");
        }

        if (producto2.hayDisponibilidad()) {
            System.out.println(producto2.nombre + " tiene disponibilidad");
        } else {
            System.out.println(producto2.nombre + " no tiene disponibilidad");
        }

        if (producto3.hayDisponibilidad()) {
            System.out.println(producto3.nombre + " tiene disponibilidad");
        } else {
            System.out.println(producto3.nombre + " no tiene disponibilidad");
        }
    }
}