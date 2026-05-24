package Agna;

public class Estudante {
	int matricula;
	String nome;
	char sexo;
	double notas[] = new double [4];
	
	void exibir() {
		System.out.println("Número de matricula = " + matricula);
		System.out.println("Nome do aluno = " + nome);
		System.out.println("Sexo = " + sexo);
	}
	
	void atribuirNota(int numProva, double nota) {
		notas[numProva - 1] = nota;
	}
	
	double lerNota(int numProva) {
		return notas[numProva - 1];
	}
}
