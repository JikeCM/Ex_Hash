package es.etg.examen.fichero;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;

import es.etg.examen.common.Constantes;

public class Fichero {

    public String leer() {
        try {
            BufferedReader br = new BufferedReader(new InputStreamReader(new FileInputStream(Constantes.FICHERO_JUGADOR)));
            String datos = br.readLine();
            return datos;
        } catch (IOException ioe) {
            throw new RuntimeException(ioe.getMessage());
        }
    }

    public void escribir(String ruta, String msg) {
        try {
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(new FileOutputStream(ruta, Constantes.VERDADERO)));
            bw.write(msg);
            bw.close();
        } catch (IOException ioe) {
            throw new RuntimeException(ioe.getMessage());
        }
    }
}
