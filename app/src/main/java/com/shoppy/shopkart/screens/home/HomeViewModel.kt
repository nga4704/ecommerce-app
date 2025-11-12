package com.shoppy.shopkart.screens.home

import androidx.compose.runtime.MutableState
import androidx.compose.runtime.mutableStateOf
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import androidx.navigation.NavHostController
import com.google.firebase.auth.FirebaseAuth
import com.google.firebase.firestore.FirebaseFirestore
import com.shoppy.shopkart.data.DataOrException
import com.shoppy.shopkart.models.MBrand
import com.shoppy.shopkart.models.MProducts
import com.shoppy.shopkart.models.MSliders
import com.shoppy.shopkart.navigation.BottomNavScreens
import com.shoppy.shopkart.repository.FireRepository
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.delay
import kotlinx.coroutines.launch
import javax.inject.Inject

@HiltViewModel
class HomeViewModel @Inject constructor(private val fireRepositorySlider: FireRepository.FireRepositorySliders,
                                        private val fireRepositoryBrand: FireRepository.FireRepositoryBrands,
                                        private val fireRepository: FireRepository.FireRepositoryBestSeller,
                                        private val fireRepository1: FireRepository.FireRepositorySkincare,
                                        private val fireRepository2: FireRepository.FireRepositoryMakeup,
                                        private val fireRepository3: FireRepository.FireRepositoryBodycare,
                                        private val fireRepository4: FireRepository.FireRepositoryPerfume,
                                        private val fireRepository5: FireRepository.FireRepositoryHaircare): ViewModel() {

    //data with wrapper DataOrException
    val fireDataBrand: MutableState<DataOrException<List<MBrand>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataSlider: MutableState<DataOrException<List<MSliders>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataBS: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataSC: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataMK: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataBC: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataPf: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))
    val fireDataHC: MutableState<DataOrException<List<MProducts>, Boolean, Exception>> = mutableStateOf(DataOrException(listOf(), true, Exception("")))

    //Pull to Refresh
    private val _isLoading = mutableStateOf(false)
    val isLoading = _isLoading

    private val mAuth = FirebaseAuth.getInstance()

    val currentUser = mAuth.currentUser!!.uid

    init {
        getBrandsFromFB()
        getSlidersFromFB()
        getBestSellerFromFB()
        getSkincareFromFB()
        getMakeupFromFB()
        getBodycareFromFB()
        getPerfumeFromFB()
        getHaircareFromFB()
        //delete()
    }

    fun getUserNameAndImage(profile_image: (String?) -> Unit,user: (String?) -> Unit) {

        val email = mAuth.currentUser?.email
        if (email!!.contains("employee.")){
            user("")
            profile_image("")
        }else{
            FirebaseFirestore.getInstance().collection("Users").document(email).get()
                .addOnSuccessListener { document ->
                    user(document.data?.getValue("name").toString())
                    profile_image(document.data?.getValue("profile_image").toString())
                }
        }

//        user(mAuth.currentUser?.displayName)
//        profile_image(mAuth.currentUser?.photoUrl.toString())

    }

//    fun getSliders(except: (String) -> Unit,sliders: (List<Any?>) -> Unit) {
//
//        sliders(listOf(
//        "https://cdn.pixabay.com/photo/2015/04/23/22/00/tree-736885__340.jpg",
//        "https://cdn.pixabay.com/photo/2015/04/23/22/00/tree-736885__340.jpg",
//        "https://cdn.pixabay.com/photo/2015/04/23/22/00/tree-736885__340.jpg",
//        "https://cdn.pixabay.com/photo/2015/04/23/22/00/tree-736885__340.jpg",
//        ))
//
//        viewModelScope.launch {
//
//            try {
//                FirebaseFirestore.getInstance().collection("Sliders").document("sliders").get()
//                    .addOnSuccessListener { document ->
//                        sliders(document.data!!.values.toList())
//
////                        Log.d("TAGGS", "getSliders: ${document.toObject(MSliders::class.java)}")
//                    }
//            }catch (ex: Exception){
//                except(ex.message.toString())
//            }
//        }
//    }

    //Getting Sliders From Firebase
    private fun getBrandsFromFB(){

        viewModelScope.launch {
            fireDataBrand.value.loading = true
            fireDataBrand.value = fireRepositoryBrand.getBrandsFromFB()

            if (!fireDataBrand.value.data.isNullOrEmpty()) fireDataBrand.value.loading = false

        }
//        Log.d("FIREDATA", "getRefrigeratorFromFB: ${fireDataRf.value.data?.toList()}")
    }

    private fun getSlidersFromFB(){

        viewModelScope.launch {
            fireDataSlider.value.loading = true
            fireDataSlider.value = fireRepositorySlider.getSlidersFromFB()

            if (!fireDataSlider.value.data.isNullOrEmpty()) fireDataSlider.value.loading = false

        }
//        Log.d("FIREDATA", "getRefrigeratorFromFB: ${fireDataRf.value.data?.toList()}")
    }

    //Getting Products from Firebase
    private fun getBestSellerFromFB(){

        viewModelScope.launch {
            fireDataBS.value.loading = true
            fireDataBS.value = fireRepository.getBestSellerFromFB()

            if (!fireDataBS.value.data.isNullOrEmpty()) fireDataBS.value.loading = false

        }
//        Log.d("FIREDATA", "getAllProductsFromFB: ${fireDataSC.value.data?.toList()}")
    }
    private fun getSkincareFromFB(){

        viewModelScope.launch {
            fireDataSC.value.loading = true
            fireDataSC.value = fireRepository1.getSkincareFromFB()

            if (!fireDataSC.value.data.isNullOrEmpty()) fireDataSC.value.loading = false

        }
//        Log.d("FIREDATA", "getAllProductsFromFB: ${fireDataSC.value.data?.toList()}")
    }
    private fun getMakeupFromFB(){

        viewModelScope.launch {
            fireDataMK.value.loading = true
            fireDataMK.value = fireRepository2.getMakeupFromFB()

            if (!fireDataMK.value.data.isNullOrEmpty()) fireDataMK.value.loading = false

        }
    }

    private fun getBodycareFromFB(){

        viewModelScope.launch {
            fireDataBC.value.loading = true
            fireDataBC.value = fireRepository3.getBodycareFromFB()

            if (!fireDataBC.value.data.isNullOrEmpty()) fireDataBC.value.loading = false

        }
//        Log.d("FIREDATA", "getBodycareFromFB: ${fireDataBC.value.data?.toList()}")
    }

    private fun getPerfumeFromFB(){

        viewModelScope.launch {
            fireDataPf.value.loading = true
            fireDataPf.value = fireRepository4.getPerfumeFromFB()

            if (!fireDataPf.value.data.isNullOrEmpty()) fireDataPf.value.loading = false

        }
//        Log.d("FIREDATA", "getRefrigeratorFromFB: ${fireDataPf.value.data?.toList()}")
    }
    private fun getHaircareFromFB(){

        viewModelScope.launch {
            fireDataHC.value.loading = true
            fireDataHC.value = fireRepository5.getHaircareFromFB()

            if (!fireDataHC.value.data.isNullOrEmpty()) fireDataHC.value.loading = false

        }
//        Log.d("FIREDATA", "getRefrigeratorFromFB: ${fireDataHC.value.data?.toList()}")
    }

    fun pullToRefresh(navHostController: NavHostController){

//        val db = FirebaseFirestore.getInstance().collection("BestSeller")
        viewModelScope.launch {
            _isLoading.value = true
            delay(1000L)
            navHostController.popBackStack()
            navHostController.navigate(BottomNavScreens.Home.route)
            delay(1000L)
            _isLoading.value = false
        }
    }

//    fun shuffleList(list1: List<MProducts>, list2: List<MProducts>, list3: List<MProducts>, list4: List<MProducts>){
//        list1.shuffled()
//        list2.shuffled()
//        list3.shuffled()
//        list4.shuffled()
//    }

//    fun delete(){
//        FirebaseFirestore.getInstance().collection("Perfume").document("petiCqe14SQZBvbyjj4V").delete()
//    }
}