package com.example.foodspot.navigation

import kotlinx.serialization.Serializable

@Serializable
object HomeRoute

@Serializable
data class DetailRoute(val restaurantId: Int)

@Serializable
object SearchRoute