package com.example

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.PathFillType
import androidx.compose.ui.graphics.SolidColor
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.vector.ImageVector
import androidx.compose.ui.graphics.vector.PathBuilder
import androidx.compose.ui.graphics.vector.path
import androidx.compose.ui.unit.dp

/**
 * Custom 100% offline 24x24 Jetpack Compose [ImageVector] silhouettes for aircraft,
 * flying toys, Indian vehicles, Pan-India food, household essentials, musical
 * instruments, tropical flora, and Indian landmarks.
 */
internal object CustomObjectIcons {

    private fun buildFilledIcon(
        name: String,
        block: PathBuilder.() -> Unit
    ): ImageVector {
        return ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                block()
            }
        }.build()
    }

    private fun buildLayeredIcon(
        name: String,
        builderBlock: ImageVector.Builder.() -> Unit
    ): ImageVector {
        return ImageVector.Builder(
            name = name,
            defaultWidth = 24.dp,
            defaultHeight = 24.dp,
            viewportWidth = 24f,
            viewportHeight = 24f
        ).apply(builderBlock).build()
    }

    // ------------------------------------------------------------------------
    // NEUTRAL DEFAULT
    // ------------------------------------------------------------------------

    /** Others / Neutral 4-shape geometric badge */
    val othersIcon: ImageVector by lazy {
        buildFilledIcon("others") {
            moveTo(4.0f, 4.0f)
            lineTo(10.5f, 4.0f)
            lineTo(10.5f, 10.5f)
            lineTo(4.0f, 10.5f)
            close()
            moveTo(16.75f, 3.4f)
            lineTo(20.6f, 7.25f)
            lineTo(16.75f, 11.1f)
            lineTo(12.9f, 7.25f)
            close()
            moveTo(7.25f, 13.4f)
            curveTo(9.1f, 13.4f, 10.6f, 14.9f, 10.6f, 16.75f)
            curveTo(10.6f, 18.6f, 9.1f, 20.1f, 7.25f, 20.1f)
            curveTo(5.4f, 20.1f, 3.9f, 18.6f, 3.9f, 16.75f)
            curveTo(3.9f, 14.9f, 5.4f, 13.4f, 7.25f, 13.4f)
            close()
            moveTo(13.5f, 13.5f)
            lineTo(20.0f, 13.5f)
            lineTo(20.0f, 20.0f)
            lineTo(13.5f, 20.0f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // AIRCRAFT, SPACE & FLYING TOYS
    // ------------------------------------------------------------------------

    /** Airplane / Fighter Jet */
    val airplaneIcon: ImageVector by lazy {
        buildFilledIcon("airplane") {
            moveTo(21.4f, 15.2f)
            lineTo(21.4f, 13.4f)
            lineTo(13.6f, 8.6f)
            lineTo(13.6f, 3.8f)
            curveTo(13.6f, 2.8f, 12.9f, 2.0f, 12.0f, 2.0f)
            curveTo(11.1f, 2.0f, 10.4f, 2.8f, 10.4f, 3.8f)
            lineTo(10.4f, 8.6f)
            lineTo(2.6f, 13.4f)
            lineTo(2.6f, 15.2f)
            lineTo(10.4f, 12.8f)
            lineTo(10.4f, 18.2f)
            lineTo(7.6f, 20.2f)
            lineTo(7.6f, 21.8f)
            lineTo(12.0f, 20.4f)
            lineTo(16.4f, 21.8f)
            lineTo(16.4f, 20.2f)
            lineTo(13.6f, 18.2f)
            lineTo(13.6f, 12.8f)
            close()
        }
    }

    /** Paper Plane / Paper Dart / Foam Glider */
    val paperPlaneIcon: ImageVector by lazy {
        buildFilledIcon("paper_plane") {
            moveTo(21.5f, 3.2f)
            lineTo(2.4f, 11.2f)
            lineTo(9.4f, 14.2f)
            lineTo(18.6f, 6.4f)
            lineTo(11.6f, 15.2f)
            lineTo(11.6f, 20.8f)
            lineTo(14.8f, 17.2f)
            lineTo(18.6f, 19.6f)
            close()
        }
    }

    /** Helicopter / Chopper */
    val helicopterIcon: ImageVector by lazy {
        buildFilledIcon("helicopter") {
            moveTo(4.0f, 4.5f)
            lineTo(20.0f, 4.5f)
            lineTo(20.0f, 6.1f)
            lineTo(12.9f, 6.1f)
            lineTo(12.9f, 8.2f)
            lineTo(15.4f, 8.2f)
            curveTo(18.8f, 8.2f, 21.2f, 10.6f, 21.2f, 13.8f)
            curveTo(21.2f, 15.6f, 19.8f, 16.8f, 17.8f, 16.8f)
            lineTo(10.4f, 16.8f)
            curveTo(9.0f, 16.8f, 8.0f, 15.8f, 7.8f, 14.2f)
            lineTo(3.6f, 13.4f)
            lineTo(2.4f, 10.2f)
            lineTo(4.2f, 10.2f)
            lineTo(5.0f, 11.6f)
            lineTo(8.5f, 11.6f)
            curveTo(9.0f, 9.6f, 10.4f, 8.2f, 11.1f, 8.2f)
            lineTo(11.1f, 6.1f)
            lineTo(4.0f, 6.1f)
            close()
            moveTo(14.8f, 10.0f)
            lineTo(14.8f, 13.4f)
            lineTo(19.2f, 13.4f)
            curveTo(19.0f, 11.2f, 17.2f, 10.0f, 14.8f, 10.0f)
            close()
            moveTo(8.2f, 19.0f)
            lineTo(20.2f, 19.0f)
            lineTo(20.2f, 20.5f)
            lineTo(8.2f, 20.5f)
            close()
        }
    }

    /** Rocket / Missile / Space Shuttle / Jetpack */
    val rocketIcon: ImageVector by lazy {
        buildFilledIcon("rocket") {
            moveTo(12.0f, 2.0f)
            curveTo(9.0f, 5.2f, 8.0f, 9.2f, 8.0f, 13.5f)
            lineTo(5.2f, 16.2f)
            lineTo(6.4f, 18.4f)
            lineTo(9.4f, 17.0f)
            lineTo(14.6f, 17.0f)
            lineTo(17.6f, 18.4f)
            lineTo(18.8f, 16.2f)
            lineTo(16.0f, 13.5f)
            curveTo(16.0f, 9.2f, 15.0f, 5.2f, 12.0f, 2.0f)
            close()
            moveTo(12.0f, 8.2f)
            arcTo(1.7f, 1.7f, 0f, true, false, 12.0f, 11.6f)
            arcTo(1.7f, 1.7f, 0f, true, false, 12.0f, 8.2f)
            close()
            moveTo(10.0f, 18.2f)
            lineTo(12.0f, 22.2f)
            lineTo(14.0f, 18.2f)
            close()
        }
    }

    /** Drone / Quadcopter */
    val droneIcon: ImageVector by lazy {
        buildLayeredIcon("drone") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(8.5f, 10.2f)
                lineTo(15.5f, 10.2f)
                lineTo(14.6f, 14.4f)
                lineTo(9.4f, 14.4f)
                close()
                moveTo(2.2f, 5.5f)
                lineTo(8.8f, 5.5f)
                lineTo(8.8f, 7.2f)
                lineTo(2.2f, 7.2f)
                close()
                moveTo(15.2f, 5.5f)
                lineTo(21.8f, 5.5f)
                lineTo(21.8f, 7.2f)
                lineTo(15.2f, 7.2f)
                close()
                moveTo(2.2f, 16.8f)
                lineTo(8.8f, 16.8f)
                lineTo(8.8f, 18.5f)
                lineTo(2.2f, 18.5f)
                close()
                moveTo(15.2f, 16.8f)
                lineTo(21.8f, 16.8f)
                lineTo(21.8f, 18.5f)
                lineTo(15.2f, 18.5f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(5.5f, 6.8f)
                lineTo(10.0f, 11.2f)
                moveTo(18.5f, 6.8f)
                lineTo(14.0f, 11.2f)
                moveTo(5.5f, 17.2f)
                lineTo(10.0f, 13.4f)
                moveTo(18.5f, 17.2f)
                lineTo(14.0f, 13.4f)
            }
        }
    }

    /** Flying Saucer (UFO) — domed disc with light portholes & tractor beam */
    val ufoIcon: ImageVector by lazy {
        buildFilledIcon("ufo") {
            // Glass cockpit dome
            moveTo(12.0f, 5.2f)
            curveTo(9.0f, 5.2f, 7.2f, 7.2f, 7.0f, 9.6f)
            lineTo(17.0f, 9.6f)
            curveTo(16.8f, 7.2f, 15.0f, 5.2f, 12.0f, 5.2f)
            close()
            // Wide saucer rim
            moveTo(12.0f, 10.2f)
            curveTo(6.2f, 10.2f, 2.0f, 11.8f, 2.0f, 13.8f)
            curveTo(2.0f, 15.8f, 6.2f, 17.2f, 12.0f, 17.2f)
            curveTo(17.8f, 17.2f, 22.0f, 15.8f, 22.0f, 13.8f)
            curveTo(22.0f, 11.8f, 17.8f, 10.2f, 12.0f, 10.2f)
            close()
            // 3 saucer light cutouts
            moveTo(7.2f, 13.0f)
            arcTo(0.95f, 0.95f, 0f, true, false, 7.2f, 14.9f)
            arcTo(0.95f, 0.95f, 0f, true, false, 7.2f, 13.0f)
            close()
            moveTo(12.0f, 13.2f)
            arcTo(0.95f, 0.95f, 0f, true, false, 12.0f, 15.1f)
            arcTo(0.95f, 0.95f, 0f, true, false, 12.0f, 13.2f)
            close()
            moveTo(16.8f, 13.0f)
            arcTo(0.95f, 0.95f, 0f, true, false, 16.8f, 14.9f)
            arcTo(0.95f, 0.95f, 0f, true, false, 16.8f, 13.0f)
            close()
            // Tractor beam rays
            moveTo(8.5f, 18.2f)
            lineTo(6.5f, 21.4f)
            lineTo(17.5f, 21.4f)
            lineTo(15.5f, 18.2f)
            close()
        }
    }

    /** Indian Kite (Patang / Tukkal / Delta Kite) */
    val kiteIcon: ImageVector by lazy {
        buildLayeredIcon("kite") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(12.0f, 2.2f)
                lineTo(19.5f, 9.6f)
                lineTo(12.0f, 17.2f)
                lineTo(4.5f, 9.6f)
                close()
                moveTo(11.3f, 4.4f)
                lineTo(12.7f, 4.4f)
                lineTo(12.7f, 15.0f)
                lineTo(11.3f, 15.0f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.8f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12.0f, 17.2f)
                quadTo(15.5f, 19.0f, 12.2f, 20.4f)
                quadTo(9.4f, 21.5f, 13.5f, 22.4f)
            }
        }
    }

    /** Hot Air Balloon / Helium Balloon / Blimp */
    val balloonIcon: ImageVector by lazy {
        buildFilledIcon("balloon") {
            moveTo(12.0f, 2.2f)
            curveTo(7.4f, 2.2f, 4.5f, 5.6f, 4.5f, 9.8f)
            curveTo(4.5f, 13.2f, 7.6f, 16.0f, 9.6f, 17.4f)
            lineTo(14.4f, 17.4f)
            curveTo(16.4f, 16.0f, 19.5f, 13.2f, 19.5f, 9.8f)
            curveTo(19.5f, 5.6f, 16.6f, 2.2f, 12.0f, 2.2f)
            close()
            moveTo(11.2f, 4.2f)
            lineTo(12.8f, 4.2f)
            lineTo(12.8f, 15.5f)
            lineTo(11.2f, 15.5f)
            close()
            moveTo(9.6f, 18.8f)
            lineTo(14.4f, 18.8f)
            lineTo(13.8f, 22.0f)
            lineTo(10.2f, 22.0f)
            close()
        }
    }

    /** Sky Lantern (Kandil) — floating paper lantern with glowing flame core */
    val lanternIcon: ImageVector by lazy {
        buildFilledIcon("lantern") {
            moveTo(6.2f, 4.0f)
            curveTo(6.2f, 2.6f, 17.8f, 2.6f, 17.8f, 4.0f)
            lineTo(19.0f, 12.2f)
            lineTo(15.6f, 19.2f)
            lineTo(8.4f, 19.2f)
            lineTo(5.0f, 12.2f)
            close()
            // Glowing inner flame cutout
            moveTo(12.0f, 9.4f)
            curveTo(10.2f, 11.4f, 10.0f, 13.6f, 12.0f, 15.6f)
            curveTo(14.0f, 13.6f, 13.8f, 11.4f, 12.0f, 9.4f)
            close()
            // Rim ring at bottom
            moveTo(8.6f, 20.4f)
            lineTo(15.4f, 20.4f)
            lineTo(15.4f, 21.8f)
            lineTo(8.6f, 21.8f)
            close()
        }
    }

    /** Badminton Shuttlecock */
    val shuttlecockIcon: ImageVector by lazy {
        buildFilledIcon("shuttlecock") {
            moveTo(12.0f, 16.2f)
            arcTo(2.8f, 2.8f, 0f, true, false, 12.0f, 21.8f)
            arcTo(2.8f, 2.8f, 0f, true, false, 12.0f, 16.2f)
            close()
            moveTo(5.0f, 3.5f)
            lineTo(9.2f, 15.6f)
            lineTo(14.8f, 15.6f)
            lineTo(19.0f, 3.5f)
            lineTo(16.0f, 4.8f)
            lineTo(14.0f, 3.0f)
            lineTo(12.0f, 4.6f)
            lineTo(10.0f, 3.0f)
            lineTo(8.0f, 4.8f)
            close()
            moveTo(9.4f, 7.0f)
            lineTo(10.6f, 7.0f)
            lineTo(11.2f, 13.4f)
            lineTo(10.2f, 13.4f)
            close()
            moveTo(13.4f, 7.0f)
            lineTo(14.6f, 7.0f)
            lineTo(13.8f, 13.4f)
            lineTo(12.8f, 13.4f)
            close()
        }
    }

    /** Frisbee / Flying Disc — angled aerodynamic disc with inner rim & flight lines */
    val frisbeeIcon: ImageVector by lazy {
        buildLayeredIcon("frisbee") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(12.0f, 7.0f)
                curveTo(6.2f, 7.0f, 2.0f, 9.2f, 2.0f, 12.0f)
                curveTo(2.0f, 14.8f, 6.2f, 17.0f, 12.0f, 17.0f)
                curveTo(17.8f, 17.0f, 22.0f, 14.8f, 22.0f, 12.0f)
                curveTo(22.0f, 9.2f, 17.8f, 7.0f, 12.0f, 7.0f)
                close()
                // Concentric ridge cutout
                moveTo(12.0f, 9.4f)
                curveTo(8.4f, 9.4f, 5.8f, 10.6f, 5.8f, 12.0f)
                curveTo(5.8f, 13.4f, 8.4f, 14.6f, 12.0f, 14.6f)
                curveTo(15.6f, 14.6f, 18.2f, 13.4f, 18.2f, 12.0f)
                curveTo(18.2f, 10.6f, 15.6f, 9.4f, 12.0f, 9.4f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round
            ) {
                // Speed swoosh lines
                moveTo(4.0f, 4.8f)
                lineTo(9.5f, 4.8f)
                moveTo(14.5f, 19.2f)
                lineTo(20.0f, 19.2f)
            }
        }
    }

    /** Boomerang — classic sweeping curved V-blade */
    val boomerangIcon: ImageVector by lazy {
        buildFilledIcon("boomerang") {
            moveTo(4.4f, 5.2f)
            curveTo(9.6f, 2.8f, 15.4f, 4.6f, 18.4f, 9.2f)
            curveTo(20.6f, 12.8f, 20.6f, 17.2f, 18.6f, 20.6f)
            curveTo(17.8f, 21.6f, 16.0f, 21.4f, 15.6f, 20.0f)
            curveTo(16.6f, 16.4f, 16.2f, 12.8f, 14.2f, 10.4f)
            curveTo(11.8f, 7.6f, 8.4f, 7.4f, 4.8f, 8.8f)
            curveTo(3.4f, 9.2f, 2.8f, 6.2f, 4.4f, 5.2f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // LAND & WATER VEHICLES
    // ------------------------------------------------------------------------

    /** Car / Jeep / Sports Car */
    val carIcon: ImageVector by lazy {
        buildFilledIcon("car") {
            moveTo(5.6f, 6.5f)
            lineTo(18.4f, 6.5f)
            lineTo(20.6f, 11.4f)
            lineTo(21.5f, 11.8f)
            lineTo(21.5f, 17.4f)
            lineTo(19.4f, 17.4f)
            lineTo(19.4f, 19.2f)
            lineTo(16.6f, 19.2f)
            lineTo(16.6f, 17.4f)
            lineTo(7.4f, 17.4f)
            lineTo(7.4f, 19.2f)
            lineTo(4.6f, 19.2f)
            lineTo(4.6f, 17.4f)
            lineTo(2.5f, 17.4f)
            lineTo(2.5f, 11.8f)
            lineTo(3.4f, 11.4f)
            close()
            moveTo(6.8f, 8.3f)
            lineTo(17.2f, 8.3f)
            lineTo(18.4f, 11.2f)
            lineTo(5.6f, 11.2f)
            close()
            moveTo(5.8f, 13.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 5.8f, 15.6f)
            arcTo(1.1f, 1.1f, 0f, true, false, 5.8f, 13.4f)
            close()
            moveTo(18.2f, 13.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 18.2f, 15.6f)
            arcTo(1.1f, 1.1f, 0f, true, false, 18.2f, 13.4f)
            close()
        }
    }

    /** Ambulance Van — emergency medical van with roof siren & cross cutout */
    val ambulanceIcon: ImageVector by lazy {
        buildFilledIcon("ambulance") {
            // Roof siren light
            moveTo(9.0f, 4.4f)
            lineTo(13.0f, 4.4f)
            lineTo(13.0f, 6.2f)
            lineTo(9.0f, 6.2f)
            close()
            // Van body
            moveTo(2.5f, 6.8f)
            lineTo(15.2f, 6.8f)
            lineTo(18.4f, 9.6f)
            lineTo(21.5f, 11.0f)
            lineTo(21.5f, 17.4f)
            lineTo(2.5f, 17.4f)
            close()
            // Medical cross cutout on side
            moveTo(7.4f, 9.2f)
            lineTo(9.6f, 9.2f)
            lineTo(9.6f, 11.2f)
            lineTo(11.6f, 11.2f)
            lineTo(11.6f, 13.4f)
            lineTo(9.6f, 13.4f)
            lineTo(9.6f, 15.4f)
            lineTo(7.4f, 15.4f)
            lineTo(7.4f, 13.4f)
            lineTo(5.4f, 13.4f)
            lineTo(5.4f, 11.2f)
            lineTo(7.4f, 11.2f)
            close()
            // Cab window
            moveTo(15.0f, 9.2f)
            lineTo(17.4f, 10.6f)
            lineTo(18.8f, 12.6f)
            lineTo(15.0f, 12.6f)
            close()
            // Wheels
            moveTo(6.8f, 17.8f)
            arcTo(2.1f, 2.1f, 0f, true, false, 6.8f, 22.0f)
            arcTo(2.1f, 2.1f, 0f, true, false, 6.8f, 17.8f)
            close()
            moveTo(17.4f, 17.8f)
            arcTo(2.1f, 2.1f, 0f, true, false, 17.4f, 22.0f)
            arcTo(2.1f, 2.1f, 0f, true, false, 17.4f, 17.8f)
            close()
        }
    }

    /** Iconic Indian Auto Rickshaw / E-Rickshaw / Cart */
    val autoIcon: ImageVector by lazy {
        buildFilledIcon("auto") {
            moveTo(5.0f, 5.5f)
            lineTo(16.2f, 5.5f)
            curveTo(18.4f, 5.5f, 19.8f, 7.2f, 20.2f, 10.2f)
            lineTo(21.2f, 13.8f)
            lineTo(21.2f, 17.2f)
            lineTo(3.0f, 17.2f)
            lineTo(3.0f, 12.0f)
            curveTo(3.0f, 8.2f, 3.6f, 5.5f, 5.0f, 5.5f)
            close()
            moveTo(5.2f, 7.6f)
            lineTo(12.2f, 7.6f)
            lineTo(12.2f, 12.8f)
            lineTo(5.2f, 12.8f)
            close()
            moveTo(13.8f, 7.6f)
            lineTo(17.6f, 7.6f)
            lineTo(18.6f, 12.2f)
            lineTo(13.8f, 12.2f)
            close()
            moveTo(6.8f, 17.6f)
            arcTo(2.2f, 2.2f, 0f, true, false, 6.8f, 22.0f)
            arcTo(2.2f, 2.2f, 0f, true, false, 6.8f, 17.6f)
            close()
            moveTo(17.6f, 17.6f)
            arcTo(2.2f, 2.2f, 0f, true, false, 17.6f, 22.0f)
            arcTo(2.2f, 2.2f, 0f, true, false, 17.6f, 17.6f)
            close()
        }
    }

    /** Express / Metro / Local Train */
    val trainIcon: ImageVector by lazy {
        buildFilledIcon("train") {
            moveTo(7.0f, 3.0f)
            lineTo(17.0f, 3.0f)
            curveTo(19.0f, 3.0f, 20.0f, 4.6f, 20.0f, 6.6f)
            lineTo(20.0f, 15.8f)
            curveTo(20.0f, 17.4f, 18.8f, 18.6f, 17.2f, 18.6f)
            lineTo(19.0f, 21.0f)
            lineTo(16.6f, 21.0f)
            lineTo(15.2f, 18.6f)
            lineTo(8.8f, 18.6f)
            lineTo(7.4f, 21.0f)
            lineTo(5.0f, 21.0f)
            lineTo(6.8f, 18.6f)
            curveTo(5.2f, 18.6f, 4.0f, 17.4f, 4.0f, 15.8f)
            lineTo(4.0f, 6.6f)
            curveTo(4.0f, 4.6f, 5.0f, 3.0f, 7.0f, 3.0f)
            close()
            moveTo(6.2f, 6.2f)
            lineTo(17.8f, 6.2f)
            lineTo(17.8f, 11.4f)
            lineTo(6.2f, 11.4f)
            close()
            moveTo(7.8f, 14.0f)
            arcTo(1.2f, 1.2f, 0f, true, false, 7.8f, 16.4f)
            arcTo(1.2f, 1.2f, 0f, true, false, 7.8f, 14.0f)
            close()
            moveTo(16.2f, 14.0f)
            arcTo(1.2f, 1.2f, 0f, true, false, 16.2f, 16.4f)
            arcTo(1.2f, 1.2f, 0f, true, false, 16.2f, 14.0f)
            close()
        }
    }

    /** Ship / Houseboat / Shikara / Kayak / Speedboat */
    val shipIcon: ImageVector by lazy {
        buildFilledIcon("ship") {
            moveTo(11.0f, 3.5f)
            lineTo(13.0f, 3.5f)
            lineTo(13.0f, 6.5f)
            lineTo(17.5f, 6.5f)
            lineTo(18.5f, 11.5f)
            lineTo(5.5f, 11.5f)
            lineTo(6.5f, 6.5f)
            lineTo(11.0f, 6.5f)
            close()
            moveTo(2.5f, 13.0f)
            lineTo(21.5f, 13.0f)
            lineTo(18.6f, 18.8f)
            lineTo(5.4f, 18.8f)
            close()
            moveTo(2.8f, 20.2f)
            lineTo(21.2f, 20.2f)
            lineTo(21.2f, 21.8f)
            lineTo(2.8f, 21.8f)
            close()
        }
    }

    /** Submarine — periscope tower, teardrop hull, portholes & rear propeller */
    val submarineIcon: ImageVector by lazy {
        buildFilledIcon("submarine") {
            // Periscope
            moveTo(12.2f, 4.4f)
            lineTo(15.4f, 4.4f)
            lineTo(15.4f, 6.0f)
            lineTo(13.8f, 6.0f)
            lineTo(13.8f, 7.8f)
            lineTo(16.0f, 7.8f)
            lineTo(16.0f, 10.6f)
            // Streamlined hull
            curveTo(19.6f, 10.8f, 22.0f, 12.6f, 22.0f, 15.0f)
            curveTo(22.0f, 17.6f, 19.2f, 19.4f, 14.8f, 19.4f)
            lineTo(7.4f, 19.4f)
            lineTo(4.8f, 16.6f)
            lineTo(2.6f, 18.4f)
            lineTo(2.6f, 11.6f)
            lineTo(4.8f, 13.4f)
            lineTo(7.4f, 10.6f)
            lineTo(10.0f, 10.6f)
            lineTo(10.0f, 7.8f)
            lineTo(12.2f, 7.8f)
            close()
            // 3 porthole cutouts
            moveTo(9.4f, 13.8f)
            arcTo(1.1f, 1.1f, 0f, true, false, 9.4f, 16.0f)
            arcTo(1.1f, 1.1f, 0f, true, false, 9.4f, 13.8f)
            close()
            moveTo(13.4f, 13.8f)
            arcTo(1.1f, 1.1f, 0f, true, false, 13.4f, 16.0f)
            arcTo(1.1f, 1.1f, 0f, true, false, 13.4f, 13.8f)
            close()
            moveTo(17.4f, 13.8f)
            arcTo(1.1f, 1.1f, 0f, true, false, 17.4f, 16.0f)
            arcTo(1.1f, 1.1f, 0f, true, false, 17.4f, 13.8f)
            close()
        }
    }

    /** Bicycle / Tricycle / Mountain Bike */
    val bicycleIcon: ImageVector by lazy {
        buildLayeredIcon("bicycle") {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.9f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(5.8f, 13.0f)
                arcTo(3.4f, 3.4f, 0f, true, false, 5.8f, 19.8f)
                arcTo(3.4f, 3.4f, 0f, true, false, 5.8f, 13.0f)
                moveTo(18.2f, 13.0f)
                arcTo(3.4f, 3.4f, 0f, true, false, 18.2f, 19.8f)
                arcTo(3.4f, 3.4f, 0f, true, false, 18.2f, 13.0f)
                moveTo(5.8f, 16.4f)
                lineTo(10.6f, 16.4f)
                lineTo(15.2f, 10.6f)
                lineTo(9.2f, 10.6f)
                close()
                moveTo(15.2f, 10.6f)
                lineTo(18.2f, 16.4f)
                moveTo(14.5f, 8.2f)
                lineTo(17.2f, 8.2f)
                moveTo(15.2f, 10.6f)
                lineTo(14.6f, 8.2f)
                moveTo(7.4f, 8.8f)
                lineTo(10.8f, 8.8f)
                moveTo(9.2f, 10.6f)
                lineTo(9.2f, 8.8f)
            }
        }
    }

    // ------------------------------------------------------------------------
    // PAN-INDIA FOOD & SNACKS
    // ------------------------------------------------------------------------

    /** Iconic Indian Samosa / Crispy Savory Snack Triangle */
    val samosaIcon: ImageVector by lazy {
        buildFilledIcon("samosa") {
            // Classic folded triangular samosa pastry with crimped edge
            moveTo(12.0f, 4.0f)
            curveTo(13.4f, 4.0f, 14.6f, 4.8f, 15.6f, 6.4f)
            lineTo(20.6f, 15.8f)
            curveTo(21.4f, 17.6f, 20.2f, 19.8f, 18.0f, 19.8f)
            lineTo(6.0f, 19.8f)
            curveTo(3.8f, 19.8f, 2.6f, 17.6f, 3.4f, 15.8f)
            lineTo(8.4f, 6.4f)
            curveTo(9.4f, 4.8f, 10.6f, 4.0f, 12.0f, 4.0f)
            close()
            // Pastry fold line cutout
            moveTo(7.4f, 16.0f)
            lineTo(16.6f, 16.0f)
            lineTo(16.6f, 17.3f)
            lineTo(7.4f, 17.3f)
            close()
            // Crisp puff texture dots
            moveTo(11.8f, 9.6f)
            arcTo(0.85f, 0.85f, 0f, true, false, 11.8f, 11.3f)
            arcTo(0.85f, 0.85f, 0f, true, false, 11.8f, 9.6f)
            close()
            moveTo(9.6f, 12.6f)
            arcTo(0.75f, 0.75f, 0f, true, false, 9.6f, 14.1f)
            arcTo(0.75f, 0.75f, 0f, true, false, 9.6f, 12.6f)
            close()
            moveTo(14.4f, 12.6f)
            arcTo(0.75f, 0.75f, 0f, true, false, 14.4f, 14.1f)
            arcTo(0.75f, 0.75f, 0f, true, false, 14.4f, 12.6f)
            close()
        }
    }

    /** Steaming Indian Bowl (Biryani / Rajma Chawal / Dal / Poha / Upma / Khichdi) */
    val foodBowlIcon: ImageVector by lazy {
        buildFilledIcon("food") {
            moveTo(3.0f, 12.2f)
            lineTo(21.0f, 12.2f)
            curveTo(20.6f, 17.0f, 17.2f, 20.2f, 12.0f, 20.2f)
            curveTo(6.8f, 20.2f, 3.4f, 17.0f, 3.0f, 12.2f)
            close()
            moveTo(5.2f, 11.0f)
            curveTo(6.2f, 8.0f, 8.8f, 6.8f, 12.0f, 6.8f)
            curveTo(15.2f, 6.8f, 17.8f, 8.0f, 18.8f, 11.0f)
            close()
            moveTo(8.4f, 3.2f)
            lineTo(9.8f, 3.2f)
            lineTo(9.8f, 5.6f)
            lineTo(8.4f, 5.6f)
            close()
            moveTo(11.3f, 2.4f)
            lineTo(12.7f, 2.4f)
            lineTo(12.7f, 5.4f)
            lineTo(11.3f, 5.4f)
            close()
            moveTo(14.2f, 3.2f)
            lineTo(15.6f, 3.2f)
            lineTo(15.6f, 5.6f)
            lineTo(14.2f, 5.6f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // HOUSEHOLD, KITCHEN & EVERYDAY ESSENTIALS
    // ------------------------------------------------------------------------

    /** Pressure Cooker / Kadhai / Patila / Cookware */
    val kitchenPotIcon: ImageVector by lazy {
        buildFilledIcon("kitchen") {
            moveTo(10.5f, 3.5f)
            lineTo(13.5f, 3.5f)
            lineTo(13.5f, 5.8f)
            lineTo(10.5f, 5.8f)
            close()
            moveTo(5.0f, 6.6f)
            lineTo(19.0f, 6.6f)
            lineTo(19.0f, 9.0f)
            lineTo(22.2f, 9.0f)
            lineTo(22.2f, 11.2f)
            lineTo(18.6f, 11.2f)
            lineTo(18.6f, 17.4f)
            curveTo(18.6f, 19.2f, 17.0f, 20.4f, 15.0f, 20.4f)
            lineTo(7.4f, 20.4f)
            curveTo(5.4f, 20.4f, 3.8f, 19.2f, 3.8f, 17.4f)
            lineTo(3.8f, 9.0f)
            lineTo(5.0f, 9.0f)
            close()
        }
    }

    /** Matka / Lota / Balti / Clay Water Vessel */
    val matkaIcon: ImageVector by lazy {
        buildFilledIcon("matka") {
            // Flared rim lip
            moveTo(7.6f, 3.4f)
            lineTo(16.4f, 3.4f)
            lineTo(15.6f, 5.6f)
            lineTo(14.6f, 6.4f)
            // Round earthen pot belly
            curveTo(18.2f, 7.8f, 19.6f, 11.0f, 19.2f, 14.4f)
            curveTo(18.8f, 18.2f, 15.8f, 20.8f, 12.0f, 20.8f)
            curveTo(8.2f, 20.8f, 5.2f, 18.2f, 4.8f, 14.4f)
            curveTo(4.4f, 11.0f, 5.8f, 7.8f, 9.4f, 6.4f)
            lineTo(8.4f, 5.6f)
            close()
            // Decorative clay band cutout
            moveTo(7.4f, 11.6f)
            lineTo(16.6f, 11.6f)
            lineTo(16.6f, 13.0f)
            lineTo(7.4f, 13.0f)
            close()
        }
    }

    /** Gas Cylinder (LPG Cylinder) */
    val gasCylinderIcon: ImageVector by lazy {
        buildFilledIcon("gas_cylinder") {
            // Top protective shroud + valve
            moveTo(8.0f, 2.6f)
            lineTo(16.0f, 2.6f)
            lineTo(16.0f, 4.2f)
            lineTo(14.6f, 4.2f)
            lineTo(14.6f, 6.8f)
            curveTo(17.2f, 7.4f, 18.2f, 9.2f, 18.2f, 11.6f)
            lineTo(18.2f, 18.2f)
            curveTo(18.2f, 19.8f, 17.0f, 21.0f, 15.4f, 21.0f)
            lineTo(8.6f, 21.0f)
            curveTo(7.0f, 21.0f, 5.8f, 19.8f, 5.8f, 18.2f)
            lineTo(5.8f, 11.6f)
            curveTo(5.8f, 9.2f, 6.8f, 7.4f, 9.4f, 6.8f)
            lineTo(9.4f, 4.2f)
            lineTo(8.0f, 4.2f)
            close()
            // Handle cutout inside collar
            moveTo(10.8f, 4.2f)
            lineTo(13.2f, 4.2f)
            lineTo(13.2f, 6.4f)
            lineTo(10.8f, 6.4f)
            close()
            // Center rib band cutout
            moveTo(7.4f, 13.0f)
            lineTo(16.6f, 13.0f)
            lineTo(16.6f, 14.4f)
            lineTo(7.4f, 14.4f)
            close()
        }
    }

    /** Indian Clay Diya (Oil Lamp with Glowing Flame) */
    val diyaIcon: ImageVector by lazy {
        buildFilledIcon("diya") {
            // Teardrop flame rising above wick
            moveTo(12.0f, 3.0f)
            curveTo(9.2f, 6.2f, 8.8f, 9.2f, 12.0f, 11.4f)
            curveTo(15.2f, 9.2f, 14.8f, 6.2f, 12.0f, 3.0f)
            close()
            // Inner flame cutout
            moveTo(12.0f, 6.6f)
            curveTo(10.9f, 8.0f, 11.0f, 9.2f, 12.0f, 10.0f)
            curveTo(13.0f, 9.2f, 13.1f, 8.0f, 12.0f, 6.6f)
            close()
            // Boat-shaped clay diya saucer
            moveTo(3.0f, 12.6f)
            lineTo(21.0f, 12.6f)
            curveTo(20.0f, 17.6f, 16.6f, 20.6f, 12.0f, 20.6f)
            curveTo(7.4f, 20.6f, 4.0f, 17.6f, 3.0f, 12.6f)
            close()
        }
    }

    /** Chappal (Slipper / Flip-Flop) */
    val slipperIcon: ImageVector by lazy {
        buildFilledIcon("slipper") {
            // Contoured sole outline
            moveTo(12.2f, 2.4f)
            curveTo(8.4f, 2.4f, 6.0f, 5.4f, 6.4f, 10.0f)
            curveTo(6.8f, 13.2f, 7.6f, 15.8f, 7.6f, 18.2f)
            curveTo(7.6f, 20.4f, 9.4f, 21.8f, 12.0f, 21.8f)
            curveTo(14.6f, 21.8f, 16.4f, 20.4f, 16.4f, 18.0f)
            curveTo(16.4f, 15.4f, 17.4f, 12.8f, 17.8f, 9.4f)
            curveTo(18.2f, 5.2f, 15.8f, 2.4f, 12.2f, 2.4f)
            close()
            // Iconic Y-strap cutout
            moveTo(11.3f, 6.4f)
            lineTo(12.7f, 6.4f)
            lineTo(12.7f, 8.4f)
            lineTo(16.2f, 11.4f)
            lineTo(15.2f, 12.6f)
            lineTo(12.0f, 9.8f)
            lineTo(8.8f, 12.6f)
            lineTo(7.8f, 11.4f)
            lineTo(11.3f, 8.4f)
            close()
        }
    }

    /** 3-Blade Fan (Ceiling Fan / Table Fan / Air Cooler) */
    val fanIcon: ImageVector by lazy {
        buildFilledIcon("fan") {
            // Center motor hub
            moveTo(12.0f, 9.8f)
            arcTo(2.2f, 2.2f, 0f, true, false, 12.0f, 14.2f)
            arcTo(2.2f, 2.2f, 0f, true, false, 12.0f, 9.8f)
            close()
            // Top blade
            moveTo(11.2f, 9.4f)
            curveTo(9.4f, 5.6f, 10.4f, 2.4f, 12.8f, 2.4f)
            curveTo(15.2f, 2.4f, 15.0f, 6.4f, 13.0f, 9.6f)
            close()
            // Bottom-left blade
            moveTo(9.8f, 13.4f)
            curveTo(6.2f, 13.6f, 3.0f, 15.6f, 4.2f, 17.8f)
            curveTo(5.4f, 19.8f, 8.8f, 17.8f, 10.8f, 14.6f)
            close()
            // Bottom-right blade
            moveTo(14.2f, 13.4f)
            curveTo(17.8f, 13.6f, 21.0f, 15.6f, 19.8f, 17.8f)
            curveTo(18.6f, 19.8f, 15.2f, 17.8f, 13.2f, 14.6f)
            close()
        }
    }

    /** Almirah (Cupboard / Wardrobe / Shoe Rack) — tall 2-door cabinet */
    val wardrobeIcon: ImageVector by lazy {
        buildFilledIcon("wardrobe") {
            moveTo(5.0f, 3.0f)
            lineTo(19.0f, 3.0f)
            lineTo(19.0f, 19.6f)
            lineTo(17.6f, 19.6f)
            lineTo(17.6f, 21.4f)
            lineTo(15.6f, 21.4f)
            lineTo(15.6f, 19.6f)
            lineTo(8.4f, 19.6f)
            lineTo(8.4f, 21.4f)
            lineTo(6.4f, 21.4f)
            lineTo(6.4f, 19.6f)
            lineTo(5.0f, 19.6f)
            close()
            // Center vertical door split
            moveTo(11.4f, 4.4f)
            lineTo(12.6f, 4.4f)
            lineTo(12.6f, 18.2f)
            lineTo(11.4f, 18.2f)
            close()
            // Left & right door handles
            moveTo(9.2f, 10.2f)
            lineTo(10.4f, 10.2f)
            lineTo(10.4f, 13.0f)
            lineTo(9.2f, 13.0f)
            close()
            moveTo(13.6f, 10.2f)
            lineTo(14.8f, 10.2f)
            lineTo(14.8f, 13.0f)
            lineTo(13.6f, 13.0f)
            close()
        }
    }

    /** Wooden Chair / Stool / Swing */
    val furnitureChairIcon: ImageVector by lazy {
        buildFilledIcon("furniture") {
            moveTo(6.0f, 3.5f)
            lineTo(18.0f, 3.5f)
            lineTo(18.0f, 11.0f)
            lineTo(20.0f, 11.0f)
            lineTo(20.0f, 15.5f)
            lineTo(18.2f, 15.5f)
            lineTo(18.2f, 20.8f)
            lineTo(15.8f, 20.8f)
            lineTo(15.8f, 15.5f)
            lineTo(8.2f, 15.5f)
            lineTo(8.2f, 20.8f)
            lineTo(5.8f, 20.8f)
            lineTo(5.8f, 15.5f)
            lineTo(4.0f, 15.5f)
            lineTo(4.0f, 11.0f)
            lineTo(6.0f, 11.0f)
            close()
            moveTo(8.4f, 6.0f)
            lineTo(15.6f, 6.0f)
            lineTo(15.6f, 8.2f)
            lineTo(8.4f, 8.2f)
            close()
        }
    }

    /** Wrench / Hand Tool (Screwdriver / Pliers / Sewing Machine) */
    val toolWrenchIcon: ImageVector by lazy {
        buildFilledIcon("tool") {
            moveTo(20.6f, 6.8f)
            curveTo(21.4f, 9.4f, 20.0f, 12.2f, 17.4f, 12.8f)
            curveTo(16.3f, 13.1f, 15.1f, 12.9f, 14.2f, 12.4f)
            lineTo(6.6f, 20.0f)
            curveTo(5.7f, 20.9f, 4.3f, 20.9f, 3.4f, 20.0f)
            curveTo(2.5f, 19.1f, 2.5f, 17.7f, 3.4f, 16.8f)
            lineTo(11.0f, 9.2f)
            curveTo(10.5f, 8.2f, 10.4f, 7.0f, 10.7f, 5.9f)
            curveTo(11.4f, 3.4f, 14.2f, 2.0f, 16.8f, 2.8f)
            lineTo(14.2f, 5.4f)
            lineTo(16.0f, 7.2f)
            lineTo(18.0f, 9.0f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // SPORTS & MUSIC
    // ------------------------------------------------------------------------

    /** Cricket Bat & Ball (Cricket Gear / Gilli Danda) */
    val cricketSportIcon: ImageVector by lazy {
        buildFilledIcon("sport") {
            moveTo(17.8f, 2.4f)
            lineTo(20.6f, 5.2f)
            lineTo(16.6f, 9.2f)
            lineTo(17.6f, 10.2f)
            lineTo(8.6f, 19.2f)
            curveTo(7.4f, 20.4f, 5.6f, 20.4f, 4.4f, 19.2f)
            lineTo(3.8f, 18.6f)
            curveTo(2.6f, 17.4f, 2.6f, 15.6f, 3.8f, 14.4f)
            lineTo(12.8f, 5.4f)
            lineTo(13.8f, 6.4f)
            close()
            moveTo(18.0f, 15.0f)
            arcTo(2.8f, 2.8f, 0f, true, false, 18.0f, 20.6f)
            arcTo(2.8f, 2.8f, 0f, true, false, 18.0f, 15.0f)
            close()
        }
    }

    /** Indian Percussion Drums (Tabla / Dhol / Dholak / Mridangam / Damru / Ghatam / Manjira) */
    val tablaDrumIcon: ImageVector by lazy {
        buildFilledIcon("instrument") {
            moveTo(8.0f, 9.0f)
            curveTo(4.8f, 9.0f, 2.8f, 11.4f, 3.2f, 15.2f)
            curveTo(3.6f, 18.6f, 5.6f, 20.4f, 8.0f, 20.4f)
            curveTo(10.4f, 20.4f, 12.4f, 18.6f, 12.8f, 15.2f)
            curveTo(13.2f, 11.4f, 11.2f, 9.0f, 8.0f, 9.0f)
            close()
            moveTo(8.0f, 11.2f)
            arcTo(1.5f, 1.0f, 0f, true, false, 8.0f, 13.2f)
            arcTo(1.5f, 1.0f, 0f, true, false, 8.0f, 11.2f)
            close()
            moveTo(17.4f, 11.0f)
            curveTo(15.0f, 11.0f, 13.6f, 13.0f, 14.0f, 16.0f)
            curveTo(14.3f, 18.8f, 15.6f, 20.4f, 17.4f, 20.4f)
            curveTo(19.2f, 20.4f, 20.5f, 18.8f, 20.8f, 16.0f)
            curveTo(21.2f, 13.0f, 19.8f, 11.0f, 17.4f, 11.0f)
            close()
            moveTo(14.0f, 3.2f)
            lineTo(19.5f, 2.4f)
            lineTo(19.5f, 8.2f)
            lineTo(18.0f, 8.2f)
            lineTo(18.0f, 4.4f)
            lineTo(15.5f, 4.8f)
            lineTo(15.5f, 8.8f)
            lineTo(14.0f, 8.8f)
            close()
        }
    }

    /** Indian String Instrument (Sitar / Veena / Sarod / Sarangi / Tanpura / Santoor) */
    val sitarIcon: ImageVector by lazy {
        buildFilledIcon("sitar") {
            // Pear-shaped tumba resonator + long diagonal fretted neck + tuning pegs
            moveTo(19.0f, 2.4f)
            lineTo(21.4f, 4.8f)
            lineTo(13.2f, 13.0f)
            curveTo(14.0f, 15.2f, 13.2f, 18.0f, 11.2f, 19.8f)
            curveTo(9.0f, 21.6f, 5.8f, 21.4f, 4.0f, 19.6f)
            curveTo(2.2f, 17.8f, 2.4f, 14.6f, 4.2f, 12.6f)
            curveTo(6.0f, 10.6f, 8.8f, 10.0f, 11.0f, 10.8f)
            close()
            // Soundhole cutout
            moveTo(8.0f, 14.4f)
            arcTo(1.6f, 1.6f, 0f, true, false, 8.0f, 17.6f)
            arcTo(1.6f, 1.6f, 0f, true, false, 8.0f, 14.4f)
            close()
        }
    }

    /** Bamboo Bansuri Flute / Shehnai — diagonal wind tube with finger holes */
    val fluteIcon: ImageVector by lazy {
        buildFilledIcon("flute") {
            moveTo(18.8f, 3.0f)
            lineTo(21.2f, 5.4f)
            lineTo(5.4f, 21.2f)
            lineTo(3.0f, 18.8f)
            close()
            // Finger hole cutouts along the bamboo tube
            moveTo(15.6f, 7.2f)
            arcTo(0.8f, 0.8f, 0f, true, false, 15.6f, 8.8f)
            arcTo(0.8f, 0.8f, 0f, true, false, 15.6f, 7.2f)
            close()
            moveTo(12.8f, 10.0f)
            arcTo(0.8f, 0.8f, 0f, true, false, 12.8f, 11.6f)
            arcTo(0.8f, 0.8f, 0f, true, false, 12.8f, 10.0f)
            close()
            moveTo(10.0f, 12.8f)
            arcTo(0.8f, 0.8f, 0f, true, false, 10.0f, 14.4f)
            arcTo(0.8f, 0.8f, 0f, true, false, 10.0f, 12.8f)
            close()
            moveTo(7.2f, 15.6f)
            arcTo(0.8f, 0.8f, 0f, true, false, 7.2f, 17.2f)
            arcTo(0.8f, 0.8f, 0f, true, false, 7.2f, 15.6f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // NATURE & INDIAN LANDMARKS
    // ------------------------------------------------------------------------

    /** Lush Shade Tree (Banyan / Mango / Neem / Peepal / Ashoka / Gulmohar / Sandalwood) */
    val treeIcon: ImageVector by lazy {
        buildFilledIcon("tree") {
            moveTo(12.0f, 2.6f)
            curveTo(9.4f, 2.6f, 7.4f, 4.4f, 7.2f, 6.6f)
            curveTo(4.8f, 7.2f, 3.4f, 9.2f, 3.8f, 11.6f)
            curveTo(4.2f, 14.0f, 6.4f, 15.4f, 9.0f, 15.2f)
            lineTo(10.4f, 15.2f)
            lineTo(10.4f, 21.2f)
            lineTo(13.6f, 21.2f)
            lineTo(13.6f, 15.2f)
            lineTo(15.0f, 15.2f)
            curveTo(17.6f, 15.4f, 19.8f, 14.0f, 20.2f, 11.6f)
            curveTo(20.6f, 9.2f, 19.2f, 7.2f, 16.8f, 6.6f)
            curveTo(16.6f, 4.4f, 14.6f, 2.6f, 12.0f, 2.6f)
            close()
        }
    }

    /** Coconut / Banana Palm Tree — curved trunk + arching tropical fronds */
    val palmTreeIcon: ImageVector by lazy {
        buildFilledIcon("palm_tree") {
            // Arching palm crown
            moveTo(12.6f, 7.6f)
            curveTo(10.0f, 3.8f, 5.2f, 3.8f, 3.0f, 7.0f)
            curveTo(5.8f, 6.6f, 8.6f, 7.2f, 10.6f, 8.8f)
            curveTo(7.4f, 8.6f, 4.6f, 10.0f, 3.6f, 12.6f)
            curveTo(6.6f, 11.2f, 9.2f, 10.8f, 11.6f, 10.6f)
            // Curved slender palm trunk
            curveTo(10.2f, 14.0f, 9.8f, 17.6f, 10.2f, 21.4f)
            lineTo(13.6f, 21.4f)
            curveTo(12.8f, 17.6f, 12.8f, 14.0f, 13.8f, 10.4f)
            // Right palm fronds
            curveTo(16.0f, 11.0f, 18.2f, 12.0f, 20.2f, 13.6f)
            curveTo(19.6f, 10.6f, 17.4f, 8.8f, 14.8f, 8.6f)
            curveTo(17.2f, 7.2f, 19.6f, 7.2f, 21.6f, 8.2f)
            curveTo(20.0f, 4.4f, 15.8f, 4.2f, 13.2f, 7.2f)
            close()
        }
    }

    /** Taj Mahal / Indian Heritage Monument / Palace / Gate */
    val tajBuildingIcon: ImageVector by lazy {
        buildFilledIcon("building") {
            moveTo(12.0f, 2.2f)
            curveTo(10.0f, 4.6f, 7.6f, 6.2f, 7.6f, 9.4f)
            lineTo(16.4f, 9.4f)
            curveTo(16.4f, 6.2f, 14.0f, 4.6f, 12.0f, 2.2f)
            close()
            moveTo(6.2f, 10.6f)
            lineTo(17.8f, 10.6f)
            lineTo(17.8f, 20.6f)
            lineTo(14.2f, 20.6f)
            lineTo(14.2f, 16.0f)
            curveTo(14.2f, 14.4f, 13.2f, 13.4f, 12.0f, 13.4f)
            curveTo(10.8f, 13.4f, 9.8f, 14.4f, 9.8f, 16.0f)
            lineTo(9.8f, 20.6f)
            lineTo(6.2f, 20.6f)
            close()
            moveTo(3.0f, 7.6f)
            lineTo(5.0f, 7.6f)
            lineTo(5.0f, 20.6f)
            lineTo(3.0f, 20.6f)
            close()
            moveTo(19.0f, 7.6f)
            lineTo(21.0f, 7.6f)
            lineTo(21.0f, 20.6f)
            lineTo(19.0f, 20.6f)
            close()
            moveTo(2.0f, 20.6f)
            lineTo(22.0f, 20.6f)
            lineTo(22.0f, 22.0f)
            lineTo(2.0f, 22.0f)
            close()
        }
    }

    /** Qutub Minar — tall tapered tiered victory tower with balconies */
    val qutubTowerIcon: ImageVector by lazy {
        buildFilledIcon("tower") {
            moveTo(12.0f, 2.0f)
            lineTo(13.4f, 4.4f)
            lineTo(14.4f, 4.4f)
            lineTo(14.8f, 7.8f)
            lineTo(15.8f, 7.8f)
            lineTo(15.8f, 9.2f)
            lineTo(15.0f, 9.2f)
            lineTo(15.6f, 13.6f)
            lineTo(16.8f, 13.6f)
            lineTo(16.8f, 15.0f)
            lineTo(15.8f, 15.0f)
            lineTo(16.8f, 20.6f)
            lineTo(19.0f, 20.6f)
            lineTo(19.0f, 22.0f)
            lineTo(5.0f, 22.0f)
            lineTo(5.0f, 20.6f)
            lineTo(7.2f, 20.6f)
            lineTo(8.2f, 15.0f)
            lineTo(7.2f, 15.0f)
            lineTo(7.2f, 13.6f)
            lineTo(8.4f, 13.6f)
            lineTo(9.0f, 9.2f)
            lineTo(8.2f, 9.2f)
            lineTo(8.2f, 7.8f)
            lineTo(9.2f, 7.8f)
            lineTo(9.6f, 4.4f)
            lineTo(10.6f, 4.4f)
            close()
            // Archway entrance cutout
            moveTo(10.8f, 17.6f)
            lineTo(13.2f, 17.6f)
            lineTo(13.2f, 20.6f)
            lineTo(10.8f, 20.6f)
            close()
        }
    }

    /** Howrah Bridge — iconic twin-tower steel suspension/cantilever bridge */
    val howrahBridgeIcon: ImageVector by lazy {
        buildLayeredIcon("bridge") {
            path(fill = SolidColor(Color.Black)) {
                // Roadway deck
                moveTo(2.0f, 14.4f)
                lineTo(22.0f, 14.4f)
                lineTo(22.0f, 16.4f)
                lineTo(2.0f, 16.4f)
                close()
                // Left pylon tower
                moveTo(6.2f, 5.0f)
                lineTo(8.2f, 5.0f)
                lineTo(8.2f, 19.6f)
                lineTo(6.2f, 19.6f)
                close()
                // Right pylon tower
                moveTo(15.8f, 5.0f)
                lineTo(17.8f, 5.0f)
                lineTo(17.8f, 19.6f)
                lineTo(15.8f, 19.6f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.6f,
                strokeLineCap = StrokeCap.Round
            ) {
                // Suspension truss cables
                moveTo(2.4f, 14.4f)
                lineTo(7.2f, 6.0f)
                quadTo(12.0f, 13.0f, 16.8f, 6.0f)
                lineTo(21.6f, 14.4f)
                // Vertical hanger cables
                moveTo(10.0f, 9.6f)
                lineTo(10.0f, 14.4f)
                moveTo(12.0f, 10.6f)
                lineTo(12.0f, 14.4f)
                moveTo(14.0f, 9.6f)
                lineTo(14.0f, 14.4f)
                // River waterline below
                moveTo(2.6f, 20.6f)
                lineTo(21.4f, 20.6f)
            }
        }
    }
}
