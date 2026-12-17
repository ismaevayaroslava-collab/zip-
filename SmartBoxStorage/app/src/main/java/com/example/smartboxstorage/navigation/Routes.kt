
package com.example.smartboxstorage.navigation

object Routes {

    const val LOGIN = "login"
    const val REGISTER = "register"
    const val HOME = "home"

    const val BOXES_LIST = "boxes_list"
    const val BOX_DETAIL = "box_detail/{boxId}"
    const val BOOKING = "booking/{boxId}"
    const val BOX_CONTROL = "box_control/{boxId}"

    const val PROFILE = "profile"
    const val NOTIFICATIONS = "notifications"
    const val API_TEST = "api_test"

    fun boxDetail(boxId: Int) = "box_detail/$boxId"

    fun booking(boxId: Int) = "booking/$boxId"

    fun boxControl(boxId: Int) = "box_control/$boxId"
}
