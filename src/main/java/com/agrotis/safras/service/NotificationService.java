package com.agrotis.safras.service;

import com.agrotis.safras.domain.Safra;
import org.springframework.stereotype.Service;

@Service
public class NotificationService {

    /**
     * Simula o envio de uma notificação por e-mail ao registrar uma safra.
     *
     * @param safra A safra recém-cadastrada.
     * @throws Exception Em caso de falha no serviço de e-mail.
     */
    public void notificarCadastro(Safra safra) throws Exception {
        throw new Exception("Falha ao enviar notificação: serviço de e-mail indisponível.");
    }
}
