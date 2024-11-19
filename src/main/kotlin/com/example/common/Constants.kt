package com.example.common

const val secret = "aVerySecretKey"
const val issuer = "ktor.server.multiplatform.ru"
const val audience = "ktor.server.multiplatform.ru"
const val mRealm = "Access to 'ktor.server.multiplatform.ru"

const val URL_DATABASE = "jdbc:postgresql://localhost:5432/database"
const val DRIVER_DATABASE = "org.postgresql.Driver"
const val USER_DATABASE = "postgres"
const val PASSWORD_DATABASE = "761ihigoz"

const val ENDPOINT_SIGNUP = "/auth/signup"
const val ENDPOINT_LOGIN = "/auth/login"
const val ENDPOINT_CHARACTER = "/character/{id}"
const val ENDPOINT_ALL_CHARACTERS = "/character"

const val BASE_URL_RICK_AND_MORTY = "https://rickandmortyapi.com/api/"

val ERROR_USER_EXISTS: HashMap<String, String> = hashMapOf("message" to "User already exists.")
val ERROR_USER_NOT_EXISTS: HashMap<String, String> = hashMapOf("message" to "User doesn't exists.")
val ERROR_INVALID_CREDENTIALS: HashMap<String, String> = hashMapOf("message" to "Invalid credentials.")
val ERROR_MISSING_USERNAME: HashMap<String, String> = hashMapOf("message" to "Missing username.")
val ERROR_MISSING_EMAIL: HashMap<String, String> = hashMapOf("message" to "Missing email.")
val ERROR_MISSING_PASSWORD: HashMap<String, String> = hashMapOf("message" to "Missing password.")