package services;

import java.io.IOException;
import java.util.ArrayList;

import telas.Telas;



public class  Choice {
	
	private int largura;
	private int altura;
	private String msg;
	private ArrayList<String> nomes;

	
	public Choice( String msg, ArrayList<String> nomes, int largura, int altura) {
		this.msg = msg;
		this.nomes = nomes;
		this.largura = largura;
		this.altura = altura;
	}
	
	public Choice () {
		
	}
	
	public static int escolha (String msg, ArrayList<String> nomes, int largura, int altura) {
		int choice = 0;
		do {
			try {
				choice = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2)) + 1;			
				if (choice <= 1 || choice > nomes.size()-1) {
					Telas.mostraMsg(msg.length()+8, altura -2, "VALOR INVÁLIDO, TENTE OUTRA VEZ");
				}
			} catch (NumberFormatException | IOException e) {
				e.printStackTrace();
			}
		}while (choice <= 1 || choice > nomes.size()-1);
		return choice;
	}
	
}


	
	
	
	/*
	do {
		choice = Integer.parseInt(Telas.lerOpcao(msg.length()+4, altura -2)) + 1;
		if (choice <= 1 || choice > nomes.size()-1) {
			Telas.mostraMsg(msg.length()+8, altura -2, "VALOR INVÁLIDO, TENTE OUTRA VEZ");
		}
	}while (choice <= 1 || choice > nomes.size()-1);
}
*/