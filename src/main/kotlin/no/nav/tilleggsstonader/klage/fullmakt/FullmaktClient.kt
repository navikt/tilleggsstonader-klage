package no.nav.tilleggsstonader.klage.fullmakt

import no.nav.tilleggsstonader.kontrakter.felles.IdentRequest
import no.nav.tilleggsstonader.kontrakter.fullmakt.FullmektigDto
import org.springframework.beans.factory.annotation.Qualifier
import org.springframework.beans.factory.annotation.Value
import org.springframework.http.MediaType
import org.springframework.stereotype.Service
import org.springframework.web.client.RestClient
import org.springframework.web.client.body
import org.springframework.web.util.UriComponentsBuilder
import java.net.URI

@Service
class FullmaktClient(
    @Qualifier("restClientAzure") private val restClient: RestClient,
    @Value("\${TILLEGGSSTONADER_INTEGRASJONER_URL}")
    private val integrasjonUri: URI,
) {
    private val uriFullmektige =
        UriComponentsBuilder
            .fromUri(integrasjonUri)
            .pathSegment("api", "fullmakt", "fullmektige")
            .encode()
            .toUriString()

    fun hentFullmektige(fullmaktsgiversIdent: String): List<FullmektigDto> =
        restClient
            .post()
            .uri(uriFullmektige)
            .contentType(MediaType.APPLICATION_JSON)
            .body(IdentRequest(ident = fullmaktsgiversIdent))
            .retrieve()
            .body<List<FullmektigDto>>()
            ?: error("Mangler responsbody med fullmektige fra integrasjoner")
}
