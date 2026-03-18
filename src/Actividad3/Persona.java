package Actividad3;

public class Persona {
	
	String nombres;
	String apellidos;
	int edad;
	boolean casado;
	int numeroDocumentoIdentidad; 
	
	
	public Persona() {
		
	}


	public Persona(String nombres, String apellidos, int edad, boolean casado, int numeroDocumentoIdentidad) {
	
		this.nombres = nombres;
		this.apellidos = apellidos;
		this.edad = edad;
		this.casado = casado;
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}


	public String getNombres() {
		return nombres;
	}


	public void setNombres(String nombres) {
		this.nombres = nombres;
	}


	public String getApellidos() {
		return apellidos;
	}


	public void setApellidos(String apellidos) {
		this.apellidos = apellidos;
	}


	public int getEdad() {
		return edad;
	}


	public void setEdad(int edad) {
		this.edad = edad;
	}


	public boolean isCasado() {
		return casado;
	}


	public void setCasado(boolean casado) {
		this.casado = casado;
	}


	public int getNumeroDocumentoIdentidad() {
		return numeroDocumentoIdentidad;
	}


	public void setNumeroDocumentoIdentidad(int numeroDocumentoIdentidad) {
		this.numeroDocumentoIdentidad = numeroDocumentoIdentidad;
	}


	@Override
	public String toString() {
		return "Persona [nombres=" + nombres + ", apellidos=" + apellidos + ", edad=" + edad + ", casado=" + casado
				+ ", numeroDocumentoIdentidad=" + numeroDocumentoIdentidad + "]";
	}


	public void mostrarDatos() {
		System.out.println( toString()  );
	    }

	}
		
