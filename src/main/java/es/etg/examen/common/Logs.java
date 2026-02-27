package es.etg.examen.common;

import java.util.logging.Level;
import java.util.logging.Logger;

public class Logs {

    public void crearLog(String msg) {
        Logger logger = Logger.getLogger(Constantes.ID_LOG);

        logger.log(Level.INFO, msg);

    }
}
