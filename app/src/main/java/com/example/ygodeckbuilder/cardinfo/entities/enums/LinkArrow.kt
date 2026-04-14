package com.example.ygodeckbuilder.cardinfo.entities.enums

enum class LinkArrow(val value: String) {
    TOP_LEFT("Top-Left"),
    TOP("Top"),
    TOP_RIGHT("Top-Right"),
    LEFT("Left"),
    RIGHT("Right"),
    BOTTOM_LEFT("Bottom-Left"),
    BOTTOM("Bottom"),
    BOTTOM_RIGHT("Bottom-Right");
}

fun String.toLinkArrow(): LinkArrow? = LinkArrow.entries.find {
    it.value.lowercase() == this.lowercase()
}