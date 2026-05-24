package Agna;

public class TesteEstudante {
	public static void main(String []args) {
		
		Estudante e = new Estudante();
		
		e.matricula = 2004001;
		e.nome = "Maria Silva";
		e.sexo = 'F';
		
		e.atribuirNota(1, 7.0);
		e.atribuirNota(2, 8.2); 
		e.atribuirNota(3, 6.0);
		e.atribuirNota(4, 5.5);
		
		e.exibir();
		System.out.println();
		
		System.out.println("Nota 1: " + e.lerNota(1));
		System.out.println("Nota 2: " + e.lerNota(2));
		System.out.println("Nota 3: " + e.lerNota(3));
		System.out.println("Nota 4: " + e.lerNota(4));
	}
}
