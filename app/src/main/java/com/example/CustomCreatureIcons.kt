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
 * Custom 100% offline 24x24 Jetpack Compose [ImageVector] silhouettes for birds,
 * insects, bats, mythical flyers, land animals, reptiles, and aquatic creatures.
 *
 * Every silhouette is tailored to immediately resemble its creature family on a
 * crisp 24x24 grid without relying on any network assets.
 */
internal object CustomCreatureIcons {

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
    // BIRDS
    // ------------------------------------------------------------------------

    /** Songbird (Chidiya / Sparrow / Bulbul / Koel / Mynah / Sunbird / Finch) */
    val songbirdIcon: ImageVector by lazy {
        buildFilledIcon("songbird") {
            moveTo(21.5f, 8.2f)
            lineTo(19.2f, 7.6f)
            curveTo(18.7f, 5.8f, 17.0f, 4.5f, 15.0f, 4.5f)
            curveTo(12.6f, 4.5f, 10.7f, 6.2f, 10.3f, 8.5f)
            curveTo(8.3f, 8.8f, 6.4f, 9.8f, 5.0f, 11.4f)
            lineTo(2.0f, 10.4f)
            lineTo(3.5f, 13.6f)
            lineTo(2.2f, 16.0f)
            lineTo(6.2f, 15.6f)
            curveTo(7.8f, 17.1f, 10.0f, 18.0f, 12.5f, 18.0f)
            curveTo(16.5f, 18.0f, 19.6f, 14.8f, 19.6f, 10.8f)
            lineTo(19.6f, 9.7f)
            lineTo(21.5f, 8.2f)
            close()
            moveTo(11.0f, 14.5f)
            curveTo(13.2f, 14.5f, 15.0f, 13.0f, 15.5f, 11.0f)
            curveTo(13.4f, 11.2f, 11.6f, 12.6f, 11.0f, 14.5f)
            close()
            moveTo(16.2f, 7.5f)
            arcTo(0.8f, 0.8f, 0f, true, false, 16.2f, 9.1f)
            arcTo(0.8f, 0.8f, 0f, true, false, 16.2f, 7.5f)
            close()
            moveTo(11.2f, 18.2f)
            lineTo(10.0f, 21.0f)
            lineTo(12.0f, 21.0f)
            lineTo(12.7f, 18.4f)
            close()
            moveTo(14.0f, 18.2f)
            lineTo(13.4f, 21.0f)
            lineTo(15.4f, 21.0f)
            lineTo(15.5f, 18.0f)
            close()
        }
    }

    /** Crow / Raven / Magpie / Drongo */
    val crowIcon: ImageVector by lazy {
        buildFilledIcon("crow") {
            moveTo(22.0f, 6.2f)
            lineTo(18.5f, 5.2f)
            curveTo(17.7f, 4.1f, 16.4f, 3.5f, 14.9f, 3.5f)
            curveTo(12.8f, 3.5f, 11.2f, 4.9f, 10.8f, 6.9f)
            lineTo(6.5f, 10.6f)
            lineTo(2.0f, 14.8f)
            lineTo(4.0f, 16.6f)
            lineTo(7.4f, 14.6f)
            curveTo(8.8f, 16.0f, 10.8f, 16.8f, 13.0f, 16.8f)
            curveTo(16.2f, 16.8f, 18.6f, 14.3f, 18.6f, 10.8f)
            lineTo(18.6f, 8.1f)
            lineTo(22.0f, 6.2f)
            close()
            moveTo(15.5f, 6.0f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.5f, 7.5f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.5f, 6.0f)
            close()
            moveTo(11.4f, 17.0f)
            lineTo(10.5f, 20.5f)
            lineTo(8.8f, 20.5f)
            lineTo(8.8f, 21.8f)
            lineTo(16.2f, 21.8f)
            lineTo(16.2f, 20.5f)
            lineTo(14.5f, 20.5f)
            lineTo(14.1f, 17.0f)
            lineTo(12.7f, 17.0f)
            lineTo(13.0f, 20.5f)
            lineTo(11.9f, 20.5f)
            lineTo(12.6f, 17.0f)
            close()
        }
    }

    /** Pigeon / Dove / Quail / Partridge */
    val pigeonIcon: ImageVector by lazy {
        buildFilledIcon("pigeon") {
            moveTo(20.5f, 8.8f)
            lineTo(18.6f, 8.2f)
            curveTo(18.4f, 6.4f, 17.1f, 5.2f, 15.4f, 5.2f)
            curveTo(13.6f, 5.2f, 12.2f, 6.5f, 12.0f, 8.4f)
            lineTo(11.4f, 9.8f)
            lineTo(6.2f, 5.5f)
            curveTo(5.6f, 8.2f, 6.4f, 10.8f, 8.0f, 12.6f)
            lineTo(2.5f, 14.5f)
            lineTo(4.2f, 16.5f)
            lineTo(8.2f, 16.2f)
            curveTo(9.8f, 17.7f, 11.8f, 18.6f, 14.0f, 18.6f)
            curveTo(17.2f, 18.6f, 19.0f, 15.8f, 18.7f, 12.0f)
            lineTo(18.5f, 10.1f)
            lineTo(20.5f, 8.8f)
            close()
            moveTo(15.6f, 7.2f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.6f, 8.7f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.6f, 7.2f)
            close()
        }
    }

    /** Parrot / Macaw / Toucan / Hornbill / Kingfisher / Woodpecker */
    val parrotIcon: ImageVector by lazy {
        buildFilledIcon("parrot") {
            moveTo(15.2f, 3.2f)
            curveTo(12.4f, 3.2f, 10.2f, 5.4f, 10.0f, 8.2f)
            lineTo(8.4f, 14.2f)
            lineTo(4.5f, 21.0f)
            lineTo(7.4f, 21.0f)
            lineTo(10.6f, 16.4f)
            curveTo(11.4f, 16.7f, 12.2f, 16.8f, 13.0f, 16.8f)
            curveTo(16.0f, 16.8f, 18.2f, 14.4f, 18.2f, 11.2f)
            lineTo(18.2f, 9.6f)
            curveTo(19.6f, 9.4f, 20.6f, 8.4f, 20.6f, 7.0f)
            curveTo(20.6f, 5.0f, 18.6f, 3.2f, 15.2f, 3.2f)
            close()
            moveTo(11.8f, 14.0f)
            curveTo(14.0f, 14.0f, 15.6f, 12.3f, 15.6f, 10.0f)
            curveTo(13.6f, 10.4f, 12.2f, 12.0f, 11.8f, 14.0f)
            close()
            moveTo(14.8f, 5.8f)
            arcTo(0.85f, 0.85f, 0f, true, false, 14.8f, 7.5f)
            arcTo(0.85f, 0.85f, 0f, true, false, 14.8f, 5.8f)
            close()
        }
    }

    /** Eagle / Hawk / Falcon / Vulture / Garuda / Phoenix / Griffin */
    val eagleIcon: ImageVector by lazy {
        buildFilledIcon("eagle") {
            moveTo(12.0f, 9.2f)
            curveTo(10.5f, 6.2f, 6.8f, 4.2f, 2.0f, 5.4f)
            curveTo(3.4f, 7.8f, 4.8f, 10.6f, 7.8f, 12.4f)
            lineTo(9.8f, 13.6f)
            lineTo(8.5f, 19.2f)
            lineTo(12.0f, 17.5f)
            lineTo(15.5f, 19.2f)
            lineTo(14.2f, 13.6f)
            lineTo(16.2f, 12.4f)
            curveTo(19.2f, 10.6f, 20.6f, 7.8f, 22.0f, 5.4f)
            curveTo(17.2f, 4.2f, 13.5f, 6.2f, 12.0f, 9.2f)
            close()
            moveTo(12.0f, 5.2f)
            arcTo(1.7f, 1.7f, 0f, true, false, 12.0f, 8.6f)
            arcTo(1.7f, 1.7f, 0f, true, false, 12.0f, 5.2f)
            close()
        }
    }

    /** Peacock (Mor) / Pheasant — fanned tail plumage with eye-spots */
    val peacockIcon: ImageVector by lazy {
        buildFilledIcon("peacock") {
            moveTo(12.0f, 3.0f)
            curveTo(6.8f, 3.0f, 2.8f, 6.8f, 2.8f, 12.2f)
            curveTo(2.8f, 14.6f, 4.0f, 16.5f, 5.8f, 17.5f)
            lineTo(8.5f, 15.8f)
            curveTo(8.8f, 18.2f, 10.2f, 20.0f, 12.0f, 20.0f)
            curveTo(13.8f, 20.0f, 15.2f, 18.2f, 15.5f, 15.8f)
            lineTo(18.2f, 17.5f)
            curveTo(20.0f, 16.5f, 21.2f, 14.6f, 21.2f, 12.2f)
            curveTo(21.2f, 6.8f, 17.2f, 3.0f, 12.0f, 3.0f)
            close()
            moveTo(7.2f, 9.2f)
            arcTo(1.1f, 1.1f, 0f, true, false, 7.2f, 11.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 7.2f, 9.2f)
            close()
            moveTo(16.8f, 9.2f)
            arcTo(1.1f, 1.1f, 0f, true, false, 16.8f, 11.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 16.8f, 9.2f)
            close()
            moveTo(12.0f, 6.2f)
            arcTo(1.1f, 1.1f, 0f, true, false, 12.0f, 8.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 12.0f, 6.2f)
            close()
            moveTo(12.0f, 10.2f)
            curveTo(10.8f, 10.2f, 10.2f, 11.2f, 10.4f, 12.5f)
            lineTo(10.8f, 15.6f)
            curveTo(11.2f, 16.5f, 12.8f, 16.5f, 13.2f, 15.6f)
            lineTo(13.6f, 12.5f)
            curveTo(13.8f, 11.2f, 13.2f, 10.2f, 12.0f, 10.2f)
            close()
        }
    }

    /** Crane / Flamingo / Heron / Stork / Egret / Swan / Ibis — graceful S-neck wader */
    val craneWaderIcon: ImageVector by lazy {
        buildFilledIcon("crane_wader") {
            // Long pointed beak + curved S-neck + teardrop body
            moveTo(21.6f, 5.0f)
            lineTo(17.5f, 4.4f)
            curveTo(16.8f, 3.2f, 15.2f, 2.8f, 14.0f, 3.6f)
            curveTo(12.8f, 4.4f, 12.6f, 6.0f, 13.4f, 7.4f)
            curveTo(14.2f, 8.8f, 14.0f, 10.0f, 12.4f, 10.2f)
            curveTo(8.8f, 10.4f, 5.2f, 11.6f, 3.0f, 13.6f)
            curveTo(4.8f, 15.6f, 7.8f, 16.4f, 11.2f, 16.2f)
            lineTo(11.2f, 21.4f)
            lineTo(12.6f, 21.4f)
            lineTo(12.6f, 16.1f)
            lineTo(14.2f, 18.6f)
            lineTo(12.6f, 19.6f)
            lineTo(13.4f, 20.8f)
            lineTo(16.4f, 18.8f)
            lineTo(14.4f, 15.6f)
            curveTo(16.0f, 14.8f, 16.8f, 13.0f, 16.2f, 10.8f)
            curveTo(15.6f, 8.8f, 15.2f, 7.2f, 16.0f, 6.0f)
            lineTo(21.6f, 6.2f)
            close()
            // Eye cutout
            moveTo(15.6f, 4.2f)
            arcTo(0.6f, 0.6f, 0f, true, false, 15.6f, 5.4f)
            arcTo(0.6f, 0.6f, 0f, true, false, 15.6f, 4.2f)
            close()
        }
    }

    /** Owl (Ullu / Barn Owl / Snowy Owl / Owlet) */
    val owlIcon: ImageVector by lazy {
        buildFilledIcon("owl") {
            moveTo(6.0f, 3.5f)
            lineTo(8.8f, 5.4f)
            curveTo(9.8f, 5.0f, 10.9f, 4.8f, 12.0f, 4.8f)
            curveTo(13.1f, 4.8f, 14.2f, 5.0f, 15.2f, 5.4f)
            lineTo(18.0f, 3.5f)
            lineTo(17.5f, 7.2f)
            curveTo(18.8f, 8.8f, 19.5f, 10.9f, 19.5f, 13.2f)
            curveTo(19.5f, 17.5f, 16.3f, 20.6f, 12.0f, 20.6f)
            curveTo(7.7f, 20.6f, 4.5f, 17.5f, 4.5f, 13.2f)
            curveTo(4.5f, 10.9f, 5.2f, 8.8f, 6.5f, 7.2f)
            close()
            moveTo(9.2f, 8.4f)
            arcTo(1.7f, 1.7f, 0f, true, false, 9.2f, 11.8f)
            arcTo(1.7f, 1.7f, 0f, true, false, 9.2f, 8.4f)
            close()
            moveTo(14.8f, 8.4f)
            arcTo(1.7f, 1.7f, 0f, true, false, 14.8f, 11.8f)
            arcTo(1.7f, 1.7f, 0f, true, false, 14.8f, 8.4f)
            close()
            moveTo(12.0f, 11.4f)
            lineTo(10.9f, 13.0f)
            lineTo(12.0f, 14.4f)
            lineTo(13.1f, 13.0f)
            close()
        }
    }

    /** Duck / Waterbird / Goose / Pelican / Seagull */
    val duckIcon: ImageVector by lazy {
        buildFilledIcon("duck") {
            moveTo(21.5f, 9.0f)
            lineTo(18.4f, 8.6f)
            curveTo(18.1f, 6.5f, 16.4f, 5.0f, 14.3f, 5.0f)
            curveTo(12.0f, 5.0f, 10.2f, 6.8f, 10.2f, 9.1f)
            curveTo(10.2f, 10.2f, 10.6f, 11.1f, 11.2f, 11.8f)
            lineTo(6.4f, 11.8f)
            lineTo(3.2f, 9.6f)
            lineTo(3.8f, 14.2f)
            curveTo(4.2f, 17.2f, 6.8f, 19.2f, 10.4f, 19.2f)
            lineTo(14.6f, 19.2f)
            curveTo(17.8f, 19.2f, 19.8f, 17.0f, 19.8f, 14.0f)
            curveTo(19.8f, 12.2f, 18.8f, 11.0f, 17.6f, 10.4f)
            lineTo(21.5f, 10.2f)
            close()
            moveTo(14.8f, 7.2f)
            arcTo(0.8f, 0.8f, 0f, true, false, 14.8f, 8.8f)
            arcTo(0.8f, 0.8f, 0f, true, false, 14.8f, 7.2f)
            close()
        }
    }

    /** Penguin (Flightless tuxedo seabird) */
    val penguinIcon: ImageVector by lazy {
        buildFilledIcon("penguin") {
            moveTo(12.0f, 3.0f)
            curveTo(9.4f, 3.0f, 7.6f, 5.0f, 7.6f, 7.8f)
            lineTo(5.0f, 14.2f)
            lineTo(6.8f, 15.4f)
            lineTo(7.4f, 13.8f)
            curveTo(7.5f, 17.2f, 9.0f, 19.6f, 10.8f, 20.0f)
            lineTo(8.5f, 21.2f)
            lineTo(15.5f, 21.2f)
            lineTo(13.2f, 20.0f)
            curveTo(15.0f, 19.6f, 16.5f, 17.2f, 16.6f, 13.8f)
            lineTo(17.2f, 15.4f)
            lineTo(19.0f, 14.2f)
            lineTo(16.4f, 7.8f)
            curveTo(16.4f, 5.0f, 14.6f, 3.0f, 12.0f, 3.0f)
            close()
            moveTo(12.0f, 10.5f)
            curveTo(10.0f, 10.5f, 9.0f, 12.8f, 9.0f, 15.2f)
            curveTo(9.0f, 17.4f, 10.2f, 18.8f, 12.0f, 18.8f)
            curveTo(13.8f, 18.8f, 15.0f, 17.4f, 15.0f, 15.2f)
            curveTo(15.0f, 12.8f, 14.0f, 10.5f, 12.0f, 10.5f)
            close()
            moveTo(10.5f, 6.0f)
            arcTo(0.65f, 0.65f, 0f, true, false, 10.5f, 7.3f)
            arcTo(0.65f, 0.65f, 0f, true, false, 10.5f, 6.0f)
            close()
            moveTo(13.5f, 6.0f)
            arcTo(0.65f, 0.65f, 0f, true, false, 13.5f, 7.3f)
            arcTo(0.65f, 0.65f, 0f, true, false, 13.5f, 6.0f)
            close()
        }
    }

    /** Ostrich / Emu / Kiwi / Cassowary / Dodo / Rhea / Moa */
    val ostrichIcon: ImageVector by lazy {
        buildFilledIcon("ostrich") {
            moveTo(19.8f, 5.2f)
            lineTo(17.4f, 4.8f)
            curveTo(17.0f, 3.6f, 15.9f, 3.0f, 14.8f, 3.4f)
            curveTo(13.7f, 3.8f, 13.4f, 5.0f, 13.8f, 6.2f)
            lineTo(14.2f, 10.2f)
            curveTo(13.2f, 9.8f, 11.8f, 9.6f, 10.4f, 9.8f)
            curveTo(6.8f, 10.2f, 4.5f, 12.4f, 4.8f, 14.8f)
            curveTo(5.0f, 16.5f, 6.8f, 17.4f, 9.4f, 17.2f)
            lineTo(8.5f, 21.2f)
            lineTo(10.2f, 21.2f)
            lineTo(11.1f, 17.2f)
            lineTo(12.2f, 17.2f)
            lineTo(13.2f, 21.2f)
            lineTo(14.9f, 21.2f)
            lineTo(13.8f, 16.6f)
            curveTo(15.6f, 15.8f, 16.6f, 14.2f, 16.2f, 11.8f)
            lineTo(15.7f, 6.6f)
            lineTo(19.8f, 6.2f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // INSECTS & BATS
    // ------------------------------------------------------------------------

    /** Butterfly / Moth (Titli) */
    val butterflyIcon: ImageVector by lazy {
        buildFilledIcon("butterfly") {
            moveTo(11.0f, 9.6f)
            curveTo(9.2f, 5.2f, 4.2f, 3.8f, 2.8f, 6.6f)
            curveTo(1.8f, 8.8f, 4.0f, 11.6f, 7.6f, 12.2f)
            curveTo(4.2f, 13.0f, 3.2f, 16.2f, 5.2f, 18.2f)
            curveTo(7.2f, 20.0f, 10.2f, 18.2f, 11.0f, 15.0f)
            lineTo(11.0f, 17.8f)
            curveTo(11.0f, 18.5f, 13.0f, 18.5f, 13.0f, 17.8f)
            lineTo(13.0f, 15.0f)
            curveTo(13.8f, 18.2f, 16.8f, 20.0f, 18.8f, 18.2f)
            curveTo(20.8f, 16.2f, 19.8f, 13.0f, 16.4f, 12.2f)
            curveTo(20.0f, 11.6f, 22.2f, 8.8f, 21.2f, 6.6f)
            curveTo(19.8f, 3.8f, 14.8f, 5.2f, 13.0f, 9.6f)
            lineTo(13.0f, 7.0f)
            lineTo(14.8f, 4.2f)
            lineTo(13.8f, 3.6f)
            lineTo(12.0f, 6.4f)
            lineTo(10.2f, 3.6f)
            lineTo(9.2f, 4.2f)
            lineTo(11.0f, 7.0f)
            close()
        }
    }

    /** Bee / Wasp / Hornet / Bumblebee / Firefly (Madhumakkhi) */
    val beeIcon: ImageVector by lazy {
        buildFilledIcon("bee") {
            moveTo(10.5f, 10.5f)
            curveTo(7.0f, 5.5f, 3.0f, 6.2f, 3.8f, 10.0f)
            curveTo(4.3f, 12.0f, 7.2f, 12.8f, 9.8f, 12.2f)
            close()
            moveTo(13.5f, 10.5f)
            curveTo(17.0f, 5.5f, 21.0f, 6.2f, 20.2f, 10.0f)
            curveTo(19.7f, 12.0f, 16.8f, 12.8f, 14.2f, 12.2f)
            close()
            moveTo(12.0f, 7.0f)
            curveTo(10.0f, 7.0f, 8.8f, 9.2f, 8.8f, 13.0f)
            curveTo(8.8f, 16.8f, 10.2f, 19.6f, 12.0f, 21.0f)
            curveTo(13.8f, 19.6f, 15.2f, 16.8f, 15.2f, 13.0f)
            curveTo(15.2f, 9.2f, 14.0f, 7.0f, 12.0f, 7.0f)
            close()
            moveTo(9.8f, 12.2f)
            lineTo(14.2f, 12.2f)
            lineTo(14.2f, 13.5f)
            lineTo(9.8f, 13.5f)
            close()
            moveTo(10.0f, 15.2f)
            lineTo(14.0f, 15.2f)
            lineTo(14.0f, 16.5f)
            lineTo(10.0f, 16.5f)
            close()
        }
    }

    /** Dragonfly / Damselfly / Grasshopper / Locust / Cicada — 4 long wings + slender tail */
    val dragonflyIcon: ImageVector by lazy {
        buildFilledIcon("dragonfly") {
            // Compound eyes + head
            moveTo(12.0f, 3.0f)
            arcTo(2.0f, 1.8f, 0f, true, false, 12.0f, 6.6f)
            arcTo(2.0f, 1.8f, 0f, true, false, 12.0f, 3.0f)
            close()
            // Thorax + long slender segmented abdomen
            moveTo(10.8f, 6.8f)
            lineTo(13.2f, 6.8f)
            lineTo(12.8f, 21.5f)
            lineTo(11.2f, 21.5f)
            close()
            // Upper left long wing
            moveTo(11.0f, 7.4f)
            curveTo(6.2f, 5.0f, 1.8f, 5.4f, 2.0f, 7.6f)
            curveTo(2.2f, 9.4f, 6.8f, 9.6f, 11.0f, 9.0f)
            close()
            // Upper right long wing
            moveTo(13.0f, 7.4f)
            curveTo(17.8f, 5.0f, 22.2f, 5.4f, 22.0f, 7.6f)
            curveTo(21.8f, 9.4f, 17.2f, 9.6f, 13.0f, 9.0f)
            close()
            // Lower left swept wing
            moveTo(11.0f, 9.6f)
            curveTo(6.8f, 10.0f, 3.2f, 11.8f, 4.0f, 13.4f)
            curveTo(4.8f, 14.8f, 8.4f, 13.4f, 11.0f, 11.2f)
            close()
            // Lower right swept wing
            moveTo(13.0f, 9.6f)
            curveTo(17.2f, 10.0f, 20.8f, 11.8f, 20.0f, 13.4f)
            curveTo(19.2f, 14.8f, 15.6f, 13.4f, 13.0f, 11.2f)
            close()
        }
    }

    /** Mosquito / Housefly / Fruit Fly / Gnat */
    val mosquitoIcon: ImageVector by lazy {
        buildLayeredIcon("mosquito") {
            path(fill = SolidColor(Color.Black)) {
                moveTo(12.0f, 4.0f)
                arcTo(1.6f, 1.6f, 0f, true, false, 12.0f, 7.2f)
                arcTo(1.6f, 1.6f, 0f, true, false, 12.0f, 4.0f)
                close()
                moveTo(12.0f, 7.4f)
                curveTo(10.6f, 7.4f, 10.2f, 9.2f, 10.8f, 11.4f)
                lineTo(11.3f, 20.5f)
                lineTo(12.7f, 20.5f)
                lineTo(13.2f, 11.4f)
                curveTo(13.8f, 9.2f, 13.4f, 7.4f, 12.0f, 7.4f)
                close()
                moveTo(10.8f, 9.0f)
                curveTo(6.2f, 6.4f, 2.4f, 7.4f, 3.0f, 9.6f)
                curveTo(3.4f, 11.0f, 7.2f, 11.2f, 10.8f, 10.4f)
                close()
                moveTo(13.2f, 9.0f)
                curveTo(17.8f, 6.4f, 21.6f, 7.4f, 21.0f, 9.6f)
                curveTo(20.6f, 11.0f, 16.8f, 11.2f, 13.2f, 10.4f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.4f,
                strokeLineCap = StrokeCap.Round
            ) {
                moveTo(12.0f, 4.2f)
                lineTo(12.0f, 1.8f)
                moveTo(10.6f, 11.8f)
                lineTo(6.0f, 14.5f)
                lineTo(4.2f, 18.8f)
                moveTo(13.4f, 11.8f)
                lineTo(18.0f, 14.5f)
                lineTo(19.8f, 18.8f)
            }
        }
    }

    /** Bat / Flying Fox / Pterodactyl / Pterosaur */
    val batIcon: ImageVector by lazy {
        buildFilledIcon("bat") {
            moveTo(2.0f, 9.0f)
            curveTo(4.2f, 6.4f, 7.6f, 7.0f, 9.6f, 9.4f)
            lineTo(10.2f, 7.2f)
            lineTo(11.2f, 8.8f)
            lineTo(12.8f, 8.8f)
            lineTo(13.8f, 7.2f)
            lineTo(14.4f, 9.4f)
            curveTo(16.4f, 7.0f, 19.8f, 6.4f, 22.0f, 9.0f)
            curveTo(20.5f, 12.2f, 19.4f, 15.2f, 18.6f, 16.8f)
            curveTo(17.4f, 14.6f, 15.6f, 14.6f, 14.4f, 16.5f)
            curveTo(13.6f, 14.8f, 12.6f, 14.8f, 12.0f, 17.5f)
            curveTo(11.4f, 14.8f, 10.4f, 14.8f, 9.6f, 16.5f)
            curveTo(8.4f, 14.6f, 6.6f, 14.6f, 5.4f, 16.8f)
            curveTo(4.6f, 15.2f, 3.5f, 12.2f, 2.0f, 9.0f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // MYTHICAL FLYERS
    // ------------------------------------------------------------------------

    /** Flying Superhero (Shaktimaan / Hanuman / Superman / Iron Man / Krrish) */
    val superheroIcon: ImageVector by lazy {
        buildFilledIcon("superhero") {
            moveTo(17.4f, 4.4f)
            arcTo(2.0f, 2.0f, 0f, true, false, 17.4f, 8.4f)
            arcTo(2.0f, 2.0f, 0f, true, false, 17.4f, 4.4f)
            close()
            moveTo(21.6f, 3.2f)
            lineTo(19.2f, 5.4f)
            lineTo(20.6f, 6.8f)
            lineTo(15.2f, 10.6f)
            lineTo(7.4f, 15.6f)
            lineTo(3.0f, 19.6f)
            lineTo(5.2f, 20.8f)
            lineTo(10.4f, 17.2f)
            lineTo(16.4f, 13.2f)
            lineTo(14.8f, 9.6f)
            close()
            moveTo(14.4f, 8.2f)
            lineTo(3.2f, 9.4f)
            lineTo(5.8f, 13.6f)
            lineTo(13.6f, 10.8f)
            close()
        }
    }

    /** Winged Fire Dragon / Pegasus — horned head, spiked wings, curled barbed tail */
    val dragonIcon: ImageVector by lazy {
        buildFilledIcon("dragon") {
            // Horned dragon head + arched neck + large bat-like dragon wing + curled tail
            moveTo(17.8f, 3.2f)
            lineTo(16.0f, 5.2f)
            curveTo(14.8f, 5.4f, 14.0f, 6.2f, 14.0f, 7.6f)
            lineTo(14.2f, 9.6f)
            // Sweeping jagged wing
            lineTo(10.8f, 4.0f)
            lineTo(7.6f, 6.2f)
            lineTo(3.2f, 4.8f)
            curveTo(4.0f, 8.6f, 5.8f, 11.4f, 9.4f, 12.6f)
            // Body + curled barbed tail
            curveTo(7.2f, 14.0f, 5.2f, 16.0f, 4.0f, 18.8f)
            lineTo(2.2f, 18.2f)
            lineTo(3.4f, 21.4f)
            lineTo(6.6f, 20.2f)
            lineTo(6.0f, 19.0f)
            curveTo(7.6f, 17.4f, 9.6f, 16.8f, 11.8f, 16.8f)
            lineTo(11.8f, 20.4f)
            lineTo(14.2f, 20.4f)
            lineTo(14.4f, 16.2f)
            curveTo(16.4f, 15.2f, 17.6f, 13.4f, 17.6f, 10.6f)
            lineTo(17.6f, 8.8f)
            lineTo(21.6f, 8.2f)
            lineTo(20.6f, 6.2f)
            lineTo(18.6f, 6.4f)
            lineTo(20.0f, 3.6f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // LAND ANIMALS
    // ------------------------------------------------------------------------

    /** Elephant (Haathi) — unmistakable curved trunk & large ear flap */
    val elephantIcon: ImageVector by lazy {
        buildFilledIcon("elephant") {
            moveTo(15.2f, 5.0f)
            curveTo(12.2f, 5.0f, 9.8f, 6.2f, 8.2f, 7.2f)
            curveTo(5.4f, 7.4f, 3.4f, 9.6f, 3.4f, 12.8f)
            lineTo(3.4f, 20.2f)
            lineTo(6.8f, 20.2f)
            lineTo(6.8f, 16.2f)
            lineTo(11.4f, 16.2f)
            lineTo(11.4f, 20.2f)
            lineTo(14.8f, 20.2f)
            lineTo(14.8f, 15.0f)
            lineTo(17.6f, 15.0f)
            curveTo(18.0f, 17.6f, 19.6f, 18.8f, 21.4f, 18.2f)
            lineTo(21.0f, 16.2f)
            curveTo(20.0f, 16.4f, 19.6f, 15.6f, 19.6f, 13.8f)
            lineTo(19.6f, 9.6f)
            curveTo(19.6f, 6.8f, 17.8f, 5.0f, 15.2f, 5.0f)
            close()
            moveTo(13.6f, 8.2f)
            curveTo(12.0f, 8.2f, 11.2f, 9.6f, 11.4f, 11.6f)
            curveTo(11.6f, 13.0f, 13.0f, 13.4f, 14.0f, 12.6f)
            curveTo(14.8f, 11.6f, 14.8f, 8.2f, 13.6f, 8.2f)
            close()
        }
    }

    /** Big Cat (Sher / Lion / Baagh / Tiger / Cheetah / Leopard / Panther) */
    val bigCatIcon: ImageVector by lazy {
        buildFilledIcon("big_cat") {
            // Iconic roaring lion/tiger head with rounded ears + sleek prowling body + raised S-tail
            moveTo(18.4f, 5.2f)
            curveTo(17.2f, 4.4f, 15.8f, 5.2f, 15.4f, 6.6f)
            curveTo(14.4f, 7.6f, 13.6f, 8.8f, 12.6f, 9.2f)
            lineTo(7.4f, 9.2f)
            curveTo(5.6f, 9.2f, 4.4f, 10.2f, 4.2f, 11.8f)
            curveTo(3.2f, 10.0f, 2.2f, 8.2f, 3.6f, 6.6f)
            lineTo(2.4f, 5.6f)
            curveTo(0.8f, 7.8f, 1.8f, 10.8f, 3.8f, 13.6f)
            lineTo(3.8f, 20.2f)
            lineTo(6.2f, 20.2f)
            lineTo(6.8f, 15.6f)
            lineTo(8.8f, 15.6f)
            lineTo(8.4f, 20.2f)
            lineTo(10.6f, 20.2f)
            lineTo(11.0f, 15.6f)
            lineTo(14.4f, 15.6f)
            lineTo(14.8f, 20.2f)
            lineTo(17.0f, 20.2f)
            lineTo(17.2f, 14.8f)
            curveTo(18.6f, 14.2f, 19.6f, 13.0f, 19.8f, 11.4f)
            lineTo(21.8f, 11.0f)
            lineTo(21.8f, 8.4f)
            lineTo(20.2f, 7.6f)
            curveTo(20.0f, 6.4f, 19.4f, 5.6f, 18.4f, 5.2f)
            close()
            // Eye cutout
            moveTo(18.2f, 7.4f)
            arcTo(0.65f, 0.65f, 0f, true, false, 18.2f, 8.7f)
            arcTo(0.65f, 0.65f, 0f, true, false, 18.2f, 7.4f)
            close()
        }
    }

    /** Horse / Zebra / Giraffe / Camel / Deer / Donkey — upright neck & galloping silhouette */
    val horseIcon: ImageVector by lazy {
        buildFilledIcon("horse") {
            moveTo(16.6f, 3.2f)
            lineTo(15.2f, 4.8f)
            curveTo(13.6f, 5.6f, 12.6f, 7.4f, 12.2f, 9.6f)
            lineTo(6.8f, 9.8f)
            curveTo(5.2f, 9.8f, 4.0f, 11.0f, 3.8f, 12.6f)
            lineTo(2.0f, 16.4f)
            lineTo(3.6f, 16.8f)
            lineTo(4.6f, 14.6f)
            lineTo(4.6f, 20.6f)
            lineTo(6.8f, 20.6f)
            lineTo(7.4f, 15.6f)
            lineTo(13.8f, 15.6f)
            lineTo(14.4f, 20.6f)
            lineTo(16.6f, 20.6f)
            lineTo(16.8f, 13.4f)
            lineTo(17.8f, 9.2f)
            lineTo(21.4f, 8.6f)
            lineTo(21.8f, 6.6f)
            lineTo(18.2f, 5.0f)
            lineTo(17.8f, 3.2f)
            close()
        }
    }

    /** Sturdy Livestock / Farm Quadruped (Gaay / Cow / Buffalo / Goat / Sheep / Yak / Rhino / Hippo) */
    val quadrupedIcon: ImageVector by lazy {
        buildFilledIcon("quadruped") {
            moveTo(19.5f, 6.2f)
            curveTo(18.0f, 5.5f, 16.5f, 6.2f, 15.8f, 7.5f)
            lineTo(14.4f, 9.4f)
            lineTo(7.6f, 9.4f)
            curveTo(5.8f, 9.4f, 4.4f, 10.6f, 4.2f, 12.6f)
            lineTo(2.4f, 10.8f)
            lineTo(1.6f, 12.2f)
            lineTo(4.0f, 14.8f)
            lineTo(4.0f, 20.5f)
            lineTo(6.4f, 20.5f)
            lineTo(6.4f, 15.8f)
            lineTo(8.2f, 15.8f)
            lineTo(8.2f, 20.5f)
            lineTo(10.4f, 20.5f)
            lineTo(10.4f, 15.8f)
            lineTo(14.2f, 15.8f)
            lineTo(14.2f, 20.5f)
            lineTo(16.4f, 20.5f)
            lineTo(16.4f, 15.8f)
            lineTo(18.0f, 15.8f)
            lineTo(18.0f, 20.5f)
            lineTo(20.0f, 20.5f)
            lineTo(20.0f, 11.4f)
            lineTo(22.0f, 10.4f)
            lineTo(21.4f, 7.4f)
            close()
        }
    }

    /** Monkey / Gorilla / Chimpanzee / Lemur — unmistakable round-eared primate face */
    val monkeyIcon: ImageVector by lazy {
        buildFilledIcon("monkey") {
            // Left ear
            moveTo(4.6f, 8.8f)
            arcTo(2.6f, 2.6f, 0f, true, false, 4.6f, 14.0f)
            arcTo(2.6f, 2.6f, 0f, true, false, 4.6f, 8.8f)
            close()
            // Right ear
            moveTo(19.4f, 8.8f)
            arcTo(2.6f, 2.6f, 0f, true, false, 19.4f, 14.0f)
            arcTo(2.6f, 2.6f, 0f, true, false, 19.4f, 8.8f)
            close()
            // Main primate head + muzzle
            moveTo(12.0f, 4.2f)
            curveTo(8.0f, 4.2f, 5.2f, 7.4f, 5.2f, 11.4f)
            curveTo(5.2f, 16.0f, 8.0f, 19.8f, 12.0f, 19.8f)
            curveTo(16.0f, 19.8f, 18.8f, 16.0f, 18.8f, 11.4f)
            curveTo(18.8f, 7.4f, 16.0f, 4.2f, 12.0f, 4.2f)
            close()
            // Eyes cutout
            moveTo(9.4f, 9.2f)
            arcTo(1.1f, 1.1f, 0f, true, false, 9.4f, 11.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 9.4f, 9.2f)
            close()
            moveTo(14.6f, 9.2f)
            arcTo(1.1f, 1.1f, 0f, true, false, 14.6f, 11.4f)
            arcTo(1.1f, 1.1f, 0f, true, false, 14.6f, 9.2f)
            close()
            // Smile cutout
            moveTo(9.0f, 14.6f)
            curveTo(10.0f, 16.2f, 14.0f, 16.2f, 15.0f, 14.6f)
            curveTo(13.8f, 15.4f, 10.2f, 15.4f, 9.0f, 14.6f)
            close()
        }
    }

    /** Rabbit / Squirrel / Mouse / Sugar Glider / Kangaroo — long-eared small mammal */
    val rabbitIcon: ImageVector by lazy {
        buildFilledIcon("rabbit") {
            // Upright long rabbit ears + cute crouched body + cotton tail
            moveTo(13.8f, 2.2f)
            curveTo(12.6f, 2.2f, 12.2f, 4.6f, 12.8f, 7.6f)
            curveTo(11.8f, 6.2f, 10.6f, 3.0f, 9.4f, 3.4f)
            curveTo(8.2f, 3.8f, 9.2f, 7.4f, 10.8f, 9.4f)
            curveTo(7.4f, 10.2f, 5.2f, 12.8f, 5.2f, 15.8f)
            curveTo(3.6f, 15.6f, 2.6f, 16.6f, 2.8f, 18.0f)
            curveTo(3.0f, 19.2f, 4.4f, 19.6f, 5.6f, 19.2f)
            lineTo(6.4f, 20.6f)
            lineTo(17.8f, 20.6f)
            lineTo(17.8f, 18.6f)
            lineTo(15.6f, 18.6f)
            lineTo(16.2f, 15.2f)
            curveTo(18.0f, 14.6f, 19.8f, 13.4f, 20.0f, 11.4f)
            curveTo(20.2f, 9.6f, 18.6f, 8.2f, 16.4f, 8.0f)
            curveTo(16.6f, 4.6f, 15.2f, 2.2f, 13.8f, 2.2f)
            close()
            // Eye cutout
            moveTo(16.8f, 10.0f)
            arcTo(0.8f, 0.8f, 0f, true, false, 16.8f, 11.6f)
            arcTo(0.8f, 0.8f, 0f, true, false, 16.8f, 10.0f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // REPTILES & AMPHIBIANS
    // ------------------------------------------------------------------------

    /** Snake / King Cobra / Python — coiled S-body with raised cobra hood */
    val snakeIcon: ImageVector by lazy {
        buildLayeredIcon("snake") {
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.6f,
                strokeLineCap = StrokeCap.Round,
                strokeLineJoin = StrokeJoin.Round
            ) {
                moveTo(17.5f, 5.8f)
                curveTo(14.0f, 4.0f, 10.5f, 6.8f, 12.2f, 10.2f)
                curveTo(14.0f, 13.6f, 6.2f, 12.2f, 6.0f, 16.2f)
                curveTo(5.8f, 19.4f, 11.0f, 20.4f, 17.8f, 19.6f)
            }
            path(fill = SolidColor(Color.Black)) {
                // Raised cobra head
                moveTo(19.0f, 4.4f)
                curveTo(17.2f, 3.8f, 15.6f, 4.6f, 15.4f, 6.2f)
                curveTo(15.2f, 7.6f, 16.8f, 8.4f, 18.8f, 7.8f)
                lineTo(20.8f, 6.6f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 1.2f,
                strokeLineCap = StrokeCap.Round
            ) {
                // Forked tongue
                moveTo(20.4f, 6.4f)
                lineTo(22.4f, 5.6f)
                moveTo(21.4f, 6.0f)
                lineTo(22.4f, 7.2f)
            }
        }
    }

    /** Turtle (Kachhua) — domed shell, head, four stubby legs */
    val turtleIcon: ImageVector by lazy {
        buildFilledIcon("turtle") {
            moveTo(11.0f, 6.4f)
            curveTo(6.4f, 6.4f, 3.2f, 9.8f, 3.2f, 14.2f)
            lineTo(18.4f, 14.2f)
            curveTo(18.4f, 9.8f, 15.4f, 6.4f, 11.0f, 6.4f)
            close()
            moveTo(19.2f, 10.6f)
            curveTo(18.4f, 10.6f, 17.8f, 11.6f, 18.0f, 13.6f)
            lineTo(20.8f, 13.6f)
            curveTo(22.0f, 13.6f, 22.4f, 12.2f, 21.6f, 11.2f)
            curveTo(21.0f, 10.6f, 20.0f, 10.6f, 19.2f, 10.6f)
            close()
            moveTo(2.0f, 15.4f)
            lineTo(19.4f, 15.4f)
            lineTo(19.4f, 17.0f)
            lineTo(17.2f, 17.0f)
            lineTo(17.2f, 19.6f)
            lineTo(14.4f, 19.6f)
            lineTo(14.4f, 17.0f)
            lineTo(8.2f, 17.0f)
            lineTo(8.2f, 19.6f)
            lineTo(5.4f, 19.6f)
            lineTo(5.4f, 17.0f)
            lineTo(2.0f, 17.0f)
            close()
        }
    }

    /** Crocodile / Gharial / Lizard / Chameleon / Komodo Dragon — long jawed reptile with tail */
    val lizardCrocIcon: ImageVector by lazy {
        buildFilledIcon("lizard_croc") {
            // Long toothy snout + ridged back + sweeping tail + short splayed legs
            moveTo(22.0f, 11.2f)
            lineTo(16.6f, 10.2f)
            curveTo(15.6f, 8.8f, 14.0f, 8.6f, 12.8f, 9.6f)
            lineTo(11.4f, 8.8f)
            lineTo(10.0f, 9.8f)
            lineTo(8.6f, 9.0f)
            lineTo(7.2f, 10.4f)
            curveTo(5.0f, 11.0f, 3.2f, 12.4f, 2.0f, 14.6f)
            lineTo(6.4f, 14.8f)
            lineTo(6.0f, 17.8f)
            lineTo(8.2f, 17.8f)
            lineTo(8.8f, 15.2f)
            lineTo(13.6f, 15.2f)
            lineTo(13.2f, 17.8f)
            lineTo(15.4f, 17.8f)
            lineTo(16.0f, 14.8f)
            lineTo(21.6f, 14.2f)
            lineTo(21.6f, 13.0f)
            lineTo(17.4f, 13.0f)
            lineTo(22.0f, 12.2f)
            close()
            // Eye cutout
            moveTo(15.0f, 10.4f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.0f, 11.9f)
            arcTo(0.75f, 0.75f, 0f, true, false, 15.0f, 10.4f)
            close()
        }
    }

    /** Frog (Mendhak / Flying Frog) — wide bulging eyes + crouched webbed legs */
    val frogIcon: ImageVector by lazy {
        buildFilledIcon("frog") {
            // Bulging eyes on top + wide smiling head + seated frog body + splayed hind legs
            moveTo(8.2f, 5.2f)
            arcTo(2.4f, 2.4f, 0f, true, false, 8.2f, 10.0f)
            arcTo(2.4f, 2.4f, 0f, true, false, 8.2f, 5.2f)
            close()
            moveTo(15.8f, 5.2f)
            arcTo(2.4f, 2.4f, 0f, true, false, 15.8f, 10.0f)
            arcTo(2.4f, 2.4f, 0f, true, false, 15.8f, 5.2f)
            close()
            moveTo(12.0f, 7.6f)
            curveTo(7.4f, 7.6f, 4.4f, 10.4f, 4.4f, 14.2f)
            lineTo(2.4f, 17.2f)
            lineTo(4.0f, 19.4f)
            lineTo(7.4f, 18.0f)
            lineTo(8.6f, 19.6f)
            lineTo(15.4f, 19.6f)
            lineTo(16.6f, 18.0f)
            lineTo(20.0f, 19.4f)
            lineTo(21.6f, 17.2f)
            lineTo(19.6f, 14.2f)
            curveTo(19.6f, 10.4f, 16.6f, 7.6f, 12.0f, 7.6f)
            close()
            // Pupils cutout
            moveTo(8.2f, 6.8f)
            arcTo(0.85f, 0.85f, 0f, true, false, 8.2f, 8.5f)
            arcTo(0.85f, 0.85f, 0f, true, false, 8.2f, 6.8f)
            close()
            moveTo(15.8f, 6.8f)
            arcTo(0.85f, 0.85f, 0f, true, false, 15.8f, 8.5f)
            arcTo(0.85f, 0.85f, 0f, true, false, 15.8f, 6.8f)
            close()
            // Wide smile cutout
            moveTo(8.0f, 12.6f)
            curveTo(9.8f, 14.2f, 14.2f, 14.2f, 16.0f, 12.6f)
            curveTo(14.2f, 13.4f, 9.8f, 13.4f, 8.0f, 12.6f)
            close()
        }
    }

    // ------------------------------------------------------------------------
    // AQUATIC CREATURES
    // ------------------------------------------------------------------------

    /** Fish (Rohu / Hilsa / Flying Fish / Sea Horse) */
    val fishIcon: ImageVector by lazy {
        buildFilledIcon("fish") {
            moveTo(21.6f, 12.0f)
            curveTo(19.2f, 8.2f, 15.2f, 6.4f, 11.0f, 6.8f)
            curveTo(9.0f, 7.0f, 7.2f, 8.2f, 6.0f, 10.0f)
            lineTo(2.2f, 7.2f)
            lineTo(3.4f, 12.0f)
            lineTo(2.2f, 16.8f)
            lineTo(6.0f, 14.0f)
            curveTo(7.2f, 15.8f, 9.0f, 17.0f, 11.0f, 17.2f)
            curveTo(15.2f, 17.6f, 19.2f, 15.8f, 21.6f, 12.0f)
            close()
            moveTo(17.0f, 10.4f)
            arcTo(1.0f, 1.0f, 0f, true, false, 17.0f, 12.4f)
            arcTo(1.0f, 1.0f, 0f, true, false, 17.0f, 10.4f)
            close()
        }
    }

    /** Whale / Dolphin — arched marine mammal with tail fluke and water spout */
    val whaleIcon: ImageVector by lazy {
        buildFilledIcon("whale") {
            // Water spout jets
            moveTo(14.4f, 3.2f)
            curveTo(13.2f, 3.2f, 12.6f, 4.2f, 13.0f, 5.8f)
            lineTo(14.2f, 5.8f)
            curveTo(14.2f, 4.6f, 14.8f, 4.2f, 15.4f, 4.6f)
            close()
            moveTo(16.0f, 3.2f)
            curveTo(17.2f, 3.2f, 17.8f, 4.2f, 17.4f, 5.8f)
            lineTo(16.2f, 5.8f)
            curveTo(16.2f, 4.6f, 15.6f, 4.2f, 15.0f, 4.6f)
            close()
            // Whale body & raised forked fluke tail
            moveTo(15.2f, 6.8f)
            curveTo(11.4f, 6.8f, 8.6f, 9.4f, 7.6f, 13.0f)
            lineTo(5.6f, 12.8f)
            lineTo(4.2f, 9.4f)
            lineTo(2.0f, 10.4f)
            lineTo(3.6f, 14.2f)
            lineTo(2.0f, 16.6f)
            lineTo(4.6f, 17.0f)
            lineTo(6.6f, 15.4f)
            curveTo(8.0f, 18.0f, 10.8f, 19.4f, 14.8f, 19.4f)
            curveTo(19.2f, 19.4f, 21.8f, 16.8f, 21.8f, 13.2f)
            curveTo(21.8f, 9.4f, 19.0f, 6.8f, 15.2f, 6.8f)
            close()
            // Eye cutout
            moveTo(18.0f, 11.4f)
            arcTo(0.85f, 0.85f, 0f, true, false, 18.0f, 13.1f)
            arcTo(0.85f, 0.85f, 0f, true, false, 18.0f, 11.4f)
            close()
        }
    }

    /** Great White Shark — unmistakable high dorsal fin + sharp crescent tail */
    val sharkIcon: ImageVector by lazy {
        buildFilledIcon("shark") {
            moveTo(22.0f, 12.8f)
            curveTo(19.8f, 10.0f, 16.8f, 9.0f, 14.4f, 9.0f)
            lineTo(12.2f, 4.2f)
            curveTo(10.6f, 5.6f, 9.8f, 7.4f, 9.8f, 9.4f)
            curveTo(8.2f, 9.8f, 6.8f, 10.6f, 5.8f, 11.4f)
            lineTo(2.4f, 7.4f)
            lineTo(3.8f, 12.6f)
            lineTo(2.2f, 17.4f)
            lineTo(6.2f, 14.2f)
            curveTo(8.2f, 15.6f, 10.4f, 16.0f, 12.2f, 16.0f)
            lineTo(13.8f, 19.2f)
            lineTo(15.2f, 15.6f)
            curveTo(17.8f, 15.4f, 20.2f, 14.4f, 22.0f, 12.8f)
            close()
            moveTo(18.2f, 11.2f)
            arcTo(0.75f, 0.75f, 0f, true, false, 18.2f, 12.7f)
            arcTo(0.75f, 0.75f, 0f, true, false, 18.2f, 11.2f)
            close()
        }
    }

    /** Octopus — bulbous dome head with wavy outstretched tentacles */
    val octopusIcon: ImageVector by lazy {
        buildLayeredIcon("octopus") {
            path(
                fill = SolidColor(Color.Black),
                pathFillType = PathFillType.EvenOdd
            ) {
                moveTo(12.0f, 3.0f)
                curveTo(8.0f, 3.0f, 5.6f, 5.8f, 5.6f, 9.6f)
                curveTo(5.6f, 12.2f, 7.2f, 13.8f, 9.4f, 14.4f)
                lineTo(14.6f, 14.4f)
                curveTo(16.8f, 13.8f, 18.4f, 12.2f, 18.4f, 9.6f)
                curveTo(18.4f, 5.8f, 16.0f, 3.0f, 12.0f, 3.0f)
                close()
                // Eyes cutout
                moveTo(9.6f, 8.8f)
                arcTo(1.1f, 1.1f, 0f, true, false, 9.6f, 11.0f)
                arcTo(1.1f, 1.1f, 0f, true, false, 9.6f, 8.8f)
                close()
                moveTo(14.4f, 8.8f)
                arcTo(1.1f, 1.1f, 0f, true, false, 14.4f, 11.0f)
                arcTo(1.1f, 1.1f, 0f, true, false, 14.4f, 8.8f)
                close()
            }
            path(
                stroke = SolidColor(Color.Black),
                strokeLineWidth = 2.0f,
                strokeLineCap = StrokeCap.Round
            ) {
                // 6 curling tentacles
                moveTo(8.2f, 13.6f)
                quadTo(5.2f, 14.8f, 3.4f, 17.8f)
                moveTo(9.8f, 14.0f)
                quadTo(8.4f, 17.2f, 6.4f, 20.6f)
                moveTo(11.2f, 14.2f)
                quadTo(11.0f, 17.8f, 10.2f, 21.0f)
                moveTo(12.8f, 14.2f)
                quadTo(13.0f, 17.8f, 13.8f, 21.0f)
                moveTo(14.2f, 14.0f)
                quadTo(15.6f, 17.2f, 17.6f, 20.6f)
                moveTo(15.8f, 13.6f)
                quadTo(18.8f, 14.8f, 20.6f, 17.8f)
            }
        }
    }
}
