package tech.kaustubhdeshpande.ganesh.presentation.navigation

import androidx.compose.animation.AnimatedVisibility
import androidx.compose.animation.EnterTransition
import androidx.compose.animation.ExitTransition
import androidx.compose.animation.core.snap
import androidx.compose.animation.fadeIn
import androidx.compose.animation.fadeOut
import androidx.compose.animation.togetherWith
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.safeDrawingPadding
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.navigation3.runtime.EntryProviderScope
import androidx.navigation3.runtime.entryProvider
import androidx.navigation3.ui.NavDisplay
import org.koin.compose.koinInject
import org.koin.compose.viewmodel.koinViewModel
import org.koin.core.parameter.parametersOf
import tech.kaustubhdeshpande.ganesh.data.source.featureflag.FeatureFlagManager
import tech.kaustubhdeshpande.ganesh.designsystem.components.bottomnav.BottomNavItem
import tech.kaustubhdeshpande.ganesh.designsystem.components.bottomnav.BottomNavigationBar
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.UiRes
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_aartis
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_pooja
import tech.kaustubhdeshpande.ganesh.designsystem.generated.resources.ic_today
import tech.kaustubhdeshpande.ganesh.generated.resources.Res
import tech.kaustubhdeshpande.ganesh.generated.resources.bottom_nav_label_aarti
import tech.kaustubhdeshpande.ganesh.generated.resources.bottom_nav_label_home
import tech.kaustubhdeshpande.ganesh.generated.resources.bottom_nav_label_pooja
import tech.kaustubhdeshpande.ganesh.presentation.screens.aartilibrary.AartiLibraryScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.aartilibrary.AartiLibraryViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.account.AccountScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.account.AccountViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.creditbalance.CreditBalanceScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.creditbalance.CreditBalanceViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.gallery.GalleryScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.gallery.GalleryViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.generationresult.GenerationResultScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.generationresult.GenerationResultViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.helpandsupport.HelpAndSupportScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.home.HomeScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.home.HomeViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.onboarding.OnBoardingScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.onboarding.OnBoardingScreenStyle
import tech.kaustubhdeshpande.ganesh.presentation.screens.onboarding.OnBoardingViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.paywall.PaywallScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.paywall.PaywallViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.paywall.remotepaywall.RemotePaywallScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide.PoojaGuideScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.poojaguide.PoojaGuideViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.profile.ProfileScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.profile.ProfileViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.signin.SignInScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.subscriptions.SubscriptionsScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.subscriptions.SubscriptionsViewModel
import tech.kaustubhdeshpande.ganesh.presentation.screens.today.TodayScreen
import tech.kaustubhdeshpande.ganesh.presentation.screens.today.TodayViewModel
import tech.kaustubhdeshpande.ganesh.root.AppConfiguration
import tech.kaustubhdeshpande.ganesh.util.Constants
import tech.kaustubhdeshpande.ganesh.util.extensions.isKeyboardOpen

/** Access the [Navigator] from any screen without threading it through every composable. */
val LocalNavigator = compositionLocalOf<Navigator> { error("No Navigator provided") }

// Tab switches should be instant — no enter/exit animation (unlike pushes, which animate).
private val noAnimationTransition = EnterTransition.None togetherWith ExitTransition.None
private val noAnimationMetadata =
    NavDisplay.transitionSpec { noAnimationTransition } +
        NavDisplay.popTransitionSpec { noAnimationTransition } +
        NavDisplay.predictivePopTransitionSpec { noAnimationTransition }

// Bottom-nav tabs, in display order. The keys are the routes; the values render the nav bar.
private val TOP_LEVEL_ROUTES: Map<TopLevelScreenRoute, BottomNavItem> = linkedMapOf(
    TodayScreenRoute to BottomNavItem(
        label = Res.string.bottom_nav_label_home,
        icon = UiRes.drawable.ic_today,
    ),
    PoojaGuideScreenRoute to BottomNavItem(
        label = Res.string.bottom_nav_label_pooja,
        icon = UiRes.drawable.ic_pooja,
    ),
    AartiLibraryScreenRoute to BottomNavItem(
        label = Res.string.bottom_nav_label_aarti,
        icon = UiRes.drawable.ic_aartis,
    ),
)

/**
 * The single nav host: owns the [Navigator], renders the current back stack via [NavDisplay],
 * and shows the bottom nav bar only at a tab root (hidden on pushed screens and when the keyboard
 * is open). Starts on onboarding.
 */
@Composable
fun AppNavigation() {
    val navigationState = rememberNavigationState(
        startRoute = OnBoardingScreenRoute,
        topLevelRoutes = TOP_LEVEL_ROUTES.keys,
        primaryTopLevelRoute = TodayScreenRoute,
    )
    val navigator = remember(navigationState) { Navigator(navigationState) }

    val entryProvider = remember(navigator) { entryProvider { screens(navigator) } }

    val isAtRoot = navigationState.currentBackstack.size <= 1
    val activeTopLevel = navigationState.topLevelRoute
    val selectedTopLevelIndex = TOP_LEVEL_ROUTES.keys.indexOf(activeTopLevel).coerceAtLeast(0)
    val bottomNavItems = remember { TOP_LEVEL_ROUTES.values.toList() }
    val isBottomNavVisible = isAtRoot && activeTopLevel != null && !isKeyboardOpen()

    CompositionLocalProvider(LocalNavigator provides navigator) {
        Column(modifier = Modifier.fillMaxSize()) {
            Box(modifier = Modifier.weight(1f)) {
                NavDisplay(
                    entries = navigationState.toDecoratedEntries(entryProvider),
                    onBack = { navigator.goBack() },
                )
            }
            AnimatedVisibility(isBottomNavVisible, enter = fadeIn(snap()), exit = fadeOut(snap())) {
                BottomNavigationBar(
                    modifier = Modifier.fillMaxWidth(),
                    items = bottomNavItems,
                    selectedIndex = selectedTopLevelIndex,
                ) { clickedItem ->
                    val targetRoute = TOP_LEVEL_ROUTES.entries
                        .firstOrNull { it.value === clickedItem }?.key ?: return@BottomNavigationBar
                    navigator.navigate(targetRoute)
                }
            }
        }
    }
}

// Maps each route to its screen. Every `entry<X>` wires the screen's navigation callbacks to the
// Navigator; ViewModels are obtained per-entry via koinViewModel<…>().
private fun EntryProviderScope<ScreenRoute>.screens(navigator: Navigator) {
    // ── Top-level (no animation when switching tabs) ────────────────────────────

    entry<HomeScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<HomeViewModel>()
        HomeScreen(
            viewModel = viewModel,
            onPremiumRequired = { navigator.navigate(PaywallScreenRoute()) },
            onMoreCreditsNeeded = { navigator.navigate(CreditBalanceScreenRoute) },
            onAuthRequired = { navigator.navigate(SignInScreenRoute()) },
            onGenerationResult = { generationOutput ->
                navigator.navigate(GenerationResultScreenRoute(id = generationOutput.id))
            },
        )
    }

    entry<GalleryScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<GalleryViewModel>()
        GalleryScreen(
            viewModel = viewModel,
            onNavigateToResult = { id -> navigator.navigate(GenerationResultScreenRoute(id = id)) },
            onNavigateToHome = { navigator.navigate(HomeScreenRoute) },
        )
    }

    entry<AccountScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<AccountViewModel>()
        AccountScreen(
            viewModel = viewModel,
            onNavigateHelpAndSupport = { navigator.navigate(HelpAndSupportScreenRoute) },
            onNavigatePaywall = { navigator.navigate(PaywallScreenRoute()) },
            onNavigateSignIn = { navigator.navigate(SignInScreenRoute()) },
            onNavigateProfile = { navigator.navigate(ProfileScreenRoute) },
            onNavigateSubscriptions = { navigator.navigate(SubscriptionsScreenRoute) },
        )
    }

    // ── Pushed destinations ─────────────────────────────────────────────────────

    entry<OnBoardingScreenRoute> {
        val viewModel = koinViewModel<OnBoardingViewModel>()
        OnBoardingScreen(
            style = OnBoardingScreenStyle.STYLE1,
            viewModel = viewModel,
            onOnBoardingFinished = { isNewUser ->
                navigator.set(TodayScreenRoute)
                if (isNewUser && AppConfiguration.PREMIUM_FEATURES_ENABLED) {
                    navigator.navigate(
                        PaywallScreenRoute(placementId = Constants.PAYWALL_PLACEMENT_ONBOARDING),
                    )
                }
            },
        )
    }

    entry<ProfileScreenRoute> {
        val viewModel = koinViewModel<ProfileViewModel>()
        ProfileScreen(
            viewModel = viewModel,
            onSignInRequired = { navigator.replace(SignInScreenRoute()) },
            onNavigateToBack = { navigator.goBack() },
        )
    }

    entry<SignInScreenRoute> { key ->
        SignInScreen(
            isSignIn = key.isSignIn,
            onSuccessfulSignIn = { navigator.goBack() },
            onNavigateBack = { navigator.goBack() },
        )
    }

    entry<SubscriptionsScreenRoute> {
        val viewModel = koinViewModel<SubscriptionsViewModel>()
        SubscriptionsScreen(
            viewModel = viewModel,
            onClickBack = { navigator.goBack() },
            onNavigatePaywall = { navigator.navigate(PaywallScreenRoute()) },
        )
    }

    entry<HelpAndSupportScreenRoute> {
        HelpAndSupportScreen(onNavigateBack = { navigator.goBack() })
    }

    entry<CreditBalanceScreenRoute> {
        val viewModel = koinViewModel<CreditBalanceViewModel>()
        CreditBalanceScreen(
            viewModel = viewModel,
            onPurchaseRequired = { placementId ->
                navigator.navigate(PaywallScreenRoute(placementId = placementId))
            },
            onClickBack = { navigator.goBack() },
        )
    }

    entry<GenerationResultScreenRoute> { key ->
        val viewModel =
            koinViewModel<GenerationResultViewModel>(parameters = { parametersOf(key.id) })
        GenerationResultScreen(
            viewModel = viewModel,
            onNavigateToBack = { navigator.goBack() },
        )
    }

    // SHOW_REMOTE_PAYWALL flag picks the provider's hosted paywall UI vs. the app's custom one.
    entry<PaywallScreenRoute> { key ->
        val featureFlagManager = koinInject<FeatureFlagManager>()
        val viewModel = koinViewModel<PaywallViewModel>(
            parameters = { parametersOf(key.placementId) },
        )
        if (featureFlagManager.getBoolean(FeatureFlagManager.Keys.SHOW_REMOTE_PAYWALL)) {
            Box(modifier = Modifier.fillMaxSize().safeDrawingPadding()) {
                RemotePaywallScreen(
                    viewModel = viewModel,
                    onDismiss = {
                        viewModel.onPaywallDismissActionHandled()
                        navigator.goBack()
                    },
                    onSignInRequired = { navigator.navigate(SignInScreenRoute()) },
                )
            }
        } else {
            PaywallScreen(
                viewModel = viewModel,
                onDismiss = {
                    viewModel.onPaywallDismissActionHandled()
                    navigator.goBack()
                },
                onSignInRequired = { navigator.navigate(SignInScreenRoute()) },
            )
        }
    }

    entry<TodayScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<TodayViewModel>()
        TodayScreen(
            viewModel = viewModel,
            onNavigateToPooja = { navigator.navigate(PoojaGuideScreenRoute) },
            onNavigateToAarti = { navigator.navigate(AartiLibraryScreenRoute) },
        )
    }

    entry<PoojaGuideScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<PoojaGuideViewModel>()
        PoojaGuideScreen(viewModel = viewModel)
    }

    entry<AartiLibraryScreenRoute>(metadata = noAnimationMetadata) {
        val viewModel = koinViewModel<AartiLibraryViewModel>()
        AartiLibraryScreen(viewModel = viewModel)
    }

    // Add new screen entries below — generate_screen.sh inserts here.
}
