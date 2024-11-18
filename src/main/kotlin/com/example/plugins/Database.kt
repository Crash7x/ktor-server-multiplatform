package com.example.plugins

import org.jetbrains.exposed.sql.Database
import com.example.common.DRIVER_DATABASE
import com.example.common.PASSWORD_DATABASE
import com.example.common.URL_DATABASE
import com.example.common.USER_DATABASE

fun configureDatabase() {
    Database.connect(URL_DATABASE, DRIVER_DATABASE, USER_DATABASE, PASSWORD_DATABASE)
}
