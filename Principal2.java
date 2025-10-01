package Heranca;

public class Principal2 {


	    public static void main(String[] args) {
	     
	        Veiculo veiculo = new Veiculo("Genérico", "Modelo X", 2020, "Branco");
	        System.out.println("Veículo:");
	        System.out.println("Marca: " + veiculo.getMarca());
	        System.out.println("Modelo: " + veiculo.getModelo());
	        System.out.println("Ano: " + veiculo.getAno());
	        System.out.println("Cor: " + veiculo.getCor());

	  
	        Automovel automovel = new Automovel("Toyota", "Corolla", 2022, "Prata", 4, "2.0 Flex");
	        System.out.println("\nAutomóvel:");
	        System.out.println("Marca: " + automovel.getMarca());
	        System.out.println("Modelo: " + automovel.getModelo());
	        System.out.println("Ano: " + automovel.getAno());
	        System.out.println("Cor: " + automovel.getCor());
	        System.out.println("Número de portas: " + automovel.getNumeroPortas());
	        System.out.println("Motor: " + automovel.getMotor());

	        
	        Moto moto = new Moto("Honda", "CG 160", 2023, "Vermelha", 160);
	        System.out.println("\nMoto:");
	        System.out.println("Marca: " + moto.getMarca());
	        System.out.println("Modelo: " + moto.getModelo());
	        System.out.println("Ano: " + moto.getAno());
	        System.out.println("Cor: " + moto.getCor());
	        System.out.println("Cilindrada: " + moto.getCilindrada() + "cc");
	    }
	}
