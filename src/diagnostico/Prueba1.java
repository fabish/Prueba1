package diagnostico;

public class Prueba1 {

	public static void main(String[] args) {
		///Herencia
		Animal animal1 = new Perro();
		Animal animal2 = new Gato();

		animal1.hacerSonido();
		animal2.hacerSonido();
		
		//EJEMPLO DE ARREGLOS
		int[] valores2 = new int[10];
		
		String[] nombres = {
			    "Josue",
			    "Francisco",
			    "Carlos",
			    "Ana"
			};

			for (int i = 0; i < nombres.length; i++) {
			    System.out.println(nombres[i]);
			}
		
		
        // Arreglo de 10 elementos tipo int
        int[] valores = new int[10];

        // Inicializar arreglo
        for (int i = 0; i < valores.length; i++) {
            valores[i] = i;
        }

        // Imprimir valores originales
        System.out.println("Valores originales:");

        for (int i = 0; i < valores.length; i++) {
            System.out.println("Posición " + i + ": " + valores[i]);
        }

        // Incrementar valores +1
        for (int i = 0; i < valores.length; i++) {
            valores[i] = valores[i] + 1;
        }
     // Imprimir nuevos valores
        System.out.println("\nValores incrementados:");

        for (int i = 0; i < valores.length; i++) {
            System.out.println("Posición " + i + ": " + valores[i]);
        }

        // Obtener suma
        int suma = suma(valores);

        // Obtener valor máximo
        int maxValor = maxValor(valores);

        // Obtener promedio
        double promValor = promValor(valores);
        
     // Mostrar resultados
        System.out.println("\nResultados:");
        System.out.println("Suma: " + suma);
        System.out.println("Valor máximo: " + maxValor);
        System.out.println("Promedio: " + promValor);
        
        // Ejecutar método final
        boolean resultado = metodoFinal(
                suma,
                maxValor,
                promValor,
                "Francisco Torres"
        );

        System.out.println("Resultado del nombre: " + resultado);
    }
	
	 // Método suma
    public static int suma(int[] arreglo) {

        int resultado = 0;

        for (int i = 0; i < arreglo.length; i++) {
            resultado = resultado + arreglo[i];
        }

        return resultado;
    }
    
    // Método para obtener el valor máximo
    public static int maxValor(int[] arreglo) {

        int maximo = arreglo[0];

        for (int i = 1; i < arreglo.length; i++) {

            if (arreglo[i] > maximo) {
                maximo = arreglo[i];
            }
        }

        return maximo;
    }
    
    // Método para obtener el promedio
    public static double promValor(int[] arreglo) {

        int suma = suma(arreglo);

        return (double) suma / arreglo.length;
    }

    // Método final
    public static boolean metodoFinal(
            int suma,
            int maxValor,
            double promValor,
            String nombre) {

        // Resta
        double resta = suma - maxValor;

        // Multiplicación
        double multiplicacion = suma * maxValor * promValor;

        // Imprimir resultados
        System.out.println("\nResultados del método final:");

        System.out.println("Resta: " + resta);
        System.out.println("Multiplicación: " + multiplicacion);

        // Comparar nombre
        if (nombre.equals("Francisco Torres")) {
            return true;
        } else {
            return false;
        }
    }


}


