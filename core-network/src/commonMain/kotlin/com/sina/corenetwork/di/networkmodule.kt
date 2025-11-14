package com.sina.corenetwork.di

import com.sina.corenetwork.api.ApiService
import com.sina.corenetwork.client.KtorClient
import org.koin.dsl.module

fun getCoreNetworkModule() = module{
    single { ApiService(httpClient = KtorClient.getInstance()) }
}