package dev.giussepr.finlog.core.presentation.uitls

import kotlin.random.Random

fun randomPastelHex(): String {
    val h = Random.nextFloat() * 360f
    val s = Random.nextFloat() * 0.4f + 0.2f
    val v = Random.nextFloat() * 0.2f + 0.8f

    val (r, g, b) = hsvToRgb(h, s, v)
    return rgbToHex(r, g, b)
}

fun hsvToRgb(h: Float, s: Float, v: Float): Triple<Int, Int, Int> {
    val c = v * s
    val x = c * (1 - kotlin.math.abs((h / 60f % 2) - 1))
    val m = v - c

    val (r1, g1, b1) = when {
        h < 60f -> Triple(c, x, 0f)
        h < 120f -> Triple(x, c, 0f)
        h < 180f -> Triple(0f, c, x)
        h < 240f -> Triple(0f, x, c)
        h < 300f -> Triple(x, 0f, c)
        else -> Triple(c, 0f, x)
    }

    return Triple(
        ((r1 + m) * 255).toInt().coerceIn(0, 255),
        ((g1 + m) * 255).toInt().coerceIn(0, 255),
        ((b1 + m) * 255).toInt().coerceIn(0, 255)
    )
}

fun rgbToHex(r: Int, g: Int, b: Int): String =
    "#" +
            r.coerceIn(0, 255).toString(16).padStart(2, '0') +
            g.coerceIn(0, 255).toString(16).padStart(2, '0') +
            b.coerceIn(0, 255).toString(16).padStart(2, '0')
                .uppercase()
