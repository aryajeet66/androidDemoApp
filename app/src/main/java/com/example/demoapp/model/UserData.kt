package com.example.demoapp.model

import com.google.gson.annotations.SerializedName

data class UserData(
    val id: Int,
    val name: String? = "",//sets default value to "" if api data is null
    val data: Data?
){
    data class Data(
        @SerializedName("Generation")//explain SerializedName
        val generation: String? = "",
        @SerializedName("Price")
        val price: String? = "",
        @SerializedName("Capacity")
        val capacity: String? = "",
        @SerializedName("Screen size")
        val screenSize: Double? = 0.toDouble(),
        @SerializedName("Color")
        val color: String? = "",
        @SerializedName("Description")
        val description: String = "",
        @SerializedName("Strap Colour")
        val strapColour: String? = "",
        @SerializedName("Case Size")
        val caseSize: String? = "",
        @SerializedName("year")
        val year: Long? = 0.toLong(),
        @SerializedName("price")
        val price2: Double? = 0.toDouble(),
        @SerializedName("CPU model")
        val cpuModel: String? = "",
        @SerializedName("Hard disk size")
        val hardDiskSize: String? = "",
        @SerializedName("generation")
        val generation2: String? = "",
        @SerializedName("color")
        val color2: String? = "",
        @SerializedName("capacity GB")
        val capacityGb: Long? = 0.toLong(),
        @SerializedName("capacity")
        val capacity2: String? = ""
    )
}
