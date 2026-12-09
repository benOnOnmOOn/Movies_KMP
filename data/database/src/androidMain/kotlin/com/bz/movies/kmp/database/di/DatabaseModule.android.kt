package com.bz.movies.kmp.database.di

import com.bz.movies.kmp.database.DriverFactory
import com.bz.movies.kmp.database.MoviesDB2
import com.bz.movies.kmp.database.MoviesDB2Queries
import com.bz.movies.kmp.database.createDatabase
import org.koin.android.ext.koin.androidApplication
import org.koin.core.module.Module
import org.koin.dsl.module

internal actual val databaseModule: Module =
    module {
        single<MoviesDB2> { createDatabase(DriverFactory(androidApplication())) }
        single<MoviesDB2Queries> { get<MoviesDB2>().moviesDB2Queries }
    }
