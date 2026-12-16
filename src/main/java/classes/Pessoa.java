package classes;

import java.io.IOException;
import java.util.ArrayList;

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
	
	
		
}
