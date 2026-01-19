package com.hocok.subscriptionmanager.core

import android.content.Context
import com.hocok.subscriptionmanager.data.DbRepositoryImp
import com.hocok.subscriptionmanager.data.SubscriptionDao
import com.hocok.subscriptionmanager.data.SubscriptionDb
import com.hocok.subscriptionmanager.domain.repository.DbRepository
import com.hocok.subscriptionmanager.domain.usecase.CreateStateDataValidation
import com.hocok.subscriptionmanager.domain.usecase.DeleteSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.GetAllSubscription
import com.hocok.subscriptionmanager.domain.usecase.GetMonthlyAmount
import com.hocok.subscriptionmanager.domain.usecase.GetSubscriptionById
import com.hocok.subscriptionmanager.domain.usecase.GetUpcomingSubscription
import com.hocok.subscriptionmanager.domain.usecase.SaveSubscriptions
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.android.qualifiers.ApplicationContext
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
class DependencyModule {

    @Provides
    @Singleton
    fun provideDb(
        @ApplicationContext context: Context
    ): SubscriptionDb {
        return SubscriptionDb.getInstance(context)
    }

    @Provides
    fun provideDao(
        db: SubscriptionDb
    ): SubscriptionDao{
        return db.getDao()
    }

    @Provides
    @Singleton
    fun provideRepository(
        dao: SubscriptionDao
    ): DbRepository{
        return DbRepositoryImp(dao)
    }

    @Provides
    @Singleton
    fun provideCreateSubscriptionUseCase(
        repository: DbRepository
    ): SaveSubscriptions {
        return SaveSubscriptions(repository)
    }

    @Provides
    @Singleton
    fun provideGetAllSubscriptionUseCase(
        repository: DbRepository
    ): GetAllSubscription{
        return GetAllSubscription(repository)
    }

    @Provides
    @Singleton
    fun provideGetUpcomingSubscriptionUseCase(
        repository: DbRepository
    ): GetUpcomingSubscription{
        return GetUpcomingSubscription(repository)
    }

    @Provides
    @Singleton
    fun provideGetMonthlyAmountUseCase(
        repository: DbRepository
    ): GetMonthlyAmount{
        return GetMonthlyAmount(repository)
    }

    @Provides
    @Singleton
    fun provideGetSubscriptionByIdUseCase(
        repository: DbRepository
    ): GetSubscriptionById {
        return GetSubscriptionById(repository)
    }

    @Provides
    @Singleton
    fun provideDeleteSubscriptionByIdUseCase(
        repository: DbRepository
    ): DeleteSubscriptionById {
        return DeleteSubscriptionById(repository)
    }

    @Provides
    @Singleton
    fun provideCreateStateDataValidationUseCase(): CreateStateDataValidation {
        return CreateStateDataValidation()
    }
}
