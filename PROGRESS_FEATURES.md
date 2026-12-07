# Features — Existing app identity

**Source of truth:** `AiGuidelines/project/prd.md` · `AiGuidelines/project/user_flow.md` · `AiGuidelines/project/ui_ux.md`
**Status key:** `[ ]` not started · `[~]` in progress · `[x]` done

## Models
- [x] `Pooja` — scaffolded ☑ · real columns + mappers ☑ · DAO queries ☐
- [x] `PoojaStep` — scaffolded ☑ · real columns + mappers ☑ · DAO queries ☑
- [x] `PoojaCompletion` — scaffolded ☑ · real columns + mappers ☑ · DAO queries ☑
- [x] `DevotionalItem` — scaffolded ☑ · real columns + mappers ☑ · DAO queries ☑

## Screens
- [x] `Today` — scaffolded ☑ · UI per `ui_ux.md` ☑ · nav callbacks wired ☑
- [x] `PoojaGuide` — scaffolded ☑ · UI per `ui_ux.md` ☑ · nav callbacks wired ☑
- [x] `AartiLibrary` — scaffolded ☑ · UI per `ui_ux.md` ☑ · nav callbacks wired ☑

## Screens that ship with the kit (brand them to this product)
- [x] **onboarding** — copy/steps rebuilt from `AiGuidelines/project/onboarding.md`
- [ ] **paywall** — leave hidden because the MVP is fully free
      (`PREMIUM_FEATURES_ENABLED=false`). Monetization copy is deferred to Phase 4.

## Optional building blocks
- [ ] Stored setting — local preference for daily goal
- [ ] Device permission — notification reminder (deferred with reduced MVP scope)

## Validation
- [x] `run-quality-gates` passes (spotless, tests, Android debug build)
- [x] Developer ran the app and confirmed the Today, Pooja, and Aartis flows

## Later additions
- FestivalCalendar
- ReminderSettings
- Favorites persistence
