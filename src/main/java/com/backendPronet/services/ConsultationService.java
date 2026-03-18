package com.backendPronet.services;

import com.backendPronet.clients.ConsultationApiClient;
import com.backendPronet.dto.ConsultationRequest;
import com.backendPronet.dto.ConsultationResponse;
import com.backendPronet.entities.Transaction;
import com.backendPronet.repositories.TransactionRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;

@Service
public class ConsultationService {

    private final ConsultationApiClient consultationApiClient;
    private final TransactionRepository transactionRepository;

    public ConsultationService(ConsultationApiClient consultationApiClient, TransactionRepository transactionRepository) {
        this.consultationApiClient = consultationApiClient;
        this.transactionRepository = transactionRepository;
    }

    public ConsultationResponse consult(String token, ConsultationRequest request) {

        try{
            ConsultationResponse response = consultationApiClient.sendConsultationRequest(token, request);

            Transaction transaction = new Transaction();

            transaction.setIdentificador1(request.getStrIdentificador01());
            transaction.setIdentificador2(request.getStrIdentificador02());
            transaction.setIdentificador3(request.getStrIdentificador03());
            transaction.setMonto(request.getDblCashAmount() != null ? BigDecimal.valueOf(request.getDblCashAmount()) : null);
            transaction.setCodigoMoneda(request.getStrCurrency());

            transaction.setCodigoRespuesta(response.getStrResponseCode());
            transaction.setMensajeRespuesta(response.getStrResponseMessage());
            transaction.setAuthorizationCode(response.getStrAutorizationCode());
            transaction.setComision(response.getDblCommissionFee() != null ? BigDecimal.valueOf(response.getDblCommissionFee()) : null);
            transaction.setNombreCliente(response.getStrName());
            
            transaction.setTipoTransaccion("CONSULTA");
            
            if ("00".equals(response.getStrResponseCode())) {
                transaction.setEstado("EXITOSO");
            } else {
                transaction.setEstado("FALLIDO");
            }

            transactionRepository.save(transaction);
            return response;

        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "El usuario no esta autorizado para realizar esta operacion");
            }
            throw new ResponseStatusException(e.getStatusCode(), "Error al consultar: " + e.getResponseBodyAsString());
        }
    }
}
