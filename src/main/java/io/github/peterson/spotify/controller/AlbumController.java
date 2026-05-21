package io.github.peterson.spotify.controller;

import io.github.peterson.spotify.cliente.AlbumSpotifyClient;
import io.github.peterson.spotify.cliente.AuthSpotifyClient;
import io.github.peterson.spotify.cliente.GoogleClient;
import io.github.peterson.spotify.cliente.dto.Album;
import io.github.peterson.spotify.cliente.dto.LoginRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/spotify/api")
public class AlbumController {

    private final AuthSpotifyClient authSpotifyClient;

    private final AlbumSpotifyClient albumSpotifyClient;

    public AlbumController(AuthSpotifyClient authSpotifyClient, AlbumSpotifyClient albumSpotifyClient) {
        this.authSpotifyClient = authSpotifyClient;
        this.albumSpotifyClient = albumSpotifyClient;
    }

    @GetMapping("/albums")
    public ResponseEntity<List<Album>> helloWorld(){

    var request = new LoginRequest(
            "client_credentials",
            "ff417ea3d54e4f238c32eb4d6afc6da4",
            "fdf941fc7cca4422b893128c3d1cb6b6"
    );

    var token = authSpotifyClient.login(request).getAccessToken();
    var response = albumSpotifyClient.getReleases("Bearer " + token);

    return ResponseEntity.ok(response.getAlbums().getItems());
    }


}
