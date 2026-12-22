package com.example.mobileprogrammingproject.navigator

import androidx.compose.runtime.Composable
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.compose.NavHost
import androidx.navigation.NavHostController
import androidx.navigation.NavType
import androidx.navigation.compose.composable
import androidx.navigation.navArgument
import com.example.mobileprogrammingproject.models.FlightReservationViewModel
import com.example.mobileprogrammingproject.models.FlightSeatViewModel
import com.example.mobileprogrammingproject.models.ReservationViewModel
import com.example.mobileprogrammingproject.screens.AddBusScreen
import com.example.mobileprogrammingproject.screens.AddFlightScreen
import com.example.mobileprogrammingproject.screens.AdminPanelScreen
import com.example.mobileprogrammingproject.screens.BusResultsScreen
import com.example.mobileprogrammingproject.screens.DeleteBusScreen
import com.example.mobileprogrammingproject.screens.DeleteFlightScreen
import com.example.mobileprogrammingproject.screens.FlightResultsScreen
import com.example.mobileprogrammingproject.screens.HomeScreen
import com.example.mobileprogrammingproject.screens.InfoScreen
import com.example.mobileprogrammingproject.screens.LoginRoute
import com.example.mobileprogrammingproject.screens.LoginScreen
import com.example.mobileprogrammingproject.screens.PlaneFilterScreen
import com.example.mobileprogrammingproject.screens.ProfileScreen
import com.example.mobileprogrammingproject.screens.ResultsScreen
import com.example.mobileprogrammingproject.screens.SeatSelectionBusScreen
import com.example.mobileprogrammingproject.screens.SeatSelectionFlightScreen
import com.example.mobileprogrammingproject.screens.SignUpScreen

@Composable
fun AppNavGraph(navController: NavHostController) {

    val flightVM: FlightReservationViewModel = viewModel()
    val busVM: ReservationViewModel = viewModel()

    NavHost(
        navController = navController,
        startDestination = "login"
    ) {
        composable("login") {
            LoginRoute(navController)
        }

        composable("signup") {
            SignUpScreen(
                onBackClick = { navController.popBackStack() },
                onSignUpSuccess = {
                    navController.popBackStack("login", inclusive = false)
                }
            )
        }

        composable("info") {
            InfoScreen()
        }


        composable("home") {
            HomeScreen(navController)
        }

        composable("results/{mode}") { backStackEntry ->
            val mode = backStackEntry.arguments?.getString("mode") ?: "bus"
            ResultsScreen(
                mode = mode,
                navController = navController
            )
        }


        composable("profile") {
            ProfileScreen(
                reservationViewModel = busVM,
                flightViewModel = flightVM,
                navController = navController
            )
        }


        composable("admin") {
            AdminPanelScreen(
                onAddFlightClick = { navController.navigate("addFlight") },
                onAddBusClick = { navController.navigate("addBus") },
                onDeleteFlightClick = { navController.navigate("deleteFlight") },
                onDeleteBusClick = { navController.navigate("deleteBus") }
            )
        }

        composable("addFlight") {
            AddFlightScreen(navController)
        }

        composable("addBus") {
            AddBusScreen(navController)
        }
        composable("deleteBus") {
            DeleteBusScreen(navController)
        }

        composable("deleteFlight") {
            DeleteFlightScreen(navController)
        }

        /*
        composable("seatSelectionBus/{busId}") { backStackEntry ->
            val busId = backStackEntry.arguments?.getString("busId")!!.toLong()
            SeatSelectionBusScreen(busId)
        }
        */

        composable("seatSelectionBus/{busId}/{capacity}/{seatType}/{date}") { backStack ->
            val busId = backStack.arguments!!.getString("busId")!!.toLong()
            val capacity = backStack.arguments!!.getString("capacity")!!.toInt()
            val seatType = backStack.arguments!!.getString("seatType")!! // "2+1" / "2+2"
            val date = backStack.arguments!!.getString("date")!!

            SeatSelectionBusScreen(
                busId = busId,
                capacity = capacity,
                seatType = seatType,
                date = date
            )
        }

        composable("busResults/{from}/{to}/{date}") { backStack ->
            val from = backStack.arguments?.getString("from")!!
            val to = backStack.arguments?.getString("to")!!
            val date = backStack.arguments?.getString("date")!!

            BusResultsScreen(from, to, date, navController)
        }


        composable("flightResults/{from}/{to}/{date}") { backStackEntry ->
            val from = backStackEntry.arguments?.getString("from") ?: ""
            val to = backStackEntry.arguments?.getString("to") ?: ""
            val date = backStackEntry.arguments?.getString("date") ?: ""

            FlightResultsScreen(
                navController = navController,
                from = from,
                to = to,
                date = date
            )
        }


        /*
        composable("seatSelectionFlight/{flightId}") { backStackEntry ->
            val flightId = backStackEntry.arguments?.getString("flightId")!!.toLong()
            SeatSelectionFlightScreen(flightId)
        }
        */

        composable(
            route = "flightSeat/{flightId}/{capacity}/{date}",
            arguments = listOf(
                navArgument("flightId") { type = NavType.LongType },
                navArgument("capacity") { type = NavType.IntType },
                navArgument("date") { type = NavType.StringType }
            )
        ) { backStackEntry ->

            val flightViewModel: FlightSeatViewModel =
                viewModel(backStackEntry)

            SeatSelectionFlightScreen(
                flightId = backStackEntry.arguments!!.getLong("flightId"),
                capacity = backStackEntry.arguments!!.getInt("capacity"),
                flightDate = backStackEntry.arguments!!.getString("date")!!,
                viewModel = flightViewModel
            )
        }







    }
}
