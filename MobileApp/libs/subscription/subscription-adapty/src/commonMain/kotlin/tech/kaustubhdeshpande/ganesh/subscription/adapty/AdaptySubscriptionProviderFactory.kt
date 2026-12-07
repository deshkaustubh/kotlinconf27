package tech.kaustubhdeshpande.ganesh.subscription.adapty

import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderFactory

val SubscriptionProviderFactory.Companion.Adapty: SubscriptionProviderFactory
    get() = subscriptionProviderFactory

internal expect val subscriptionProviderFactory: SubscriptionProviderFactory
