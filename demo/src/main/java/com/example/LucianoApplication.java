package com.example;

//PainelQUATRO_JanelaUM.repaint(); // para atualizar painel

// Bibliotecas para usar a ferramenta de interface SWING
//Biblioteca para permitir criar um painel de opções
import javax.swing.*;
import javax.swing.border.Border;

// Bibliotecas para permitir adiconar eventos nos itens do painel e frame 
import java.awt.event.*;
import java.util.ArrayList;
//Bilioteca para gerar a matriz NxN
import java.awt.*;


public class LucianoApplication extends JPanel {

	
    static class PrimeiraJanela { 
		
		//método para criar o frame
		public static JFrame JanelaUM(){
			JFrame JanelaUM = new JFrame("JanelaUM");
			JanelaUM.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE); //fechar tudo se fechar essa pagina
			JanelaUM.setSize(500, 300);// tamanho do frame
			JanelaUM.setLocationRelativeTo(null);//localização no meu da tela
			JanelaUM.setVisible(true);

//==========================================================================================

			//painelUM
			JPanel PainelUM_JanelaUM = new JPanel();
			PainelUM_JanelaUM.setVisible(true);

            //texto
			JLabel Texto_PainelUM_JanelaUM = new JLabel("<html><br><br>UNIALFA <br> Goiânia 2025 <br><br> Projeto requisitado pela disciplina Algoritmo e Estrutura <br> de dados 2, do curso Sistemas de Informação, conduzida <br> pelo professor Dana <br><br> Aluno: LUCIANO PAES ORVATE FILHO <br> Curso: SISTEMAS DE INFORMAÇÃO <br> PERÍODO: 4ºPERÍODO </html>");
			PainelUM_JanelaUM.add(Texto_PainelUM_JanelaUM);

			JButton Botao_PainelUM_JanelaUM = new JButton("Clique aqui para começar");
			Botao_PainelUM_JanelaUM.setPreferredSize(new Dimension(400, 30));

			PainelUM_JanelaUM.add(Botao_PainelUM_JanelaUM);

//==========================================================================================

			//PAINEL DOIS
			//criação
			JPanel PainelDOIS_JanelaUM = new JPanel();
			PainelDOIS_JanelaUM.setVisible(false);
			//botões
			//seq.
			JButton Botao1_PainelDOIS_JanelaUM = new JButton("Busca Sequêncial");
			Botao1_PainelDOIS_JanelaUM.setPreferredSize(new Dimension(400, 30));
			//indexada
			JButton Botao2_PainelDOIS_JanelaUM = new JButton("Busca Indexada");
			Botao2_PainelDOIS_JanelaUM.setPreferredSize(new Dimension(400, 30));
			//hastag
			JButton Botao3_PainelDOIS_JanelaUM = new JButton("Busca por hastag");
			Botao3_PainelDOIS_JanelaUM.setPreferredSize(new Dimension(400, 30));
			//explicação
			JLabel Texto_PainelDOIS_JanelaUM = new JLabel("<html>Existe duas maneiras de fazer a busca:<br><br> 1) Digite as informações completas, como exemplo: <br>Nome: Lucas | Idade: 21 | Curso:Moda | Período: 3 período <br> 2) Digite a primeira letra de cada palavra, como exemplo: <br> Nome: L | Idade: 21 | Curso:M | Período: 3 <br><br> A diferença é que no primeiro modelo o resultado será mais específico.<br> Ja com o segundo modelo, o resultado será mais livre</html>");

			//add no painelDOIS
			PainelDOIS_JanelaUM.add(Botao1_PainelDOIS_JanelaUM);
			PainelDOIS_JanelaUM.add(Botao2_PainelDOIS_JanelaUM);
			PainelDOIS_JanelaUM.add(Botao3_PainelDOIS_JanelaUM);
			PainelDOIS_JanelaUM.add(Texto_PainelDOIS_JanelaUM);

//==========================================================================================

			//PAINEL TRES & QUATRO & CINCO
			//criação 3 - mostrar nomes
			JPanel PainelTRES_JanelaUM = new JPanel();
			PainelTRES_JanelaUM.setVisible(false);

			//criação 4 - mostrar estatisticas
			JPanel PainelQUATRO_JanelaUM = new JPanel();
			PainelQUATRO_JanelaUM.setVisible(false);

			//criação 5 - mostrar lista de nomes
			JPanel PainelCINCO_JanelaUM = new JPanel();
			PainelCINCO_JanelaUM.setVisible(false);
			

			//botao para voltar PainelDOIS
			JButton voltarPainelDOIS = new JButton("Voltar para seleção de busca");
			//PainelQUATRO_JanelaUM.add(voltarPainelDOIS);

			JButton Nome_procurarSequencial = new JButton("Buscars"); //botao seq.
			JButton Nome_procurarIndexada = new JButton("BuscarI"); //botao Ind.
			JButton Nome_procurarHash = new JButton("BuscaH"); //botão hash

			JLabel TextoNomeUsuario = new JLabel("Digite um nome:");
			JTextField NomeUsuario = new JTextField(20); // input
			JLabel TextoIdadeUsuario = new JLabel("Digite uma idade:");
			JTextField IdadeUsuario = new JTextField(20);
			JLabel TextoCursoUsuario = new JLabel("Digite um curso:");
			JTextField CursoUsuario = new JTextField(20);
			JLabel TextoPeriodoUsuario = new JLabel("Digite um período:");
			JTextField PeriodoUsuario = new JTextField(20);
			
			//String textoDigitado = campoTexto.getText();

			



//==========================================================================================

//EVENTOS PAINELUM
			//evento de clique do botao "vamos começar" do PainelUM_JanelaUM
			Botao_PainelUM_JanelaUM.addActionListener(e -> {

			JanelaUM.remove(PainelUM_JanelaUM);

			JanelaUM.add(PainelDOIS_JanelaUM);
			PainelDOIS_JanelaUM.setVisible(true);
    		
			});


//EVENTOS PAINELDOIS

//recurso usado nos eventos
// 2. Cria o JSplitPane para dividir o Frame1 em vários painéis
        JSplitPane splitPane = new JSplitPane();
//-=-=-=
			//evento de clique do botao "Busca Sequencial" do PainelDois_JanelaUM
			Botao1_PainelDOIS_JanelaUM.addActionListener(e -> {

			//remover/limpar conteúdo anterior
			PainelQUATRO_JanelaUM.removeAll();
			PainelTRES_JanelaUM.removeAll();

			//retirando
			JanelaUM.remove(PainelDOIS_JanelaUM);

			//novidades
				
			JanelaUM.setExtendedState(JFrame.MAXIMIZED_BOTH);

			JanelaUM.add(PainelTRES_JanelaUM);
			PainelTRES_JanelaUM.setVisible(true);

			JanelaUM.add(PainelQUATRO_JanelaUM);
			PainelQUATRO_JanelaUM.setVisible(true);

			
		//splitPane
        // 3. Define o JSplitPane como o componente central do frame (usando
        // BorderLayout)
        JanelaUM.add(splitPane, BorderLayout.CENTER);
        // 4. Define os componentes esquerdo e direito do split pane
        splitPane.setLeftComponent(PainelTRES_JanelaUM);
        splitPane.setRightComponent(PainelQUATRO_JanelaUM);
        // 5. Define a orientação do divisor (horizontal ou vertical)
        splitPane.setOrientation(JSplitPane.HORIZONTAL_SPLIT); // Divide horizontalmente
        // 6. Define o tamanho inicial do divisor (opcional)
        splitPane.setDividerLocation(1100); // tamanho em pixel
        // 7. Define o tamanho do divisor (opcional)
        splitPane.setDividerSize(10);

		//=-=-
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-=-
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);

		PainelQUATRO_JanelaUM.add(Nome_procurarSequencial);
		//=-=-
		PainelTRES_JanelaUM.remove(Nome_procurarIndexada);
		PainelQUATRO_JanelaUM.remove(Nome_procurarHash);
		//=-=-=
			});
			//evento de clique do botão "BUSCA" nomes do banco
			Nome_procurarSequencial.addActionListener(e -> {

			String NomeDigitado = NomeUsuario.getText();
			String IdadeDigitadaAUX = IdadeUsuario.getText();
			int IdadeDigitada = Integer.parseInt(IdadeDigitadaAUX);
			String CursoDigitado = CursoUsuario.getText();
			String PeriodoDigitado = PeriodoUsuario.getText();

   			// Busca no banco
    		ConsultasBanco.ResultadoBusca resultado = ConsultasBanco.BuscaSequencial(NomeDigitado, IdadeDigitada, CursoDigitado, PeriodoDigitado);

    		// Limpa a área antes de mostrar nova busca
    		PainelTRES_JanelaUM.removeAll();

    		// Cria um painel vertical
    		JPanel listaResultados = new JPanel();
    		listaResultados.setLayout(new BoxLayout(listaResultados, BoxLayout.Y_AXIS));

			// Se não tiver resultado, mostra alerta na tela
    		if (resultado.quantidade == 0) {
        		JOptionPane.showMessageDialog(
            	null,
            	"Nome não encontrado!",
            	"Aviso",
            	JOptionPane.WARNING_MESSAGE
        	);
        	return;
    		}

    		for (String linha : resultado.linhas) {
        		listaResultados.add(new JLabel(linha));
    		}

			PainelQUATRO_JanelaUM.removeAll();

			// Scroll
			JScrollPane scroll = new JScrollPane(listaResultados);
			scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
			scroll.setPreferredSize(new Dimension(1100, 700));

		//=-=-
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-=-
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);
		PainelQUATRO_JanelaUM.add(Nome_procurarSequencial);

			//textoS para PainelQUATRO
			JLabel estatisticasSequencial = new JLabel("<html><br>ESTATÍSTICAS<br><br>Tipo de busca selecionado: Sequêncial<br> Quantidade de linhas: " + resultado.quantidade + "<br> Velocidade da busca: " + resultado.tempoMs + " ms<br> </html>");
			
			//PainelQUATRO_JanelaUM.remove(estatisticasSequencial);
			PainelQUATRO_JanelaUM.add(estatisticasSequencial);

			 
    		// adiciona no painel principal
    		PainelTRES_JanelaUM.add(scroll);
			PainelTRES_JanelaUM.revalidate();
    		PainelTRES_JanelaUM.repaint();


			});
//=-=-=-=
			//evento de clique do botao "Busca Indexada" do PainelDois_JanelaUM
			Botao2_PainelDOIS_JanelaUM.addActionListener(e -> {

			//remover/limpar conteúdo anterior
			PainelQUATRO_JanelaUM.removeAll();
			PainelTRES_JanelaUM.removeAll();

			//retirando
			JanelaUM.remove(PainelDOIS_JanelaUM);


			//novidades
			JanelaUM.setExtendedState(JFrame.MAXIMIZED_BOTH);

			JanelaUM.add(PainelTRES_JanelaUM);
			PainelTRES_JanelaUM.setVisible(true);

			JanelaUM.add(PainelQUATRO_JanelaUM);
			PainelQUATRO_JanelaUM.setVisible(true);

	
        // 3. Define o JSplitPane como o componente central do frame (usando
        // BorderLayout)
        JanelaUM.add(splitPane, BorderLayout.CENTER);

        // 4. Define os componentes esquerdo e direito do split pane
        splitPane.setLeftComponent(PainelTRES_JanelaUM);
        splitPane.setRightComponent(PainelQUATRO_JanelaUM);

        // 5. Define a orientação do divisor (horizontal ou vertical)
        splitPane.setOrientation(JSplitPane.HORIZONTAL_SPLIT); // Divide horizontalmente

        // 6. Define o tamanho inicial do divisor (opcional)
        splitPane.setDividerLocation(1100); // tamanho em pixel

        // 7. Define o tamanho do divisor (opcional)
        splitPane.setDividerSize(10);

		//-=-=
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-==
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);
		PainelQUATRO_JanelaUM.add(Nome_procurarIndexada);
		//=-=-
		PainelQUATRO_JanelaUM.remove(Nome_procurarSequencial);
		PainelQUATRO_JanelaUM.remove(Nome_procurarHash);
		//=-=-=
		/* 
		int QuantidadeLinhasIndexada = 20;
		float VelocidadeIndexada = 1;
			//textoS para PainelQUATRO
			JLabel estatisticasIndexada = new JLabel("<html>Tipo de busca selecionado: Indexada<br> Quantidade de linhas: " + QuantidadeLinhasIndexada + "<br> Velocidade da busca: " + VelocidadeIndexada + " segundos<br> </html>");
			
			PainelQUATRO_JanelaUM.add(estatisticasIndexada);
		*/
		//=-=-=
			
    		
			});
			//evento de clique do botão "BUSCA" nomes do banco
			Nome_procurarIndexada.addActionListener(e -> {
			
			//System.out.println("Indexada BUsca Ativada");
			
			String NomeDigitado = NomeUsuario.getText();
			String IdadeDigitadaAUX = IdadeUsuario.getText();
			int IdadeDigitada = Integer.parseInt(IdadeDigitadaAUX);
			String CursoDigitado = CursoUsuario.getText();
			String PeriodoDigitado = PeriodoUsuario.getText();

   			// Busca no banco
    		ConsultasBanco.ResultadoBusca resultado = ConsultasBanco.BuscaIndexada(NomeDigitado, IdadeDigitada, CursoDigitado, PeriodoDigitado);

    		// Limpa a área antes de mostrar nova busca
    		PainelTRES_JanelaUM.removeAll();

    		//Cria um painel vertical
    		JPanel listaResultados = new JPanel();
    		listaResultados.setLayout(new BoxLayout(listaResultados, BoxLayout.Y_AXIS));

			//Se não tiver resultado, mostra alerta na tela
    		if (resultado.quantidade == 0) {
        		JOptionPane.showMessageDialog(
            	null,
            	"Nome não encontrado!",
            	"Aviso",
            	JOptionPane.WARNING_MESSAGE
        	);
        	return;
    		}

    		for (String linha : resultado.linhas) {
        		listaResultados.add(new JLabel(linha));
    		}

			PainelQUATRO_JanelaUM.removeAll();

			// Scroll
			JScrollPane scroll = new JScrollPane(listaResultados);
			scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
			scroll.setPreferredSize(new Dimension(1100, 700));

		//=-=-
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-=-
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);
		PainelQUATRO_JanelaUM.add(Nome_procurarIndexada);

			//textoS para PainelQUATRO
			JLabel estatisticasIndexada = new JLabel("<html><br>ESTATÍSTICAS<br><br>Tipo de busca selecionado: Indexada<br> Quantidade de linhas: " + resultado.quantidade + "<br> Velocidade da busca: " + resultado.tempoMs + " ms<br> </html>");
			
			//PainelQUATRO_JanelaUM.remove(estatisticasIndexada);
			PainelQUATRO_JanelaUM.add(estatisticasIndexada);

			 
    		// adiciona no painel principal
    		PainelTRES_JanelaUM.add(scroll);
			PainelTRES_JanelaUM.revalidate();
    		PainelTRES_JanelaUM.repaint();


			});
//=-=-=-
			//evento de clique do botao "Busca hastag" do PainelDois_JanelaUM
			Botao3_PainelDOIS_JanelaUM.addActionListener(e -> {

			//remover/limpar conteúdo anterior
			PainelQUATRO_JanelaUM.removeAll();
			PainelTRES_JanelaUM.removeAll();

			//retirando
			JanelaUM.remove(PainelDOIS_JanelaUM);


			//novidades
			JanelaUM.setExtendedState(JFrame.MAXIMIZED_BOTH);

			JanelaUM.add(PainelTRES_JanelaUM);
			PainelTRES_JanelaUM.setVisible(true);

			JanelaUM.add(PainelQUATRO_JanelaUM);
			PainelQUATRO_JanelaUM.setVisible(true);


        // 3. Define o JSplitPane como o componente central do frame (usando
        // BorderLayout)
        JanelaUM.add(splitPane, BorderLayout.CENTER);

        // 4. Define os componentes esquerdo e direito do split pane
        splitPane.setLeftComponent(PainelTRES_JanelaUM);
        splitPane.setRightComponent(PainelQUATRO_JanelaUM);

        // 5. Define a orientação do divisor (horizontal ou vertical)
        splitPane.setOrientation(JSplitPane.HORIZONTAL_SPLIT); // Divide horizontalmente

        // 6. Define o tamanho inicial do divisor (opcional)
        splitPane.setDividerLocation(1100); // tamanho em pixel

        // 7. Define o tamanho do divisor (opcional)
        splitPane.setDividerSize(10);

		//-=-=
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-==
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);
		PainelQUATRO_JanelaUM.add(Nome_procurarHash);
		//=-=-
		PainelQUATRO_JanelaUM.remove(Nome_procurarSequencial);
		PainelQUATRO_JanelaUM.remove(Nome_procurarIndexada);
		//=-=-




			});
			//evento de clique do botão "BUSCA" nomes do banco
			Nome_procurarHash.addActionListener(e -> {
			
			//System.out.println("Busca por hash Ativada");
			
			String NomeDigitado = NomeUsuario.getText();
			String IdadeDigitadaAUX = IdadeUsuario.getText();
			int IdadeDigitada = Integer.parseInt(IdadeDigitadaAUX);
			String CursoDigitado = CursoUsuario.getText();
			String PeriodoDigitado = PeriodoUsuario.getText();

   			// Busca no banco
    		ConsultasBanco.ResultadoBusca resultado = ConsultasBanco.BuscaHash( NomeDigitado, IdadeDigitada,CursoDigitado, PeriodoDigitado);

    		// Limpa a área antes de mostrar nova busca
    		PainelTRES_JanelaUM.removeAll();

    		//Cria um painel vertical
    		JPanel listaResultados = new JPanel();
    		listaResultados.setLayout(new BoxLayout(listaResultados, BoxLayout.Y_AXIS));

			//Se não tiver resultado, mostra alerta na tela
    		if (resultado.quantidade == 0) {
        		JOptionPane.showMessageDialog(
            	null,
            	"Nome não encontrado!",
            	"Aviso",
            	JOptionPane.WARNING_MESSAGE
        	);
        	return;
    		}

    		for (String linha : resultado.linhas) {
        		listaResultados.add(new JLabel(linha));
    		}

			PainelQUATRO_JanelaUM.removeAll();

			// Scroll
			JScrollPane scroll = new JScrollPane(listaResultados);
			scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
			scroll.setPreferredSize(new Dimension(1100, 700));

		//=-=-
		PainelQUATRO_JanelaUM.add(voltarPainelDOIS);
		//=-=-
		PainelQUATRO_JanelaUM.add(TextoNomeUsuario);
		PainelQUATRO_JanelaUM.add(NomeUsuario);
		PainelQUATRO_JanelaUM.add(TextoIdadeUsuario);
		PainelQUATRO_JanelaUM.add(IdadeUsuario);
		PainelQUATRO_JanelaUM.add(TextoCursoUsuario);
		PainelQUATRO_JanelaUM.add(CursoUsuario);
		PainelQUATRO_JanelaUM.add(TextoPeriodoUsuario);
		PainelQUATRO_JanelaUM.add(PeriodoUsuario);
		PainelQUATRO_JanelaUM.add(Nome_procurarHash);

			//textoS para PainelQUATRO
			JLabel estatisticasHashtag = new JLabel("<html><br>ESTATÍSTICAS<br><br>Tipo de busca selecionado: Hash<br> Quantidade de linhas: " + resultado.quantidade + "<br> Velocidade da busca: " + resultado.tempoMs + " ms<br> </html>");
			
			//PainelQUATRO_JanelaUM.remove(estatisticasIndexada);
			PainelQUATRO_JanelaUM.add(estatisticasHashtag);

			 
    		// adiciona no painel principal
    		PainelTRES_JanelaUM.add(scroll);
			PainelTRES_JanelaUM.revalidate();
    		PainelTRES_JanelaUM.repaint();

				
			});
//=-=-=-=
			//EVENTO PARA VOLTAR NO MENU DAS BUSCAS
			voltarPainelDOIS.addActionListener(e -> {

			//remover
			JanelaUM.remove(PainelTRES_JanelaUM);
			PainelTRES_JanelaUM.setVisible(false);
			JanelaUM.remove(PainelQUATRO_JanelaUM);
			PainelQUATRO_JanelaUM.setVisible(false);

			JanelaUM.remove(splitPane);//retirando a divisão

			//novidades
			JanelaUM.add(PainelDOIS_JanelaUM);
			PainelDOIS_JanelaUM.setVisible(true);

			JanelaUM.setSize(500, 300);// tamanho do frame
    		
			});


			JanelaUM.add(PainelUM_JanelaUM);
			//retornando janelaUM
			return JanelaUM;
		}
        
      
	}

      
    public static void main(String[] args) {
        
        PrimeiraJanela ji = new PrimeiraJanela();
		
		ModificarBanco.criarTabelaCliente();
		ModificarBanco.InserirDadosTabelaCliente();
		ModificarBanco.CriarIndex();  
		ConsultasBanco.carregarTabelaHash();
        System.out.println("Configuracao completa. Abrindo interface grafica...");

        // Inicia a interface gráfica na Event Dispatch Thread (EDT)
        SwingUtilities.invokeLater(new Runnable() {
            public void run() {
                // Chama o método estático para criar e exibir a janela
                PrimeiraJanela.JanelaUM();
            }
        });

		//ModificarBanco.removerTabelaCliente();

		//depois do Wix
		//jpackage --name TrabalhoBusca --input target --main-jar demo-1.0-SNAPSHOT.jar --win-shortcut --win-menu
		//sem o Wix
		//jpackage --name TrabalhoBuscas --input target --main-jar demo-1.0-SNAPSHOT.jar --type app-image



    }



}






/*

mvn clean package  -> usado para compilar o arquivo
 - caminho tem que ir até o ./demo  onde está o arq. pow.xml
 - OBS.: Um novo arquivo chamado "demo-1.0-SNAPSHOT.jar" foi criado dentro do ./target (olha ai)

java -cp target/demo-1.0-SNAPSHOT.jar com.example.LucianoApplication
 -> para executar o arquivo (terminal)

*/

