package org.next.level.software.timemoney.ui.molecules.canvas

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Path
import org.next.level.software.timemoney.ui.theme.dp
import org.next.level.software.timemoney.ui.tokens.color.ColorTokens

/**
 * Molecule: Top Curved Shape
 * Forma curva decorativa para la parte superior de la pantalla
 * @param inverted Si es true, invierte la curva (para efecto de scroll)
 * @param color Color personalizado (null = color primario del tema)
 * @param heightPercentage Porcentaje de altura que ocupa la forma
 */
@Composable
fun TopCurvedShape(
    inverted: Boolean = false,
    color: Color? = null,
    heightPercentage: Float = 0.25f
) {
    val colors = ColorTokens.current()
    val shapeColor = color ?: colors.textPrimary

    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            if (inverted) {
                // Forma invertida - curva hacia abajo desde arriba
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height * heightPercentage)

                // Curva que sube (invertida)
                cubicTo(
                    width * 0.75f, height * (heightPercentage - 0.07f),
                    width * 0.25f, height * (heightPercentage - 0.07f),
                    0f, height * heightPercentage
                )

                lineTo(0f, 0f)
                close()
            } else {
                // Forma normal - curva hacia arriba desde arriba
                moveTo(0f, 0f)
                lineTo(width, 0f)
                lineTo(width, height * heightPercentage)

                // Curva que baja (normal)
                cubicTo(
                    width * 0.75f, height * (heightPercentage + 0.07f),
                    width * 0.25f, height * (heightPercentage + 0.07f),
                    0f, height * heightPercentage
                )

                lineTo(0f, 0f)
                close()
            }
        }

        drawPath(path = path, color = shapeColor)
    }
}

/**
 * Molecule: Bottom Curved Shape
 * Forma curva decorativa para la parte inferior de la pantalla
 * @param inverted Si es true, invierte la curva (para efecto de scroll)
 * @param color Color personalizado (null = color primario del tema)
 * @param heightPercentage Porcentaje desde donde comienza la forma (0.75 = comienza al 75% de la altura)
 */
@Composable
fun BottomCurvedShape(
    inverted: Boolean = false,
    color: Color? = null,
    heightPercentage: Float = 0.75f
) {
    val colors = ColorTokens.current()
    val shapeColor = color ?: colors.textPrimary

    Canvas(modifier = Modifier.fillMaxSize()) {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            if (inverted) {
                // Forma invertida - curva hacia arriba desde abajo
                moveTo(0f, height)
                lineTo(width, height)
                lineTo(width, height * heightPercentage)

                // Curva que baja (invertida)
                cubicTo(
                    width * 0.75f, height * (heightPercentage + 0.07f),
                    width * 0.25f, height * (heightPercentage + 0.07f),
                    0f, height * heightPercentage
                )

                lineTo(0f, height)
                close()
            } else {
                // Forma normal - curva hacia abajo desde abajo
                moveTo(0f, height)
                lineTo(width, height)
                lineTo(width, height * heightPercentage)

                // Curva que sube (normal)
                cubicTo(
                    width * 0.75f, height * (heightPercentage - 0.07f),
                    width * 0.25f, height * (heightPercentage - 0.07f),
                    0f, height * heightPercentage
                )

                lineTo(0f, height)
                close()
            }
        }

        drawPath(path = path, color = shapeColor)
    }
}


@Composable
fun WavyTopShape() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            moveTo(0f, height * 0.5f)

            // Curva ondulada
            cubicTo(
                width * 0.25f, 0f,
                width * 0.75f, height,
                width, height * 0.5f
            )

            lineTo(width, height)
            lineTo(0f, height)
            close()
        }

        drawPath(
            path = path,
            color = Color.White
        )
    }
}


@Composable
fun WavyShape() {
    Canvas(
        modifier = Modifier
            .fillMaxWidth()
    ) {
        val width = size.width
        val height = size.height

        val path = Path().apply {
            moveTo(0f, height * 0.6f)

            // Primera curva
            cubicTo(
                width * 0.15f, height * 0.2f,
                width * 0.35f, height * 0.9f,
                width * 0.5f, height * 0.6f
            )

            // Segunda curva
            cubicTo(
                width * 0.65f, height * 0.3f,
                width * 0.85f, height,
                width, height * 0.6f
            )

            // Completar la forma
            lineTo(width, height)
            lineTo(0f, height)
            close()
        }

        drawPath(
            path = path,
            color = Color.White
        )
    }
}