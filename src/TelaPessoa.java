import java.awt.FlowLayout;
import java.awt.TextField;
import java.awt.event.ActionListener;
import java.awt.event.ActionEvent;
import javax.swing.*;
import java.util.ArrayList;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;

public class TelaPessoa extends JFrame {

    private TextField campoNome;
    private TextField campoIdade;
    private TextField campoEmail;
    private JButton botao;
    private JTextArea areaTexto;

    private ArrayList<Pessoa> lista = new ArrayList<>();

    public TelaPessoa(){
        setTitle("Cadastro de Pessoas");
        setSize(350, 250);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new FlowLayout());

        campoNome = new TextField(15);
        campoIdade = new TextField(5);
        campoEmail = new TextField(60);
        
        botao = new JButton("Cadastrar");
        areaTexto = new JTextArea(15, 35);
        areaTexto.setEditable(false);

        botao.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
               cadastrasPessoa();
            }
        });

        add(new JLabel ("Nome:"));
        add(campoNome);
        add(new JLabel ("Idade:"));
        add(campoIdade);
        add(new JLabel ("Email:")); 
        add(campoEmail);
        
        add(botao);
        add(new JScrollPane(areaTexto));
    }

        private void cadastrasPessoa(){

            String nome = campoNome.getText().trim();
            String idadeTexto = campoIdade.getText().trim();
            String email = campoEmail.getText().trim();

            if(nome.isEmpty()) {
                JOptionPane.showMessageDialog(this, "O nome deve ser preenchido!");
            }
            if(idadeTexto.isEmpty()) {
                JOptionPane.showMessageDialog(this, "A idade deve ser preenchido!");
        }
        if(email.isEmpty()) {
            JOptionPane.showMessageDialog(this, "O email deve ser preenchido!");
        }

        int idade=0;
        try {
            idade=Integer.parseInt(idadeTexto);
        }catch (NumberFormatException e){
            JOptionPane.showMessageDialog(this,"A idade deve ser um numero " );
        }


        //tratativa

        if (idade <0  || idade >120){
            JOptionPane.showMessageDialog(this, "Informe uma idade valida " );
            return; 
        
        }

        if (!email.contains("@") || !email.contains(".")){
            JOptionPane.showMessageDialog(this,"informe um email invalido");
            return;
        }

        Pessoa pessoa = new Pessoa(nome, email, idade);
        lista.add(pessoa);
        atualizarLista();

        campoNome.setText("");
        campoIdade.setText("");
        campoEmail.setText("");
        campoNome.requestFocus();

}        
        


    private void atualizarLista() {

        areaTexto.setText("");
        for (Pessoa p : lista) {
            areaTexto.append(p.toString() + "\n");
        }
    }
    



    public static void main(String[] args) {
        new TelaPessoa().setVisible(true);
    }
}
