package es.etg.examen.cifrado;

import java.io.UnsupportedEncodingException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

import es.etg.examen.common.Constantes;

public class Hash {

    public static String convertirSHA256(String cadena) {
        try {
            MessageDigest md = MessageDigest.getInstance(Constantes.TIPO_DE_HASH);
            byte[] hash = md.digest(cadena.getBytes(Constantes.UTF8));
            return bytesToHex(hash);
        } catch (NoSuchAlgorithmException nsae) {
            throw new RuntimeException(nsae.getMessage());
        } catch (UnsupportedEncodingException uee) {
            throw new RuntimeException(uee.getMessage());
        }
    }

    private static String bytesToHex(byte[] hash) {
        StringBuilder hexString = new StringBuilder(Constantes.TAMANIO_HASH * hash.length);
        for (int i = 0; i < hash.length; i++) {
            String hex = Integer.toHexString(0xff & hash[i]);
            if (hex.length() == Constantes.TAMANIO_HEX) {
                hexString.append(Constantes.HEX_MAS_CERO);
            }
            hexString.append(hex);
        }
        return hexString.toString();
    }

}
