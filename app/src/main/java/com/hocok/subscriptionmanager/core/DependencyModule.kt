package com.hocok.subscriptionmanager.core

import android.content.Context
import android.content.SharedPreferences
import androidx.datastore.core.DataStore
import androidx.datastore.preferences.core.PreferenceDataStoreFactory
import androidx.datastore.preferences.core.Preferences
import androidx.datastore.preferences.preferencesDataStoreFile
import com.hocok.subscriptionmanager.data.datastore.DataStoreRepositoryImp
import com.hocok.subscriptionmanager.data.db.dbRepositoryImp
import com.hocok.subscriptionmanager.data.db.SubscriptionDao
import com.hocok.subscriptionmanager.data.db.SubscriptionDb
import com.hocok.subscriptionmanager.domain.repository.DataStoreRepository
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
        return dbRepositoryImp(dao)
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


    @Provides
    @Singleton
    fun provideDataStore(
        @ApplicationContext context: Context
    ): DataStore<Preferences> {
        return PreferenceDataStoreFactory.create(
            produceFile = {
                context.preferencesDataStoreFile(DATA_STORE_NAME)
            }
        )
    }

    @Provides
    @Singleton
    fun provideDataStoreRepository(
        dataStore: DataStore<Preferences>
    ): DataStoreRepository {
        return DataStoreRepositoryImp(dataStore)
    }

    @Provides
    @Singleton
    fun provideSharedPreferences(
        @ApplicationContext context: Context
    ): SharedPreferences {
        return context.getSharedPreferences(SHARED_PREFERENCES_NAME, Context.MODE_PRIVATE)
    }
}
