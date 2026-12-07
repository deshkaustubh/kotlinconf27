package tech.kaustubhdeshpande.ganesh.subscription.revenuecat

import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProvider
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderFactory
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderUi

internal actual val subscriptionProviderFactory: SubscriptionProviderFactory
    get() =
        object : SubscriptionProviderFactory {
            override fun createProvider(): SubscriptionProvider = RevenueCatSubscriptionProvider()

            override fun createProviderUi(): SubscriptionProviderUi = RevenueCatSubscriptionProviderUi()
        }
