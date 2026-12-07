# PRD

## Goal
Help Indian and overseas Hindus maintain a consistent, informed Ganpati devotion practice through daily worship guidance, aartis, rituals, and festival reminders.

## Target Audience
- Indian and overseas Hindus who practice Ganpati devotion at home or in a community.
- Users seeking a simple companion for daily pooja, mantra and aarti access, and festival preparation.
- Beginners who need step-by-step ritual guidance and experienced devotees who want a convenient daily reference.
- Mobile users who value calm, respectful devotional content and offline-friendly core features.

## Core Features
1. **Today**
   - Purpose: Give every user one clear, useful worship action when they open the app.
   - Key Elements: Daily Ganpati greeting, today's pooja checklist, upcoming ritual or festival, and quick links to aarti and mantra content.
   - Expected User Actions: Review the daily guide, mark pooja steps complete, open a ritual, or set a reminder.

2. **Pooja Guide**
   - Purpose: Make basic Ganpati worship approachable and consistent.
   - Key Elements: Step-by-step preparation, offerings, mantra, prayer, and completion guidance.
   - Expected User Actions: Choose a pooja, read each step, mark completion, and repeat it on another day.

3. **Aarti and Mantra Library**
   - Purpose: Provide reliable devotional text for daily worship.
   - Key Elements: Categorized Ganpati aartis and mantras, readable prayer text, optional transliteration, and favorites.
   - Expected User Actions: Browse or search, open an item, save favorites, and use the text during worship.

4. **Festival Calendar**
   - Purpose: Help users prepare for Ganesh Chaturthi and relevant devotional occasions.
   - Key Elements: Upcoming festival dates, countdown, preparation reminders, and concise event guidance.
   - Expected User Actions: View festival details and enable a local reminder.

5. **Reminders**
   - Purpose: Support recurring devotion without creating pressure or guilt.
   - Key Elements: Local notification permission, configurable daily reminder time, and one-tap access to today's pooja.
   - Expected User Actions: Choose a reminder time, enable or disable reminders, and open the app from a notification.

## Monetization
- MVP is fully free; all core content and features are unlocked.
- `PREMIUM_FEATURES_ENABLED` remains false for local MVP development.
- No subscription, credit pack, ad, or account is required to complete the core loop.
- Future premium decisions are deferred unless a clear content or product need appears.

## Competitors
- Major Indian devotional apps — Strengths: large libraries and established brands / Weaknesses: often broad, cluttered, or oriented toward many deities.
- Festival countdown apps — Strengths: useful dates and simple alerts / Weaknesses: limited worship guidance and poor daily continuity.
- Mantra and aarti libraries — Strengths: rich prayer text / Weaknesses: weak personalization and no guided daily practice.
- Temple websites and WhatsApp groups — Strengths: community authenticity / Weaknesses: fragmented schedules and no persistent app loop.

## Unique Selling Points
- Combines today's worship, guided pooja, prayer content, festivals, and reminders in one focused app.
- Presents a calm, warm path from first launch to a completed daily devotional action.
- Keeps the experience respectful and practical rather than content-heavy or gamified.
- Works as a complete local-first MVP before accounts or cloud services are added.

## Technical Notes
- Android, iOS, JVM Desktop, and Web targets remain in scope.
- MVP data is local: pooja steps, prayer text, festival records, favorites, and reminder preferences.
- Room stores structured devotional content and user progress; DataStore stores preferences.
- Notifications use the app permission wrapper and remain local in Phase 1.
- No Firebase, auth, backend, or subscription SDK is required for the MVP loop.
- Core screens should remain usable offline after content ships with the app.

## Design Guidelines
- Warm, reverent, temple-inspired visual identity.
- Primary palette: deep marigold, saffron, warm red, cream, and restrained green accents.
- Elegant, readable typography with a clear hierarchy and generous spacing.
- Traditional Ganpati motifs should support usability, never obscure text or controls.
- Accessibility: strong text contrast, 48dp minimum touch targets, and clear non-color status cues.
- Motion should be subtle and respectful: gentle fades, calm reveals, and low-distraction completion feedback.
