package Actividad3;

public class Main {

	public static void main(String[] args) {

		// con parametros
		Persona persona1 = new Persona("Marcelo","Marcelo",17,true,12345678);

		persona1.mostrarDatos();
//sin parametros
		Persona persona2 = new Persona();

		persona2.setNombres ("Jefferson");
		persona2.setApellidos ("Mallon");
		persona2.setEdad (17);
		persona2.setCasado (true);
		persona2.setNumeroDocumentoIdentidad (87654321);

		persona2.mostrarDatos();

		Persona persona3 = new Persona();

		persona3.setNombres ("Benjamin");
		persona3.setApellidos ("Barrios");
		persona3.setEdad (16);
		persona3.setCasado (false);
		persona3.setNumeroDocumentoIdentidad (11223344);

		persona3.mostrarDatos();

	}
}