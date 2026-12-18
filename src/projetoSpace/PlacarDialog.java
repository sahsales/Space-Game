package projetoSpace;

import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Font;
import java.awt.Window;
import java.util.ArrayList;

import javax.swing.JButton;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

public class PlacarDialog extends JDialog {
	private static final long serialVersionUID = 1L;
	
	public PlacarDialog (Window dono, PlacarBoard placarBoard) {
		super(dono, "MELHORES PONTUAÇÕES", ModalityType.APPLICATION_MODAL);
		
		JPanel conteudo = new JPanel(new BorderLayout(10, 10));
		conteudo.setBackground(Color.BLACK);
		conteudo.setBorder(new EmptyBorder(15,15,15,15));
		
		JLabel titulo = new JLabel ("TOP 10", SwingConstants.CENTER);
		titulo.setForeground(Color.BLUE);
		titulo.setFont(new Font(Font.MONOSPACED, Font.BOLD, 28));
		conteudo.add(titulo, BorderLayout.NORTH);
		
		// criar tabela
		String[] colunas = { "#", "Nickname", "Placar"};
		
		DefaultTableModel modelo = new DefaultTableModel(colunas, 0) {
			private static final long serialVersionUID = 1L;
			
			@Override
			public boolean isCellEditable(int linha, int coluna) {
				return false;
			}
		};
		
		ArrayList<Registro> registros = placarBoard.getRegistros();
		for (int i = 0; i<registros.size(); i++) {
			Registro r = registros.get(i);
			modelo.addRow(new Object[] {
					i+1, r.getNome(), r.getPlacar()
			});
		}

		
		JTable tabela = new JTable(modelo);
		tabela.setBackground(Color.BLACK);
		tabela.setForeground(Color.WHITE);
		tabela.setFont(new Font(Font.MONOSPACED, Font.PLAIN, 18));
		tabela.setRowHeight(28);
		tabela.setShowGrid(false);
		tabela.setFocusable(false);
		tabela.setRowSelectionAllowed(false);

		tabela.getTableHeader().setBackground(Color.DARK_GRAY);
		tabela.getTableHeader().setForeground(Color.WHITE);
		tabela.getTableHeader().setFont(new Font(Font.MONOSPACED, Font.BOLD, 18));
		tabela.getTableHeader().setReorderingAllowed(false);

		// centralizar as colunas
		DefaultTableCellRenderer centro = new DefaultTableCellRenderer();
		centro.setHorizontalAlignment(SwingConstants.CENTER);
		for (int i = 0; i < colunas.length; i++) {
			tabela.getColumnModel().getColumn(i).setCellRenderer(centro);
		}
		tabela.getColumnModel().getColumn(0).setMaxWidth(50);

		JScrollPane scroll = new JScrollPane(tabela);
		scroll.getViewport().setBackground(Color.BLACK);
		conteudo.add(scroll, BorderLayout.CENTER);

		// botão fechar
		JButton fechar = new JButton("Fechar");
		fechar.addActionListener(e -> dispose());
		JPanel rodape = new JPanel();
		rodape.setBackground(Color.BLACK);
		rodape.add(fechar);
		conteudo.add(rodape, BorderLayout.SOUTH);

		setContentPane(conteudo);
		setSize(420, 450);
		setResizable(false);
		setLocationRelativeTo(dono);
	}
}


