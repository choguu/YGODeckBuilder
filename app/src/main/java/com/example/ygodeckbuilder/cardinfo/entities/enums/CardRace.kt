package com.example.ygodeckbuilder.cardinfo.entities.enums

sealed interface CardRace {

    val value: String

    companion object {
        fun fromStringValue(value: String, type: CardType?): CardRace? {
            return when (type) {
                CardType.SPELL_CARD -> SpellCardRace.fromStringValue(value)

                CardType.TRAP_CARD -> TrapCardRace.fromStringValue(value)

                else -> MonsterCardRace.fromStringValue(value)
            }
        }
    }
}

enum class MonsterCardRace(override val value: String): CardRace {
    AQUA("Aqua"),
    BEAST("Beast"),
    BEAST_WARRIOR("Beast-Warrior"),
    CREATOR_GOD("Creator-God"),
    CYBERSE("Cyberse"),
    DINOSAUR("Dinosaur"),
    DIVINE_BEAST("Divine-Beast"),
    DRAGON("Dragon"),
    FAIRY("Fairy"),
    FIEND("Fiend"),
    FISH("Fish"),
    INSECT("Insect"),
    MACHINE("Machine"),
    PLANT("Plant"),
    PSYCHIC("Psychic"),
    PYRO("Pyro"),
    REPTILE("Reptile"),
    ROCK("Rock"),
    SEA_SERPENT("Sea Serpent"),
    SPELLCASTER("Spellcaster"),
    THUNDER("Thunder"),
    WARRIOR("Warrior"),
    WINGED_BEAST("Winged Beast"),
    WYRM("Wyrm"),
    ZOMBIE("Zombie");

    companion object {
        fun fromStringValue(value: String) = MonsterCardRace.entries.find {
            it.value.lowercase() == value.lowercase()
        }
    }
}

enum class SpellCardRace(override val value: String): CardRace {
    NORMAL("Normal"),
    FIELD("Field"),
    EQUIP("Equip"),
    CONTINUOUS("Continuous"),
    QUICK_PLAY("Quick-Play"),
    RITUAL("Ritual");

    companion object {
        fun fromStringValue(value: String) = SpellCardRace.entries.find {
            it.value.lowercase() == value.lowercase()
        }
    }
}


enum class TrapCardRace(override val value: String): CardRace {
    NORMAL("Normal"),
    CONTINUOUS("Continuous"),
    COUNTER("Counter");

    companion object {
        fun fromStringValue(value: String) = TrapCardRace.entries.find {
            it.value.lowercase() == value.lowercase()
        }
    }
}
