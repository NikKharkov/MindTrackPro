package org.example.beteno.ui.navigation

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.systemBarsPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import beteno.composeapp.generated.resources.Res
import beteno.composeapp.generated.resources.ic_history
import beteno.composeapp.generated.resources.ic_report
import beteno.composeapp.generated.resources.ic_settings
import beteno.composeapp.generated.resources.ic_today
import org.example.beteno.settings.AppSettings
import org.example.beteno.settings.DailyVisitTracker
import org.example.beteno.domain.VisitType
import org.example.beteno.ui.screens.add_edit.AddNoteScreen
import org.example.beteno.ui.screens.add_edit.EditNoteScreen
import org.example.beteno.data.database.NotesViewModel
import org.example.beteno.ui.screens.history.HistoryScreen
import org.example.beteno.ui.screens.main.ChooseFocusScreen
import org.example.beteno.ui.screens.main.MainMenuScreen
import org.example.beteno.ui.screens.onboarding.OnboardingScreen
import org.example.beteno.ui.screens.report.ReportScreen
import org.example.beteno.ui.screens.settings.SettingsScreen
import org.example.beteno.ui.screens.splash.SplashScreen
import org.example.beteno.ui.shared.Background
import org.example.beteno.ui.shared.BottomNavBar
import org.example.beteno.ui.shared.NavItem
import org.koin.compose.koinInject

@Composable
fun App() {
    val navController = rememberNavController()
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route
    val appSettings = remember { AppSettings.instance }
    val visitTracker = remember { DailyVisitTracker() }
    val notesViewModel = koinInject<NotesViewModel>()

    val navItems = listOf(
        NavItem(Screen.MainMenuScreen.route, "Today", Res.drawable.ic_today),
        NavItem(Screen.ReportScreen.route, "Report", Res.drawable.ic_report),
        NavItem(Screen.HistoryScreen.route, "History", Res.drawable.ic_history),
        NavItem(Screen.SettingsScreen.route, "Settings", Res.drawable.ic_settings)
    )

    Background()
    Column(modifier = Modifier.systemBarsPadding()) {
        NavHost(
            navController = navController,
            startDestination = Screen.SplashScreen.route,
            modifier = Modifier.weight(1f)
        ) {
            composable(Screen.SplashScreen.route) {
                SplashScreen(
                    onTimeout = {
                        if (appSettings.isFirstLaunch) {
                            navController.navigate(Screen.OnboardingScreen.route) {
                                popUpTo(Screen.SplashScreen.route) { inclusive = true }
                            }
                        } else {
                            val visitType = visitTracker.recordVisit()
                            val destination = when (visitType) {
                                VisitType.FIRST_TODAY -> {
                                    if (visitTracker.isFocusSelectedToday()) {
                                        Screen.MainMenuScreen.route
                                    } else {
                                        Screen.ChooseFocusScreen.route
                                    }
                                }

                                VisitType.SECOND_TODAY, VisitType.OTHER_TODAY -> {
                                    Screen.MainMenuScreen.route
                                }
                            }

                            navController.navigate(destination) {
                                popUpTo(Screen.SplashScreen.route) { inclusive = true }
                            }
                        }
                    }
                )
            }

            composable(Screen.OnboardingScreen.route) {
                OnboardingScreen(
                    onSkipClick = {
                        appSettings.isFirstLaunch = false
                        visitTracker.recordVisit()
                        navController.navigate(Screen.ChooseFocusScreen.route) {
                            popUpTo(Screen.OnboardingScreen.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.ChooseFocusScreen.route) {
                ChooseFocusScreen(
                    onFocusSelected = { selectedFocus ->
                        visitTracker.saveFocusForToday(selectedFocus)

                        navController.navigate(Screen.MainMenuScreen.route) {
                            popUpTo(Screen.ChooseFocusScreen.route) { inclusive = true }
                        }
                    }
                )
            }

            composable(Screen.MainMenuScreen.route) {
                val todayFocus = visitTracker.getTodayFocus()
                MainMenuScreen(
                    selectedFocus = todayFocus,
                    onAddNoteClick = {
                        navController.navigate(Screen.AddNoteScreen.route)
                    },
                    onEditNoteClick = { noteId ->
                        navController.navigate("${Screen.EditNoteScreen.route}/$noteId")
                    }
                )
            }

            composable(Screen.AddNoteScreen.route) {
                AddNoteScreen(
                    onSaveClick = { text, emoji ->
                        notesViewModel.createNote(text, emoji)
                        navController.navigate(Screen.MainMenuScreen.route)
                    }
                )
            }

            composable("${Screen.EditNoteScreen.route}/{noteId}") { navBackStackEntry ->
                val noteId = navBackStackEntry.savedStateHandle.get<String>("noteId")?.toLongOrNull() ?: 0L
                EditNoteScreen(
                    noteId = noteId,
                    onSaveClick = { id, text, emoji ->
                        notesViewModel.updateNote(id, text, emoji)
                        navController.popBackStack()
                    },
                    onBackClick = {
                        navController.popBackStack()
                    }
                )
            }

            composable(Screen.ReportScreen.route) {
                ReportScreen(
                    onEditClick = { noteId ->
                        navController.navigate("${Screen.EditNoteScreen.route}/$noteId")
                    }
                )
            }

            composable(Screen.HistoryScreen.route) {
                HistoryScreen(
                    onEditClick = { noteId ->
                        navController.navigate("${Screen.EditNoteScreen.route}/$noteId")
                    }
                )
            }

            composable(Screen.SettingsScreen.route) {
                SettingsScreen()
            }
        }

        if (currentRoute != Screen.SplashScreen.route &&
            currentRoute != Screen.OnboardingScreen.route &&
            currentRoute != Screen.ChooseFocusScreen.route &&
            currentRoute != Screen.AddNoteScreen.route &&
            currentRoute != "${Screen.EditNoteScreen.route}/{noteId}"
        ) {
            BottomNavBar(
                items = navItems,
                selectedItemId = currentRoute,
                onItemClick = { route ->
                    navController.navigate(route) {
                        popUpTo(navController.graph.findStartDestination().id) {
                            saveState = true
                        }
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}