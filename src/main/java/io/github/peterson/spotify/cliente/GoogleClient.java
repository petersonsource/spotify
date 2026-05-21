package io.github.peterson.spotify.cliente;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(
        name = "Google",
        url = "https://google.com"
)
public interface GoogleClient {

    @GetMapping
    public String helloWorld();

}
