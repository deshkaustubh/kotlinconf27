# Onboarding

This app's onboarding strategy. Onboarding exists to **capture intent, build commitment, and deliver
a first taste of value** before any ask — then hand off to the paywall at the motivation peak
(see `paywall.md`). Fill the `TAILOR PER APP` blanks for your product; the rest are strong defaults.

> Code lives in
> `MobileApp/shared/src/commonMain/kotlin/tech/kaustubhdeshpande/ganesh/presentation/screens/onboarding/`
> (`OnBoardingScreen.kt` + `OnBoardingScreenVariation1/2.kt`, `OnBoardingUiState.kt`).

## Pattern choice

Pick the shape that fits *this* app — not "more screens" by default:

- **Short emotional (3–4 screens):** hook → problem → transformation → soft offer. Best for a simple,
  self-evident value prop and warm traffic. This is the default `OnBoardingScreen` shape.
- **Questionnaire / quiz-led (9–20 screens):** promise → trust → goal → profile → micro-progress →
  personalized plan → first taste of value → recap → paywall. Best when personalization meaningfully
  changes the experience and traffic is colder/paid.

**Chosen pattern + why:** Short emotional, 4 screens — the app's value is immediately understandable
and the core flow should lead quickly to one real worship action.

## The levers (apply in priority order)

1. **Capture the goal, surface it on the paywall.** Ask the user's primary goal early and echo it at
   the ask. Usually the single biggest lever.
   - **Goal-capture question:** "What would you like this app to help you with?" Options: "Build a
     daily pooja habit", "Learn aartis and rituals", "Stay ready for festivals", or "Everything in one
     place".
2. **Value before the ask.** Let the user *use the core mechanic once* (a real sample/output), not a
   passive tour, before signup or paywall.
   - **First-taste moment:** Preview and complete the first step of today's Ganpati pooja, then return
     to Today with a clear progress state.
3. **Permission priming.** Precede every system permission with a benefit-framed screen; never open
   with a permission wall.
   - **Permissions & benefit framing:** Notifications are optional. Prime with "A gentle daily
     reminder can help you keep your pooja time" before requesting permission.
4. **Micro-progress & low friction.** Step indicator, light positive feedback; no forced account
   creation before value; offer a skip/guest path; only collect fields that change the experience.

## Copy & consistency

- Keep the promise consistent from ad → onboarding → paywall.
- Headlines short and benefit-led; conversational, not corporate (see
  `AiGuidelines/agents/onboarding_designer.md` for the screen-by-screen copy brief).
- **Top 3 pain points:** forgetting daily pooja, difficulty finding reliable step-by-step guidance,
  and missing Ganesh Chaturthi or festival preparation dates.

## Measure

Instrument: onboarding completion rate, per-step drop-off, and which step loses the most users.
A change with no measurable funnel is a change you can't judge — add the events first.

> Conversion principles, the pattern toolkit, and the reviewer's rubric live in
> `AiGuidelines/loop/CONVERSION_PLAYBOOK.md` when the self-improve loop is installed.
