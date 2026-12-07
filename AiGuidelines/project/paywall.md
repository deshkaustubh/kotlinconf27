# Paywall

This app's monetization strategy. The paywall converts the motivation built in onboarding into a
trial/purchase — **by honest means only** (no fake scarcity, no buried cancel, no misleading "free").
Fill the `TAILOR PER APP` blanks; the rest are strong defaults.

> Code lives in
> `MobileApp/shared/src/commonMain/kotlin/tech/kaustubhdeshpande/ganesh/presentation/screens/paywall/`
> — `SubscriptionPaywallScreen.kt`, `creditpack/CreditPackPaywallScreen.kt`,
> `remotepaywall/RemotePaywallScreen.kt`, and `PaywallUiStateMapper`.

## Primary model

KMPStarterKit ships **subscription** + **credit-pack** + a remote (Adapty/RevenueCat) paywall. Decide
which the first paywall leads with — don't weight both equally if one is primary.

**Primary model + why:** No paywall in the MVP. The complete worship loop is free, so monetization
must not interrupt onboarding or block daily pooja. Subscription and credit-pack decisions are deferred
until the MVP demonstrates a feature that genuinely warrants a premium tier.

## Placement

Show the primary paywall at the **post-onboarding motivation peak** (after value is demonstrated),
not as a cold launch wall. Reuse the goal captured in onboarding ("To help you *{goal}*, your plan
includes…").

## Offer architecture

- **Hook** — risk-free framing (free trial).
- **Anchor** — the monthly price.
- **Discount** — annual presented against the monthly anchor, savings made explicit.
- **Backup** — a smaller fallback offer for users who decline, where appropriate.

**TODO(monetization) — prices & packages:** no prices or store products in Phase 1.

## Trial framing

A real tradeoff: short trials (3-day) create urgency for impulse/utility apps; longer trials
(~17–32 days) tend to convert higher for considered purchases. State terms honestly: "X days free,
then $Y/period. Cancel anytime."

**TODO(monetization) — trial length:** not applicable until premium features and store products exist.

## Credit packs

Clear per-unit value; **honest** anchoring (highlight the genuine best-value pack, never a fake one);
correct PPP (purchasing-power) pricing per region via `PaywallUiStateMapper`.

**TODO(monetization) — credit packs:** not applicable while `PREMIUM_FEATURES_ENABLED` is false.

## CTA & trust

One primary action with a benefit-oriented label (never a bare "Subscribe"). Renewal/cancel terms
visible and truthful; restore accessible. See `AiGuidelines/agents/paywall_designer.md` for the
variation copy brief.

## Measure

Instrument: paywall impressions, trial starts, trial→paid, restore, cancel. Also consider
multi-surface prompts at genuine high-intent moments (see `virality_loops.md`).

> Paywall architecture, the offer/trial science, and the reviewer's rubric live in
> `AiGuidelines/loop/CONVERSION_PLAYBOOK.md` when the self-improve loop is installed.
