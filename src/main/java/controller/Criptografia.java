package controller;

import org.mindrot.jbcrypt.BCrypt;

public class Criptografia {
	public static String gerarHash(String senhaPura) {
        return BCrypt.hashpw(senhaPura, BCrypt.gensalt());
    }
	
	public static boolean verificarSenha(String senhaDigitada, String hashSalvoNoBanco) {
		if (senhaDigitada == null || hashSalvoNoBanco == null) {
			return false;
		}
		return BCrypt.checkpw(senhaDigitada, hashSalvoNoBanco);
	}
	
}

