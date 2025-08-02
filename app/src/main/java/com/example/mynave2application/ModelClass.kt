package com.example.mynave2application

import android.os.Parcelable
import kotlinx.parcelize.Parcelize

@Parcelize
  class Person (
     val firstName:String,
     val lastName:String
 ): Parcelable