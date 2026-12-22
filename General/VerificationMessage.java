//Para este codigo se uso jdk 11
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.regex.Pattern;

public class VerificationMessage {

	public static void main(String[] args) throws IOException, InterruptedException {
		// El primer "id" de la respuesta del envio. No es el "id" que esta dentro de "data"
		var dispatchId = "AQUI_ID_DEL_ENVIO";
		// limit: mensajes por pagina, maximo 100
		var url = "https://www.onurix.com/api/v1/messages-state?client=AQUI_SU_CLIENT&key=AQUI_SU_KEY&limit=50&id=" + dispatchId;
		// Se busca con una expresion regular para no depender de una libreria de JSON
		var nextPagePattern = Pattern.compile("\"next_page\":\"([^\"]+)\"");

		var httpClient = HttpClient.newHttpClient();
		var pageUrl = url;
		while (pageUrl != null) {
			var request = HttpRequest.newBuilder(URI.create(pageUrl))
					.version(HttpClient.Version.HTTP_2)
					.GET()
					.build();
			var response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());
			System.out.println(response.body());

			// Una pagina puede llegar vacia: solo next_page en null indica que no hay mas mensajes
			var nextPage = nextPagePattern.matcher(response.body());
			pageUrl = nextPage.find() ? url + "&page=" + nextPage.group(1) : null;
		}
	}

}
