package telas;

import com.googlecode.lanterna.SGR;
import com.googlecode.lanterna.Symbols;
import com.googlecode.lanterna.TerminalPosition;
import com.googlecode.lanterna.TerminalSize;
import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.input.KeyStroke;
import com.googlecode.lanterna.input.KeyType;
import com.googlecode.lanterna.screen.Screen;
import com.googlecode.lanterna.screen.TerminalScreen;
import com.googlecode.lanterna.terminal.DefaultTerminalFactory;
import com.googlecode.lanterna.terminal.Terminal;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFrame;

import javax.swing.JFrame;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.awt.Font;
import com.googlecode.lanterna.terminal.swing.SwingTerminalFontConfiguration;


public class Telas {
	private static Screen screen;
    private static TextGraphics tg;
    private static int largura;
    private static int altura;	 
    
    /*
	 =========================================
	 METODO PARA INICIALIZAR VARIÁVEIS DA TELA 
	 =========================================
	 */
	public static int [] telaPrincipal (String msg) throws IOException, InterruptedException {
		
    	// Define a fonte e o tamanho (ex: 22). Use sempre fontes monoespaçadas!
    	Font fonte = new Font("Consolas", Font.PLAIN, 18);
    	SwingTerminalFontConfiguration configFonte = SwingTerminalFontConfiguration.newInstance(fonte);

    	Terminal terminal = new DefaultTerminalFactory()
    	        .setTerminalEmulatorFontConfiguration(configFonte)
    	        .createTerminal();
        // Se estiver rodando na janela simulada (Swing), já inicia maximizada
        if (terminal instanceof SwingTerminalFrame frame) {
            frame.setExtendedState(JFrame.MAXIMIZED_BOTH);
            Thread.sleep(250); // Aguarda a janela terminar de maximizar
        }

        screen = new TerminalScreen(terminal);
        screen.startScreen();
        screen.setCursorPosition(null);
        
        TerminalSize tamanho = screen.getTerminalSize();
        largura = tamanho.getColumns();
        altura = tamanho.getRows();
        int dimensoes [] = {largura,altura};
       

        // Desenha pela primeira vez
        limparTela(screen);
        if (screen.doResizeIfNecessary() != null) {
            limparTela(screen);
        }
        
        tg.setForegroundColor(TextColor.ANSI.WHITE);
        desenharBorda(tg, 0, 0, largura, altura, msg);
        tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        tg.putString(largura/2 - 10, 0, " ÁRVORE GENEALÓGICA ",SGR.BOLD);
        
        return dimensoes;
        
        /*
        // Loop principal: aguarda tecla para sair e redesenha se a janela mudar de tamanho
         while (true) {
            // Verifica se o usuário maximizou ou redimensionou a janela
            if (screen.doResizeIfNecessary() != null) {
                limparTela(screen);
            }
            
            // Verifica se alguma tecla foi pressionada (sem travar o loop)
            KeyStroke tecla = screen.pollInput();
            if (tecla != null) {
                break; // Sai ao pressionar qualquer tecla
            } 

            Thread.sleep(50); // Evita uso excessivo de CPU
        }*/

        //screen.stopScreen();     
    }
	
	
	/*
	 =========================
	 METODO PARA LIMPAR A TELA 
	 =========================
	 */
	public static void cls (String msg) throws IOException {
		limparTela(screen);
		desenharBorda(tg,0,0,largura,altura,msg);
		//desenharBorda(tg,largura-30,1,29,5,"");
	}
	
	
	
	/*
	 =========================
	 METODO PARA LIMPAR A TELA 
	 =========================
	 */
	private static void limparTela(Screen screen) throws IOException {
        // 1. Descobre o tamanho atual da tela (colunas e linhas)
        TerminalSize tamanho = screen.getTerminalSize();
        largura = tamanho.getColumns();
        altura = tamanho.getRows();

        tg = screen.newTextGraphics();

        // 2. Preenche 100% da tela atual com fundo azul
        tg.setBackgroundColor(TextColor.ANSI.BLUE);
        tg.fill(' ');
        
        screen.refresh();
	}
	
	
	/*
	 ======================================
	 METODO PARA LIMPAR PARCIALMENTE A TELA 
	 ======================================
	 */
	public static void limpezaParcial(int xInit, int yInit, int xFinal, int yFinal) throws IOException {
        tg = screen.newTextGraphics();

        // 2. Preenche tela atual com fundo azul
        for (int x = xInit; x<= xFinal; x+=1) {
        	for (int y = yInit; y <= yFinal; y+=1) {
        		tg.setBackgroundColor(TextColor.ANSI.BLUE);
        		tg.putString(x, y, " ",SGR.BOLD);
        	}
        }      
        screen.refresh();
	}
	
	/*
	 ====================================
	 METODO PARA DESENHAR A BORDA DA TELA 
	 ====================================
	 */
	private static void desenharBorda(TextGraphics tg, int x, int y, int largura, int altura, String msg) throws IOException {
        int xFim = x + largura - 1;
        int yFim = y + altura - 1;

        tg.drawLine(x + 1, y, xFim - 1, y, Symbols.DOUBLE_LINE_HORIZONTAL);
        tg.drawLine(x + 1, yFim, xFim - 1, yFim, Symbols.DOUBLE_LINE_HORIZONTAL);
        tg.drawLine(x, y + 1, x, yFim - 1, Symbols.DOUBLE_LINE_VERTICAL);
        tg.drawLine(xFim, y + 1, xFim, yFim - 1, Symbols.DOUBLE_LINE_VERTICAL);

        tg.setCharacter(x, y, Symbols.DOUBLE_LINE_TOP_LEFT_CORNER);
        tg.setCharacter(xFim, y, Symbols.DOUBLE_LINE_TOP_RIGHT_CORNER);
        tg.setCharacter(x, yFim, Symbols.DOUBLE_LINE_BOTTOM_LEFT_CORNER);
        tg.setCharacter(xFim, yFim, Symbols.DOUBLE_LINE_BOTTOM_RIGHT_CORNER);
        
        
        tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        tg.putString(largura/2 - 10, 0, " ÁRVORE GENEALÓGICA ",SGR.BOLD);
        
        mostraMsg(2, altura-2, msg);

    }
	
	
	
	/*
	 =========================================
	 METODO PARA ESCREVER UMA MENSAGEM NA TELA 
	 =========================================
	 */
	public static void mostraMsg (int x, int y, String msg) throws IOException {
		// 4. Mostra o tamanho total descoberto no rodapé da tela
        tg.setBackgroundColor(TextColor.ANSI.BLUE);
        tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
        tg.putString(x, y, msg,SGR.BOLD);
        screen.refresh();
	}
	
	
	/*
	 ==================================
	 METODO PARA ESCREVER DADOS NA TELA 
	 ==================================
	 */
	public static void escreverNaTela (String msg, int x, int y, List<String> lista, int max) throws IOException, InterruptedException {
		cls(msg);
		tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
		int indice = -1;
		int init = y+2;
		
		for (String var:lista) {	 
			if (indice > 0) {
				if (y > max) {  // CONTROLE DE PAGINAÇÃO PARA NÃO VAZAR A PÁGINA
					y = init;
					x = x+41;						
				}
				tg.putString(x, y+1,"<" + indice + "> "+ var,SGR.BOLD);	
			}
			else {
				tg.putString(x, y+1,var,SGR.BOLD);
			}
			indice +=1;
			y+=1;
		}
		screen.refresh();
	}
	
	
	/*
	 ========================================
	 METODO PARA DIGITAR UMA ESCOLHA NUMÉRICA 
	 ========================================
	 */
	public static String lerOpcao(int x, int y) throws IOException {
	    StringBuilder entrada = new StringBuilder();

	    // Posiciona o cursor inicialmente em (x, y)
	    screen.setCursorPosition(new TerminalPosition(x, y));
	    screen.refresh();

	    while (true) {
	        KeyStroke tecla = screen.readInput();
	        KeyType tipo = tecla.getKeyType();

	        // 1. ENTER: confirma a escolha (só aceita se houver pelo menos 1 dígito)
	        if (tipo == KeyType.Enter && !entrada.isEmpty()) {
	            screen.setCursorPosition(null);
	            screen.refresh();
	            return entrada.toString();
	        }

	        // 2. BACKSPACE: apaga o último dígito digitado
	        if (tipo == KeyType.Backspace && !entrada.isEmpty()) {
	            entrada.deleteCharAt(entrada.length() - 1);
	            int posX = x + entrada.length();

	            tg.putString(posX, y, " "); // Limpa o caractere na tela
	            screen.setCursorPosition(new TerminalPosition(posX, y));
	            screen.refresh();
	        }

	        // 3. CARACTERE: aceita apenas dígitos (0 a 9)
	        if (tipo == KeyType.Character) {
	            char c = tecla.getCharacter();
	            if (Character.isDigit(c)) {
	                int posX = x + entrada.length();
	                entrada.append(c);

	                tg.putString(posX, y, String.valueOf(c), SGR.BOLD);
	                screen.setCursorPosition(new TerminalPosition(posX + 1, y));
	                screen.refresh();
	            }
	        }
	    }
	}
	
	
	/*
	 ====================================
	 METODO PARA ENCERRAR E FECHAR A TELA 
	 ====================================
	 */
	public static void fecharTela() throws IOException {
		screen.stopScreen();
	}
	
	
	/*
	 ==================================
	 METODO PARA DIGITAR STRNGS NA TELA 
	 ==================================
	 */
	public static String digitarTexto(String msg, String label, int posX, int posY) throws IOException {
		//int x = 20; 
		tg.setForegroundColor(TextColor.ANSI.WHITE);
		if (posY == 10) {
			tg.putString(posX, posY-2, msg);
		}
		tg.putString(posX,posY,label,SGR.BOLD);
		tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);		
		screen.setCursorPosition(new TerminalPosition(label.length()+posX, posY));
		screen.refresh();
		StringBuilder sb = new StringBuilder();
			    
	    while (true) {
	    	KeyStroke tecla = screen.readInput();
	    	KeyType tipo = tecla.getKeyType();
	    	
	    	// 1. ENTER: confirma a escolha (só aceita se houver pelo menos 1 dígito)
	    	if (tipo == KeyType.Enter && !sb.isEmpty()) {
	    		screen.setCursorPosition(null);
	    		screen.refresh();
	    		return sb.toString();
	    	}
	    	
	    	//2. BACKSPACE
	    	else if (tipo == KeyType.Backspace && !sb.isEmpty()) {
	    		sb.deleteCharAt(sb.length()-1);
	    		posX-=1;
	    		tg.setForegroundColor(TextColor.ANSI.BLUE);
	    		tg.putString(label.length()+posX, posY, " ");
	    		screen.setCursorPosition(new TerminalPosition(label.length()+posX, posY));
	    		screen.refresh();	    		
	    	}
	    	
	    	//3. ENTRADA
	    	else {
	    		tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
	    		tg.putString(label.length()+posX, posY, String.valueOf(tecla.getCharacter()),SGR.BOLD);
	    		sb.append(tecla.getCharacter());
	    		posX+=1;
	    		screen.setCursorPosition(new TerminalPosition(label.length()+posX, posY));
	    		screen.refresh();
	    	}  	
	    }
		
	}
	/*
	 ==================================
	 METODO PARA MOSTRAR ARVORE NA TELA 
	 ==================================
	 */
	public static void mostrarArvore (String msg, int x, int y, List<String> lista, int alturaMax) throws IOException, InterruptedException {
		cls(msg);
		tg.setForegroundColor(TextColor.ANSI.YELLOW_BRIGHT);
		int indice = 0;
		int init = y;
		int level = 1;
		int exp = (int) (Math.log10(lista.size()) / Math.log10(2))-1; //limita o numero de gerações a ser impressa
		
		String [] ascendentes = {"FILHO","NETO","BISNETO","TRINETO","TETRANETO","PENTANETO",
				"HEXANETO","HEPTANETO", "OCTANETO", "ENEANETO", "DECANETO"};
		
		for (String var:lista) {
			if (indice > 0) {
				if (y > alturaMax) {  // CONTROLE DE PAGINAÇÃO PARA NÃO VAZAR A PÁGINA
					y = init+1;
					x = x+51;						
				}
				
				// printa cada pessoa da arvore
				if (!var.equals("") && indice < Math.pow(2,level)){				
					tg.putString(x, y, var,SGR.BOLD);	
					y+=1;
				}
				
				indice +=1; // avança para a proxima pessoa na arvore
				
				// verifica se houve mudança de nivel de geração
				// cada geração diferente inicia com um indice que é potencia de 2
				if (indice == Math.pow(2, level) && level <= exp) {
					y+=1;
					String ascendente = ascendentes[level-1];
					tg.putString(x, y,"É "+ascendente+"(A) DE ",SGR.BOLD);
					y+=1;
					level+=1;
				}

			}	
			//pula o primeiro elemento do vetor que vem vazio
			else {
				tg.putString(x, y,var,SGR.BOLD);
				indice +=1;
				y+=1;
			}
			screen.refresh();
			
		}
		screen.refresh();
		travaTela();
	}
	
	
	public static void travaTela () throws IOException {
		KeyStroke tecla = screen.readInput();
	}

}