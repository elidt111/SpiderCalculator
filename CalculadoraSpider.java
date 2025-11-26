import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

public class CalculadoraSpider extends JFrame implements ActionListener {
    private JTextField display;
    private double num1, num2, resultado;
    private String operador;

    public CalculadoraSpider() {
        setTitle("Calculadora Spider");
        setSize(350, 450);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        // Fundo preto
        getContentPane().setBackground(Color.BLACK);

        // Campo de texto
        display = new JTextField();
        display.setEditable(false);
        display.setFont(new Font("Arial", Font.BOLD, 20));
        add(display, BorderLayout.NORTH);

        // Painel da calculadora
        JPanel panelBotoes = new JPanel();
        panelBotoes.setLayout(new GridLayout(4, 4, 10, 10));
        panelBotoes.setBackground(Color.BLACK);

        String[] botoes = {
            "7", "8", "9", "/",
            "4", "5", "6", "*",
            "1", "2", "3", "-",
            "0", "C", "=", "+"
        };

        for (String texto : botoes) {
            JButton botao = new JButton(texto);
            botao.setFont(new Font("Arial", Font.BOLD, 18));
            botao.addActionListener(this);
            panelBotoes.add(botao);
        }

        add(panelBotoes, BorderLayout.CENTER);

        // Painel para a imagem
        JPanel panelImagem = new JPanel(new FlowLayout(FlowLayout.RIGHT));
        panelImagem.setBackground(Color.BLACK);

        ImageIcon icon = new ImageIcon("spiderman.png"); // certifique-se que está na mesma pasta
        Image img = icon.getImage().getScaledInstance(80, 80, Image.SCALE_SMOOTH);
        JLabel labelImagem = new JLabel(new ImageIcon(img));
        panelImagem.add(labelImagem);

        add(panelImagem, BorderLayout.SOUTH);

        setVisible(true);
    }

    @Override
    public void actionPerformed(ActionEvent e) {
        String comando = e.getActionCommand();

        if ("0123456789".contains(comando)) {
            display.setText(display.getText() + comando);
        } else if (comando.equals("C")) {
            display.setText("");
            num1 = num2 = resultado = 0;
            operador = "";
        } else if (comando.equals("=")) {
            num2 = Double.parseDouble(display.getText());
            switch (operador) {
                case "+": resultado = num1 + num2; break;
                case "-": resultado = num1 - num2; break;
                case "*": resultado = num1 * num2; break;
                case "/": resultado = num1 / num2; break;
            }
            display.setText(String.valueOf(resultado));
        } else {
            num1 = Double.parseDouble(display.getText());
            operador = comando;
            display.setText("");
        }
    }

    public static void main(String[] args) {
        new CalculadoraSpider();
    }
}
