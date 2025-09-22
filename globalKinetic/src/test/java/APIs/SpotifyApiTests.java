package APIs;

import io.restassured.RestAssured;
import io.restassured.http.ContentType;
import io.restassured.response.Response;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;

import static org.hamcrest.Matchers.*;
import static io.restassured.RestAssured.given;

public class SpotifyApiTests {

    private static final String ACCESS_TOKEN = "BQCqd4m4sB6jlgv77dQ46l0-dZWhOt39BH3mtO4sYK9WKD6ot0pOekjajGpMAIvFcK6HBz38FWQJjW8z0Evq91hmM-CJDDw3enTqodEOq1rKTS9KZ_RbE1bvNLkItT_Fg3nyz9RQpMiyemHuyRl7CncoBOppTAITSI17FPS1fc6c4v7fxsdgj_IDjq4Azj11Mq2RWlCDnKuxShVkaEOffzicfu9MatLnK_9gTbIzbZQieG0I5e0xd75oB2EPDcgSJniskHnEHKIr-kSStf6qU3bWIZi4FwSFVQ_LnXmRUw4OKexz1PzJCRDpczPQjHu7";

    @BeforeAll
    public static void setup() {
        RestAssured.baseURI = "https://api.spotify.com/v1";
    }

    @org.testng.annotations.Test
    public void testAddItemsToPlaylist() {
        String playlistId = "3cEYpjA9oz9GiPac4AsH4n";
        String body = """
                {
                  "uris": [
                    "spotify:track:4iV5W9uYEdYUVa79Axb7Rh",
                    "spotify:track:1301WleyT98MSxVHPZCA6M"
                  ],
                  "position": 0
                }
                """;

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/playlists/{playlist_id}/tracks", playlistId)
                .then()
                .statusCode(anyOf(is(201), is(200))); // 201 Created or 200 OK depending on Spotify response
    }

    @Test
    public void testGetArtist() {
        String artistId = "0TnOYISbd1XYRBk9myaseg";

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .when()
                .get("/artists/{id}", artistId)
                .then()
                .statusCode(200)
                .body("id", equalTo(artistId));
    }

    @Test
    public void testGetAlbum() {
        String albumId = "4aawyAB9vmqN3uQ7FjRGTy";

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .when()
                .get("/albums/{id}", albumId)
                .then()
                .statusCode(200)
                .body("id", equalTo(albumId));
    }

    @Test
    public void testGetShow() {
        String showId = "38bS44xjbVVZ3No3ByF1dJ";

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .when()
                .get("/shows/{id}", showId)
                .then()
                .statusCode(200)
                .body("id", equalTo(showId));
    }

    @Test
    public void testSearchForItem() {
        String query = "remaster track:Doxy artist:Miles Davis";
        String type = "album";

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .queryParam("q", query)
                .queryParam("type", type)
                .when()
                .get("/search")
                .then()
                .statusCode(200)
                .body("albums.items", not(empty()));
    }

    @Test
    public void testResumePlayback() {
        String body = """
                {
                  "context_uri": "spotify:album:5ht7ItJgpBH7W6vJ5BqpPr",
                  "offset": {
                    "position": 5
                  },
                  "position_ms": 0
                }
                """;

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .put("/me/player/play")
                .then()
                .statusCode(anyOf(is(204), is(202))); // 204 No Content or 202 Accepted
    }

    @Test
    public void testSeekToPosition() {
        int positionMs = 25000;

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .queryParam("position_ms", positionMs)
                .when()
                .put("/me/player/seek")
                .then()
                .statusCode(anyOf(is(204), is(202)));
    }

    @Test
    public void testGetUserQueue() {
        given()
                .auth().oauth2(ACCESS_TOKEN)
                .when()
                .get("/me/player/queue")
                .then()
                .statusCode(200)
                .body("queue", notNullValue());
    }

    @Test
    public void testGetUserPlaylists() {
        given()
                .auth().oauth2(ACCESS_TOKEN)
                .when()
                .get("/me/playlists")
                .then()
                .statusCode(200)
                .body("items", notNullValue());
    }

    @Test
    public void testCreatePlaylist() {
        String userId = "smedjan";
        String body = """
                {
                  "name": "New Playlist",
                  "description": "New playlist description",
                  "public": false
                }
                """;

        given()
                .auth().oauth2(ACCESS_TOKEN)
                .contentType(ContentType.JSON)
                .body(body)
                .when()
                .post("/users/{user_id}/playlists", userId)
                .then()
                .statusCode(201)
                .body("name", equalTo("New Playlist"));
    }
}
