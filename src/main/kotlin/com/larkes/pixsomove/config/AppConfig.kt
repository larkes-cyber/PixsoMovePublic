package com.larkes.pixsomove.config

object AppConfig {
    lateinit var llmName: String
    lateinit var llmBaseUrl: String
    lateinit var clientSecret: String

    var gigaChatEnabled: Boolean = false
    lateinit var gigaChatAuthScope: String
    lateinit var gigachatAuthBaseUrl: String
}