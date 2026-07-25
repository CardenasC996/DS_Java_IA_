public class Otra_clase {
    public static void main(String[] args) {
        int numero = 10;
        String texto = "Hola, mundo!";
        boolean esVerdadero = true;

        System.out.println("Número: " + numero);
        System.out.println("Texto: " + texto);
        System.out.println("Es verdadero: " + esVerdadero);

        int entero = 5;
        double decimal = entero; // Conversión implícita de int a double
        System.out.println("Entero: " + entero);
        System.out.println("Decimal: " + decimal);

        // Ejemplo de conversión explícita
        double otroDecimal = 7.8;
        int convertido = (int) otroDecimal; // pierde la parte decimal
        System.out.println("Double original: " + otroDecimal);
        System.out.println("Convertido a int: " + convertido);
    }
}
