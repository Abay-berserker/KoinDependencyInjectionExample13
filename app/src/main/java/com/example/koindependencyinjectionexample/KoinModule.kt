package com.example.koindependencyinjectionexample

import org.koin.dsl.module

val appModule = module {
    single { UserService() }
}