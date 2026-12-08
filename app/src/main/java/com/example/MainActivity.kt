package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Scaffold
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import androidx.navigation.NavGraph.Companion.findStartDestination
import androidx.navigation.NavType
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import com.example.data.content.DeityCatalog
import com.example.data.preferences.AppLanguage
import com.example.ui.MainViewModel
import com.example.ui.components.BottomNavDestination
import com.example.ui.components.DailyPanchangStrip
import com.example.ui.components.DivyaBhaktiFooter
import com.example.ui.components.DivyaBhaktiHeader
import com.example.ui.components.PujaEffectsOverlay
import com.example.ui.screens.CustomReaderScreen
import com.example.ui.screens.DeityDetailScreen
import com.example.ui.screens.HomeDeitiesScreen
import com.example.ui.screens.LiveDarshanScreen
import com.example.ui.screens.PanchangCalendarScreen
import com.example.ui.screens.ScripturesScreen
import com.example.ui.screens.SettingsScreen
import com.example.ui.theme.DivyaBhaktiTheme

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContent {
            DivyaBhaktiApp()
        }
    }
}

private const val ROUTE_DEITY_DETAIL = "deity/{deityId}"
private const val ROUTE_CUSTOM_READER = "custom/{customId}"
private const val ROUTE_SETTINGS_ADD = "settings_add"
private const val ROUTE_SCRIPTURES_SUNDARKAND = "scriptures_sundarkand"

@Composable
fun DivyaBhaktiApp(viewModel: MainViewModel = viewModel()) {
    val prefs by viewModel.preferences.collectAsStateWithLifecycle()
    val customDevotionals by viewModel.customDevotionals.collectAsStateWithLifecycle()
    val japaMap by viewModel.japaMap.collectAsStateWithLifecycle()
    val playbackState by viewModel.playbackState.collectAsStateWithLifecycle()
    val todayPanchang by viewModel.todayPanchang.collectAsStateWithLifecycle()
    val selectedCalendarDate by viewModel.selectedCalendarDate.collectAsStateWithLifecycle()
    val selectedDatePanchang by viewModel.selectedDatePanchang.collectAsStateWithLifecycle()
    val pujaEffects by viewModel.pujaEffects.collectAsStateWithLifecycle()

    val isHindi = prefs.language == AppLanguage.HINDI
    val navController = rememberNavController()
    val backStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = backStackEntry?.destination?.route ?: BottomNavDestination.DEITIES.route

    val showHeaderAndPanchangStrip = currentRoute in setOf(
        BottomNavDestination.DEITIES.route,
        BottomNavDestination.SCRIPTURES.route,
        ROUTE_SCRIPTURES_SUNDARKAND,
        BottomNavDestination.DARSHAN.route,
        BottomNavDestination.PANCHANG.route,
        BottomNavDestination.SETTINGS.route,
        ROUTE_SETTINGS_ADD
    )

    fun navigateTopLevel(dest: BottomNavDestination) {
        navController.navigate(dest.route) {
            popUpTo(navController.graph.findStartDestination().id) {
                saveState = true
            }
            launchSingleTop = true
            restoreState = true
        }
    }

    fun cycleSpeechSpeed() {
        val next = when {
            prefs.speechSpeed < 0.85f -> 0.92f
            prefs.speechSpeed < 1.05f -> 1.12f
            prefs.speechSpeed < 1.22f -> 1.25f
            else -> 0.75f
        }
        viewModel.setSpeechSpeed(next)
    }

    DivyaBhaktiTheme(
        visualMode = prefs.visualMode,
        palette = prefs.palette,
        readingTextColor = prefs.readingTextColor,
        fontScale = prefs.fontScale
    ) {
        Box(modifier = Modifier.fillMaxSize()) {
            Scaffold(
                topBar = {
                    if (showHeaderAndPanchangStrip) {
                        Column {
                            DivyaBhaktiHeader(
                                language = prefs.language,
                                visualMode = prefs.visualMode,
                                onToggleLanguage = { viewModel.toggleLanguage() },
                                onToggleThemeMode = { viewModel.toggleLightAndMultiColor() },
                                onOpenSettings = { navigateTopLevel(BottomNavDestination.SETTINGS) }
                            )
                            DailyPanchangStrip(
                                panchang = todayPanchang,
                                isHindi = isHindi,
                                onOpenFullPanchang = { navigateTopLevel(BottomNavDestination.PANCHANG) }
                            )
                        }
                    }
                },
                bottomBar = {
                    DivyaBhaktiFooter(
                        currentRoute = when {
                            currentRoute.startsWith("deity/") || currentRoute.startsWith("custom/") -> BottomNavDestination.DEITIES.route
                            currentRoute == ROUTE_SCRIPTURES_SUNDARKAND -> BottomNavDestination.SCRIPTURES.route
                            currentRoute == ROUTE_SETTINGS_ADD -> BottomNavDestination.SETTINGS.route
                            else -> currentRoute
                        },
                        isHindi = isHindi,
                        onNavigate = { navigateTopLevel(it) }
                    )
                }
            ) { innerPadding ->
                NavHost(
                    navController = navController,
                    startDestination = BottomNavDestination.DEITIES.route,
                    modifier = Modifier
                        .fillMaxSize()
                        .padding(innerPadding)
                ) {
                    composable(BottomNavDestination.DEITIES.route) {
                        HomeDeitiesScreen(
                            isHindi = isHindi,
                            isAartiActive = pujaEffects.isAartiActive,
                            customDevotionals = customDevotionals,
                            onSelectDeity = { deityId ->
                                navController.navigate("deity/$deityId")
                            },
                            onOpenRamayan = {
                                navigateTopLevel(BottomNavDestination.SCRIPTURES)
                            },
                            onOpenSundarkand = {
                                navController.navigate(ROUTE_SCRIPTURES_SUNDARKAND) {
                                    launchSingleTop = true
                                }
                            },
                            onOpenCustomReader = { customId ->
                                navController.navigate("custom/$customId")
                            },
                            onOpenAddCustom = {
                                navController.navigate(ROUTE_SETTINGS_ADD)
                            },
                            onToggleAarti = { viewModel.toggleVirtualAarti() },
                            onRingBell = { viewModel.triggerTempleBell() },
                            onOfferFlowers = { viewModel.triggerFlowerOffering() },
                            onBlowShankh = { viewModel.triggerShankh() }
                        )
                    }

                    composable(BottomNavDestination.SCRIPTURES.route) {
                        ScripturesScreen(
                            initialTab = 0,
                            isHindi = isHindi,
                            fontScale = prefs.fontScale,
                            tanpuraEnabled = prefs.tanpuraEnabled,
                            ramayanPlanDays = prefs.ramayanPlanDays,
                            completedRamayanUnits = prefs.completedRamayanUnits,
                            playbackState = playbackState,
                            isAartiActive = pujaEffects.isAartiActive,
                            onSelectRamayanPlan = { viewModel.setRamayanPlanDays(it) },
                            onToggleRamayanUnit = { viewModel.toggleRamayanUnitCompleted(it) },
                            onResetRamayanProgress = { viewModel.resetRamayanPlanProgress(it) },
                            onPlayOrToggle = { textId, verses, startIdx ->
                                viewModel.playOrToggleChant(textId, verses, startIdx)
                            },
                            onStopAudio = { viewModel.stopChant() },
                            onPreviousVerse = { viewModel.previousVerse() },
                            onNextVerse = { viewModel.nextVerse() },
                            onCycleSpeed = { cycleSpeechSpeed() },
                            onToggleTanpura = { viewModel.setTanpuraEnabled(!prefs.tanpuraEnabled) },
                            onToggleAarti = { viewModel.toggleVirtualAarti() },
                            onRingBell = { viewModel.triggerTempleBell() },
                            onOfferFlowers = { viewModel.triggerFlowerOffering() },
                            onBlowShankh = { viewModel.triggerShankh() }
                        )
                    }

                    composable(ROUTE_SCRIPTURES_SUNDARKAND) {
                        ScripturesScreen(
                            initialTab = 1,
                            isHindi = isHindi,
                            fontScale = prefs.fontScale,
                            tanpuraEnabled = prefs.tanpuraEnabled,
                            ramayanPlanDays = prefs.ramayanPlanDays,
                            completedRamayanUnits = prefs.completedRamayanUnits,
                            playbackState = playbackState,
                            isAartiActive = pujaEffects.isAartiActive,
                            onSelectRamayanPlan = { viewModel.setRamayanPlanDays(it) },
                            onToggleRamayanUnit = { viewModel.toggleRamayanUnitCompleted(it) },
                            onResetRamayanProgress = { viewModel.resetRamayanPlanProgress(it) },
                            onPlayOrToggle = { textId, verses, startIdx ->
                                viewModel.playOrToggleChant(textId, verses, startIdx)
                            },
                            onStopAudio = { viewModel.stopChant() },
                            onPreviousVerse = { viewModel.previousVerse() },
                            onNextVerse = { viewModel.nextVerse() },
                            onCycleSpeed = { cycleSpeechSpeed() },
                            onToggleTanpura = { viewModel.setTanpuraEnabled(!prefs.tanpuraEnabled) },
                            onToggleAarti = { viewModel.toggleVirtualAarti() },
                            onRingBell = { viewModel.triggerTempleBell() },
                            onOfferFlowers = { viewModel.triggerFlowerOffering() },
                            onBlowShankh = { viewModel.triggerShankh() }
                        )
                    }

                    composable(
                        route = ROUTE_DEITY_DETAIL,
                        arguments = listOf(navArgument("deityId") { type = NavType.StringType })
                    ) { entry ->
                        val deityId = entry.arguments?.getString("deityId").orEmpty()
                        val deity = DeityCatalog.findById(deityId) ?: DeityCatalog.allDeities.first()
                        val customForDeity = customDevotionals.filter { it.deityId == deity.id }
                        DeityDetailScreen(
                            deity = deity,
                            isHindi = isHindi,
                            fontScale = prefs.fontScale,
                            tanpuraEnabled = prefs.tanpuraEnabled,
                            playbackState = playbackState,
                            japaMap = japaMap,
                            customForDeity = customForDeity,
                            isAartiActive = pujaEffects.isAartiActive,
                            onBack = { navController.popBackStack() },
                            onPlayOrToggle = { textId, verses, startIdx ->
                                viewModel.playOrToggleChant(textId, verses, startIdx)
                            },
                            onStopAudio = { viewModel.stopChant() },
                            onPreviousVerse = { viewModel.previousVerse() },
                            onNextVerse = { viewModel.nextVerse() },
                            onCycleSpeed = { cycleSpeechSpeed() },
                            onToggleTanpura = { viewModel.setTanpuraEnabled(!prefs.tanpuraEnabled) },
                            onIncrementJapa = { viewModel.incrementJapa(it) },
                            onResetJapa = { viewModel.resetJapa(it) },
                            onToggleAarti = { viewModel.toggleVirtualAarti() },
                            onRingBell = { viewModel.triggerTempleBell() },
                            onOfferFlowers = { viewModel.triggerFlowerOffering() },
                            onBlowShankh = { viewModel.triggerShankh() }
                        )
                    }

                    composable(
                        route = ROUTE_CUSTOM_READER,
                        arguments = listOf(navArgument("customId") { type = NavType.LongType })
                    ) { entry ->
                        val customId = entry.arguments?.getLong("customId") ?: -1L
                        val item = customDevotionals.find { it.id == customId }
                        if (item != null) {
                            CustomReaderScreen(
                                customEntity = item,
                                isHindi = isHindi,
                                fontScale = prefs.fontScale,
                                tanpuraEnabled = prefs.tanpuraEnabled,
                                playbackState = playbackState,
                                isAartiActive = pujaEffects.isAartiActive,
                                onBack = { navController.popBackStack() },
                                onPlayOrToggle = { textId, verses, startIdx ->
                                    viewModel.playOrToggleChant(textId, verses, startIdx)
                                },
                                onStopAudio = { viewModel.stopChant() },
                                onPreviousVerse = { viewModel.previousVerse() },
                                onNextVerse = { viewModel.nextVerse() },
                                onCycleSpeed = { cycleSpeechSpeed() },
                                onToggleTanpura = { viewModel.setTanpuraEnabled(!prefs.tanpuraEnabled) },
                                onToggleAarti = { viewModel.toggleVirtualAarti() },
                                onRingBell = { viewModel.triggerTempleBell() },
                                onOfferFlowers = { viewModel.triggerFlowerOffering() },
                                onBlowShankh = { viewModel.triggerShankh() }
                            )
                        }
                    }

                    composable(BottomNavDestination.DARSHAN.route) {
                        LiveDarshanScreen(
                            isHindi = isHindi,
                            isAartiActive = pujaEffects.isAartiActive,
                            onToggleAarti = { viewModel.toggleVirtualAarti() },
                            onRingBell = { viewModel.triggerTempleBell() },
                            onOfferFlowers = { viewModel.triggerFlowerOffering() },
                            onBlowShankh = { viewModel.triggerShankh() }
                        )
                    }

                    composable(BottomNavDestination.PANCHANG.route) {
                        PanchangCalendarScreen(
                            selectedDate = selectedCalendarDate,
                            selectedPanchang = selectedDatePanchang,
                            isHindi = isHindi,
                            onSelectDate = { viewModel.selectCalendarDate(it) }
                        )
                    }

                    composable(BottomNavDestination.SETTINGS.route) {
                        SettingsScreen(
                            preferences = prefs,
                            customDevotionals = customDevotionals,
                            openAddDialogInitially = false,
                            onSetLanguage = { viewModel.setLanguage(it) },
                            onSetVisualMode = { viewModel.setVisualMode(it) },
                            onSetPalette = { viewModel.setPalette(it) },
                            onSetReadingTextColor = { viewModel.setReadingTextColor(it) },
                            onSetFontScale = { viewModel.setFontScale(it) },
                            onSetSpeechSpeed = { viewModel.setSpeechSpeed(it) },
                            onSetTanpuraEnabled = { viewModel.setTanpuraEnabled(it) },
                            onAddCustomDevotional = { deityId, name, type, tEn, tHi, vHi, vEn, bEn, bHi ->
                                viewModel.addCustomDevotional(deityId, name, type, tEn, tHi, vHi, vEn, bEn, bHi)
                            },
                            onDeleteCustomDevotional = { viewModel.deleteCustomDevotional(it) },
                            onOpenCustomReader = { id -> navController.navigate("custom/$id") }
                        )
                    }

                    composable(ROUTE_SETTINGS_ADD) {
                        SettingsScreen(
                            preferences = prefs,
                            customDevotionals = customDevotionals,
                            openAddDialogInitially = true,
                            onSetLanguage = { viewModel.setLanguage(it) },
                            onSetVisualMode = { viewModel.setVisualMode(it) },
                            onSetPalette = { viewModel.setPalette(it) },
                            onSetReadingTextColor = { viewModel.setReadingTextColor(it) },
                            onSetFontScale = { viewModel.setFontScale(it) },
                            onSetSpeechSpeed = { viewModel.setSpeechSpeed(it) },
                            onSetTanpuraEnabled = { viewModel.setTanpuraEnabled(it) },
                            onAddCustomDevotional = { deityId, name, type, tEn, tHi, vHi, vEn, bEn, bHi ->
                                viewModel.addCustomDevotional(deityId, name, type, tEn, tHi, vHi, vEn, bEn, bHi)
                            },
                            onDeleteCustomDevotional = { viewModel.deleteCustomDevotional(it) },
                            onOpenCustomReader = { id -> navController.navigate("custom/$id") }
                        )
                    }
                }
            }

            PujaEffectsOverlay(
                effects = pujaEffects,
                isHindi = isHindi
            )
        }
    }
}
