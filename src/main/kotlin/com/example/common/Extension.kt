package com.example.common

fun Throwable.toMessage() =
    hashMapOf("message" to this.localizedMessage)