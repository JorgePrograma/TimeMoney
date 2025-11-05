package org.next.level.software.timemoney

interface Platform {
    val name: String
}

expect fun getPlatform(): Platform