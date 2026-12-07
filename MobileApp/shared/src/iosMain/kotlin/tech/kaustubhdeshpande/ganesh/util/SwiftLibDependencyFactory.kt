package tech.kaustubhdeshpande.ganesh.util

import tech.kaustubhdeshpande.ganesh.data.source.featureflag.FeatureFlagManager
import tech.kaustubhdeshpande.ganesh.presentation.components.ads.AdsManager
import tech.kaustubhdeshpande.ganesh.presentation.components.ads.IosAdsDisplayer
import tech.kaustubhdeshpande.ganesh.util.analytics.Analytics

/**
This factory is used to help to use swift libraries in KMP. Actual implementations are provided in swift.
 */
interface SwiftLibDependencyFactory {
    fun provideFeatureFlagManagerImpl(): FeatureFlagManager
    fun provideFirebaseAnalyticsImpl(): Analytics
    fun provideAdsManagerImpl(): AdsManager
    fun provideIosAdsDisplayer(): IosAdsDisplayer
}
