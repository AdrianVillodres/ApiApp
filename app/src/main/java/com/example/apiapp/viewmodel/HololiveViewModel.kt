package com.example.apiapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiapp.model.Holomem
import com.example.apiapp.network.HoloApiClient
import com.example.apiapp.network.retrofitBuilder
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class HololiveViewModel : ViewModel() {

    private val retrofit = retrofitBuilder().build()
    private val holoApi = retrofit.create(HoloApiClient::class.java)

    fun getTalent() {
        viewModelScope.launch {
            try {
                val talentList: List<Holomem> = withContext(Dispatchers.IO) {
                    holoApi.getHololiveTalents()
                }

                talentList.forEach { talent ->
                    Log.d("HololiveViewModel", "Talent name: ${talent.name}")
                    Log.d("HololiveViewModel", "Talent id: ${talent.id}")
                }

            } catch (e: Exception) {
                Log.e("HololiveViewModel", "Exception calling API: ${e.message}")
            }
        }
    }

}

/*package com.example.apiapp.viewmodel

import android.util.Log
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import com.example.apiapp.model.Holomem
import com.example.apiapp.network.HoloApiClient
import com.example.apiapp.network.retrofitBuilder
import kotlinx.coroutines.launch

class HololiveViewModel : ViewModel() {

    private val retrofit = retrofitBuilder().build()
    private val holoApi = retrofit.create(HoloApiClient::class.java)

    fun getTalent() {
        viewModelScope.launch {
            try {
                // Llamada directa, devuelve List<Holomem>
                val response = holoApi.getHololiveTalents()


                // Recorrer la lista para loguear cada talento
                if(response.isSuccessful){
                    val talent = response.body()
                    Log.d("HololiveViewModel", "Talent name: ${talent?.name}")
                    Log.d("HololiveViewModel", "Talent id: ${talent?.id}")
                }else{
                    Log.e("HololiveViewModel", "Error: ${response.code()}")
                }
            }catch (e: Exception){
                Log.e("HololiveViewModel", "Error: ${e.message}")
            }

        }
    }
}
*/