package principal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import classes.Persistencia;
import classes.Pessoa;
import telas.Telas;


public class App {

	public static void main(String[] args) throws IOException, InterruptedException {
		ArrayList <Pessoa> pessoas = new ArrayList();
		boolean exit = true;
		int dimensoes [] = Telas.telaPrincipal(" ");
		int largura = dimensoes[0];
		int altura = dimensoes[1];
		int decisao;
		
		pessoas = Persistencia.lerArquivo();
		do {
			// ArrayList <String> lista = new ArrayList();
			List<String> lista = new ArrayList<>(List.of("ESCOLHA","","CONSULTAR PESSOAS", "INCLUIR PESSOAS",
					"EXCLUIR PESSOAS", "MONTAR ÁRVORE","SAIR"));
			String msg = "FAÇA SUA OPÇÃO";
			
			Telas.escreverNaTela(msg, 80, 8, lista);
			decisao = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2));
						
			System.out.println(decisao);
			System.out.println(dimensoes[0]+ " "+ dimensoes[1]);
			
			//  LISTAR AS PESSOAS DISPONIVEIS
			if (decisao == 1) {				
				ArrayList <String> nomes = new ArrayList();
				nomes.add("PESSOAS DISPONÍVEIS:");
				nomes.add("");
				for (Pessoa var:pessoas) {
					nomes.add(var.getNome());
				}
				nomes.add("VOLTAR");
				msg = "ESCOLHA UMA PESSOA PARA CRIAR A ÁRVORE GENEALÓGICA OU VOLTAR AO MENU PRINCIPAL: ";
				Telas.escreverNaTela(msg, 10, 4, nomes);
				int choice = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2)) + 1;				
				/*
				if (nomes.get(choice).equals("VOLTAR")) {
					System.out.println(nomes.get(choice)+ " " + choice);
				}
				else {
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							System.out.println(nomes.get(choice)+ " " + choice);
						}
					}
				}
				*/
				if (!nomes.get(choice).equals("VOLTAR")) {
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							System.out.println(nomes.get(choice)+ " " + choice);
						}
					}
				}
				
			}
			
			
			// INCLUIR PESSOAS NO ARQUIVO
			if (decisao == 2) {
				msg = "DIGITE O NOME DA PESSOA";
				String label = "NOME: ";
				Telas.cls("");
				String nome = Telas.digitarTexto(msg, label, 10);
				
				msg = "DIGITE A DATA DO NASCIMENTO NO FORMATO dd/mm/aaaa: ";
				label = "DATA DE NASCIMENTO (dd/MM/aaaa): ";
				String nasc = Telas.digitarTexto(msg, label, 11);
				
				msg = "DIGITE NOME DO PAI ";
				label = "NOME DO PAI: ";
				String pai = Telas.digitarTexto(msg, label, 12);
				
				msg = "DIGITE NOME DA MÃE ";
				label = "NOME DA MÃE: ";
				String mae = Telas.digitarTexto(msg, label, 13);
				
				System.out.println (nome);
				System.out.println (nasc);
				System.out.println (pai);
				System.out.println (mae);
			}
			
			if (decisao == 5) {
				Telas.fecharTela();
			}
		}while (exit);
	}

}
