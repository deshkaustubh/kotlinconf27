package tech.kaustubhdeshpande.ganesh.util

import com.mmk.kmpnotifier.KMPNotifier
import com.mmk.kmpnotifier.notification.configuration.NotificationPlatformConfiguration
import com.mmk.kmpnotifier.push.firebase.FirebasePush
import com.mmk.kmpnotifier.push.firebase.onApplicationDidReceiveRemoteNotification
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.IO
import org.koin.core.module.Module
import org.koin.core.module.dsl.factoryOf
import org.koin.core.module.dsl.singleOf
import org.koin.dsl.bind
import org.koin.dsl.module
import tech.kaustubhdeshpande.ganesh.data.source.featureflag.FeatureFlagManager
import tech.kaustubhdeshpande.ganesh.data.source.local.DatabaseProvider
import tech.kaustubhdeshpande.ganesh.data.source.local.DatabaseProviderImpl
import tech.kaustubhdeshpande.ganesh.data.source.local.databaseModule
import tech.kaustubhdeshpande.ganesh.data.source.preferences.PreferencesDataStoreProvider
import tech.kaustubhdeshpande.ganesh.data.source.preferences.PreferencesDataStoreProviderImpl
import tech.kaustubhdeshpande.ganesh.presentation.components.ads.AdsManager
import tech.kaustubhdeshpande.ganesh.presentation.components.ads.IosAdsDisplayer
import tech.kaustubhdeshpande.ganesh.util.analytics.Analytics
import tech.kaustubhdeshpande.ganesh.util.file.FileManager
import tech.kaustubhdeshpande.ganesh.util.file.FileManagerImpl
import kotlin.experimental.ExperimentalNativeApi

internal actual val platformModule: Module = module {
    includes(databaseModule)
    singleOf(::DatabaseProviderImpl) bind DatabaseProvider::class
    singleOf(::PreferencesDataStoreProviderImpl) bind PreferencesDataStoreProvider::class
    factory<FileManager> { FileManagerImpl() }
    factoryOf(::AppUtilImpl) bind AppUtil::class
}

internal fun swiftLibDependenciesModule(factory: SwiftLibDependencyFactory): Module = module {
    single { factory.provideFeatureFlagManagerImpl() } bind FeatureFlagManager::class
    single { factory.provideFirebaseAnalyticsImpl() } bind Analytics::class
    single { factory.provideAdsManagerImpl() } bind AdsManager::class
    single { factory.provideIosAdsDisplayer() } bind IosAdsDisplayer::class
}

internal actual fun onApplicationStartPlatformSpecific() {
    KMPNotifier.initialize(NotificationPlatformConfiguration.Ios(askNotificationPermissionOnStart = false), FirebasePush)
}

// Bridge so the iOS app forwards remote-notification callbacks without the Swift side
// (or the exported framework) depending on KMPNotifier types directly.
object IosPushNotificationHandler {
    fun onApplicationDidReceiveRemoteNotification(userInfo: Map<Any?, *>) {
        KMPNotifier.onApplicationDidReceiveRemoteNotification(userInfo)
    }
}

actual fun getPlatform(): Platform = Platform.Ios

internal actual val isAndroid = false

@OptIn(ExperimentalNativeApi::class)
internal actual val isDebug = kotlin.native.Platform.isDebugBinary

actual val defaultAsyncDispatcher: CoroutineDispatcher = Dispatchers.IO
