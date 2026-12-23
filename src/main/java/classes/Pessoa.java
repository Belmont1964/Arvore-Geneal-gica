package classes;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import telas.Telas;

public class Pessoa {
	private String nome;
	private String nasc;
	private String pai;
	private String mae;
	
	
	public Pessoa(String nome, String nasc, String pai, String mae) {
		this.nome = nome;
		this.nasc = nasc;
		this.pai = pai;
		this.mae = mae;
	}
	
	public Pessoa(String nome, String nasc) {
		this.nome = nome;
		this.nasc = nasc;
		this.pai = null;
		this.mae = null;
	}
	
	public Pessoa() {
		
	}
	
	

	public String getNome() {
		return nome;
	}

	public void setNome(String nome) {
		this.nome = nome;
	}

	public String getNasc() {
		return nasc;
	}

	public void setNasc(String nasc) {
		this.nasc = nasc;
	}

	public String getPai() {
		return pai;
	}

	public void setPai(String pai) {
		this.pai = pai;
	}

	public String getMae() {
		return mae;
	}

	public void setMae(String mae) {
		this.mae = mae;
	}
	
	public static ArrayList<String> listarNomes (ArrayList <Pessoa> pessoas) {
		ArrayList <String> nomes = new ArrayList();
		nomes.add("PESSOAS DISPONÍVEIS:");
		nomes.add("");
		for (Pessoa var:pessoas) {
			nomes.add(var.getNome());
		}
		nomes.add("VOLTAR");
		return nomes;		
	}
	
	public static List montaArvore (ArrayList <Pessoa> pessoas, Pessoa p) {
		boolean exit = true;
		Map <Integer, Pessoa> aux = new HashMap<>();
		int exp = 0;
		int pos = 1;
		aux.put(pos, p);
		
		while (exit) {
			int anterior = (int) Math.pow(2, exp);
			exp +=1;
			int qtdPos = (int) Math.pow(2, exp); // define quantidade de ascendentes naquele nivel
			int initNextLevel = (int) Math.pow(2, exp);
			
			if (initNextLevel == 2) {
				String pai = aux.get(anterior).getPai();
				String mae = aux.get(anterior).getMae();
				for (Pessoa pessoa : pessoas) {
					if (pessoa.getNome().equals(pai)) {
						aux.put(pos+1, pessoa);
					}
					if (pessoa.getNome().equals(mae)) {
						aux.put(pos+2, pessoa);
						
					}
				}
			}
			else {
				exit = false;
				int anteriorMin = anterior;
				int anteriorMax = (int) Math.pow(2, exp)-1;
				for (pos = anteriorMin; pos <= anteriorMax; pos+=1) {
								
					if (aux.get(pos) != null) {
						
						//System.out.println(" Anterior Minimo "+ anteriorMin + "   "+ "Anterior Maximo "+ anteriorMax);
						System.out.println(" Anteriores "+ pos + "   "+ aux.get(pos).getNome());
						
						String pai = aux.get(pos).getPai();
						String mae = aux.get(pos).getMae();
						
						System.out.println(pai);
						System.out.println(mae);
						System.out.println();
						
						if ((pai != null && !"null".equals(pai)) || (mae != null && !"null".equals(mae))) {
							exit = true;
						}
					
						if (pos%2 == 0) {	
							for(Pessoa pessoa : pessoas) {
								if (pai != null && !pai.equals("null") && pessoa.getNome().equals(pai)) {
									aux.put(2*pos, pessoa);
								}
								else if (pai == null || pai.equals("null")) {
									aux.put(2*pos, null);
								}
								
								
								if (mae != null && !mae.equals("null") && pessoa.getNome().equals(mae)) {
									aux.put(2*pos+2, pessoa);	
								}
								else if (mae == null || mae.equals("null")){
									aux.put(2*pos+2, null);
								}
								
							}
							
						}
						else {
							for(Pessoa pessoa : pessoas) {
								if (pai != null && !pai.equals("null") && pessoa.getNome().equals(pai)) {
									aux.put(2*pos-1, pessoa);
								}
								else if (pai == null || pai.equals("null")){
									aux.put(2*pos-1, null);
								}
								
								
								if (mae != null && !mae.equals("null") && pessoa.getNome().equals(mae)) {
									aux.put(2*pos+1, pessoa);
								}
								else if (mae == null || mae.equals("null")){
									aux.put(2*pos+1, null);
								}
								
							}
						}
					}
				}						
			}		
		}
		
		List <String> pessoasNaArvore = new ArrayList<>();
		pessoasNaArvore.add("");
		
		for (int k = 1; k < Math.pow(2, exp); k+=1) {
			if (aux.get(k) != null) {
				if (!aux.get(k).getNasc().equals("null")) {
					pessoasNaArvore.add(aux.get(k).getNome()+" ("+aux.get(k).getNasc()+")");
				}
				else {
					pessoasNaArvore.add(aux.get(k).getNome());
				}
				System.out.println (k + "   " + aux.get(k).getNome());
			}
			else {
				pessoasNaArvore.add("");
				System.out.println (k + "   " + null);
			}
		}
		System.out.println("exp :"+exp);
		return pessoasNaArvore;
		
		
		
	}
	
		
}
