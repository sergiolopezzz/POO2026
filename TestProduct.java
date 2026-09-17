public class TestProduct {

    public static void main(String[] args) {
        Product product = new Product("Teclado mecanico", 150000, 10);

        System.out.println("Producto: " + product.getName()
                + " | Precio: " + product.getPrice()
                + " | Stock: " + product.getStock());

        boolean priceUpdate = product.setPrice(135000);
        System.out.println("Actualizar precio a 135000 -> " + (priceUpdate ? "Aceptado" : "Rechazado"));

        boolean invalidPrice = product.setPrice(-10);
        System.out.println("Actualizar precio a -10 -> " + (invalidPrice ? "Aceptado" : "Rechazado"));

        boolean stockUpdate = product.setStock(25);
        System.out.println("Actualizar stock a 25 -> " + (stockUpdate ? "Aceptado" : "Rechazado"));

        boolean invalidStock = product.setStock(-5);
        System.out.println("Actualizar stock a -5 -> " + (invalidStock ? "Aceptado" : "Rechazado"));

        boolean invalidName = product.setName("   ");
        System.out.println("Actualizar nombre a vacio -> " + (invalidName ? "Aceptado" : "Rechazado"));

        System.out.println("Estado final -> " + product.getName()
                + " | Precio: " + product.getPrice()
                + " | Stock: " + product.getStock());
    }
}
