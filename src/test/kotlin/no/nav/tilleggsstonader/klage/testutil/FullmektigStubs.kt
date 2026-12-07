package no.nav.tilleggsstonader.klage.testutil

import no.nav.tilleggsstonader.kontrakter.fullmakt.FullmektigDto

object FullmektigStubs {
    val gyldig =
        FullmektigDto(
            fullmektigIdent = "12345678910",
            temaer = listOf("TSO"),
        )
    val ikkeRelevantTema = gyldig.copy(temaer = listOf("AAP"))
    val medFlereTemaer = gyldig.copy(temaer = listOf("AAP", "XXX", "TSR"))
}
