package no.nav.tilleggsstonader.klage.fullmakt.domain

import java.time.LocalDate

data class Fullmektig(
    val ident: String,
    val gyldigFraOgMed: LocalDate,
    val gyldigTilOgMed: LocalDate?,
    val temaer: List<String>,
)
