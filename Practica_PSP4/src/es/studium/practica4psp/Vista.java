package es.studium.practica4psp;

import javax.swing.*;
import java.awt.*;

public class Vista extends JFrame {

    private static final long serialVersionUID = 1L;

    JTextField txtServidor = new JTextField();
    JTextField txtUsuario = new JTextField();
    JTextField txtDirectorioActual = new JTextField();

    // Botones separados para ficheros y carpetas
    JButton btnCrearDir = new JButton("Crear carpeta");
    JButton btnEliminarFichero = new JButton("Eliminar fichero");
    JButton btnEliminarCarpeta = new JButton("Eliminar carpeta");
    JButton btnRenombrarFichero = new JButton("Renombrar fichero");
    JButton btnRenombrarCarpeta = new JButton("Renombrar carpeta");
    JButton btnSubir = new JButton("Subir fichero");
    JButton btnDescargar = new JButton("Descargar fichero");
    JButton btnVolver = new JButton("Volver atrás");
    JButton btnSalir = new JButton("Salir");

    DefaultListModel<String> modeloLista = new DefaultListModel<>();
    JList<String> lista = new JList<>(modeloLista);

    JLabel lblEstado = new JLabel("Desconectado");

    public Vista() {
        setTitle("Practica Tema 4");
        setSize(1500, 550); // Ventana más grande para acomodar todos los botones
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);
        getContentPane().setLayout(new BorderLayout(10, 10));

        // Panel superior con servidor, usuario y directorio
        JPanel superior = new JPanel(new GridLayout(1, 6, 5, 5));
        superior.add(new JLabel("Servidor:"));
        superior.add(txtServidor);
        superior.add(new JLabel("Usuario:"));
        superior.add(txtUsuario);
        superior.add(new JLabel("Directorio:"));
        superior.add(txtDirectorioActual);
        getContentPane().add(superior, BorderLayout.NORTH);

        // Panel central con lista y botones
        JPanel panelCentral = new JPanel(new BorderLayout(10, 10));

        // Lista de archivos con scroll
        JScrollPane scrollLista = new JScrollPane(lista);
        scrollLista.setPreferredSize(new Dimension(500, 300));
        panelCentral.add(scrollLista, BorderLayout.CENTER);

        // Panel de botones debajo de la lista
        JPanel botones = new JPanel(new FlowLayout(FlowLayout.CENTER, 5, 5));
        botones.add(btnCrearDir);
        botones.add(btnEliminarFichero);
        botones.add(btnEliminarCarpeta);
        botones.add(btnRenombrarFichero);
        botones.add(btnRenombrarCarpeta);
        botones.add(btnVolver);
        botones.add(btnSubir);
        botones.add(btnDescargar);
        botones.add(btnSalir);

        panelCentral.add(botones, BorderLayout.SOUTH);

        getContentPane().add(panelCentral, BorderLayout.CENTER);

        // Estado al final
        getContentPane().add(lblEstado, BorderLayout.SOUTH);

        // Campos no editables
        txtServidor.setEditable(false);
        txtUsuario.setEditable(false);
        txtDirectorioActual.setEditable(false);

        setVisible(true);
    }

    public static void main(String[] args) {
        new Vista();
    }
}