package no.nav.tiltakspenger.arena

import io.github.oshai.kotlinlogging.KotlinLogging
import no.nav.tiltakspenger.arena.db.flywayMigrate
import no.nav.tiltakspenger.libs.tid.zoneIdOslo
import org.slf4j.bridge.SLF4JBridgeHandler
import java.time.Clock

fun main() {
    System.setProperty("oracle.jdbc.fanEnabled", "false")
    SLF4JBridgeHandler.removeHandlersForRootLogger()
    SLF4JBridgeHandler.install()

    val log = KotlinLogging.logger {}
    val securelog = KotlinLogging.logger("tjenestekall")
    log.info { "starting server" }
    Thread.setDefaultUncaughtExceptionHandler { _, e ->
        log.error { "Uncaught exception logget i securelog" }
        securelog.error(e) { e.message }
    }

    // TODO jah: Det finnes ingen lokal Oracle-database ennå, så system-propertyene ARENADB_URL, ARENADB_USERNAME og ARENADB_PASSWORD må settes for hånd.
    flywayMigrate()
    start(host = "127.0.0.1", clock = Clock.system(zoneIdOslo))
}
