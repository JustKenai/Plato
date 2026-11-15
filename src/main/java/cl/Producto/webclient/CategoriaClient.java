package cl.Producto.webclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

@Component
public class CategoriaClient {

    private final WebClient webClient;
    private final String authUrl;

    public CategoriaClient(@Value("${categoria-service.url}") String categoriaServidor) {
        this.webClient = WebClient.builder().baseUrl(categoriaServidor).build();
        this.authUrl = categoriaServidor.replace("/api/categoria", "/api/auth/login");
    }

    private String obtenerToken() {
        return this.webClient.post()
                .uri(this.authUrl)
                .contentType(MediaType.APPLICATION_JSON)
                .bodyValue(Map.of("username", "admin", "password", "1234"))
                .retrieve()
                .bodyToMono(String.class)
                .block();
    }

    @SuppressWarnings("unchecked")
    public Map<String, Object> obtenerCategoriaId(Long id) {
        String token = obtenerToken();

        return this.webClient.get()
                .uri("/{id}", id)
                .header("Authorization", "Bearer " + token)
                .retrieve()
                .onStatus(status -> status.is4xxClientError(),
                        response -> response.bodyToMono(String.class)
                                .map(body -> new RuntimeException("Categoria no encontrada")))
                .bodyToMono(Map.class)
                .block();
    }
}