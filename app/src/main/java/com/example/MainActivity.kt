package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.ui.platform.LocalLayoutDirection
import androidx.compose.ui.unit.LayoutDirection
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.model.BrotesSection
import com.example.ui.screens.ArabicLettersScreen
import com.example.ui.screens.ChildProgressAndProfilesScreen
import com.example.ui.screens.DashboardScreen
import com.example.ui.screens.EducationalGamesScreen
import com.example.ui.screens.LanguageModuleScreen
import com.example.ui.screens.MathScreen
import com.example.ui.screens.ParentDashboardScreen
import com.example.ui.screens.PrintablesScreen
import com.example.ui.screens.ReadingLibraryScreen
import com.example.ui.screens.StoriesScreen
import com.example.ui.screens.WritingBoardScreen
import com.example.ui.theme.BrotesTheme
import com.example.viewmodel.BrotesViewModel
import kotlinx.coroutines.delay

object BrotesRoutes {
    const val DASHBOARD = "dashboard"
    const val ARABIC_LETTERS = "arabic_letters"
    const val WRITING = "writing"
    const val WRITING_WITH_LETTER = "writing?letterId={letterId}"
    const val ARABIC_READING = "arabic_reading"
    const val STORIES = "stories"
    const val GAMES = "games"
    const val MATH = "math"
    const val FRENCH = "french"
    const val SPANISH = "spanish"
    const val ENGLISH = "english"
    const val PRINTABLES = "printables"
    const val CHILD_PROGRESS = "child_progress"
    const val PARENT_DASHBOARD = "parent_dashboard"
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            val viewModel: BrotesViewModel = viewModel(
                factory = BrotesViewModel.Factory(application)
            )
            BrotesTheme {
                CompositionLocalProvider(LocalLayoutDirection provides LayoutDirection.Rtl) {
                    BrotesAppNavigation(viewModel)
                }
            }
        }
    }
}

@Composable
fun BrotesAppNavigation(viewModel: BrotesViewModel) {
    val navController = rememberNavController()

    // Track real active learning minutes while app is foregrounded
    LaunchedEffect(Unit) {
        while (true) {
            delay(30_000L)
            viewModel.addSessionTime(30L)
        }
    }

    NavHost(
        navController = navController,
        startDestination = BrotesRoutes.DASHBOARD
    ) {
        composable(BrotesRoutes.DASHBOARD) {
            DashboardScreen(
                viewModel = viewModel,
                onOpenSection = { section ->
                    val route = when (section) {
                        BrotesSection.ARABIC_LETTERS -> BrotesRoutes.ARABIC_LETTERS
                        BrotesSection.WRITING -> BrotesRoutes.WRITING
                        BrotesSection.ARABIC_READING -> BrotesRoutes.ARABIC_READING
                        BrotesSection.STORIES -> BrotesRoutes.STORIES
                        BrotesSection.GAMES -> BrotesRoutes.GAMES
                        BrotesSection.MATH -> BrotesRoutes.MATH
                        BrotesSection.FRENCH -> BrotesRoutes.FRENCH
                        BrotesSection.SPANISH -> BrotesRoutes.SPANISH
                        BrotesSection.ENGLISH -> BrotesRoutes.ENGLISH
                        BrotesSection.PRINTABLES -> BrotesRoutes.PRINTABLES
                    }
                    navController.navigate(route)
                },
                onOpenChildProgress = { navController.navigate(BrotesRoutes.CHILD_PROGRESS) },
                onOpenParentDashboard = { navController.navigate(BrotesRoutes.PARENT_DASHBOARD) }
            )
        }

        composable(BrotesRoutes.ARABIC_LETTERS) {
            ArabicLettersScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() },
                onOpenWriting = { letterId ->
                    navController.navigate("writing?letterId=$letterId")
                }
            )
        }

        composable(
            route = BrotesRoutes.WRITING_WITH_LETTER,
            arguments = listOf(navArgument("letterId") {
                type = NavType.StringType
                nullable = true
                defaultValue = null
            })
        ) { backStackEntry ->
            val letterId = backStackEntry.arguments?.getString("letterId")
            WritingBoardScreen(
                viewModel = viewModel,
                initialArabicLetterId = letterId,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.WRITING) {
            WritingBoardScreen(
                viewModel = viewModel,
                initialArabicLetterId = null,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.ARABIC_READING) {
            ReadingLibraryScreen(
                viewModel = viewModel,
                languageCode = "ar",
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.STORIES) {
            StoriesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.GAMES) {
            EducationalGamesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.MATH) {
            MathScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.FRENCH) {
            LanguageModuleScreen(
                viewModel = viewModel,
                languageCode = "fr",
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.SPANISH) {
            LanguageModuleScreen(
                viewModel = viewModel,
                languageCode = "es",
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.ENGLISH) {
            LanguageModuleScreen(
                viewModel = viewModel,
                languageCode = "en",
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.PRINTABLES) {
            PrintablesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.CHILD_PROGRESS) {
            ChildProgressAndProfilesScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }

        composable(BrotesRoutes.PARENT_DASHBOARD) {
            ParentDashboardScreen(
                viewModel = viewModel,
                onBack = { navController.popBackStack() }
            )
        }
    }
}
