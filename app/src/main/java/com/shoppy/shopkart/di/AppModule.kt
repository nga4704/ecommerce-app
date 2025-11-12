package com.shoppy.shopkart.di

import com.google.firebase.firestore.FirebaseFirestore
import com.google.firebase.firestore.Query
import com.shoppy.shopkart.ShopKartUtils
import com.shoppy.shopkart.network.NotificationApi
import com.shoppy.shopkart.repository.*
import dagger.Module
import dagger.Provides
import dagger.hilt.InstallIn
import dagger.hilt.components.SingletonComponent
import retrofit2.Retrofit
import retrofit2.converter.gson.GsonConverterFactory
import javax.inject.Singleton

@Module
@InstallIn(SingletonComponent::class)
object AppModule {

    @Singleton
    @Provides
    fun providesFireRepositoryBrand(): FireRepository.FireRepositoryBrands {
        return FireRepository.FireRepositoryBrands(
            queryBrand = FirebaseFirestore.getInstance().collection("Brands")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositorySlider(): FireRepository.FireRepositorySliders {
        return FireRepository.FireRepositorySliders(
            querySlider = FirebaseFirestore.getInstance().collection("Sliders")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositoryBestSeller(): FireRepository.FireRepositoryBestSeller {
        return FireRepository.FireRepositoryBestSeller(
            queryProduct = FirebaseFirestore.getInstance().collection("Best Seller")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositorySkincare(): FireRepository.FireRepositorySkincare {
        return FireRepository.FireRepositorySkincare(
            queryProduct = FirebaseFirestore.getInstance().collection("Skincare")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositoryMakeup(): FireRepository.FireRepositoryMakeup {
        return FireRepository.FireRepositoryMakeup(
            queryProduct = FirebaseFirestore.getInstance().collection("Makeup")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositoryBodycare(): FireRepository.FireRepositoryBodycare {
        return FireRepository.FireRepositoryBodycare(
            queryProduct = FirebaseFirestore.getInstance().collection("Body Care")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositoryPerfume(): FireRepository.FireRepositoryPerfume {
        return FireRepository.FireRepositoryPerfume(
            queryProduct = FirebaseFirestore.getInstance().collection("Perfumes")
        )
    }

    @Singleton
    @Provides
    fun providesFireRepositoryHaircare(): FireRepository.FireRepositoryHaircare {
        return FireRepository.FireRepositoryHaircare(
            queryProduct = FirebaseFirestore.getInstance().collection("Haircare")
        )
    }

    @Singleton
    @Provides
    fun providesGetCartFromFireBase(): FireCartRepository {
        return FireCartRepository(
            queryCart = FirebaseFirestore.getInstance().collection("Cart")
                .orderBy("timestamp", Query.Direction.DESCENDING)
        )
    }

    @Singleton
    @Provides
    fun providesGetOrdersFromFirebase(): FireOrderRepository {
        return FireOrderRepository(
            queryOrder = FirebaseFirestore.getInstance().collection("Orders")
                .orderBy("timestamp", Query.Direction.DESCENDING)
        )
    }

    @Singleton
    @Provides
    fun providesGetSearchResultFromFirebase(): FireSearchRepository {
        return FireSearchRepository(
            querySearch = FirebaseFirestore.getInstance().collection("AllProducts")
        )
    }

    @Singleton
    @Provides
    fun providesGetOrderStatusFromFirebase(): FireOrderStatusRepository {
        return FireOrderStatusRepository(
            queryStatus = FirebaseFirestore.getInstance().collection("Orders")
        )
    }

//    @Singleton
//    @Provides
//    fun providesGetEmployeeAttendanceFromFB(): FireAttendanceRepository {
//        return FireAttendanceRepository(
//            queryAttendance = FirebaseFirestore.getInstance().collection("Attendance")
//        )
//    }

    // Notification API
    @Singleton
    @Provides
    fun providesPostNotification(): NotificationApi {
        return Retrofit.Builder()
            .baseUrl(ShopKartUtils.BASE_URL)
            .addConverterFactory(GsonConverterFactory.create())
            .build()
            .create(NotificationApi::class.java)
    }
}
