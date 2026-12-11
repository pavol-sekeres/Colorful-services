package colorful.client.color;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClientResponseException;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/api")
public class ColorController {

    private final RemoteColorService remoteColorService;
    private final ColorRepository colorRepository;

    public ColorController(RemoteColorService remoteColorService, ColorRepository colorRepository) {
        this.remoteColorService = remoteColorService;
        this.colorRepository = colorRepository;
    }

    @GetMapping("/colors/{id}")
    public Mono<ResponseEntity<Color>> getServerColor(@PathVariable Long id) {
        return remoteColorService.getColor(id)
                .map(ResponseEntity::ok)
                .onErrorResume(WebClientResponseException.NotFound.class,
                        exception -> Mono.just(ResponseEntity.notFound().build()));
    }

    @GetMapping("/local/colors/{id}")
    public ResponseEntity<Color> getLocalColor(@PathVariable Long id) {
        return colorRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElseGet(() -> ResponseEntity.notFound().build());
    }
}
