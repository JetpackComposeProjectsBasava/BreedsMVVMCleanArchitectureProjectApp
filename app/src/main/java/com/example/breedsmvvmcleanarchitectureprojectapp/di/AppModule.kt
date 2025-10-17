package com.example.breedsmvvmcleanarchitectureprojectapp.di

import com.example.breedsmvvmcleanarchitectureprojectapp.data.remote.MessageRemoteDataSource
import com.example.breedsmvvmcleanarchitectureprojectapp.data.remote.RetrofitAPI
import com.example.breedsmvvmcleanarchitectureprojectapp.data.remote.RetrofitHelper
import com.example.breedsmvvmcleanarchitectureprojectapp.data.repository.MessageRepositoryImpl
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.repository.MessageRepository
import com.example.breedsmvvmcleanarchitectureprojectapp.domain.usecase.GetBreedsUseCase
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {
    /** DOMAIN LAYER */
    @Provides
    @Singleton
    fun provideGetBreedsUseCase(messageRepository: MessageRepository) = GetBreedsUseCase(messageRepository)
    // From -> class GetBreedsUseCase(private val messageRepository: MessageRepository)

    /** DATA LAYER */
    @Provides
    @Singleton
    fun provideMessageRemoteDataSource(retrofitAPI: RetrofitAPI) = MessageRemoteDataSource(retrofitAPI)
    // From -> class MessageRemoteDataSource(private val retrofitAPI: RetrofitAPI)

    @Provides
    @Singleton
    fun provideRetrofitApi(): RetrofitAPI = RetrofitHelper.getInstance().create(RetrofitAPI::class.java)

    @Provides
    @Singleton
    fun provideMessageRepository(messageRemoteDataSource: MessageRemoteDataSource): MessageRepository = MessageRepositoryImpl(messageRemoteDataSource)
    // From -> class MessageRepositoryImpl(private val messageRemoteDataSource: MessageRemoteDataSource) : MessageRepository
}