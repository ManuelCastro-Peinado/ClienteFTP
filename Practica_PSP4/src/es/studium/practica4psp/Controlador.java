package es.studium.practica4psp;

import javax.swing.*;
import java.awt.event.*;
import java.io.File;
import java.io.IOException;
import org.apache.commons.net.ftp.FTPFile;

public class Controlador {

    private Vista vista;
    private Modelo modelo;

    public Controlador(Vista v, Modelo m) {
        this.vista = v;
        this.modelo = m;

        // Rellenar campos
        vista.txtServidor.setText(modelo.getServidor());
        vista.txtUsuario.setText(modelo.getUsuario());
        vista.txtDirectorioActual.setText(modelo.getDirectorioActual());

        // Conectar automáticamente
        if (modelo.conectar()) {
            vista.lblEstado.setText("Conectado");
            actualizarLista();
        } else {
            vista.lblEstado.setText("Error al conectar");
        }

        // ---------------- BOTÓN SALIR ----------------
        vista.btnSalir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                System.exit(0);
            }
        });

        // ---------------- BOTÓN VOLVER ----------------
        vista.btnVolver.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                try {
                    if (modelo.volverAtras()) {
                        actualizarLista();
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- BOTÓN CREAR DIRECTORIO ----------------
        vista.btnCrearDir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                String nombre = JOptionPane.showInputDialog("Nombre del directorio:");
                if (nombre != null && !nombre.isEmpty()) {
                    try {
                        if (modelo.crearDirectorio(nombre)) {
                            actualizarLista();
                            JOptionPane.showMessageDialog(null, "Directorio creado: " + nombre);
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo crear el directorio.");
                        }
                    } catch (IOException ex) {
                        mostrarError(ex);
                    }
                }
            }
        });

        // ---------------- BOTÓN ELIMINAR FICHERO ----------------
        vista.btnEliminarFichero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = vista.lista.getSelectedIndex();
                if (index < 0) return;

                try {
                    FTPFile ftp = modelo.listar()[index];
                    if (ftp.isFile()) {
                        if (modelo.borrarFichero(ftp.getName())) {
                            JOptionPane.showMessageDialog(null, "Fichero eliminado: " + ftp.getName());
                            actualizarLista();
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo eliminar el fichero.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: seleccione un fichero, no una carpeta.");
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- BOTÓN ELIMINAR CARPETA ----------------
        vista.btnEliminarCarpeta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = vista.lista.getSelectedIndex();
                if (index < 0) return;

                try {
                    FTPFile ftp = modelo.listar()[index];
                    if (ftp.isDirectory()) {
                        if (modelo.eliminarDirectorio(ftp.getName())) {
                            JOptionPane.showMessageDialog(null, "Directorio eliminado: " + ftp.getName());
                            actualizarLista();
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo eliminar la carpeta.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: seleccione una carpeta, no un fichero.");
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- BOTÓN RENOMBRAR FICHERO ----------------
        vista.btnRenombrarFichero.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = vista.lista.getSelectedIndex();
                if (index < 0) return;

                try {
                    FTPFile ftp = modelo.listar()[index];
                    if (ftp.isFile()) {
                        String nuevo = JOptionPane.showInputDialog("Nuevo nombre:", ftp.getName());
                        if (nuevo != null && !nuevo.isEmpty()) {
                            if (modelo.renombrar(ftp.getName(), nuevo)) {
                                actualizarLista();
                                JOptionPane.showMessageDialog(null, "Fichero renombrado correctamente");
                            } else {
                                JOptionPane.showMessageDialog(null, "No se pudo renombrar el fichero.");
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: seleccione un fichero, no una carpeta.");
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- BOTÓN RENOMBRAR CARPETA ----------------
        vista.btnRenombrarCarpeta.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = vista.lista.getSelectedIndex();
                if (index < 0) return;

                try {
                    FTPFile ftp = modelo.listar()[index];
                    if (ftp.isDirectory()) {
                        String nuevo = JOptionPane.showInputDialog("Nuevo nombre:", ftp.getName());
                        if (nuevo != null && !nuevo.isEmpty()) {
                            if (modelo.renombrar(ftp.getName(), nuevo)) {
                                actualizarLista();
                                JOptionPane.showMessageDialog(null, "Carpeta renombrada correctamente");
                            } else {
                                JOptionPane.showMessageDialog(null, "No se pudo renombrar la carpeta.");
                            }
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Error: seleccione una carpeta, no un fichero.");
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- BOTÓN SUBIR ----------------
        vista.btnSubir.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                JFileChooser fc = new JFileChooser();
                if (fc.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                    File f = fc.getSelectedFile();
                    try {
                        if (modelo.subirFichero(f)) {
                            actualizarLista();
                            JOptionPane.showMessageDialog(null, "Fichero subido: " + f.getName());
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo subir el fichero.");
                        }
                    } catch (IOException ex) {
                        mostrarError(ex);
                    }
                }
            }
        });

        // ---------------- BOTÓN DESCARGAR ----------------
        vista.btnDescargar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                int index = vista.lista.getSelectedIndex();
                if (index < 0) return;

                try {
                    FTPFile ftp = modelo.listar()[index];
                    if (ftp.isFile()) {
                        if (modelo.descargarFichero(ftp.getName())) {
                            JOptionPane.showMessageDialog(null,
                                    "Fichero descargado en: " + modelo.getRutaLocal());
                        } else {
                            JOptionPane.showMessageDialog(null, "No se pudo descargar el fichero.");
                        }
                    } else {
                        JOptionPane.showMessageDialog(null, "Seleccione un fichero, no una carpeta.");
                    }
                } catch (IOException ex) {
                    mostrarError(ex);
                }
            }
        });

        // ---------------- DOBLE CLICK EN LISTA ----------------
        vista.lista.addMouseListener(new MouseAdapter() {
            @Override
            public void mouseClicked(MouseEvent evt) {
                if (evt.getClickCount() == 2) {
                    try {
                        int indice = vista.lista.locationToIndex(evt.getPoint());
                        FTPFile archivo = modelo.listar()[indice];

                        if (archivo.isDirectory()) {
                            String mensaje = modelo.abrirElemento(archivo);
                            actualizarLista();
                            JOptionPane.showMessageDialog(vista, mensaje);
                        } else {
                            JOptionPane.showMessageDialog(vista, "Seleccione una carpeta para abrir, no un fichero.");
                        }
                    } catch (IOException e) {
                        mostrarError(e);
                    }
                }
            }
        });
    }

    // ---------------- ACTUALIZAR LISTA ----------------
    private void actualizarLista() {
        try {
            FTPFile[] archivos = modelo.listar();
            vista.modeloLista.clear();

            for (int i = 0; i < archivos.length; i++) {
                FTPFile archivo = archivos[i];
                String nombre = archivo.getName();
                if (!nombre.equals(".") && !nombre.equals("..")) {
                    if (archivo.isDirectory()) {
                        nombre = "(DIR) " + nombre;
                    }
                    vista.modeloLista.addElement(nombre);
                }
            }

            vista.txtDirectorioActual.setText(modelo.getDirectorioActual());
        } catch (IOException e) {
            mostrarError(e);
        }
    }

    // ---------------- MOSTRAR ERROR ----------------
    private void mostrarError(IOException e) {
        e.printStackTrace();
        JOptionPane.showMessageDialog(null, "Error: " + e.getMessage());
    }

    // ---------------- MAIN ----------------
    public static void main(String[] args) {
        Modelo m = new Modelo();
        Vista v = new Vista();
        new Controlador(v, m);
    }
}