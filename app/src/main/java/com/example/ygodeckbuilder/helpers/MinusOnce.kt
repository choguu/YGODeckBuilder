package com.example.ygodeckbuilder.helpers


fun <T> Iterable<T>.minusOnce(other: Iterable<T>): List<T> {
    val result = this.toMutableList()
    for (item in other) {
        result.remove(item)
    }
    return result
}
