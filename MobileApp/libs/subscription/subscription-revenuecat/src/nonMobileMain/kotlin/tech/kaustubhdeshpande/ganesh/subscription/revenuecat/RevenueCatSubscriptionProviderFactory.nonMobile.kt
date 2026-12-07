package tech.kaustubhdeshpande.ganesh.subscription.revenuecat

import tech.kaustubhdeshpande.ganesh.subscription.api.NoOpSubscriptionProvider
import tech.kaustubhdeshpande.ganesh.subscription.api.NoOpSubscriptionProviderUi
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProvider
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderFactory
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderUi

internal actual val subscriptionProviderFactory: SubscriptionProviderFactory
    get() =
        object : SubscriptionProviderFactory {
            override fun createProvider(): SubscriptionProvider = NoOpSubscriptionProvider

            override fun createProviderUi(): SubscriptionProviderUi = NoOpSubscriptionProviderUi
        }
