package AulaConstrutores;

public class ConstrutorCarro {
	
	public static void main(String[] args) {
		
		Carro carro = new Carro("ABC-7423");
		Carro carro1 = new Carro(123456);
		Carro carro2 = new Carro("ABC-7423", 123456);
		
		System.out.println(carro.getPlaca());
		System.out.println(carro1.getNumChassi());
		System.out.println(carro2.getPlaca() + ", " + carro2.getNumChassi());
		
	}

}
