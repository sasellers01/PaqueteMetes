public class Envio {
	String numero;
	Float precio;
	
	//El constructor se llama igual que la clase.
	//Un constructor inicializa los atributos del objeto.
	public Envio(String numero, Float precio) {
		this.numero = numero; //Es el objeto que está usando el código en ese momento.
		this.precio = precio;
		System.out.println("Construyendo objeto Envio...");
	}
	
	public String verComoString() {
		String texto = this.numero + "\t\t" + this.precio + "€";
		return texto;
	}
}