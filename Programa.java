/**
 * Programa.java
 * @author: Sergio Seller
 **/
import java.util.Scanner;

public class Programa {
	static Scanner teclado = new Scanner(System.in);
	static Envio[] envios = new Envio[50];
	static Integer iEnvios = 0;
	
	public static void main(String[] args) {
		Boolean repetirMenu = true;
		do {
			switch(verMenu()) {
				case "1":
					registrarEnvio();
					break;
				
				case "2":
					registroEnvios();
					break;
				
				case "3":
					enviar();
					break;
				
				case "X":
				case "x":
					repetirMenu = false;
					break;
					
				default:
					System.out.println("Opción no válida");
			}
		} while(repetirMenu);
		teclado.close();
		System.out.println("Fin del programa. Espero volver a verle pronto.");
	}
	
	public static String verMenu() {
		System.out.println(" === APLICACIÓN DE PaqueteMetes V1=== ");
		System.out.println(" MENÚ ");
		System.out.println("\t1. Registrar Envío.");
		System.out.println("\t2. Registro de Envíos.");
		System.out.println("\t3. Realizar Envío.");
		System.out.println("\tX. Salir.");
		System.out.print("\tOpción: ");
		return teclado.nextLine();
	}
	
	public static void registrarEnvio() {
		while(true){
			try {
				System.out.println("Regristro de envío");
				System.out.print("\tNúmero: ");
				String numero = teclado.nextLine();
				System.out.print("\tPrecio: ");
				Float precio = Float.valueOf(teclado.nextLine());
				Envio envio = new Envio();
				envio.numero = numero;
				envio.precio = precio;
				envios[iEnvios++] = envio;
				System.out.println("Registro OK\n");
			}
			catch (Exception exception) {
				System.out.println("Registro KO\n");
			}
		}
	}
	
	public static void registroEnvios() {
		for (i = 0; i < envios.length; i++) {
			System.out.println("Envío Nº: " + envios[i] + " , precio: " + );
		}
	}
	
	public static void enviar() {
		
	}
}