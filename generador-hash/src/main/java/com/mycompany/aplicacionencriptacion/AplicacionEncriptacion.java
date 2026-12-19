package com.mycompany.aplicacionencriptacion;
import javax.swing.*;
import java.awt.*;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

public class AplicacionEncriptacion extends JFrame {

    private JTextField entrada;
    private JTextArea sha1;
    private JTextArea sha256;

    public AplicacionEncriptacion() {

        setTitle("Aplicación SHA-1 y SHA-256");
        setSize(650, 450);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(8, 1, 10, 10));
        panel.setBorder(
            BorderFactory.createEmptyBorder(20, 20, 20, 20)
        );

        JLabel titulo = new JLabel(
            "GENERADOR DE HASH SHA-1 Y SHA-256",
            SwingConstants.CENTER
        );

        titulo.setFont(
            new Font("Arial", Font.BOLD, 20)
        );

        entrada = new JTextField();

        JButton generar = new JButton("GENERAR HASH");

        sha1 = new JTextArea();
        sha1.setEditable(false);
        sha1.setLineWrap(true);
        sha1.setWrapStyleWord(true);

        sha256 = new JTextArea();
        sha256.setEditable(false);
        sha256.setLineWrap(true);
        sha256.setWrapStyleWord(true);

        JButton limpiar = new JButton("LIMPIAR");

        panel.add(titulo);

        panel.add(new JLabel("Ingrese un texto:"));
        panel.add(entrada);

        panel.add(generar);

        panel.add(new JLabel("Resultado SHA-1:"));
        panel.add(sha1);

        panel.add(new JLabel("Resultado SHA-256:"));
        panel.add(sha256);

        add(panel, BorderLayout.CENTER);
        add(limpiar, BorderLayout.SOUTH);

        // Botón generar
        generar.addActionListener(e -> generar());

        // Botón limpiar
        limpiar.addActionListener(e -> {

            entrada.setText("");
            sha1.setText("");
            sha256.setText("");

        });
    }

    private void generar() {

        String texto = entrada.getText();

        if (texto.isEmpty()) {

            JOptionPane.showMessageDialog(
                this,
                "Ingrese un texto."
            );

            return;
        }

        try {

            String resultadoSHA1 =
                hash(texto, "SHA-1");

            String resultadoSHA256 =
                hash(texto, "SHA-256");

            sha1.setText(resultadoSHA1);

            sha256.setText(resultadoSHA256);

        } catch (Exception e) {

            JOptionPane.showMessageDialog(
                this,
                "Error: " + e.getMessage()
            );
        }
    }

    private String hash(
        String texto,
        String algoritmo
    ) throws Exception {

        MessageDigest md =
            MessageDigest.getInstance(algoritmo);

        byte[] bytes =
            md.digest(
                texto.getBytes(
                    StandardCharsets.UTF_8
                )
            );

        StringBuilder resultado =
            new StringBuilder();

        for (byte b : bytes) {

            resultado.append(
                String.format("%02x", b)
            );
        }

        return resultado.toString();
    }

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {

            AplicacionEncriptacion app =
                new AplicacionEncriptacion();

            app.setVisible(true);

        });
    }
}