package classes;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import com.googlecode.lanterna.graphics.StyleSet.Set;

import telas.Telas;

public class Persistencia {
	
    
    public static ArrayList<Pessoa> lerArquivo() {
    	// Aponta para: <pasta_do_programa>/dados/arquivo.txt
        Path caminho = Path.of("dados", "arquivo.txt");
        
    	ArrayList <Pessoa> pessoas = new ArrayList();
    	try(BufferedReader br = new BufferedReader (new FileReader (caminho.toFile()))){
    		String linha;		
    		do {
    			linha = br.readLine();
    			String campos [] = linha.split(",");    			
    			String nome = campos [0].trim();
    			String nasc = campos [1].trim();
    			String pai = campos [2].trim();
    			String mae = campos [3].trim();

    			Pessoa pessoa = new Pessoa(nome, nasc, pai, mae);
    			pessoas.add(pessoa);
    		}while (linha != null);
    	}
    	 catch (IOException e){
    	    System.out.println (e.getMessage());
    	}
		finally {
	    	return pessoas;	
		}
    }
    
    
    public static void gravarArquivo(ArrayList<Pessoa> pessoas) {
    	Path caminho = Path.of("dados","arquivo.txt");
    	String linha;
    	
    	try(BufferedWriter bw = new BufferedWriter (new FileWriter(caminho.toFile()))){
    		for (Pessoa var:pessoas) {
    			linha = var.getNome() + "," +
    					var.getNasc() + "," +
    					var.getPai() + "," +
    					var.getMae();
    			bw.write(linha);
    			bw.newLine();   			
    		}
    		System.out.println ("Dados gravados");
    	}
    	catch (IOException e) {
    		System.out.println (e.getMessage());
    	}
    	
    	
    }
   
	
}
