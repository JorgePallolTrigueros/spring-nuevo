/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package com.pallol.novela.util;

import com.pallol.novela.dto.EspecificacionEmail;
import com.pallol.novela.entities.Usuario;
import java.io.IOException;

/**
 *
 * @author Jessai
 */
public class GeneradorEmail {

    private Usuario usuario;

    public GeneradorEmail() {
    }

    public GeneradorEmail(Usuario usuario) {
        this.usuario = usuario;
    }

    public void preparaEnviaMailRecuperacion() throws IOException {
        EspecificacionEmail bienvenidoEmail = new EspecificacionEmail();


        bienvenidoEmail.setAsunto("Instrucciones para recuperar contraseña");
        bienvenidoEmail.setEmailDestino(usuario.getCodigo());
        bienvenidoEmail.setEmailOrigen(ConfiguracionLocal.requerida("NOVELA_SMTP_USER"));
        bienvenidoEmail.setPasswd(ConfiguracionLocal.requerida("NOVELA_SMTP_PASSWORD"));
        bienvenidoEmail.setNombreRemitente("Novela");
        String base = ConfiguracionLocal.requerida("NOVELA_BASE_URL");
        bienvenidoEmail.setMensajeHTML("<h3><b><a href='" + base + "/restore.xhtml?codigo="
                + usuario.getCodigo() + "'>Restablecer tu contraseña</a></b></h3><br/>");
        LanzadorDeEmail lanzadorDeEmail = new LanzadorDeEmail(bienvenidoEmail);
        lanzadorDeEmail.enviaEmail();
    }

}
