package principal;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import classes.Persistencia;
import classes.Pessoa;
import services.Choice;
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
					"EXCLUIR PESSOAS", "INCLUIR/ALTERAR RELACIONAMENTO","EDITAR NOME / DATA NASCIMENTO","SAIR"));
			String msg = "FAÇA SUA OPÇÃO";
			
			Telas.escreverNaTela(msg, largura/2 - 10, 8, lista, altura-5);
			decisao = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2));
						
			System.out.println(decisao);
			System.out.println(dimensoes[0]+ " "+ dimensoes[1]);
			
			
			
			//  LISTAR AS PESSOAS DISPONIVEIS
			if (decisao == 1) {		
				ArrayList<String> nomes = Pessoa.listarNomes(pessoas);
				List <String> arvore = new ArrayList<>();
				
				msg = "ESCOLHA UMA PESSOA PARA CRIAR A ÁRVORE GENEALÓGICA OU VOLTAR AO MENU PRINCIPAL: ";
				Telas.escreverNaTela(msg, 5, 4, nomes, altura-5);
				
				 
				int choice = Choice.escolha(msg, nomes, largura, altura);
																	
				if (!nomes.get(choice).equals("VOLTAR")) {
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							arvore = Pessoa.montaArvore(pessoas, aux);
							Telas.mostrarArvore("TECLE QUALQUER TECLA PARA SAIR", 2, 2, arvore, altura-5);
						}
					}
				}
			}
			
			
			
			// INCLUIR PESSOAS NO ARQUIVO
			if (decisao == 2) {			
				msg = "INCLUIR PESSOAS";
				String label = "NOME: ";
				Telas.cls("");
				String nome = Telas.digitarTexto(msg, label,20, 10);
				
				
				label = "DATA DE NASCIMENTO (dd/MM/aaaa) OU 0 SE NÃO SOUBER: ";
				String nasc = Telas.digitarTexto(msg, label,20, 11);

				if (nasc.equals("0")) {
					nasc = null;
				}
				
				Pessoa pessoa = new Pessoa(nome, nasc);
				pessoas.add(pessoa);
			}
			
			
			// EXCLUIR PESSOAS
			if (decisao == 3) {
				ArrayList<String> nomes = Pessoa.listarNomes(pessoas);
				
				msg = "ESCOLHA UMA PESSOA PARA EXCLUIR DO ARQUIVO OU VOLTAR AO MENU PRINCIPAL: ";
				Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
				
				int choice = Choice.escolha(msg, nomes, largura, altura);
												
				if (!nomes.get(choice).equals("VOLTAR")) {
					for (Pessoa aux : pessoas) {
						
						if (nomes.get(choice).equals(aux.getPai())) {
							aux.setPai(null);
						}
						if (nomes.get(choice).equals(aux.getMae())) {
							aux.setMae(null);
						}
					}
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							pessoas.remove(aux);
							msg = "                                                                        ";
							nomes = Pessoa.listarNomes(pessoas);
							Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
							Telas.mostraMsg(2,altura-2, "EXCLUÍDO COM SUCESSO");
							System.out.println("Excluído: "+ nomes.get(choice)+ " " + choice);
							try {
							    Thread.sleep(5000); // pausa por 5 segundos
							} catch (InterruptedException e) {
							    Thread.currentThread().interrupt();
							}
							break;
						}
					}
				}
				
			}
			
			
			//  INCLUIR/ALTERAR RELACIONAMENTO
			if (decisao == 4) {
				Pessoa filho = null;
				ArrayList<String> nomes = Pessoa.listarNomes(pessoas);
				msg = "ESCOLHER A 1ª PESSOA (FILHO/FILHA): ";
				Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
				
				int choice = Choice.escolha(msg, nomes, largura, altura);
				
				if (!nomes.get(choice).equals("VOLTAR")) {
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							filho = aux;
							System.out.println("FILHO: "+nomes.get(choice)+ " " + choice);
						}
					}
				
				
					msg = "ESCOLHA O NOME DO PAI OU 0 SE FOR DESCONHECIDO: ";
					Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
					filho.setPai(null);
					
					choice = Choice.escolha(msg, nomes, largura, altura);
					
					if (!nomes.get(choice).equals("VOLTAR")) {
						for (Pessoa aux : pessoas) {
							if (nomes.get(choice).equals(aux.getNome())) {
								Pessoa pai = aux;
								filho.setPai(pai.getNome());
								System.out.println("PAI: "+nomes.get(choice)+ " " + choice);
							}
						}				
					
						msg = "ESCOLHA O NOME DA MÃE OU 0 SE FOR DESCONHECIDO: ";
						Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
						filho.setMae(null);
		
						choice = Choice.escolha(msg, nomes, largura, altura);
						
						if (!nomes.get(choice).equals("VOLTAR")) {
							for (Pessoa aux : pessoas) {
								if (nomes.get(choice).equals(aux.getNome())) {
									Pessoa mae = aux;
									filho.setMae(mae.getNome());
									System.out.println("MÃE: "+nomes.get(choice)+ " " + choice);
								}
							}					
						}
					}
				}
			}
			
			
			//EDITAR NOME OU DATA DE NASCIMENTO
			if (decisao == 5) {
				ArrayList<String> nomes = Pessoa.listarNomes(pessoas);
				msg = "ESCOLHER A PESSOA: ";
				Telas.escreverNaTela(msg, 10, 4, nomes, altura-5);
				
				int choice = Choice.escolha(msg, nomes, largura, altura);
				
				if (!nomes.get(choice).equals("VOLTAR")) {
					String novoNome = null;
					String nomeAntigo = nomes.get(choice);
					for (Pessoa aux : pessoas) {
						if (nomes.get(choice).equals(aux.getNome())) {
							lista = new ArrayList<>(List.of("EDITAR NOME OU 0 SE ESTIVER CORRETO:"," ",aux.getNome()));
							Telas.escreverNaTela("EDITAR DADOS", 10, 4, lista, altura-5);
							novoNome = Telas.digitarTexto("EDITAR NOME","", 10, 8);
							if(!novoNome.equals("0")) {
								aux.setNome(novoNome);
							}
							Telas.mostraMsg(10, 10, "EDITAR DATA DE NASCIMENTO ATUAL "+aux.getNasc()+" OU 0 SE ESTIVER CORRETO:");
							String novoNasc = Telas.digitarTexto("EDITAR DATA DE NASCIMENTO","", 10, 11);
							if(!novoNasc.equals("0")) {
								aux.setNasc(novoNasc);
							}
						}
					}
					for (Pessoa aux : pessoas) {
						if (aux.getPai().equals(nomeAntigo)) {
							aux.setPai(novoNome);
						}
						if (aux.getMae().equals(nomeAntigo)) {
							aux.setMae(novoNome);
						}
						
					}
				}				
			}
			
			
			
			//  SALVAR E SAIR
			if (decisao == 6) {
				Persistencia.gravarArquivo(pessoas);
				exit = false;
				Telas.fecharTela();
			}
		}while (exit);
	}

}


