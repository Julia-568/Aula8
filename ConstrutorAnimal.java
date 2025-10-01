package AulaConstrutores;

public class ConstrutorAnimal {
	
	public static void main(String[] args) {
		
		Animal animal1 = new Animal(1.75f);
		Animal animal2 = new Animal("Preto");
		Animal animal3 = new Animal(1.75f, "Preto");
		
		System.out.println(animal1.getTamanho());
		System.out.println(animal2.getCor());
		System.out.println(animal3.getTamanho() + ", " + animal3.getCor());
		
	}

}
