package com.example

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.rounded.Agriculture
import androidx.compose.material.icons.rounded.Alarm
import androidx.compose.material.icons.rounded.AutoAwesome
import androidx.compose.material.icons.rounded.Backpack
import androidx.compose.material.icons.rounded.Bed
import androidx.compose.material.icons.rounded.Blender
import androidx.compose.material.icons.rounded.BubbleChart
import androidx.compose.material.icons.rounded.BugReport
import androidx.compose.material.icons.rounded.Cake
import androidx.compose.material.icons.rounded.Casino
import androidx.compose.material.icons.rounded.Celebration
import androidx.compose.material.icons.rounded.CleaningServices
import androidx.compose.material.icons.rounded.Cloud
import androidx.compose.material.icons.rounded.ContentCut
import androidx.compose.material.icons.rounded.DinnerDining
import androidx.compose.material.icons.rounded.DirectionsBus
import androidx.compose.material.icons.rounded.Eco
import androidx.compose.material.icons.rounded.Fastfood
import androidx.compose.material.icons.rounded.FireTruck
import androidx.compose.material.icons.rounded.FlashlightOn
import androidx.compose.material.icons.rounded.Hardware
import androidx.compose.material.icons.rounded.Icecream
import androidx.compose.material.icons.rounded.Iron
import androidx.compose.material.icons.rounded.Kitchen
import androidx.compose.material.icons.rounded.LocalBar
import androidx.compose.material.icons.rounded.LocalCafe
import androidx.compose.material.icons.rounded.LocalFlorist
import androidx.compose.material.icons.rounded.LocalLaundryService
import androidx.compose.material.icons.rounded.LocalShipping
import androidx.compose.material.icons.rounded.LocalTaxi
import androidx.compose.material.icons.rounded.Lock
import androidx.compose.material.icons.rounded.MenuBook
import androidx.compose.material.icons.rounded.Paragliding
import androidx.compose.material.icons.rounded.Pets
import androidx.compose.material.icons.rounded.Piano
import androidx.compose.material.icons.rounded.SatelliteAlt
import androidx.compose.material.icons.rounded.Skateboarding
import androidx.compose.material.icons.rounded.Smartphone
import androidx.compose.material.icons.rounded.Spa
import androidx.compose.material.icons.rounded.SportsBasketball
import androidx.compose.material.icons.rounded.SportsHockey
import androidx.compose.material.icons.rounded.SportsMma
import androidx.compose.material.icons.rounded.SportsSoccer
import androidx.compose.material.icons.rounded.SportsTennis
import androidx.compose.material.icons.rounded.Star
import androidx.compose.material.icons.rounded.Straighten
import androidx.compose.material.icons.rounded.TableRestaurant
import androidx.compose.material.icons.rounded.TempleHindu
import androidx.compose.material.icons.rounded.Toys
import androidx.compose.material.icons.rounded.Tram
import androidx.compose.material.icons.rounded.Tv
import androidx.compose.material.icons.rounded.TwoWheeler
import androidx.compose.material.icons.rounded.Umbrella
import androidx.compose.material.icons.rounded.Weekend
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.vector.ImageVector
import com.example.ui.theme.CategoryAnimalTint
import com.example.ui.theme.CategoryAquaticTint
import com.example.ui.theme.CategoryBirdTint
import com.example.ui.theme.CategoryFoodTint
import com.example.ui.theme.CategoryHouseholdTint
import com.example.ui.theme.CategoryInsectTint
import com.example.ui.theme.CategoryLandmarkTint
import com.example.ui.theme.CategoryMusicTint
import com.example.ui.theme.CategoryMythTint
import com.example.ui.theme.CategoryNatureTint
import com.example.ui.theme.CategorySportTint
import com.example.ui.theme.CategoryToyTint
import com.example.ui.theme.CategoryTransportTint
import com.example.ui.theme.MutedSlateText

/**
 * Metadata option representing a selectable vector icon type in the Item Library editor.
 */
data class IconTypeOption(
    val key: String,
    val label: String
)

/**
 * Central registry mapping every Chidiya Udd item's [iconType] key to a crisp,
 * immediately recognizable 100% offline [ImageVector] icon.
 *
 * Combines bespoke Pan-India silhouettes ([CustomCreatureIcons], [CustomObjectIcons])
 * with Material Rounded symbols so every single item in the 600-item database
 * accurately resembles its real-world object or creature.
 */
object GameVectorIcons {

    const val ICON_TYPE_OTHERS = "others"
    const val CATEGORY_OTHER = "Other"

    /**
     * Quick-pick common category icons shown right at the top of the Add / Edit Item screen
     * so users can immediately choose a familiar broad icon (Utensil, Tool, Building, Vehicle, etc.)
     * or "Others" without scrolling through 100+ specific icons.
     */
    val commonCategoryIconOptions: List<IconTypeOption> = listOf(
        IconTypeOption(ICON_TYPE_OTHERS, "Others"),
        IconTypeOption("kitchen", "Utensil"),
        IconTypeOption("tool", "Tool"),
        IconTypeOption("building", "Building"),
        IconTypeOption("car", "Vehicle"),
        IconTypeOption("airplane", "Aircraft"),
        IconTypeOption("songbird", "Bird"),
        IconTypeOption("quadruped", "Animal"),
        IconTypeOption("food", "Food"),
        IconTypeOption("furniture", "Furniture"),
        IconTypeOption("sport", "Sport"),
        IconTypeOption("instrument", "Music"),
        IconTypeOption("tree", "Plant / Tree"),
        IconTypeOption("butterfly", "Insect"),
        IconTypeOption("fish", "Aquatic")
    )

    /**
     * Ordered list of all selectable icon types for validation and the Item Library editor.
     * "Others" always appears first so users can choose a neutral icon whenever unsure.
     */
    val allIconTypeOptions: List<IconTypeOption> = listOf(
        // Neutral Default
        IconTypeOption(ICON_TYPE_OTHERS, "Others"),

        // Birds
        IconTypeOption("songbird", "Songbird"),
        IconTypeOption("crow", "Crow"),
        IconTypeOption("pigeon", "Pigeon"),
        IconTypeOption("parrot", "Parrot"),
        IconTypeOption("eagle", "Eagle"),
        IconTypeOption("peacock", "Peacock"),
        IconTypeOption("crane_wader", "Crane / Flamingo"),
        IconTypeOption("owl", "Owl"),
        IconTypeOption("duck", "Duck"),
        IconTypeOption("penguin", "Penguin"),
        IconTypeOption("ostrich", "Ostrich"),

        // Insects & Bats
        IconTypeOption("butterfly", "Butterfly"),
        IconTypeOption("bee", "Bee"),
        IconTypeOption("dragonfly", "Dragonfly"),
        IconTypeOption("mosquito", "Mosquito / Fly"),
        IconTypeOption("beetle", "Beetle / Bug"),
        IconTypeOption("bat", "Bat"),

        // Air, Space & Flying Toys
        IconTypeOption("airplane", "Airplane"),
        IconTypeOption("paper_plane", "Paper Plane"),
        IconTypeOption("helicopter", "Helicopter"),
        IconTypeOption("rocket", "Rocket"),
        IconTypeOption("satellite", "Satellite"),
        IconTypeOption("drone", "Drone"),
        IconTypeOption("ufo", "UFO"),
        IconTypeOption("kite", "Kite"),
        IconTypeOption("parachute", "Parachute"),
        IconTypeOption("balloon", "Balloon"),
        IconTypeOption("firework", "Firework"),
        IconTypeOption("lantern", "Sky Lantern"),
        IconTypeOption("bubble", "Bubble"),
        IconTypeOption("seed_fluff", "Floating Seed"),

        // Flying Sports & Myth
        IconTypeOption("shuttlecock", "Shuttlecock"),
        IconTypeOption("frisbee", "Frisbee"),
        IconTypeOption("boomerang", "Boomerang"),
        IconTypeOption("superhero", "Superhero"),
        IconTypeOption("fairy", "Fairy / Magic"),
        IconTypeOption("dragon", "Dragon"),
        IconTypeOption("cloud_fly", "Cloud"),

        // Land Animals, Reptiles & Aquatic
        IconTypeOption("elephant", "Elephant"),
        IconTypeOption("big_cat", "Lion / Tiger"),
        IconTypeOption("pet_paw", "Dog / Cat / Bear"),
        IconTypeOption("horse", "Horse / Deer"),
        IconTypeOption("quadruped", "Cow / Farm"),
        IconTypeOption("monkey", "Monkey"),
        IconTypeOption("rabbit", "Rabbit / Small"),
        IconTypeOption("snake", "Snake"),
        IconTypeOption("turtle", "Turtle"),
        IconTypeOption("lizard_croc", "Croc / Lizard"),
        IconTypeOption("frog", "Frog"),
        IconTypeOption("fish", "Fish"),
        IconTypeOption("whale", "Whale / Dolphin"),
        IconTypeOption("shark", "Shark"),
        IconTypeOption("octopus", "Octopus"),
        IconTypeOption("starfish", "Starfish"),

        // Land & Water Transport
        IconTypeOption("car", "Car / Jeep"),
        IconTypeOption("taxi", "Taxi / Police"),
        IconTypeOption("motorcycle", "Bike / Scooty"),
        IconTypeOption("bus", "Bus"),
        IconTypeOption("truck", "Truck"),
        IconTypeOption("fire_truck", "Fire Truck"),
        IconTypeOption("ambulance", "Ambulance"),
        IconTypeOption("tractor", "Tractor / JCB"),
        IconTypeOption("auto", "Auto / Cart"),
        IconTypeOption("train", "Train"),
        IconTypeOption("tram", "Tram"),
        IconTypeOption("ship", "Boat / Ship"),
        IconTypeOption("submarine", "Submarine"),
        IconTypeOption("bicycle", "Bicycle"),
        IconTypeOption("skateboard", "Skateboard"),

        // Pan-India Food & Drinks
        IconTypeOption("samosa", "Samosa / Snack"),
        IconTypeOption("food", "Curry / Bowl"),
        IconTypeOption("plate_meal", "Dosa / Meal"),
        IconTypeOption("street_snack", "Vada Pav"),
        IconTypeOption("sweet", "Mithai / Sweet"),
        IconTypeOption("ice_cream", "Kulfi / Dessert"),
        IconTypeOption("chai_cup", "Chai / Coffee"),
        IconTypeOption("cold_drink", "Lassi / Juice"),

        // Household, Appliances, Furniture & Tools
        IconTypeOption("kitchen", "Utensil"),
        IconTypeOption("matka", "Matka / Vessel"),
        IconTypeOption("gas_cylinder", "Gas Cylinder"),
        IconTypeOption("diya", "Diya Lamp"),
        IconTypeOption("slipper", "Chappal"),
        IconTypeOption("umbrella", "Umbrella"),
        IconTypeOption("fan", "Fan / Cooler"),
        IconTypeOption("fridge", "Fridge"),
        IconTypeOption("washing_machine", "Washer"),
        IconTypeOption("mixer", "Mixer Grinder"),
        IconTypeOption("iron", "Iron Press"),
        IconTypeOption("sofa", "Sofa"),
        IconTypeOption("bed", "Cot / Bed"),
        IconTypeOption("furniture", "Furniture"),
        IconTypeOption("table", "Table / Desk"),
        IconTypeOption("wardrobe", "Almirah"),
        IconTypeOption("bookshelf", "Bookshelf"),
        IconTypeOption("broom", "Broom"),
        IconTypeOption("clock", "Clock"),
        IconTypeOption("backpack", "School Bag"),
        IconTypeOption("smartphone", "Smartphone"),
        IconTypeOption("tv", "Television"),
        IconTypeOption("flashlight", "Torch"),
        IconTypeOption("lock", "Padlock"),
        IconTypeOption("scissors", "Scissors"),
        IconTypeOption("hammer", "Hammer"),
        IconTypeOption("tool", "Tool"),
        IconTypeOption("ruler", "Measuring Tape"),

        // Sports & Games
        IconTypeOption("sport", "Sport / Cricket"),
        IconTypeOption("hockey", "Hockey"),
        IconTypeOption("racket", "Racket / Paddle"),
        IconTypeOption("football", "Football"),
        IconTypeOption("basketball", "Basketball"),
        IconTypeOption("boxing", "Boxing"),
        IconTypeOption("board_game", "Board Game"),
        IconTypeOption("toy_spin", "Toy / Top"),

        // Indian Music
        IconTypeOption("instrument", "Music / Tabla"),
        IconTypeOption("sitar", "Sitar / Strings"),
        IconTypeOption("flute", "Flute / Wind"),
        IconTypeOption("harmonium", "Harmonium"),

        // Nature & Landmarks
        IconTypeOption("tree", "Tree"),
        IconTypeOption("palm_tree", "Palm Tree"),
        IconTypeOption("plant", "Plant / Leaf"),
        IconTypeOption("flower", "Flower"),
        IconTypeOption("building", "Building"),
        IconTypeOption("temple", "Temple"),
        IconTypeOption("tower", "Minar / Tower"),
        IconTypeOption("bridge", "Bridge")
    )

    /**
     * Remaining specific item icons displayed below [commonCategoryIconOptions] in the
     * Add / Edit Item picker so there are zero duplicate tiles.
     */
    val specificIconTypeOptions: List<IconTypeOption> by lazy {
        val commonKeys = commonCategoryIconOptions.map { it.key }.toSet()
        allIconTypeOptions.filterNot { commonKeys.contains(it.key) }
    }

    /**
     * Standard categories available when adding or editing items in the offline library.
     */
    val standardCategories: List<String> = listOf(
        CATEGORY_OTHER,
        "Bird",
        "Insect",
        "Transport",
        "Food",
        "Animal",
        "Aquatic",
        "Myth",
        "Toy",
        "Household",
        "Music",
        "Sport",
        "Nature",
        "Landmark"
    )

    /**
     * Returns the display label for an [iconType] key.
     */
    fun getLabelForIconType(iconType: String): String {
        val normalized = iconType.trim().lowercase()
        if (normalized == "reptile") return "Turtle"
        return allIconTypeOptions.firstOrNull { it.key == normalized }?.label ?: "Others"
    }

    /**
     * Returns the matching crisp [ImageVector] for an item's [iconType].
     * Preserves all legacy keys (e.g., "reptile", "quadruped", "food", "kitchen",
     * "furniture", "tool", "sport", "instrument", "building") so user-created items
     * always render cleanly, and defaults to [CustomObjectIcons.othersIcon].
     */
    fun getIconForType(iconType: String): ImageVector {
        return when (iconType.trim().lowercase()) {
            ICON_TYPE_OTHERS -> CustomObjectIcons.othersIcon

            // Birds
            "songbird" -> CustomCreatureIcons.songbirdIcon
            "crow" -> CustomCreatureIcons.crowIcon
            "pigeon" -> CustomCreatureIcons.pigeonIcon
            "parrot" -> CustomCreatureIcons.parrotIcon
            "eagle" -> CustomCreatureIcons.eagleIcon
            "peacock" -> CustomCreatureIcons.peacockIcon
            "crane_wader" -> CustomCreatureIcons.craneWaderIcon
            "owl" -> CustomCreatureIcons.owlIcon
            "duck" -> CustomCreatureIcons.duckIcon
            "penguin" -> CustomCreatureIcons.penguinIcon
            "ostrich" -> CustomCreatureIcons.ostrichIcon

            // Insects & Bats
            "butterfly" -> CustomCreatureIcons.butterflyIcon
            "bee" -> CustomCreatureIcons.beeIcon
            "dragonfly" -> CustomCreatureIcons.dragonflyIcon
            "mosquito" -> CustomCreatureIcons.mosquitoIcon
            "beetle" -> Icons.Rounded.BugReport
            "bat" -> CustomCreatureIcons.batIcon

            // Air, Space & Flying Toys
            "airplane" -> CustomObjectIcons.airplaneIcon
            "paper_plane" -> CustomObjectIcons.paperPlaneIcon
            "helicopter" -> CustomObjectIcons.helicopterIcon
            "rocket" -> CustomObjectIcons.rocketIcon
            "satellite" -> Icons.Rounded.SatelliteAlt
            "drone" -> CustomObjectIcons.droneIcon
            "ufo" -> CustomObjectIcons.ufoIcon
            "kite" -> CustomObjectIcons.kiteIcon
            "parachute" -> Icons.Rounded.Paragliding
            "balloon" -> CustomObjectIcons.balloonIcon
            "firework" -> Icons.Rounded.Celebration
            "lantern" -> CustomObjectIcons.lanternIcon
            "bubble" -> Icons.Rounded.BubbleChart
            "seed_fluff" -> Icons.Rounded.Spa

            // Flying Sports & Myth
            "shuttlecock" -> CustomObjectIcons.shuttlecockIcon
            "frisbee" -> CustomObjectIcons.frisbeeIcon
            "boomerang" -> CustomObjectIcons.boomerangIcon
            "superhero" -> CustomCreatureIcons.superheroIcon
            "fairy" -> Icons.Rounded.AutoAwesome
            "dragon" -> CustomCreatureIcons.dragonIcon
            "cloud_fly" -> Icons.Rounded.Cloud

            // Land Animals, Reptiles & Aquatic
            "elephant" -> CustomCreatureIcons.elephantIcon
            "big_cat" -> CustomCreatureIcons.bigCatIcon
            "pet_paw" -> Icons.Rounded.Pets
            "horse" -> CustomCreatureIcons.horseIcon
            "quadruped" -> CustomCreatureIcons.quadrupedIcon
            "monkey" -> CustomCreatureIcons.monkeyIcon
            "rabbit" -> CustomCreatureIcons.rabbitIcon
            "snake" -> CustomCreatureIcons.snakeIcon
            "turtle", "reptile" -> CustomCreatureIcons.turtleIcon
            "lizard_croc" -> CustomCreatureIcons.lizardCrocIcon
            "frog" -> CustomCreatureIcons.frogIcon
            "fish" -> CustomCreatureIcons.fishIcon
            "whale" -> CustomCreatureIcons.whaleIcon
            "shark" -> CustomCreatureIcons.sharkIcon
            "octopus" -> CustomCreatureIcons.octopusIcon
            "starfish" -> Icons.Rounded.Star

            // Land & Water Transport
            "car" -> CustomObjectIcons.carIcon
            "taxi" -> Icons.Rounded.LocalTaxi
            "motorcycle" -> Icons.Rounded.TwoWheeler
            "bus" -> Icons.Rounded.DirectionsBus
            "truck" -> Icons.Rounded.LocalShipping
            "fire_truck" -> Icons.Rounded.FireTruck
            "ambulance" -> CustomObjectIcons.ambulanceIcon
            "tractor" -> Icons.Rounded.Agriculture
            "auto" -> CustomObjectIcons.autoIcon
            "train" -> CustomObjectIcons.trainIcon
            "tram" -> Icons.Rounded.Tram
            "ship" -> CustomObjectIcons.shipIcon
            "submarine" -> CustomObjectIcons.submarineIcon
            "bicycle" -> CustomObjectIcons.bicycleIcon
            "skateboard" -> Icons.Rounded.Skateboarding

            // Pan-India Food & Drinks
            "samosa" -> CustomObjectIcons.samosaIcon
            "food" -> CustomObjectIcons.foodBowlIcon
            "plate_meal" -> Icons.Rounded.DinnerDining
            "street_snack" -> Icons.Rounded.Fastfood
            "sweet" -> Icons.Rounded.Cake
            "ice_cream" -> Icons.Rounded.Icecream
            "chai_cup" -> Icons.Rounded.LocalCafe
            "cold_drink" -> Icons.Rounded.LocalBar

            // Household, Appliances, Furniture & Tools
            "kitchen" -> CustomObjectIcons.kitchenPotIcon
            "matka" -> CustomObjectIcons.matkaIcon
            "gas_cylinder" -> CustomObjectIcons.gasCylinderIcon
            "diya" -> CustomObjectIcons.diyaIcon
            "slipper" -> CustomObjectIcons.slipperIcon
            "umbrella" -> Icons.Rounded.Umbrella
            "fan" -> CustomObjectIcons.fanIcon
            "fridge" -> Icons.Rounded.Kitchen
            "washing_machine" -> Icons.Rounded.LocalLaundryService
            "mixer" -> Icons.Rounded.Blender
            "iron" -> Icons.Rounded.Iron
            "sofa" -> Icons.Rounded.Weekend
            "bed" -> Icons.Rounded.Bed
            "furniture" -> CustomObjectIcons.furnitureChairIcon
            "table" -> Icons.Rounded.TableRestaurant
            "wardrobe" -> CustomObjectIcons.wardrobeIcon
            "bookshelf" -> Icons.Rounded.MenuBook
            "broom" -> Icons.Rounded.CleaningServices
            "clock" -> Icons.Rounded.Alarm
            "backpack" -> Icons.Rounded.Backpack
            "smartphone" -> Icons.Rounded.Smartphone
            "tv" -> Icons.Rounded.Tv
            "flashlight" -> Icons.Rounded.FlashlightOn
            "lock" -> Icons.Rounded.Lock
            "scissors" -> Icons.Rounded.ContentCut
            "hammer" -> Icons.Rounded.Hardware
            "tool" -> CustomObjectIcons.toolWrenchIcon
            "ruler" -> Icons.Rounded.Straighten

            // Sports & Games
            "sport" -> CustomObjectIcons.cricketSportIcon
            "hockey" -> Icons.Rounded.SportsHockey
            "racket" -> Icons.Rounded.SportsTennis
            "football" -> Icons.Rounded.SportsSoccer
            "basketball" -> Icons.Rounded.SportsBasketball
            "boxing" -> Icons.Rounded.SportsMma
            "board_game" -> Icons.Rounded.Casino
            "toy_spin" -> Icons.Rounded.Toys

            // Indian Music
            "instrument" -> CustomObjectIcons.tablaDrumIcon
            "sitar" -> CustomObjectIcons.sitarIcon
            "flute" -> CustomObjectIcons.fluteIcon
            "harmonium" -> Icons.Rounded.Piano

            // Nature & Landmarks
            "tree" -> CustomObjectIcons.treeIcon
            "palm_tree" -> CustomObjectIcons.palmTreeIcon
            "plant" -> Icons.Rounded.Eco
            "flower" -> Icons.Rounded.LocalFlorist
            "building" -> CustomObjectIcons.tajBuildingIcon
            "temple" -> Icons.Rounded.TempleHindu
            "tower" -> CustomObjectIcons.qutubTowerIcon
            "bridge" -> CustomObjectIcons.howrahBridgeIcon

            else -> CustomObjectIcons.othersIcon
        }
    }

    /**
     * Returns a subtle, distinct accent tint per item category so icons feel lively
     * without spoiling whether the item can fly.
     */
    fun getCategoryAccentColor(category: String): Color {
        return when (category.trim().lowercase()) {
            "bird" -> CategoryBirdTint
            "insect" -> CategoryInsectTint
            "transport" -> CategoryTransportTint
            "food" -> CategoryFoodTint
            "animal" -> CategoryAnimalTint
            "aquatic" -> CategoryAquaticTint
            "myth" -> CategoryMythTint
            "toy" -> CategoryToyTint
            "household" -> CategoryHouseholdTint
            "music" -> CategoryMusicTint
            "sport" -> CategorySportTint
            "nature" -> CategoryNatureTint
            "landmark" -> CategoryLandmarkTint
            "other", "others" -> MutedSlateText
            else -> MutedSlateText
        }
    }
}
