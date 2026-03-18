package com.backendPronet.services;

import com.backendPronet.dto.AuthRequest;
import com.backendPronet.dto.AuthResponse;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.client.HttpClientErrorException;
import org.springframework.web.client.HttpServerErrorException;
import org.springframework.web.server.ResponseStatusException;
import com.backendPronet.clients.AuthApiClient;

@Service
public class AuthService {
    private final AuthApiClient authApiClient;

    public AuthService(AuthApiClient authApiClient) {
        this.authApiClient = authApiClient;
    }

    public AuthResponse authenticate(AuthRequest request) {
        try {
            AuthResponse response = authApiClient.sendAuthRequest(request);
            if (response != null) {
                response.setMessage("Usuario autenticado con éxito");
            }
            return response;
        } catch (HttpClientErrorException e) {
            if (e.getStatusCode() == HttpStatus.UNAUTHORIZED) {
                throw new ResponseStatusException(HttpStatus.UNAUTHORIZED, "Usuario o contraseña incorrectos");
            }
            throw new ResponseStatusException(e.getStatusCode(), "Error al autenticar: " + e.getResponseBodyAsString());
        } catch (HttpServerErrorException e) {
            throw new ResponseStatusException(HttpStatus.BAD_GATEWAY, "El servicio de autenticación externo falló (Error 500)");
        } catch (Exception e) {
            throw new ResponseStatusException(HttpStatus.INTERNAL_SERVER_ERROR, "Error inesperado durante la autenticación");
        }
    }
}
