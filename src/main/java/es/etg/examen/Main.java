package es.etg.examen;

import es.etg.examen.cifrado.Hash;
import es.etg.examen.common.Constantes;
import es.etg.examen.common.Logs;
import es.etg.examen.fichero.Fichero;

public class Main {

    public static void main(String[] args) {
        String hashActual = Constantes.VACIO;
        String hashAntiguo;
        Fichero f = new Fichero();
        Logs log = new Logs();
        for (int i = 0; i < Constantes.CANT_GUARDADO; i++) {
            hashAntiguo = hashActual;
            hashActual = Hash.convertirSHA256(f.leer());
            String msg = String.format(Constantes.BLOQUES, i, f.leer(), hashAntiguo, hashActual);
            f.escribir(Constantes.FICHERO_JUGADOR, Constantes.ANIADIDO_A);
            f.escribir(Constantes.FICHERO_PARTIDA, msg);
            log.crearLog(Constantes.TERMINADO_BLOQUE);
        }

    }
}
