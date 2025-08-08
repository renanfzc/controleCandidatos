package candidatura;

import java.util.Random;
import java.util.concurrent.ThreadLocalRandom;

public class ProcessoSeletivo {
	public static void main(String[] args) {
		/*analisarCandidato(1900.00);
		analisarCandidato(2000.00);
		analisarCandidato(2200.00);*/
		//selecaoCandidatos();
		//imprimirSelecionados();
		String [] candidatos = {"FELIPE", "MARCIA", "JULIA", "PAULO", "AUGUSTO"};
		
		for(String candidato : candidatos) {
			entrandoEmContato(candidato);
		}
		
	}
	
	static void entrandoEmContato(String candidato) {
		int tentativasRealizadas = 1;
		boolean continuarTentando = true;
		boolean atendeu = false;
		do {
			//precisam sofrer alterações senao entram em um loop infinito
			atendeu = atender();
			continuarTentando = !atendeu;
			if(continuarTentando) {
				tentativasRealizadas++;
			}else {
				System.out.println("Contato realizado com sucesso");
			}
			
		}while (continuarTentando && tentativasRealizadas < 3);
		
		
		if(atendeu) {
			System.out.println("CONSEGUIMOS CONTATO COM, " + candidato + " NA " + tentativasRealizadas + " TENTATIVA REALIZADA.");
		}else {
			System.out.println("NAO CONSEGUIMOS CONTATO COM, " + candidato + " NUMERO MAXIMO DE TENTATIVAS " + tentativasRealizadas);
		}
		
	}
	
	//metodo auxiliar
	static boolean atender() {
		return new Random().nextInt(3) == 1;
	}
	
	static void imprimirSelecionados() {
		String [] candidatos = {"FELIPE", "MARCIA", "JULIA", "PAULO", "AUGUSTO"};
		
		System.out.println("Imprimindo a lista de candidatos informando o indice do elementoe");
		
		for(int i = 0; i < candidatos.length; i++) {
			System.out.println("O candidato de n° " + (i + 1)  + " é " + candidatos[i]);
		}
		
		System.out.println("Forma abreviada de interação for each");
		
		for(String candidato:candidatos) {
			System.out.println("O candidato selecionado foi " + candidato );
		}
	}
	
	static void selecaoCandidatos() {
		String [] candidatos = {"FELIPE", "MARCIA", "JULIA", "PAULO", "AUGUSTO", "MONICA", "FABRICIO", "MIRELA", "DANIELA", "JORGE"};
		
		int candidatosSelecionados = 0;
		int candidatoAtual = 0;
		double salarioBase = 2000.0;
		while(candidatosSelecionados < 5 && candidatoAtual < candidatos.length) {
			String candidato = candidatos[candidatoAtual];
			double salarioPretendido = valorPretendido();
			
			System.out.println("O candidato " + candidato + " Solicitou este valor de salário " + salarioPretendido);
			if (salarioBase >= salarioPretendido) {
				System.out.println("O candidato " + candidato + " foi selecionado para a vaga");
				candidatosSelecionados++;
			}
			candidatoAtual++;
		}
				
	}
	
	//metodo que simula o valor pretendido
	static double valorPretendido() {
		return ThreadLocalRandom.current().nextDouble(1800.0, 2200.0);
						
	}
	
	static void analisarCandidato(double salarioPretendido) {
		double salarioBase = 2000.00;
		if (salarioBase > salarioPretendido) {
			System.out.println("Ligar para o candidato");
		}else if(salarioBase == salarioPretendido) {
			System.out.println("Ligar para o canditado com contra proposta");
		}else {
			System.out.println("Aguardando o resultado dos demais candidatos");
		}
	}
}
