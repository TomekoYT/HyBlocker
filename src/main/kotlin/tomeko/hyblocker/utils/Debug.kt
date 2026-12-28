package tomeko.hyblocker.utils

import org.slf4j.Logger
import org.slf4j.LoggerFactory
import tomeko.hyblocker.config.HyBlockerConfig

object Debug {
    private val LOGGER: Logger = LoggerFactory.getLogger(Constants.MOD_ID)

    fun log(message: String) {
        if (!HyBlockerConfig.debugModeEnabled) return

        forceLog(message)
    }

    fun forceLog(message: String) {
        LOGGER.info("[${Constants.MOD_NAME}] $message")
    }
}