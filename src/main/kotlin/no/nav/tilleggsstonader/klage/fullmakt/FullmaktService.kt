package no.nav.tilleggsstonader.klage.fullmakt

import no.nav.tilleggsstonader.klage.fullmakt.domain.Fullmektig
import no.nav.tilleggsstonader.kontrakter.felles.Tema.Companion.gjelderTemaTilleggsstønader
import org.slf4j.Logger
import org.slf4j.LoggerFactory
import org.springframework.stereotype.Component

@Component
class FullmaktService(
    private val fullmaktClient: FullmaktClient,
) {
    private val log: Logger = LoggerFactory.getLogger(javaClass)

    fun hentFullmektige(fullmaktsgiversIdent: String): List<Fullmektig> =
        try {
            fullmaktClient
                .hentFullmektige(fullmaktsgiversIdent = fullmaktsgiversIdent)
                .map {
                    Fullmektig(
                        ident = it.fullmektigIdent,
                        temaer = it.temaer,
                    )
                }.filter { it.temaer.any(::gjelderTemaTilleggsstønader) }
        } catch (ex: Exception) {
            log.error("Kunne ikke hente fullmakter: {}", ex.message)
            emptyList()
        }
}
