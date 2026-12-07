package tech.kaustubhdeshpande.ganesh.subscription.revenuecat

import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderFactory

val SubscriptionProviderFactory.Companion.RevenueCat: SubscriptionProviderFactory
    get() = subscriptionProviderFactory

internal expect val subscriptionProviderFactory: SubscriptionProviderFactory
