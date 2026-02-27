import java.util.Scanner;

// Clase de excepción personalizada para item no encontrado
class ItemNotFoundException extends Exception {
    public ItemNotFoundException(String message) {
        super(message);
    }
}

public class ShoppingCart {
    public static void main(String[] args) {
        // Inicializacion de arrays para items and prices
        String[] item = new String[10];
        float[] price = new float[10];

        // Poblar arrays con datos
        item[0] = "Leche"; price[0] = 0.50f;
        item[1] = "Azucar"; price[1] = 0.30f;
        item[2] = "Sal"; price[2] = 2.00f;
        item[3] = "Huevos"; price[3] = 1.50f;
        item[4] = "Pan"; price[4] = 2.50f;
        item[5] = "Carne"; price[5] = 3.00f;
        item[6] = "Papel"; price[6] = 5.00f;
        item[7] = "Frijol"; price[7] = 1.00f;
        item[8] = "Arroz"; price[8] = 1.20f;
        item[9] = "Cereal"; price[9] = 0.80f;

        finditem("Sopa",item);
        Scanner scanner = new Scanner(System.in);

        // Bucle infinito externo para multiples usuarios
        while (true) {

            // Bucle infinito interno para las compras de un solo usuario
            float totalBill = 0.0f;
            while (true) {
                try {
                    System.out.println("Ingresa el nombre del item (o escribe 'finish' para terminar la compra):");
                    String inputItem = scanner.nextLine();

                    // Revisar si el usuario quiere terminar la compra
                    if (inputItem.equalsIgnoreCase("finish")) {
                        System.out.println("Tu cuenta total es: $" + totalBill);
                        System.out.println("Gracias por comprar con nosotros!");
                        break; // Salir del bucle interior
                    }

                    // Encontrar el indice de un item en la cadena
                    int itemIndex = -1;
                    for (int i = 0; i < item.length; i++) {
                        if (item[i].equalsIgnoreCase(inputItem)) {
                            itemIndex = i;
                            break;
                        }
                    }

                    // Si el item no se encuentra, lanza la excpeción perzonalizada
                    if (itemIndex == -1) {
                        throw new ItemNotFoundException("Item '" + inputItem + "' no encontrado. Por favor intenta otra vez.");
                    }

                    // Preguntar la cantidad del item
                    System.out.println("Ingresa la cantidad de " + item[itemIndex] + ":");
                    int quantity = scanner.nextInt();
                    scanner.nextLine(); // Consume the newline character

                    // Calcular el costo del item y agregar a la cuenta total
                    float itemCost = price[itemIndex] * quantity;
                    totalBill += itemCost;

                    System.out.println("Agrega " + quantity + " x " + item[itemIndex] + " a la cuenta. Total actual: $" + totalBill);
                } catch (ItemNotFoundException e) {
                    System.out.println(e.getMessage()); // Imprime el mensaje de la excpecion
                } catch (Exception e) {
                    System.out.println("Entrada invalida. Por favor intenta otra vez.");
                    scanner.nextLine(); // Limpia la entrada invalida
                }

            }
			String userInput = scanner.nextLine();
            // Salir del programa si el usuario escribe "exit"
            if (userInput.equalsIgnoreCase("exit")) {
                System.out.println("Gracias por usar el carro de compras. Hasta luego!");
                break;
            }

        }

        scanner.close();
    }
     public static void finditem (String input,String[] item) {
                boolean marker = false;
                int i;
                for (i=0;i<10;i++){
                    if(item[i]==input) {
                        marker = true;
                        System.out.println("El item " + input + " Se ha encontrado en el indice " + i);
                    }
                }
                if (marker==false){
                    System.out.println("No se ha encontrado el item " + input);
                }
            }
}
