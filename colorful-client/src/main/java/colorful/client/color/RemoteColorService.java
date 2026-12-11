package colorful.client.color;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@Service
public class RemoteColorService {

    private final WebClient webClient;

    public RemoteColorService(@Value("${colorful.server.url}") String serverUrl) {
        WebClient.Builder webClientBuilder = WebClient.builder();
        this.webClient = webClientBuilder.baseUrl(serverUrl).build();
    }

    public Mono<Color> getColor(Long id) {
        return webClient.get()
                .uri("/api/colors/{id}", id)
                .retrieve()
                .bodyToMono(Color.class);
    }
}
