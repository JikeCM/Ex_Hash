package es.etg.examen.common;

public interface Constantes {

    static final int TAMANIO_HEX = 1;
    static final int TAMANIO_HASH = 2;
    static final int CANT_GUARDADO = 10;
    static final boolean VERDADERO = true;
    static final char HEX_MAS_CERO = '0';
    static final String ID_LOG = "LOG";
    static final String UTF8 = "UTF-8";
    static final String TIPO_DE_HASH = "SHA-256";
    static final String FICHERO_LOG = "src\\main\\resources\\fichero_log.txt";
    static final String FICHERO_JUGADOR = "src\\main\\resources\\jugador.txt";
    static final String FICHERO_PARTIDA = "src\\main\\resources\\partida.txt";
    static final String ANIADIDO_A = "A";
    static final String TERMINADO_BLOQUE = "Se completo el bloque";
    static final String VACIO = " ";
    static final String BLOQUES = """
            # Bloque %d
            {%s}
            HAnterior: %s
            HActual: %s
            """;
}
