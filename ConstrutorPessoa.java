package AulaConstrutores;

public class ConstrutorPessoa {
	
	public static void main(String[] args) {
		
		Pessoa jogador1 = new Pessoa("Bradley Cooper");
		Pessoa jogador2 = new Pessoa(50);
		Pessoa jogador3 = new Pessoa("Bradley Cooper", 50);
		
		System.out.println(jogador1.getNome());
		System.out.println(jogador2.getIdade() + " anos");
		System.out.println(jogador3.getNome() + ", " + jogador3.getIdade() + " anos" );
	}

}
