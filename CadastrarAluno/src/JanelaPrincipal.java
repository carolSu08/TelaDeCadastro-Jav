import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class JanelaPrincipal extends JFrame {

    private JTextField campoNome, campoEmail, campoSenha ;
    private JCheckBox checkEmail, checkNotificacao;
    private JRadioButton radioMasc, radioFem;
    private JButton btnCadastrar, btnLimpar;

    private JTable tabela;

    public JanelaPrincipal(){
        setTitle("Cadastro de Clientes");
        setSize(700,500);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        // Menu
        JMenuBar barra = new JMenuBar();
        JMenu menuArquivo = new JMenu("Arquivo");
        JMenuItem itemSair = new JMenuItem("Sair");
        itemSair.addActionListener(e->System.exit(0));
        menuArquivo.add(itemSair);

        JMenu menuAjuda = new JMenu("Ajuda");
        JMenuItem itemSobre = new JMenuItem("Sobre");
        itemSobre.addActionListener(e-> JOptionPane.showMessageDialog(this,"Sisyema de Cadastro de Alunos\nCRUD Completo\n versão 2.0"));
        menuAjuda.add(itemSobre);

        barra.add(menuArquivo);
        barra.add(menuAjuda);
        setMenuBar(barra);

        // Abas
        JTabbedPane abas = new JTabbedPane();

        // Painel Dados Pessoais
        JPanel painelCadastro = new JPanel(new GridLayout(7,2));
        painelCadastro.add(new JLabel("Nome:"));
        campoNome = new JTextField(20);
        painelCadastro.add(campoNome);

        painelCadastro.add(new JLabel("Email"));
        campoEmail = new JTextField(20);
        painelCadastro.add(campoEmail);

        painelCadastro.add(new JLabel("Senha"));
        campoSenha = new JTextField(20);
        painelCadastro.add(campoSenha);

        painelCadastro.add(new JLabel("Genero"));
        JPanel painelGenero = new JPanel();
        radioMasc = new JRadioButton("Masculino");
        radioFem = new JRadioButton("Feminino");
        ButtonGroup grupoGenero = new ButtonGroup();
        grupoGenero.add(radioMasc);
        grupoGenero.add(radioFem);
        painelGenero.add(radioMasc);
        painelGenero.add(radioFem);
        painelCadastro.add(painelGenero);

        checkEmail = new JCheckBox("Receber emails");
        checkNotificacao = new JCheckBox("Ativar notificações");
        painelCadastro.add(checkEmail);
        painelCadastro.add(checkNotificacao);

        abas.add("Dados Pessoais", painelCadastro);

        // Botões
        JPanel painelBotoes = new JPanel();
        btnCadastrar = new JButton("Cadastrar");
        btnLimpar = new JButton("Limpar");
        btnSair = new JButton("Sair");
        painelBotoes.add(btnCadastrar);
        painelBotoes.add(btnLimpar);
        painelBotoes.add(btnSair);

        // Ações dos botões
        btnCadastrar.addActionListener(e -> cadastrarCliente());
        btnLimpar.addActionListener(e -> limparCampos());
        btnSair.addActionListener(e -> System.exit(0));

        // Layout principal
        getContentPane().setLayout(new BorderLayout());
        getContentPane().add(abas, BorderLayout.CENTER);
        getContentPane().add(painelBotoes, BorderLayout.SOUTH);
        setVisible(true);
    }
}
