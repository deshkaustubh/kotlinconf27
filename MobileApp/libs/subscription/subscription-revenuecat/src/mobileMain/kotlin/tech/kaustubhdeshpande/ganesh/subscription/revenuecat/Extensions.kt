package tech.kaustubhdeshpande.ganesh.subscription.revenuecat

import com.revenuecat.purchases.kmp.models.CustomerInfo
import tech.kaustubhdeshpande.ganesh.subscription.api.GrantedAccess
import tech.kaustubhdeshpande.ganesh.subscription.api.SubscriptionProviderUser

internal fun CustomerInfo.asSubscriptionProviderUser(): SubscriptionProviderUser {
    val grantedAccesses =
        entitlements.active.values.associate { entitlement ->
            entitlement.identifier to
                GrantedAccess(
                    id = entitlement.identifier,
                    expirationDateMillis = entitlement.expirationDateMillis,
                    isLifetime = entitlement.expirationDateMillis == null && entitlement.willRenew,
                    willRenew = entitlement.willRenew,
                    productIdentifier = entitlement.productIdentifier,
                )
        }

    return SubscriptionProviderUser(
        grantedAccesses = grantedAccesses,
        activeSubscriptionIds = activeSubscriptions,
    )
}
