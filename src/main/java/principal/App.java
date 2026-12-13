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
		
		
		do {
			// ArrayList <String> lista = new ArrayList();
			List<String> lista = new ArrayList<>(List.of("ESCOLHA","","CONSULTAR PESSOAS", "INCLUIR PESSOAS",
					"EXCLUIR PESSOAS", "MONTAR ÁRVORE","SAIR"));
			String msg = "FAÇA SUA OPÇÃO";
			
			Telas.escreverNaTela(msg, 80, 8, lista);
			int decisao = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2));
						
			System.out.println(decisao);
			System.out.println(dimensoes[0]+ " "+ dimensoes[1]);
			
			if (decisao == 1) {
				pessoas = Persistencia.lerArquivo();
				ArrayList <String> nomes = new ArrayList();
				nomes.add("PESSOAS DISPONÍVEIS:");
				nomes.add("");
				for (Pessoa var:pessoas) {
					nomes.add(var.getNome());
				}
				nomes.add(" VOLTAR");
				msg = "ESCOLHA UMA PESSOA PARA CRIAR A ÁRVORE GENEALÓGICA OU VOLTAR AO MENU PRINCIPAL: ";
				Telas.escreverNaTela(msg, 10, 4, nomes);
				decisao = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2));
				
			}
			
			if (decisao == 5) {
				Telas.fecharTela();
			}
		}while (exit);
	}

}
