# User Flow

## Screens
1. **Onboarding**
   - Purpose: Introduce the devotional experience and explain the first useful action.
   - Key Elements: Warm Ganpati story, goal choice, daily pooja preview, and notification benefit.
   - Expected Actions: Continue, choose a practice goal, preview today's pooja, optionally enable reminders.

2. **Today**
   - Purpose: Be the user's primary daily entry point.
   - Key Elements: Welcome, daily pooja checklist, featured aarti, festival countdown, and reminders.
   - Expected Actions: Start pooja, open aarti, enable a reminder, or view the festival calendar.

3. **Pooja Guide**
   - Purpose: Lead the user through a complete ritual without ambiguity.
   - Key Elements: Step list, preparation, offerings, prayer text, progress, and completion state.
   - Expected Actions: Move between steps, mark steps complete, save progress, or finish the pooja.

4. **Aarti and Mantra Library**
   - Purpose: Make devotional texts easy to find and read.
   - Key Elements: Search, categories, favorites, transliteration, and text presentation.
   - Expected Actions: Search or browse, open a text, favorite it, and share when implemented.

5. **Festival Calendar**
   - Purpose: Show upcoming occasions and practical preparation.
   - Key Elements: Upcoming and past festivals, countdown, date details, and local reminders.
   - Expected Actions: Open a festival, set a reminder, or return to today's devotion.

6. **Reminders**
   - Purpose: Configure consistent but unobtrusive daily prompts.
   - Key Elements: Daily toggle, time picker, benefit explanation, and permission state.
   - Expected Actions: Enable notifications, set a time, and save preferences.

## User Flow
1. App launch -> Onboarding story -> Practice goal selection -> Today's pooja preview -> Today.
2. Today -> Start daily pooja -> Pooja Guide steps -> Complete pooja -> Today with completion state.
3. Today -> Featured aarti -> Aarti detail -> Back to Today or favorites.
4. Today -> Festival calendar -> Festival detail -> Set reminder -> Calendar.
5. Today or settings -> Reminders -> Select time -> Enable notification -> Confirmation.
6. Returning user -> Today -> Resume incomplete pooja or continue a saved favorite.

### Alternative paths
- Notifications denied: show the saved reminder preference as off and explain how to enable it in settings.
- No favorite content: show a neutral empty state with one action to browse the library.
- No upcoming festival: show the next devotional practice rather than an empty countdown.
- App first opened outside a festival: focus on daily pooja and the aarti library.

## Navigation Structure
- Primary Navigation: Bottom navigation for Today, Pooja, Aarti, and Festivals.
- Secondary Navigation: Cards and quick links on Today; back navigation within detail screens.
- Reminder entry point: Available from Today and the dedicated reminders screen.
