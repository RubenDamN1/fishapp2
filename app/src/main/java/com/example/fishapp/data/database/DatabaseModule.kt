package com.example.fishapp.data.database


import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import javax.inject.Singleton
import android.content.Context
import com.example.fishapp.data.database.FishAppDb
import com.example.fishapp.data.database.EspecieDao
import com.example.fishapp.data.repository.DiaFallidoRepository
import com.example.fishapp.data.repository.CapturaRepository
import com.example.fishapp.data.repository.EspecieRepository
import com.example.fishapp.data.repository.SitioRepository
import dagger.hilt.android.qualifiers.ApplicationContext

@Module
@InstallIn(SingletonComponent::class)
object DatabaseModule {

    @Provides
    @Singleton
    fun provideDatabase(@ApplicationContext context: Context): FishAppDb {
        return FishAppDb.getDatabase(context)
    }

    @Provides
    fun provideEspecieDao(database: FishAppDb): EspecieDao {
        return database.especieDao()
    }

    @Provides
    fun provideEspecieRepository(dao: EspecieDao): EspecieRepository {
        return EspecieRepository(dao)
    }

    @Provides
    fun provideCapturaDao(database: FishAppDb): CapturaDao{
        return database.capturaDao()
    }
    @Provides
    fun provideCapturaRepository(dao: CapturaDao): CapturaRepository{
        return CapturaRepository(dao)
    }

    @Provides
    fun provideSitioDao(database: FishAppDb): SitioDao = database.sitioDao()

    @Provides
    fun provideSitioRepository(dao: SitioDao): SitioRepository {
        return SitioRepository(dao)
    }

    @Provides
    @Singleton
    fun provideDiaFallidoDao(appDatabase: FishAppDb): DiaFallidoDao =
        appDatabase.diaFallidoDao()

    @Provides
    @Singleton
    fun provideDiaFallidoRepository(diaFallidoDao: DiaFallidoDao): DiaFallidoRepository =
        DiaFallidoRepository(diaFallidoDao)
}