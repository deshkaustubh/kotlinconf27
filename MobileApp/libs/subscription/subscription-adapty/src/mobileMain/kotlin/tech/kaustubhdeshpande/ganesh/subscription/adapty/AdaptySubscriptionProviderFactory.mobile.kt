package tech.kaustubhdeshpande.ganesh.subscription.adapty

import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProvider
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderFactory
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderUi

internal actual val subscriptionProviderFactory: SubscriptionProviderFactory
    get() =
        object : SubscriptionProviderFactory {
            override fun createProvider(): SubscriptionProvider = AdaptySubscriptionProvider()

            override fun createProviderUi(): SubscriptionProviderUi = AdaptySubscriptionProviderUi()
        }
