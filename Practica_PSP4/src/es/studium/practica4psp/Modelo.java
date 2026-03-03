package es.studium.practica4psp;

import java.io.*;
import org.apache.commons.net.ftp.*;

public class Modelo {

    static FTPClient cliente = new FTPClient();

    // Datos fijos del servidor
    static String servidor = "localhost";
    static String usuario = "Manuel";
    static String password = "Agosto2006.";

    static String direcActual = "/";

    // Ruta local para descargas
    private String rutaLocal = System.getProperty("user.home") + "/Descargas";

    // ---------------- CONEXIÓN ----------------
    public boolean conectar() {
        try {
            cliente.connect(servidor);
            cliente.enterLocalPassiveMode();
            boolean login = cliente.login(usuario, password);
            cliente.changeWorkingDirectory(direcActual);
            return login;
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ---------------- LISTAR ----------------
    public FTPFile[] listar() throws IOException {
        return cliente.listFiles();
    }

    // ---------------- DIRECTORIOS ----------------
    public boolean cambiarDirectorio(String dir) throws IOException {
        boolean ok = cliente.changeWorkingDirectory(dir);
        if (ok) {
            direcActual = cliente.printWorkingDirectory();
        }
        return ok;
    }

    public boolean volverAtras() throws IOException {
        boolean ok = cliente.changeWorkingDirectory("..");
        if (ok) {
            direcActual = cliente.printWorkingDirectory();
        }
        return ok;
    }

    public boolean crearDirectorio(String nombre) throws IOException {
        return cliente.makeDirectory(nombre);
    }

    public boolean eliminarDirectorio(String nombre) throws IOException {
        return cliente.removeDirectory(nombre);
    }

    // ---------------- FICHEROS ----------------
    public boolean borrarFichero(String nombre) throws IOException {
        return cliente.deleteFile(nombre);
    }

    public boolean renombrar(String viejo, String nuevo) throws IOException {
        return cliente.rename(viejo, nuevo);
    }

    public boolean subirFichero(File archivo) throws IOException {
        cliente.setFileType(FTP.BINARY_FILE_TYPE);
        try (BufferedInputStream in = new BufferedInputStream(new FileInputStream(archivo))) {
            return cliente.storeFile(archivo.getName(), in);
        }
    }

    public boolean descargarFichero(String remoto) throws IOException {
        cliente.setFileType(FTP.BINARY_FILE_TYPE);

        String rutaDescargas = System.getProperty("user.home") + File.separator + "Downloads";
        File carpeta = new File(rutaDescargas);
        if (!carpeta.exists()) {
            carpeta.mkdirs();
        }

        File archivoLocal = new File(carpeta, remoto);
        try (BufferedOutputStream out = new BufferedOutputStream(new FileOutputStream(archivoLocal))) {
            boolean descargado = cliente.retrieveFile(remoto, out);
            if (descargado) {
                System.out.println("Descargado correctamente en: " + archivoLocal.getAbsolutePath());
            }
            return descargado;
        }
    }

    // ---------------- DOBLE CLICK ----------------
    // Solo entra en directorios
    public String abrirElemento(FTPFile ftp) throws IOException {
        if (ftp.isDirectory()) {
            cambiarDirectorio(ftp.getName());
            return "Directorio abierto: " + ftp.getName();
        } else {
            return "No se puede abrir un fichero, seleccione una carpeta.";
        }
    }



    // ---------------- GETTERS / SETTERS ----------------
    public String getServidor() { return servidor; }
    public String getUsuario() { return usuario; }
    public String getDirectorioActual() { return direcActual; }
    public String getRutaLocal() { return rutaLocal; }
    public void setRutaLocal(String ruta) { rutaLocal = ruta; }
}