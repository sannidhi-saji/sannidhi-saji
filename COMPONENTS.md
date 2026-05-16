# Jatre — Namma Pride: How the App Is Built

Welcome! This document explains every single piece of the **Jatre — Namma Pride** Android app in plain English. No programming experience is needed to read this. If you have never written a line of code in your life, this document is for you.

**What is Jatre?**
Jatre is a mobile app for your phone (Android) that helps visitors navigate and enjoy the Kempamma Jatre — a traditional village fair held in Dharwad, Karnataka. It shows event schedules, a map of the fairgrounds, safety alerts, lost-and-found notices, cultural stories, parking availability, and lets visitors rate their experience.

---

## Before We Begin: How an Android App Works — A Simple Analogy

Before diving into each piece, here is a quick mental model to help everything make sense.

### Think of the app like a restaurant

| Restaurant | App equivalent |
|---|---|
| The building itself | Your Android phone |
| Each room (dining, kitchen, takeaway) | Each screen in the app |
| The menu | The list of things the app can do |
| A waiter | The part of the app that sends your request to the server |
| The kitchen | The **server** (a computer running in the cloud, always on, at `jatre-server.onrender.com`) |
| The food that comes back | The **data** — events, alerts, stories, parking info |
| Your receipt / membership card | The **session token** — proof you are logged in |

### What is a "file"?
A file in programming is like a page in a recipe book. Each page has a specific recipe (set of instructions). In this app, each `.kt` file (files ending in `.kt` are written in a language called **Kotlin**) is one such recipe page. There are 24 recipe pages in this app.

### What is a "screen"?
A screen is one full view you see on your phone. The app has 11 screens total. You move between them by tapping buttons or the navigation bar at the bottom.

### What is a "component"?
A component is a reusable building block — like a LEGO brick. Once you define a brick (say, a "card"), you can use that same brick on many different screens without re-designing it every time.

### What is "state"?
State is the current condition of the screen — like a whiteboard that the screen constantly updates. For example: "Is the user logged in? Yes." or "Which day is selected in the schedule? Day 2." Every time the whiteboard changes, the screen automatically redraws itself to show the new information.

In the explanations below, state variables are described as **sticky notes** — small labels stuck on the whiteboard with a value written on them.

### What is the "server"?
The server is a separate computer running 24/7 on the internet. It stores all the event data, alerts, stories, etc. The app on your phone asks the server for information, the server looks it up and sends it back. This is exactly like placing an order with a waiter — you ask, the kitchen prepares, the waiter brings it back.

---

## Part 1 — The Building Blocks (Colors, Text, and Theme)

These three files form the visual "style guide" of the entire app. They are not screens — the user never sees them directly. But every color, font, and visual decision in the app flows from these three files.

---

### 1. Colors — `Color.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/theme/Color.kt`

#### What is this file?
This file is the app's **colour palette** — a list of 13 named colours used everywhere in the app, so that every screen looks consistent.

#### Real-world analogy
Imagine an interior designer who, before decorating any room in a hotel, writes down a list of exactly 13 paint colours and gives each one a name. Every painter working on the hotel must only use colours from that list. This file is that list.

#### Why name colours?
Without names, a programmer has to remember that the orange brand colour is `#E8621A`. If they mistype even one character, the colour is wrong. By naming it `Primary`, they just write `Primary` and always get the right orange. It also means: if you ever want to change the brand orange to a different shade, you change it in *this one file* and every screen in the app updates automatically.

#### The full colour palette

| Name | Hex Code | What it looks like | Where it is used |
|---|---|---|---|
| `Primary` | `#E8621A` | Warm deep orange | Main buttons, active navigation items, event badge borders, links |
| `Accent` | `#F5A623` | Golden amber/yellow | Gradient highlights, quick-action card accents |
| `JatreGreen` | `#1B6B3A` | Dark forest green | "Ongoing" event status, found-item badges, cultural section |
| `Cream` | `#FDF6E3` | Warm off-white (like aged paper) | Background of most screens |
| `Maroon` | `#8B1A1A` | Deep dark red | Gradient start colour, lost-item badges, temple marker on map |
| `AlertRed` | `#D93025` | Bright emergency red | Error messages, emergency alert cards, full-parking indicator |
| `CardWhite` | `#FFFFFF` | Pure white | Card backgrounds, bottom navigation bar background |
| `TextDark` | `#1A0A00` | Very dark brown-black | Main body text, headings |
| `Muted` | `#7A6355` | Warm medium grey-brown | Secondary text, placeholders, unselected navigation labels |
| `Border` | `#E8D5BE` | Light warm beige | Card outlines, dividers between items |
| `StatusDot` | `#2ECC71` | Bright lime green | The "live now" pulsing dot on the Home screen hero banner |
| `Blue` | `#1565C0` | Strong blue | Upcoming events, parking marker, sports badge |
| `Purple` | `#7B1FA2` | Rich purple | Religious event badge, "Rate Event" quick-action |

#### Connections
Every single screen in the app imports from this file. Change any colour here and it changes everywhere.

---

### 2. Text Styles — `Type.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/theme/Type.kt`

#### What is this file?
This file defines the **typography** (text styles) of the app — how big text is, how bold it is, and what font family is used.

#### Real-world analogy
Think of this as the style guide a newspaper editor gives to all writers: "Headlines must be 32pt bold. Subheadings must be 22pt semi-bold. Body text must be 14pt regular." Every article in the paper follows these rules so everything looks consistent.

#### Why not just pick a font size on the spot?
Because consistency matters. If every screen picks its own sizes randomly, some text will be huge, some tiny, and the app will look amateur. By defining named styles once, every screen just says "use `titleLarge` here" and gets the right result.

#### The complete typography scale

| Style name | Size | Weight | Where it appears |
|---|---|---|---|
| `displayLarge` | 32sp | Extra Bold | App name "Jatre" on splash and login screens |
| `titleLarge` | 22sp | Bold | Screen section headers ("Event Schedule") |
| `titleMedium` | 18sp | Semi-Bold | Top bar titles |
| `titleSmall` | 15sp | Semi-Bold | Card titles, event names |
| `bodyLarge` | 14sp | Normal | Main body text, story content |
| `bodyMedium` | 13sp | Normal | Secondary info, card subtitles |
| `bodySmall` | 12sp | Normal | Timestamps, hints, helper text |
| `labelSmall` | 10sp | Bold | Badge labels (like "LIVE", "EMERGENCY") |

> **What is "sp"?** "sp" stands for "scale-independent pixels." It is a size unit that automatically gets bigger or smaller based on the phone's accessibility font-size setting. So if a visually impaired user sets their phone to "Large Text," all text in the app grows proportionally.

#### The font family
All text uses `FontFamily.SansSerif` — the clean, modern font built into Android. No custom fonts are downloaded or installed. This keeps the app small and fast to load.

#### Connections
`Type.kt` is consumed by `Theme.kt` (file 3), which feeds it into the entire app.

---

### 3. The Theme — `Theme.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/theme/Theme.kt`

#### What is this file?
This file **combines** the colour palette (file 1) and the typography scale (file 2) into one unified "theme" object called `JatreTheme`, and then **wraps the entire app** in it.

#### Real-world analogy
Imagine that Colors.kt is a can of paint and Type.kt is a font manual. Theme.kt is the design director who takes both, signs off on them as the official Jatre style, and hands a copy to every room in the hotel, saying: "Use these and only these."

#### What does it actually do?
It creates a **Material Design colour scheme** (Google's design system for Android). This scheme tells every button, card, and text field across the entire app what colours to use in different situations (normal state, error state, disabled state, etc.).

#### The colour mappings

| Material role | Jatre colour | Meaning |
|---|---|---|
| `primary` | `Primary` (orange) | Main interactive elements — buttons, links, active states |
| `secondary` | `Accent` (amber) | Secondary highlights |
| `background` | `Cream` | The background of every screen |
| `surface` | `CardWhite` | The background of cards, sheets, dialogs |
| `onPrimary` | `CardWhite` | Text/icons drawn *on top of* an orange button |
| `onBackground` | `TextDark` | Text drawn on the cream background |
| `onSurface` | `TextDark` | Text drawn on a white card |
| `error` | `AlertRed` | Error messages, invalid form fields |
| `outline` | `Border` | Card borders |

#### The `JatreTheme` wrapper
The main function in this file is called `JatreTheme`. It works like a picture frame — you put the whole app inside it and every component inside automatically inherits the colours and typography without needing to be told individually.

#### Connections
`JatreTheme` is called in `MainActivity.kt` (file 24), which is the very first thing that runs when the app opens.

---

## Part 2 — Shared Pieces Used Everywhere

These four files define reusable building blocks — components that appear on multiple screens. They are built once and reused many times.

---

### 4. Top Bar — `TopBar.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/components/TopBar.kt`

#### What is this file?
This file defines the **header bar** that appears at the top of most screens — the strip showing the screen's title, an optional back arrow, and an optional icon on the right.

#### Real-world analogy
Like the header on a newspaper page: left edge has the paper's name (or a back arrow), centre has the section title, right edge might have a search icon. Every page of the newspaper has this strip, but the content changes per page.

#### What the user sees
A horizontal strip across the top of the screen. Depending on how it is configured:
- **Left side:** Either a back arrow (← to go to the previous screen) or just a small empty space.
- **Centre:** The screen title in bold, with an optional smaller subtitle below it.
- **Right side:** Optionally, an icon button (e.g., a magnifying glass for search).
- **Colour mode:** The bar is either in **dark mode** (a diagonal gradient from deep Maroon through orange Primary to golden Accent, with white text) or **light mode** (plain white background with dark text). The majority of screens use dark mode.

#### How it works — step by step
1. The screen that uses this bar tells it: "Title = 'Event Schedule', Subtitle = 'Kempamma Jatre 2025', dark = true, show a search icon on the right."
2. The bar checks: is `dark = true`? Yes → paint the background with the Maroon→Primary→Accent gradient. Text colour = white.
3. Is `onBack` provided? No → draw a small spacer. Yes → draw a back arrow button; when tapped, run the provided "go back" action.
4. Draw the title and subtitle in the centre column.
5. Is `rightIcon` provided? Yes → draw an icon button on the right.

#### The inputs it accepts (called "parameters")

| Parameter | What it does | Required? |
|---|---|---|
| `title` | The main heading text | Yes |
| `subtitle` | Optional smaller text below the title | No |
| `onBack` | A "go back" action; if provided, shows a ← arrow | No |
| `rightIcon` | An icon to show on the right side | No |
| `onRight` | What happens when the right icon is tapped | No |
| `dark` | `true` = gradient background + white text; `false` = white background + dark text | No (defaults to `false`) |

#### Colours used
- Dark mode: Background = `Brush.linearGradient(Maroon, Primary, Accent)` — a smooth diagonal fade from deep red through orange to gold.
- Light mode: Background = solid `CardWhite`.
- Dark mode text: pure `Color.White`.
- Dark mode subtitle: `Color.White` at 80% opacity (slightly transparent).
- Light mode text: `TextDark`.
- Light mode subtitle: `Muted`.

#### Connections
Used by: `ScheduleScreen`, `MapScreen`, `AlertsScreen`, `FeedbackScreen`, `LostFoundScreen`, `CulturalScreen`, `ParkingScreen`.

---

### 5. Card — `JatreCard.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/components/JatreCard.kt`

#### What is this file?
This file defines the **standard card** used throughout the app — the rounded white rectangle that contains a piece of content (an event, an alert, a parking zone, a cultural story, etc.).

#### Real-world analogy
Imagine a stack of identical index cards in a stationery shop. Every card has the same size, the same rounded corners, the same cream-coloured border. You can write different content on each one, but the card itself always looks the same. `JatreCard` is that blank index card.

#### What the user sees
A white rectangle with:
- Rounded corners (16dp radius — quite rounded, friendly appearance).
- A very thin warm-beige border.
- A subtle shadow (2dp elevation) making it appear to float slightly above the background.
- The content you put inside it (text, icons, buttons — whatever the screen decides).

#### How it works — step by step
1. A screen says: "Give me a JatreCard here, and put an event title and location inside it."
2. `JatreCard` draws the white rounded rectangle with shadow and border.
3. It then draws whatever content the screen specified inside the rectangle.
4. If the screen also says "and make it tappable (call `onClick`)", the card also detects finger taps and runs the provided action. If no tap action is given, it is just a visual container (not interactive).

#### Why does it handle the tappable/non-tappable split?
Material Design's `Card` component with `onClick` draws differently than without — specifically, it adds a ripple (the circular spreading animation when you tap). So `JatreCard` checks if `onClick` was provided: if yes, it uses the interactive version; if no, it uses the display-only version.

#### Inputs it accepts

| Parameter | What it does |
|---|---|
| `modifier` | Size and position adjustments from the parent screen |
| `onClick` | Optional: what happens when the user taps the card |
| `content` | The stuff inside the card (text, images, buttons, etc.) |

#### Colours used
- Background: `CardWhite` (pure white).
- Border: `Border` (warm beige, 1dp thick).
- Shadow: 2dp elevation (creates a subtle grey shadow below).

#### Connections
Used on almost every screen: `HomeScreen`, `ScheduleScreen`, `MapScreen`, `FeedbackScreen`, `LostFoundScreen`, `CulturalScreen`, `ParkingScreen`.

---

### 6. Badge — `Badge.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/components/Badge.kt`

#### What is this file?
This file defines a small **label pill** — a coloured chip of text used to categorise or tag items (like "LIVE", "EMERGENCY", "LOST", "Religious").

#### Real-world analogy
The sticky coloured labels in a library that categorise books: a red sticker means "reference only", green means "available", blue means "reserved." The `JatreBadge` is that sticker.

#### What the user sees
A small rounded pill containing text in ALL CAPS. The text has a specific colour, and the pill's background is the same colour but very faint (only 9.4% opacity) — so the pill feels coloured without being harsh. For example, a green "LIVE" badge has bright green text on a whisper-light green background.

#### How it works — step by step
1. A screen says: "Show a badge with label `'emergency'`, colour `AlertRed`."
2. The badge converts the label to uppercase: `"EMERGENCY"`.
3. It paints the background as `AlertRed` at 9.4% opacity.
4. It draws the text in full `AlertRed`, bold, at 10sp, with extra letter spacing for a "tag" feel.
5. Padding of 8dp left/right and 3dp top/bottom gives the pill its shape.

#### Inputs it accepts

| Parameter | What it does |
|---|---|
| `label` | The text to show (auto-uppercased) |
| `color` | The text colour — also determines the background tint |
| `bg` | Optional: override the background colour (defaults to `color` at 9.4% opacity) |

#### Colours — how the tint works
`bg = color.copy(alpha = 0.094f)` — `alpha` is transparency (0 = invisible, 1 = fully solid). At 0.094 it is barely visible — just a hint of colour behind the text. This keeps the badge subtle but readable.

#### Connections
Used by: `HomeScreen` (event status), `ScheduleScreen` (category), `AlertsScreen` (alert type), `LostFoundScreen` (lost/found/resolved), `CulturalScreen` (story category), `ParkingScreen` (spaces free).

---

### 7. Bottom Navigation Bar — `BottomNav.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/components/BottomNav.kt`

#### What is this file?
This file defines the **bottom navigation bar** — the strip of five icons at the very bottom of the screen that lets the user switch between the five main sections of the app.

#### Real-world analogy
Like the five tabs at the bottom of a food-delivery app (Home, Search, Orders, Cart, Profile). Tap one and you jump to that section. The currently active tab is highlighted.

#### What the user sees
A white bar at the bottom of the screen, 64dp tall (about 1.7cm on most phones), containing five items side by side:

| Icon | Label | Route |
|---|---|---|
| 🏠 House | Home | `home` |
| 📅 Calendar | Schedule | `schedule` |
| 🗺️ Map | Map | `map` |
| 🔔 Bell | Alerts | `alerts` |
| ⭐ Star | Feedback | `feedback` |

The **active item** shows:
- Icon tinted in `Primary` (orange).
- A small circular orange-tinted background behind the icon (32dp circle at 12% opacity).
- Label text in `Primary` at semi-bold weight.

**Inactive items** show:
- Icon tinted in `Muted` (warm grey).
- No background circle.
- Label in `Muted` at normal weight.

#### How it works — step by step
1. The app tells the bottom bar: "The current route is `'schedule'`."
2. The bar loops through its five items. For each one, it checks: does `currentRoute == item.route`? If yes → paint it as selected (orange). If no → paint it as unselected (grey).
3. When the user taps an item, the bar calls the `onNav` function provided by the app, passing the tapped route string (e.g., `"map"`). The navigation system then switches the screen.

#### The nav items list
At the top of this file is a list called `navItems`:
```
navItems = [
  { route: "home",     icon: Home icon,          label: "Home"     },
  { route: "schedule", icon: Calendar icon,       label: "Schedule" },
  { route: "map",      icon: Map icon,            label: "Map"      },
  { route: "alerts",   icon: Notifications icon,  label: "Alerts"   },
  { route: "feedback", icon: Star icon,           label: "Feedback" },
]
```
This list is also used by the navigation system (NavGraph.kt) to know which routes to show the bottom bar on.

#### Inputs it accepts

| Parameter | What it does |
|---|---|
| `currentRoute` | The string name of the currently visible screen |
| `onNav` | Called with the route string when the user taps an item |

#### Colours used
- Bar background: `CardWhite`.
- Selected icon tint: `Primary`.
- Selected circle background: `Primary` at 12% opacity.
- Unselected icon tint: `Muted`.
- Material's built-in "indicator colour": set to `Color.Transparent` (hidden — the custom circle above replaces it).

#### Connections
Controlled by `NavGraph.kt`, which shows/hides it depending on the current screen.

---

## Part 3 — Screens: What You See

Each screen is a full-page view the user interacts with. Here are all 11 screens in detail.

---

### 8. Splash Screen — `SplashScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/SplashScreen.kt`

#### What is this file?
The very first thing the user sees when they open the app — a branded loading screen that shows for 2.5 seconds before automatically moving on.

#### Real-world analogy
Like the curtain rising in a theatre before the show begins. It builds anticipation, sets the visual tone, and hides the moment the app is "getting ready" in the background.

#### What the user sees
A full-screen gradient background (deep Maroon at top-left, flowing through orange Primary, ending in golden Accent at bottom-right). In the centre:

1. A lantern emoji 🏮 (64sp — large, prominent).
2. The word **"Jatre"** in large, extra-bold white text.
3. Kannada text **"ನಮ್ಮ ಹೆಮ್ಮೆ"** (meaning "Our Pride") in semi-bold white at 80% opacity.
4. The translation **"Namma Pride"** in smaller white text at 70% opacity.
5. The tagline **"Your digital companion for village fairs"** in even smaller white text at 60% opacity.
6. Below, three small dots that bounce in sequence (like an animated loading indicator).

#### How the bouncing dots work
There are three circular dots. Each one independently pulses (grows from normal size to 1.5× size and back). The three pulses are staggered 200 milliseconds apart, so they appear to "wave." This animation loops infinitely.

- Dot 1: faintest (40% white opacity). Starts pulsing immediately.
- Dot 2: medium (60% white opacity). Starts 200ms later.
- Dot 3: brightest (80% white opacity). Starts 400ms later.

#### How it works — step by step
1. The screen appears with the gradient background.
2. An invisible timer starts counting down 2,500 milliseconds (2.5 seconds).
3. While the timer counts, the three dots bounce continuously.
4. When 2.5 seconds pass, the screen calls `onDone()` — a signal to the navigation system.
5. The navigation system checks: is the user already logged in? If yes → go to **Home Screen**. If no → go to **Login Screen**. (The splash screen itself does NOT make this decision — it just says "I'm done, you decide.")

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `infiniteTransition` | Controls all the looping animations | Starts when screen appears, never stops |
| `scale` (per dot) | The current size of each dot (1.0 = normal, 1.5 = big) | The animation engine updates it 60 times per second |

#### No server communication
This screen does not talk to the server. It is purely visual.

#### Colours used
- Background: `Brush.linearGradient(Maroon, Primary, Accent)` — a diagonal colour gradient.
- All text: `Color.White` at various opacity levels.
- Dots: `Color.White` at 40%, 60%, 80% opacity.

#### Connections
When done, calls `onDone()` → `NavGraph.kt` decides whether to go to `LoginScreen` or `HomeScreen`.

---

### 9. Login Screen — `LoginScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/auth/LoginScreen.kt`

#### What is this file?
The screen where a returning user types their email and password to sign into the app.

#### Real-world analogy
Like the entrance desk of a members-only club. You show your membership card (email) and PIN (password), the receptionist checks against the records, and either lets you in or says "sorry, that's wrong."

#### What the user sees
The same Maroon→Primary→Accent gradient background as the splash screen. Centered on this colourful background is a floating white card with:

- At the top (above the card): 🏮 emoji, "Jatre" title, "ನಮ್ಮ ಹೆಮ್ಮೆ" subtitle.
- Inside the card:
  - "Sign In" heading.
  - **Email field** — a bordered input box with the label "Email". The phone's keyboard automatically switches to email mode (with `@` prominent).
  - **Password field** — a bordered input box with dots instead of actual characters. Has an eye icon on the right — tapping it toggles between showing/hiding the password.
  - If something goes wrong: a red error message appears between the password field and the button.
  - **Sign In button** — large, full-width, orange, rounded pill shape.
    - While waiting for the server: shows a small spinning circle instead of text.
    - When done: shows "Sign In" text.
  - **"Don't have an account? Register"** link at the bottom.

#### How it works — step by step
1. User types their email.
2. User types their password. They can tap the eye icon to check what they typed.
3. User taps "Sign In".
4. The app checks: are both fields filled in? If either is empty → show error message "Please fill in all fields." Stop here.
5. Both fields filled → show spinner on button, disable the button (prevents double-tapping).
6. The app sends the email and password to the server (like a waiter taking the order to the kitchen). It waits.
7. **If the server says "correct":** The server sends back a token (a secret code proving identity) and the user's name. The app saves these, hides the spinner, and navigates to **Home Screen**. The login screen is permanently removed from history (so pressing "back" won't return to it).
8. **If the server says "wrong":** The app hides the spinner, shows the error "Invalid credentials. Please try again."

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `email` | Whatever the user typed in the email field | User typing |
| `password` | Whatever the user typed in the password field | User typing |
| `passwordVisible` | `true` if showing password, `false` if dots | Tapping the eye icon |
| `loading` | `true` while waiting for the server | Set to `true` at step 5, back to `false` at step 7/8 |
| `error` | The error message text, or empty if no error | Set by validation or server failure; cleared when user starts typing |

#### Server communication
- Sends: `{ email: "user@email.com", password: "secret123" }` to `POST /auth/login`.
- Receives on success: `{ token: "abc-xyz-123", name: "Rahul" }`.
- Receives on failure: an error (HTTP status 401 Unauthorized).

#### Colours used
- Background: Maroon→Primary→Accent gradient.
- Card background: `CardWhite`.
- "Sign In" button: `Primary` (orange).
- Button text: `Color.White`.
- Spinner: `Color.White`.
- Error text: `AlertRed`.
- "Register" link: `Primary` (orange).
- Secondary text: `Muted`.

#### Connections
- On success → `NavGraph.kt` navigates to `HomeScreen`, saves session in `SessionManager`.
- "Register" link → navigates to `RegisterScreen`.

---

### 10. Register Screen — `RegisterScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/auth/RegisterScreen.kt`

#### What is this file?
The screen where a new user creates an account for the first time.

#### Real-world analogy
Like filling out a new membership form at that same club. You write your name, email, and choose a PIN — the receptionist creates your file.

#### What the user sees
Same gradient background as Login. The floating white card contains:
- "Create Account" heading.
- **Your Name** input field.
- **Email** input field (email keyboard).
- **Password** input field (dots, eye toggle).
- **Confirm Password** input field (dots, same eye toggle as password — they share the show/hide state).
- Error message area (red text).
- **Create Account** button (orange pill).
- **"Already have an account? Sign In"** link.

#### How it works — step by step
1. User fills in all four fields.
2. User taps "Create Account".
3. App checks — **in this exact order**:
   - Are any fields blank? → "Please fill in all fields."
   - Do the two passwords match? → "Passwords do not match."
   - Is the password fewer than 6 characters? → "Password must be at least 6 characters."
   - All checks pass → proceed.
4. Shows spinner, sends all four values to server.
5. **If server accepts:** receives token + name, saves session, navigates to **Home Screen** (removing both Register and Login from history).
6. **If server rejects:** shows the server's error message.

#### Why check client-side AND server-side?
Client-side checks (on the phone, steps 3a–3c) give instant feedback without waiting for the server. But the server also validates — because a malicious user could bypass the phone's checks entirely and send a raw request. Defence in depth.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds |
|---|---|
| `name` | Text in the name field |
| `email` | Text in the email field |
| `password` | Text in the first password field |
| `confirmPassword` | Text in the confirm password field |
| `passwordVisible` | Whether to show dots or actual characters (both password fields share this) |
| `loading` | Whether we are waiting for the server |
| `error` | The error message, or null if no error |

#### Server communication
- Sends: `{ email, password, name }` to `POST /auth/register`.
- Receives on success: `{ token, name }`.

#### Connections
- On success → `NavGraph.kt` navigates to `HomeScreen`.
- "Sign In" link → goes back to `LoginScreen`.

---

### 11. Home Screen — `HomeScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/HomeScreen.kt`

#### What is this file?
The main dashboard of the app — the first thing the user sees after logging in. It gives a quick overview of the fair: a hero banner, four shortcut buttons, live event previews, and a news teaser.

#### Real-world analogy
Like the front page of a newspaper or the lobby of a hotel — it gives you an at-a-glance summary of everything happening, with links to more detailed pages.

#### What the user sees (top to bottom)

**1. Hero Banner (gradient header)**
- Background: Maroon→Primary→Accent gradient.
- Top-left: "ಸ್ವಾಗತ · Welcome" (Kannada + English greeting) in small, faded white.
- Below that: **"Kempamma Jatre 2025"** in large, extra-bold white.
- Below that: a small green dot (the live indicator `StatusDot`) followed by "Live Now · Dharwad, Karnataka" in faded white.
- Top-right: the 🏮 lantern emoji, large (40sp).
- At the bottom of the banner: a semi-transparent white pill showing "May 2–5, 2025" on the left and "Day 1 of 4" on the right.

**2. Quick Action Grid**
Four buttons arranged in a 2×2 grid (two rows, two per row). Each is a `JatreCard` with an icon and label:

| Icon | Label | Colour | Destination |
|---|---|---|---|
| 🔍 Find | Lost & Found | Maroon | Lost & Found Screen |
| 📖 Book | Cultural Stories | JatreGreen | Cultural Stories Screen |
| 🅿️ Parking | Parking & Safety | Blue | Parking Screen |
| ⭐ Star | Rate Event | Purple | Feedback Screen |

**3. Live Events section**
- "Live Events" heading on the left, "See all →" link on the right.
- Up to three event cards fetched from the server (Day 1 events, first three).
- Each card shows: event name, location+time (small, grey), and a badge ("● LIVE" in green or "UPCOMING" in blue).

**4. Alert teaser strip**
A rounded strip at the bottom with a warning icon and the text "New Announcement — Rathotsava route changed — tap to view." Tapping it goes to the Alerts Screen.

#### How it works — step by step
1. Screen appears.
2. Immediately, the app asks the server: "Give me the events for Day 0 (index 0 = first day)."
3. The server responds with a list of events. The app keeps only the first 3.
4. Those three events appear as cards in the "Live Events" section.
5. The screen is displayed. Nothing more happens automatically.
6. If the user taps a quick-action card → navigate to that sub-screen.
7. If the user taps "See all" → navigate to Schedule Screen.
8. If the user taps the alert strip → navigate to Alerts Screen.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `events` | The list of events from the server | Server response at startup |

#### The private helper: `QuickActionCard`
At the bottom of this file is a smaller building block called `QuickActionCard`. It is a `JatreCard` with a coloured square icon box on the left and a label on the right. It is used four times (once per quick-action). Being defined here rather than in a separate file means it is only used by HomeScreen.

#### Server communication
- Asks: `GET /api/events?day=0`
- Receives: a list of event objects.
- Uses: only the first three (`.take(3)`).

#### Colours used
- Banner background: Maroon→Primary→Accent gradient.
- Screen background: `Cream`.
- Status dot: `StatusDot` (bright lime green).
- "Live" badge: `JatreGreen`.
- "Upcoming" badge: `Blue`.
- Alert strip: `Accent` at 13% and `Primary` at 10% (very faint warm gradient).
- Quick-action icon boxes: each coloured differently (see table above).

#### Connections
- Server → gets events.
- Quick-action cards → navigate to `LostFoundScreen`, `CulturalScreen`, `ParkingScreen`, `FeedbackScreen`.
- "See all" → `ScheduleScreen`.
- Alert strip → `AlertsScreen`.

---

### 12. Schedule Screen — `ScheduleScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/ScheduleScreen.kt`

#### What is this file?
The full event schedule for all four days of the fair, displayed as a vertical timeline that updates when the user switches days.

#### Real-world analogy
Like the printed programme booklet at a festival — it lists every event with its time, location, and status. But this one is interactive: you can flip between days by tapping tabs.

#### What the user sees (top to bottom)

**Top Bar:** "Event Schedule" / "Kempamma Jatre 2025" with gradient background and a search icon (search is not yet functional — placeholder).

**Day Picker:** A row of four buttons, one per fair day:
- Fri / May 2
- Sat / May 3
- Sun / May 4
- Mon / May 5

The selected day has an orange (`Primary`) button with white text. Unselected days have a `Cream` button with `Muted` text.

**Timeline:** A scrollable vertical list. For each event:
- **Left column:** The event time (e.g., "9:00 AM") in small `Muted` text.
- **Middle column:** A coloured circle dot + a vertical line connecting to the next dot. The dot colour reflects the event's status:
  - Ongoing = `JatreGreen` (bright green).
  - Completed (done) = `Muted` (grey).
  - Upcoming = `Border` (light beige — barely visible, intentionally faint).
- **Right column:** A `JatreCard` showing:
  - Event name (bold).
  - Location (with a pin icon).
  - A category badge (coloured based on category — see table below).
  - If the event is ongoing: a "● Happening now" indicator in green.
  - If the event is completed: the card is shown at 60% opacity (slightly faded/dimmed).

#### Category badge colours

| Category | Colour |
|---|---|
| Religious | Purple |
| Main Event | Primary (orange) |
| Sports | Blue |
| Trade | JatreGreen |
| Cultural | Maroon |
| Any other | Primary (fallback) |

#### How it works — step by step
1. Screen appears. Day 0 (Friday) is selected by default.
2. The app asks the server: "Give me all events for Day 0."
3. Server responds → events are stored and displayed as a timeline.
4. User taps "Sat" → `activeDay` changes to 1.
5. Because `activeDay` changed, the app immediately asks the server again: "Give me all events for Day 1."
6. The list updates with the new day's events.
7. The user can scroll the timeline up and down.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `activeDay` | Which day is selected (0=Fri, 1=Sat, 2=Sun, 3=Mon) | Tapping a day button |
| `events` | The list of events for the currently selected day | Server response |

#### Server communication
- Asks: `GET /api/events?day={activeDay}` (every time `activeDay` changes).
- Receives: a list of events for that day.

#### Colours used
- Background: `Cream`.
- Selected day button: `Primary`.
- Unselected day button: `Cream`.
- Event status dots: `JatreGreen` / `Muted` / `Border`.
- Timeline connector line: `Border`.
- Completed event card: 60% opacity (faded).

#### Connections
- Server → gets events per day.
- `JatreTopBar` → used for the header.
- `JatreCard` and `JatreBadge` → used for each event row.

---

### 13. Map Screen — `MapScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/MapScreen.kt`

#### What is this file?
An interactive schematic map of the fairgrounds, with nine tappable location markers and a legend below.

#### Real-world analogy
Like a printed "You Are Here" map at a shopping mall — except you can tap on any location label to get its name, and one of those labels is highlighted (your current position).

#### Important note: no real GPS
This map does **not** use GPS or a real satellite map. It is a hand-drawn schematic using coloured boxes and lines to suggest paths, with markers placed at fixed percentage-based positions. This keeps the app simple and offline-capable for the map section.

#### What the user sees

**Top Bar:** "Fair Map" / "Tap markers for info" in gradient style.

**The Map Canvas:** A rectangular area (full width, 320dp tall) with:
- A light green (`#E8F5E9`) background suggesting grass/fairgrounds.
- A faint grid of horizontal and vertical lines.
- Two crossing "road" rectangles in a lighter green (`#C8D8A0`).
- **Nine coloured pin markers** at fixed positions:

| # | Label | Emoji | Colour |
|---|---|---|---|
| 1 | Main Stage | 🎭 | Primary (orange) |
| 2 | Temple | 🛕 | Maroon |
| 3 | Food Court | 🍽️ | Accent (amber) |
| 4 | First Aid | 🏥 | AlertRed |
| 5 | Parking A | 🅿️ | Blue |
| 6 | Parking B | 🅿️ | Blue |
| 7 | Arena | 🤼 | JatreGreen |
| 8 | Exit | 🚪 | Muted |
| 9 | Entry | 🎪 | JatreGreen |

- A small solid **blue dot** at ~38% across, 55% down — representing the user's (simulated) current position.

**Pin design:** Each pin is a 32dp square rotated 45° (diamond shape), with the emoji inside rotated back 45° to appear upright. The result looks like a classic map pin / location marker. When selected, the pin scales up to 1.2× and shows a white label bubble with the location name.

**Legend chips:** Below the map, four small white rounded pills: "🛕 Religious", "🎭 Stage", "🏥 First Aid", "🅿️ Parking".

**Key Locations list:** Three `JatreCard` items:
- 🏥 First Aid Center — West Gate, near Entry
- 🅿️ Parking Zone A — North end · 200 vehicles
- 🚒 Fire Safety Post — East Arena entrance

#### How it works — step by step
1. Screen appears. No marker is selected.
2. User taps a marker.
3. If a different marker was already selected → deselect it (scale back down, hide label).
4. The tapped marker scales to 1.2× and a white label bubble appears below it with the location name.
5. If the user taps the same marker again → deselect it (toggle off).
6. The rest of the screen (legend, key locations) is always visible and does not change.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `selectedId` | The number (1–9) of the currently selected marker, or null | Tapping any marker |

#### No server communication
All map data is hardcoded (written directly into the file). No server requests are made.

#### Connections
- `JatreTopBar` → header.
- `JatreCard` → key locations list.

---

### 14. Alerts Screen — `AlertsScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/AlertsScreen.kt`

#### What is this file?
The announcements board — a filterable list of real-time alerts, announcements, and emergency notices from fair organisers.

#### Real-world analogy
Like the public notice board at the entrance of a fair, except the notices are categorised by coloured tabs and you can filter to see only the type you care about.

#### What the user sees

**Top Bar:** "Announcements" / "Real-time updates" in gradient style.

**Filter pills:** A row of four buttons:
- All (shows everything)
- Emergency (only red emergency alerts)
- Schedule (only schedule changes)
- Announcement (only general notices)

The active filter button is orange; inactive ones are `Cream`/`Muted`.

**Alert cards:** Each alert is a white rounded rectangle with:
- A 3dp coloured left-side accent bar (the "urgency stripe" — red for emergency, blue for schedule, green for announcement).
- An emoji icon (e.g., 🚨, 📢, ⚠️) at 24sp.
- The alert title in bold dark text.
- The time of the alert in small muted text (top-right).
- The alert body in smaller muted text below.
- A `JatreBadge` at the bottom showing the alert type.

#### How it works — step by step
1. Screen appears with filter set to "all".
2. App asks server: "Give me all alerts."
3. Server responds with a list of up to 6 alerts.
4. All alerts are shown.
5. User taps "Emergency" filter.
6. The `filter` sticky note changes to `"emergency"`.
7. The app filters the stored list: keep only alerts where `alert.type == "emergency"`.
8. The display updates instantly (no new server request — filtering is done on the phone using the already-downloaded data).

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `alerts` | The full list of alerts from the server | Server response at startup |
| `filter` | Which filter is active ("all", "emergency", etc.) | Tapping a filter button |
| `filtered` | The subset of alerts matching the current filter | Recomputed every time `filter` changes |

#### Alert types and their accent colours

| Type | Accent stripe / badge colour |
|---|---|
| `emergency` | `AlertRed` |
| `schedule` | `Blue` |
| `announcement` | `JatreGreen` |

#### Server communication
- Asks: `GET /api/alerts` (once, on startup).
- Receives: a list of alert objects.
- Further filtering happens on the phone — no more server calls.

#### Connections
- `JatreTopBar` → header.
- `JatreBadge` → type label per card.

---

### 15. Feedback Screen — `FeedbackScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/FeedbackScreen.kt`

#### What is this file?
A survey screen where visitors rate their experience at the fair — overall rating, four specific categories, and a free-text suggestions box. After submitting, a thank-you screen appears.

#### Real-world analogy
Like the paper feedback form you fill out at a hotel checkout — star ratings for cleanliness, service, etc. — except digital and with a warm "ಧನ್ಯವಾದ!" (thank you in Kannada) message at the end.

#### What the user sees — the form

**Top Bar:** "Feedback" / "Rate your experience" in gradient style. If accessed from Home's quick-action, shows a back arrow.

**Overall Experience card:**
- "Overall Experience" label.
- Five ⭐ star buttons in a row. Stars to the left of and including the tapped star are full-brightness. Stars to the right are 30% opacity (faded).
- Below the stars, a descriptive label based on the count:
  - 1 star → "Poor"
  - 2 stars → "Fair"
  - 3 stars → "Good"
  - 4 stars → "Great"
  - 5 stars → "Excellent!"

**Four category rating cards** (Cleanliness 🧹, Safety 🛡️, Crowd Management 👥, Facilities 🏗️):
- Each card has the category emoji and label on the left, five small ⭐ stars on the right.
- Same opacity logic: filled = tapped and below, faded = above tapped.

**Suggestions card:**
- "Suggestions / Issues" label.
- A multi-line text box ("tap to add your feedback...").

**Submit button:** Full-width orange pill — "Submit Feedback."

#### What the user sees — after submitting
The entire form disappears and a thank-you screen appears:
- 🙏 emoji at 64sp.
- **"ಧನ್ಯವಾದ!"** ("Thank you!" in Kannada) in extra-bold dark text.
- Explanatory text: "Thank you for your feedback. Your input helps make future Jatre events better for everyone."
- "Submit Another" button → resets all ratings and goes back to the blank form.

#### How it works — step by step
1. Screen appears with all stars at 30% opacity (none selected).
2. User taps the 4th overall star → `overall` sticky note = 4. Stars 1–4 go full brightness. Star 5 stays faded. Label below says "Great".
3. User taps stars for each category.
4. User types in the suggestions box.
5. User taps "Submit Feedback" → `submitted` sticky note = `true`.
6. The form composable checks `submitted` — it is true → return early → show thank-you screen instead.

#### Note: no server submission
Currently, the feedback is NOT sent to the server. Pressing "Submit" only sets `submitted = true` locally. The data stays on the phone and disappears when the user leaves the screen. (Future enhancement: add a POST endpoint.)

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `overall` | Overall star rating (0–5, 0 = none selected) | Tapping an overall star |
| `ratings` | A map of { "cleanliness": 0–5, "safety": 0–5, "crowd": 0–5, "facilities": 0–5 } | Tapping category stars |
| `suggestions` | The text in the suggestions box | User typing |
| `submitted` | `true` if form has been submitted | Tapping "Submit Feedback" |

#### Colours used
- Background: `Cream`.
- Submit button: `Primary`.
- Active stars: full opacity.
- Inactive stars: 30% opacity.
- Thank-you screen: `JatreTopBar` with gradient.

#### Connections
- `JatreTopBar` → header.
- `JatreCard` → each rating section.

---

### 16. Lost & Found Screen — `LostFoundScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/LostFoundScreen.kt`

#### What is this file?
A two-tab screen: one tab shows existing lost/found posts from other visitors; the other tab has a form to report a new lost or found item.

#### Real-world analogy
Like the lost-property counter at a train station. Half the counter is a board showing "things that have been handed in" (Browse tab). The other half is a form where you report something you lost or found (Report tab).

#### What the user sees — Browse tab

**Top Bar:** "Lost & Found" / "Help reunite people" with back arrow and gradient.

**Tab bar:** Two text buttons side by side — "Browse Posts" (active = Primary text with orange underline) and "Report Item" (inactive = Muted).

**Post cards:** Each post is a `JatreCard` showing:
- An emoji for the item type (e.g., 👛 for wallet, 📱 for phone).
- A badge: "LOST" in Maroon or "FOUND" in JatreGreen.
- If the item has been found/returned: a second "RESOLVED" badge in Muted.
- The time the post was made (top-right, small).
- The item title in bold (e.g., "Black leather wallet").
- A description in muted text.
- A contact phone number (shown with 📞 emoji, in orange).
- If not resolved: a "Mark Resolved" button in JatreGreen.
- If resolved: the entire card is shown at 60% opacity (dimmed).

#### What the user sees — Report tab

A form to submit a new report:

1. **Type selector:** Two buttons — "I lost something" (orange when selected) and "I found something".
2. **Three text fields:**
   - Item / Person Description (e.g., "Black leather wallet...")
   - Additional Details (location, time, features...)
   - Contact Number (phone keyboard)
3. **Submit Report** button in Maroon.

Note: "Mark Resolved" and "Submit Report" buttons are currently visual only — they do not send data to the server yet. (Placeholder for future development.)

#### How it works — step by step
1. Screen appears, Browse tab is active.
2. App asks server for all lost/found posts.
3. Server responds → posts are stored and shown.
4. User taps "Report Item" tab → `tab` sticky note changes to `"report"` → the post list disappears and `ReportForm` appears.
5. In ReportForm: user selects "lost" or "found", fills in fields.
6. "Submit Report" button exists but does nothing yet.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `tab` | Which tab is active ("browse" or "report") | Tapping a tab |
| `posts` | List of lost/found posts | Server response at startup |

**Inside ReportForm:**

| Sticky note | What it holds |
|---|---|
| `reportType` | "lost" or "found" |
| `item` | Text in the description field |
| `desc` | Text in the details field |
| `contact` | Text in the contact field |

#### Server communication
- Asks: `GET /api/lostfound`.
- Receives: list of `LostFoundPost` objects.

#### Connections
- `JatreTopBar` → header with back button.
- `JatreCard`, `JatreBadge` → each post.

---

### 17. Cultural Stories Screen — `CulturalScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/CulturalScreen.kt`

#### What is this file?
A two-state screen: first it shows a list of cultural stories about Jatre traditions; tapping a story opens a full-screen detail view with the complete text.

#### Real-world analogy
Like a museum exhibition hall. You first see a list of exhibit labels. Tap any label and the full exhibit text expands before you.

#### What the user sees — List view

**Top Bar:** "Cultural Stories" / "Heritage of Jatre" with gradient and back arrow.

**Green intro banner:** A rounded panel with light-green background showing "ಜಾತ್ರೆ ವಿಶ್ವ — World of Jatre" (Kannada for "The World of Jatre") and a description: "Explore the rich traditions, legends and living heritage of village fairs in Karnataka."

**Story cards:** Each card in the list shows:
- A 52×52dp rounded icon box (Primary orange at 12% opacity background) with the story's emoji (e.g., 🏮, 🥁).
- The story title in bold.
- A two-line summary in muted text.
- A Maroon category badge (e.g., "Tradition", "Legend", "Art Form").
- A grey chevron (›) on the right indicating it is tappable.

#### What the user sees — Detail view
When a story is tapped:
- The list disappears.
- A new view fills the screen:
  - **Top Bar:** The category name with a back arrow.
  - The story's emoji at 48sp, centered.
  - The full title, centered, extra-bold.
  - A short orange horizontal divider line (40dp wide, 3dp tall).
  - The full body text in muted colour with generous 24sp line height (easy to read).

#### How it works — step by step
1. Screen appears, `selected` sticky note = null.
2. App asks server for cultural stories.
3. List appears.
4. User taps a story → `selected` sticky note = that story object.
5. Because `selected` is not null, the screen shows the detail view instead of the list.
6. User taps the back arrow → `selected` = null → list reappears.

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `stories` | All cultural stories from server | Server response at startup |
| `selected` | The currently-open story, or null if viewing the list | Tapping a card (opens), tapping back arrow (closes) |

#### Server communication
- Asks: `GET /api/cultural`.
- Receives: list of `CulturalStory` objects (title, category, emoji, summary, body).

#### Connections
- `JatreTopBar` → header (both list and detail views).
- `JatreCard`, `JatreBadge` → story list cards.

---

### 18. Parking & Safety Screen — `ParkingScreen.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/ui/screens/ParkingScreen.kt`

#### What is this file?
Shows real-time parking availability for each zone at the fairgrounds, with an animated fill-bar indicating how full each lot is, plus emergency contact numbers.

#### Real-world analogy
Like the electronic "FULL / SPACES AVAILABLE" signs you see outside multi-storey car parks in cities — except displayed as cards in an app, with a coloured progress bar.

#### What the user sees

**Top Bar:** "Parking & Safety" with gradient and back arrow.

**Parking Zone cards** (one per zone, scrollable):
- Zone name (e.g., "Parking Zone A") in bold.
- Location description in muted text below.
- A badge showing "X free" spaces, coloured based on availability.
- An animated horizontal progress bar showing used/total capacity:
  - **Green (`JatreGreen`):** Fewer than 70% full — plenty of space.
  - **Orange (`Primary`):** 70–97% full — getting crowded.
  - **Red (`AlertRed`):** 98%+ full — essentially full.
- A text line: "X / Y vehicles" (used out of total capacity).

The progress bar **animates** — when the screen first loads and the data arrives, the bar smoothly grows from 0% to the actual fill level over 500 milliseconds.

**Emergency Contacts section:**
- "Emergency Contacts" heading.
- A card per contact, showing:
  - An emoji (🚔 Police, 🏥 Medical, 🚒 Fire, etc.).
  - The role/department name in bold.
  - The phone number in an orange pill badge.

#### How it works — step by step
1. Screen appears. `zones` = empty list, `contacts` = empty list.
2. App asks server: "Give me parking data."
3. Server responds with parking zones + emergency contacts in one bundle.
4. App stores zones and contacts separately.
5. Zone cards appear. Each card's fill bar animates to its actual fill percentage over 0.5 seconds.
6. Emergency contacts appear below.

#### Parking colour logic (fill ratio)
```
fillRatio = zone.used ÷ zone.capacity

if fillRatio ≥ 0.98 → Red   (nearly full)
if fillRatio ≥ 0.70 → Orange (busy)
otherwise         → Green  (plenty of space)
```

#### Sticky notes (state variables) on this screen

| Sticky note | What it holds | What changes it |
|---|---|---|
| `zones` | List of parking zone objects | Server response at startup |
| `contacts` | List of emergency contact objects | Server response at startup |
| `animatedProgress` (per zone card) | Animated fill percentage (0→actual) | Animation engine, 500ms duration |

#### Server communication
- Asks: `GET /api/parking`.
- Receives: `{ zones: [...], emergencyContacts: [...] }`.

#### Connections
- `JatreTopBar` → header.
- `JatreCard`, `JatreBadge` → zone and contact cards.
- `ParkingZoneCard` → private helper composable within this file.

---

## Part 4 — Behind the Scenes: Data and Networking

These three files handle how data is structured, requested, and returned. The user never sees these directly, but every piece of information displayed on screen flows through them.

---

### 19. Data Models — `Models.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/data/models/Models.kt`

#### What is this file?
This file defines the **shapes** of all the data the app handles — like official form templates that specify exactly which fields every type of information must have.

#### Real-world analogy
Imagine the HR department of a company has official forms: the "New Employee Form" must have Name, ID Number, Department, and Start Date. The "Leave Request Form" must have Employee ID, Start Date, End Date, and Reason. `Models.kt` defines these forms for the app's data.

#### Why do we need this?
The server sends data as raw text (JSON format — a notation that looks like `{ "name": "Kempamma Puja", "time": "9:00 AM" }`). Without a defined shape, the app would not know how to read or use that text. The models tell the app: "When you receive an Event, expect it to have these specific fields with these types."

#### The eight data shapes (models)

**1. `AuthRequest` — the login/register request**
Sent TO the server when the user tries to log in or register.
| Field | Type | Example |
|---|---|---|
| `email` | Text | `"rahul@example.com"` |
| `password` | Text | `"secret123"` |
| `name` | Text (optional, empty for login) | `"Rahul Kumar"` |

**2. `AuthResponse` — the server's answer to login/register**
What the server sends BACK after successful login/register.
| Field | Type | Example |
|---|---|---|
| `token` | Text | `"abc-xyz-123-unique"` |
| `name` | Text | `"Rahul Kumar"` |

**3. `Event` — a fair event**
| Field | Type | Example |
|---|---|---|
| `time` | Text | `"9:00 AM"` |
| `name` | Text | `"Kempamma Puja"` |
| `location` | Text | `"Main Temple"` |
| `status` | Text | `"ongoing"` / `"upcoming"` / `"done"` |
| `category` | Text | `"Religious"` |

**4. `Alert` — an announcement or warning**
| Field | Type | Example |
|---|---|---|
| `type` | Text | `"emergency"` / `"schedule"` / `"announcement"` |
| `title` | Text | `"Road Closure on NH48"` |
| `body` | Text | `"The main road near the east gate..."` |
| `time` | Text | `"2 hrs ago"` |
| `icon` | Text (emoji) | `"🚨"` |

**5. `LostFoundPost` — a lost or found item report**
| Field | Type | Example |
|---|---|---|
| `type` | Text | `"lost"` or `"found"` |
| `item` | Text | `"Black leather wallet"` |
| `desc` | Text | `"Found near food stalls"` |
| `contact` | Text | `"9876543210"` |
| `resolved` | True/False | `false` |
| `time` | Text | `"1 hr ago"` |
| `emoji` | Text (emoji) | `"👛"` |

**6. `CulturalStory` — a cultural heritage article**
| Field | Type | Example |
|---|---|---|
| `title` | Text | `"The Legend of Kempamma"` |
| `category` | Text | `"Legend"` |
| `emoji` | Text (emoji) | `"🏮"` |
| `summary` | Text | `"A brief two-sentence teaser"` |
| `body` | Text | `"The full multi-paragraph story"` |

**7. `ParkingZone` — one parking area's current status**
| Field | Type | Example |
|---|---|---|
| `zone` | Text | `"A"` |
| `capacity` | Number | `200` |
| `used` | Number | `143` |
| `location` | Text | `"North entrance, near NH48"` |

**8. `EmergencyContact` — a safety contact number**
| Field | Type | Example |
|---|---|---|
| `role` | Text | `"Police Control Room"` |
| `number` | Text | `"100"` |
| `icon` | Text (emoji) | `"🚔"` |

**Bonus wrapper: `ParkingResponse`**
The parking API returns both zones AND emergency contacts in one bundle. This model wraps both:
| Field | Type |
|---|---|
| `zones` | List of `ParkingZone` objects |
| `emergencyContacts` | List of `EmergencyContact` objects |

#### What does `@Serializable` mean?
You will notice every model has `@Serializable` written above it. This is an instruction (called an "annotation") that tells the Kotlin compiler: "This data shape can be automatically converted between Kotlin objects and JSON text." It is what allows the app to receive raw JSON text from the server and instantly convert it into structured data the app can work with — without writing any conversion code by hand.

#### Connections
Models are used by: `JatreApi.kt` (request/response types), `JatreRepository.kt` (passes them around), and all screens that display data.

---

### 20. API Interface — `JatreApi.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/data/api/JatreApi.kt`

#### What is this file?
This file is the **menu of requests** the app can make to the server — a list of seven specific questions the app knows how to ask.

#### Real-world analogy
Like a restaurant menu that lists every dish (request) with its ingredients (parameters) and what you get back (the response). The waiter (JatreRepository) reads this menu when deciding what to order. The waiter does NOT fill in the menu — the chef (server) fills the order.

#### What HTTP methods mean
The server understands two basic request types used here:
- **`GET`** — "Give me information." Like asking the waiter "What soup do you have today?" You are only asking; not sending anything.
- **`POST`** — "Here is some information, do something with it." Like ordering food: you tell the waiter what you want.

#### The seven requests (endpoints)

| Method | URL path | What you send | What you get back |
|---|---|---|---|
| `POST` | `/auth/register` | Name, email, password | Token + name |
| `POST` | `/auth/login` | Email, password | Token + name |
| `GET` | `/api/events` | Day number (`?day=0`) | List of Events |
| `GET` | `/api/alerts` | Nothing | List of Alerts |
| `GET` | `/api/lostfound` | Nothing | List of LostFoundPosts |
| `GET` | `/api/cultural` | Nothing | List of CulturalStories |
| `GET` | `/api/parking` | Nothing | ParkingResponse (zones + contacts) |

#### What `suspend` means on each function
Each function in this file has the word `suspend` before it. This means the function can be paused while waiting for the server — like pressing "pause" on a movie — without freezing the entire phone. The rest of the app keeps working (you can still scroll, tap, etc.) while the app waits for the server's answer. When the server responds, the function "resumes" from where it was paused.

#### Connections
`JatreApi.kt` is used exclusively by `JatreRepository.kt`, which is the only class in the app that calls these functions.

---

### 21. Repository — `JatreRepository.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/data/repository/JatreRepository.kt`

#### What is this file?
The **single point of contact** between the app's screens and the server. Every screen goes through this file whenever it needs data. It also sets up the HTTP client (the thing that actually sends network requests).

#### Real-world analogy
The repository is the **one experienced waiter** that all tables (screens) talk to. You do not go to the kitchen yourself (the server). You call the waiter. The waiter knows exactly how to format the order, send it to the right kitchen station, and bring back the food. The waiter also handles problems gracefully — if the kitchen can't complete the order, they come back and tell you politely instead of crashing the restaurant.

#### Why "singleton" (`object`)?
The file uses `object JatreRepository` instead of `class JatreRepository`. An `object` in Kotlin is a **singleton** — only one instance of it ever exists. Think of it as "the one waiter." There is never more than one. Every screen in the app shares the same waiter, which is efficient (no duplicate connections, no wasted resources).

#### What it sets up

**1. The JSON parser (`json`)**
Configured to: ignore unknown fields (so if the server sends extra data the app doesn't know about, the app doesn't crash) and be lenient (tolerates minor format differences).

**2. The HTTP client (`client`)**
An `OkHttp` client — the underlying engine that makes actual internet connections. It has a **logging interceptor** attached, which prints every request and response to a developer console during testing (invisible to the user). This helps developers debug network issues.

**3. The Retrofit instance (`retrofit`)**
`Retrofit` is a library that turns the `JatreApi` interface (the menu from file 20) into actual working code. It:
- Uses `BuildConfig.SERVER_URL` as the base URL (`https://jatre-server.onrender.com/`). This value is read from the `.env` file at build time, not hardcoded.
- Uses the OkHttp client for the actual network connection.
- Uses the JSON parser to convert responses.

**4. The API instance (`api`)**
`retrofit.create(JatreApi::class.java)` — Retrofit reads the menu (`JatreApi`) and generates code that implements every function on it. The app now has a fully working `api` object it can call.

#### The seven public functions

Each function wraps its API call in `runCatching { }`. This is the app's safety net:
- `runCatching` tries to run the code inside.
- If it succeeds → returns `Result.success(data)`.
- If anything goes wrong (no internet, server error, bad JSON) → returns `Result.failure(error)`.

The screens then use `.onSuccess { ... }` and `.onFailure { ... }` to handle both cases gracefully — showing an error message instead of crashing.

| Function | What it calls |
|---|---|
| `register(email, password, name)` | `api.register(...)` |
| `login(email, password)` | `api.login(...)` |
| `getEvents(day)` | `api.getEvents(day)` |
| `getAlerts()` | `api.getAlerts()` |
| `getLostFound()` | `api.getLostFound()` |
| `getCultural()` | `api.getCultural()` |
| `getParking()` | `api.getParking()` |

#### Connections
- Used by: `LoginScreen`, `RegisterScreen`, `HomeScreen`, `ScheduleScreen`, `AlertsScreen`, `LostFoundScreen`, `CulturalScreen`, `ParkingScreen`.
- Calls: `JatreApi` (through Retrofit).
- Server URL from: `BuildConfig.SERVER_URL` (set by `app/build.gradle.kts` reading the `.env` file).

---

## Part 5 — Remembering the User

### 22. Session Manager — `SessionManager.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/auth/SessionManager.kt`

#### What is this file?
A small helper that **saves and retrieves the user's login state** — specifically the authentication token and user name — so the user stays logged in even after closing and reopening the app.

#### Real-world analogy
Like the hotel key card system. When you check in, the receptionist programs a plastic card (your token) with your room access. Every time you open your room door, you tap the card — the door reads it and lets you in without you having to prove your identity again. When you check out, the card is deactivated.

In the app: when you log in, your token is saved to the phone's permanent storage. Every time the app opens, it checks for this token. If found → you are already "checked in" → go straight to Home. If not found → you must log in again.

#### Where is the data stored?
In Android's **SharedPreferences** — a small key-value store built into the phone. Think of it as a mini filing cabinet specific to this app. Only this app can read or write it. It survives app restarts and phone reboots. The filing cabinet is named `"jatre_session"`.

#### The four things it can do

| Function | What it does | Like... |
|---|---|---|
| `saveSession(token, name)` | Writes token + name to the filing cabinet | Checking into the hotel, getting the key card |
| `getToken()` | Reads the saved token, or returns null if none | Checking if a key card is in the slot |
| `getName()` | Reads the saved user name, or empty string | Reading the name on the reservation |
| `isLoggedIn()` | Returns true if a token exists | Checking if the room door opens |
| `clearSession()` | Erases everything from the filing cabinet | Checking out — key card wiped |

#### Data stored in the filing cabinet

| Key | Value |
|---|---|
| `"token"` | The authentication token string (e.g., `"abc-xyz-123"`) |
| `"name"` | The user's name (e.g., `"Rahul Kumar"`) |

#### Connections
- Created in `MainActivity.kt` and passed to `NavGraph.kt`.
- Used by `NavGraph.kt` to check login state at splash screen.
- `saveSession()` called by `NavGraph.kt` after successful login/register.
- `clearSession()` not currently exposed to the UI but available for a future "Log Out" feature.

---

## Part 6 — Moving Between Screens

### 23. Navigation Graph — `NavGraph.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/navigation/NavGraph.kt`

#### What is this file?
The **map of all screens** in the app and the rules for moving between them. Every navigation action — switching tabs, opening a sub-screen, logging in, pressing back — flows through this file.

#### Real-world analogy
Like the floor map of a building, combined with a security policy. The map shows where every room is. The security policy says: "You cannot enter Floor 3 until you have checked in at Floor 1." In the app: you cannot reach Home Screen until you have logged in.

#### The two groups of routes

**Main routes** (bottom navigation bar visible):
- `home`, `schedule`, `map`, `alerts`, `feedback`

**Sub-routes** (back arrow visible, no bottom nav):
- `lostfound`, `cultural`, `parking`

**Auth routes** (no bottom nav, no back arrow to app):
- `splash`, `login`, `register`

#### What the user sees
A `Scaffold` (a layout frame) that:
- Shows the `JatreBottomNav` bar at the bottom **only** if the current route is in the main routes set.
- In the middle: whatever screen the `NavHost` is currently showing.

#### The full route map

| Route string | Screen shown | Accessible from |
|---|---|---|
| `"splash"` | `SplashScreen` | App start |
| `"login"` | `LoginScreen` | Splash (if not logged in) |
| `"register"` | `RegisterScreen` | Login screen's "Register" link |
| `"home"` | `HomeScreen` | Splash (if logged in), after login/register |
| `"schedule"` | `ScheduleScreen` | Bottom nav |
| `"map"` | `MapScreen` | Bottom nav |
| `"alerts"` | `AlertsScreen` | Bottom nav, Home screen alert strip |
| `"feedback"` | `FeedbackScreen` | Bottom nav, Home screen quick-action |
| `"lostfound"` | `LostFoundScreen` | Home screen quick-action |
| `"cultural"` | `CulturalScreen` | Home screen quick-action |
| `"parking"` | `ParkingScreen` | Home screen quick-action |

#### How it works — step by step

**App launch:**
1. `NavHost` starts at `"splash"`.
2. `SplashScreen` waits 2.5 seconds, then calls `onDone()`.
3. `NavGraph` checks: `sessionManager.isLoggedIn()`?
   - Yes → navigate to `"home"`, erase `"splash"` from history.
   - No → navigate to `"login"`, erase `"splash"` from history.

**Login flow:**
1. User logs in successfully → `NavGraph` calls `sessionManager.saveSession(token, name)`.
2. Navigate to `"home"`, erase `"login"` from history (`popUpTo("login") { inclusive = true }`).
3. The user cannot press "back" to return to the login screen.

**Register flow:**
1. User registers successfully → save session → navigate to `"home"`, erase back stack all the way to `"login"` (inclusive).
2. User taps "Sign In" on the Register screen → `navController.popBackStack()` (simply go back, since Register was pushed on top of Login).

**Bottom nav switching:**
When the user taps a bottom nav item, three things happen:
- Navigate to the new route.
- `popUpTo` the graph's first screen with `saveState = true` — this keeps a "memory" of each tab's scroll position.
- `launchSingleTop = true` — if the user taps the same tab they are already on, nothing happens (no duplicate screen pushed).
- `restoreState = true` — restores the saved state of the tab.

**Sub-screens (Lost & Found, Cultural, Parking):**
- Pushed on top of the current screen without clearing history.
- The back arrow on the sub-screen's `JatreTopBar` calls `navController.popBackStack()` — simply goes back one step.

#### Sticky notes (state variables)

| Sticky note | What it holds | What changes it |
|---|---|---|
| `navBackStackEntry` | The currently visible screen's info | Every navigation action |
| `currentRoute` | The route string of the currently visible screen | Derived from `navBackStackEntry` |

#### Connections
- Receives `SessionManager` from `MainActivity`.
- Hosts all 11 screens.
- Shows/hides `JatreBottomNav` based on `currentRoute`.

---

## Part 7 — Starting the App

### 24. Main Activity — `MainActivity.kt`

**File location:** `app/src/main/kotlin/com/nammapride/jatre/MainActivity.kt`

#### What is this file?
The **front door of the app** — the very first piece of code Android runs when the user taps the Jatre app icon on their phone.

#### Real-world analogy
Like the lobby of a hotel. It is the first room everyone enters. From the lobby, you are directed to your floor. The lobby itself does not contain any rooms — it just sets up the environment and sends you to where you need to go.

#### What Android requires
Every Android app must have at least one `Activity` — this is an Android-specific concept for a "container" that holds the user interface. `MainActivity` is the one and only Activity in this app.

#### What happens when the app opens — step by step
1. Android calls `onCreate()` — the starting function (like pressing "power on").
2. **`enableEdgeToEdge()`** is called. This makes the app's content draw behind the system status bar (the clock/signal bar at the top of the phone) and navigation bar (the home/back buttons at the bottom), giving a modern full-screen look.
3. A `SessionManager` is created using the app's context (its access to phone features like storage).
4. **`setContent { ... }`** is called — this is where the UI is defined. Everything inside the curly braces becomes what the user sees.
5. Inside `setContent`: `JatreTheme { JatreNavGraph(sessionManager) }` — the entire app is wrapped in the theme (colours + fonts), and the navigation graph takes over from there.

#### What this file does NOT contain
No screen layouts. No event lists. No map. None of the actual content. It purely bootstraps (starts up) the app and hands control to the navigation graph.

#### What `ComponentActivity` means
`MainActivity` extends (inherits from) `ComponentActivity`. Think of it as: `ComponentActivity` is a pre-built car chassis, and `MainActivity` is the custom body and engine on top. Jetpack Compose (the UI toolkit this app uses) requires `ComponentActivity` as the base.

#### What `@Composable` means (important concept)
Throughout this document, you have seen functions called "composables." A composable is any function that draws UI. The `@Composable` annotation is a label that tells the Kotlin compiler: "This function is going to draw something on screen." Inside `setContent { }`, everything must be composable. `JatreTheme` is composable. `JatreNavGraph` is composable. Every screen is composable.

#### Connections
- Creates `SessionManager` → passes to `NavGraph`.
- Wraps app in `JatreTheme` → all colours and fonts apply globally.
- Calls `JatreNavGraph` → navigation system takes over.

---

## Summary — All 24 Files at a Glance

| # | File | Category | What it does |
|---|---|---|---|
| 1 | `Color.kt` | Theme | Defines 13 named colours |
| 2 | `Type.kt` | Theme | Defines 8 text size/weight styles |
| 3 | `Theme.kt` | Theme | Combines colours + text into the app-wide theme |
| 4 | `TopBar.kt` | Component | Reusable header bar with title, back arrow, right icon |
| 5 | `JatreCard.kt` | Component | Reusable white rounded card container |
| 6 | `Badge.kt` | Component | Small coloured label pill |
| 7 | `BottomNav.kt` | Component | Five-item bottom navigation bar |
| 8 | `SplashScreen.kt` | Screen | 2.5s branded loading screen with animated dots |
| 9 | `LoginScreen.kt` | Screen | Email + password sign-in form |
| 10 | `RegisterScreen.kt` | Screen | New account creation form |
| 11 | `HomeScreen.kt` | Screen | Dashboard with hero banner, quick-actions, live events |
| 12 | `ScheduleScreen.kt` | Screen | Four-day event timeline |
| 13 | `MapScreen.kt` | Screen | Schematic fairground map with 9 tappable markers |
| 14 | `AlertsScreen.kt` | Screen | Filterable announcements and emergency alerts |
| 15 | `FeedbackScreen.kt` | Screen | Star-rating survey + Kannada thank-you screen |
| 16 | `LostFoundScreen.kt` | Screen | Browse/Report lost and found items |
| 17 | `CulturalScreen.kt` | Screen | Cultural story list with detail view |
| 18 | `ParkingScreen.kt` | Screen | Animated parking availability + emergency contacts |
| 19 | `Models.kt` | Data | 8 data shapes (Event, Alert, Story, etc.) |
| 20 | `JatreApi.kt` | Data | 7 server request definitions |
| 21 | `JatreRepository.kt` | Data | Central data fetcher with error handling |
| 22 | `SessionManager.kt` | Auth | Saves/loads login token from phone storage |
| 23 | `NavGraph.kt` | Navigation | Screen map + routing rules |
| 24 | `MainActivity.kt` | Entry | App starting point; sets up theme + navigation |

---

---

## Part 8 — The Server: How Data Is Supplied

The server is a separate program that runs on a computer in the cloud, 24 hours a day, 7 days a week. It listens for requests from the Android app and sends back information. It is written in Kotlin using a framework called **Ktor** — a lightweight toolkit for building web servers.

The server lives in the `server/` folder of the repository and has five files.

---

### 25. Server Entry Point — `Application.kt`

**File location:** `server/src/main/kotlin/com/nammapride/server/Application.kt`

#### What is this file?
The **front door of the server** — the first line of code that runs when the server starts up. It tells the server which port to listen on, and which plugins (features) to activate.

#### Real-world analogy
Like a restaurant manager arriving in the morning: they unlock the door, turn on the kitchen equipment (serialization plugin), brief the waiters on today's menu (routing plugin), and open the restaurant on the right street number (port). Only then does the restaurant start accepting customers.

#### What happens when the server starts — step by step
1. The server reads the `PORT` environment variable from the operating system. This is how cloud hosting platforms (like Render) tell the server which door to open. If no value is set (during local development), it defaults to port **8080**.
2. It starts the embedded web server engine called **Netty** — a high-performance engine for handling many simultaneous network connections.
3. It installs **CORS** (`anyHost()`). CORS stands for Cross-Origin Resource Sharing. This security rule controls which apps are allowed to call the server. `anyHost()` means anyone can call it — appropriate for a public event companion app.
4. It runs `configureSerialization()` — activates JSON support (see file 27).
5. It runs `configureRouting()` — registers all the API endpoints (see file 28).
6. It calls `.start(wait = true)` — the server keeps running indefinitely, waiting for requests.

#### What is a "port"?
Imagine a large office building (the server computer) that has many numbered doors (ports). Port 8080 is like saying "use door number 8080." When the Android app sends a request to `https://jatre-server.onrender.com`, it automatically connects to the standard HTTPS door (port 443). The cloud platform then forwards that connection to door 8080 where this server is listening.

#### Connections
- Calls `configureSerialization()` → file 27.
- Calls `configureRouting()` → file 28.

---

### 26. Server Data Models — `Models.kt`

**File location:** `server/src/main/kotlin/com/nammapride/server/data/Models.kt`

#### What is this file?
The server's own definitions of the **shapes of all data** — identical in purpose to the Android app's `Models.kt` (file 19). Both sides of the conversation must agree on the structure of every message.

#### Real-world analogy
Imagine two offices exchanging paper forms by post. They must both agree on the exact layout of each form — the same fields, in the same order, with the same names. If the server uses "emailAddress" and the app expects "email", neither can read the other's forms. These two `Models.kt` files are the two matching copies of the agreed form templates.

#### Why does the server need its own copy?
The server and the Android app are separate programs compiled independently. They share no code. Both must independently declare the shapes they will use. Because both use Kotlin's `@Serializable` annotation, the JSON library automatically converts between the declared shape and the text that travels over the network — on both sides.

#### The eight data shapes

These are identical to what is described in file 19 (the Android Models). For a full description of each field, see **Section 19** above. In brief:

| Shape | Purpose |
|---|---|
| `AuthRequest` | Login/register credentials sent by the app |
| `AuthResponse` | Token + name sent back by the server |
| `Event` | One scheduled fair event (time, name, location, status, category) |
| `Alert` | One announcement or warning |
| `LostFoundPost` | One lost-or-found item report |
| `CulturalStory` | One heritage article (title, category, emoji, summary, body) |
| `ParkingZone` | One parking area with capacity and current usage |
| `EmergencyContact` | One emergency phone number |
| `ParkingResponse` | A bundle: list of parking zones + list of emergency contacts |

#### Connections
Used by `DummyData.kt` (file 26) to define the hardcoded content, and by `Routing.kt` (file 28) to receive requests and send responses.

---

### 27. Dummy Data — `DummyData.kt`

**File location:** `server/src/main/kotlin/com/nammapride/server/data/DummyData.kt`

#### What is this file?
A **library of hardcoded sample data** — the content the server returns when the app asks for events, alerts, stories, and parking information. Because this is a prototype for Kempamma Jatre 2025, all the data is written in by hand rather than stored in a database.

#### Real-world analogy
Like a printed sample menu at a new restaurant before the real menu is ready. Every dish is listed and described, but it was typed up in advance by the owner — not pulled from a live kitchen system. When a customer asks "What do you have today?", the waiter reads from this printed list.

#### What is a "singleton object"?
`DummyData` is declared as an `object` (not a `class`). This means there is only one copy of it in the entire server. All routes that need the data read from this same single object. Think of it as a notice board on the wall — everyone in the office reads from the same board.

#### The five data collections

**1. Events — `events`**
A list of four sub-lists, one per day of the fair (Friday through Monday).

| Day | Date | Events |
|---|---|---|
| Day 0 | Friday, May 2 | Puja & Inauguration, Rathotsava Procession, Wrestling, Cattle Fair, Folk Music Night |
| Day 1 | Saturday, May 3 | Cultural Dance, Kabbadi Tournament, Handicrafts Exhibition, Drama Performance |
| Day 2 | Sunday, May 4 | Morning Puja, Food Festival, Fireworks Show |
| Day 3 | Monday, May 5 | Closing Ceremony, Prize Distribution |

When the app requests "Day 0", the server returns the first sub-list. "Day 1" returns the second, and so on. If the app asks for a day number beyond the list (e.g., Day 10), the server safely clamps it to the last valid day.

**2. Alerts — `alerts`**
A list of six announcements (a mix of emergency, schedule change, and general announcement types):
- Heavy crowd warning at Main Gate (emergency, 10 min ago)
- Rathotsava procession delayed 30 minutes (schedule, 25 min ago)
- Yakshagana performance tonight at Main Stage (announcement, 1 hr ago)
- Food Court now open (announcement, 2 hrs ago)
- Kushti registration closing soon (schedule, 3 hrs ago)
- Lost child found at Help Desk (emergency, 4 hrs ago)

**3. Lost & Found — `lostFound`**
Four sample posts:
- Black leather wallet lost near Food Court (unresolved)
- Young girl (~5 years) found near Temple steps (unresolved)
- Blue backpack lost at Arena (unresolved)
- Gold bangle lost near main entrance (resolved — shown dimmed in the app)

**4. Cultural Stories — `cultural`**
Four heritage articles:
- "The Legend of Kempamma" — the origin story of the goddess, 400 years of history
- "Rathotsava — The Chariot Festival" — how the wooden chariot procession works
- "Kushti — Traditional Wrestling" — mud wrestling as a centuries-old folk sport
- "Yakshagana — Night Performance" — the all-night classical theatre form of coastal Karnataka

**5. Parking — `parking`**
Three parking zones and four emergency contacts:

| Zone | Capacity | Currently Used | Location |
|---|---|---|---|
| Zone A | 200 | 145 (72.5% full — orange) | North Entrance |
| Zone B | 150 | 148 (98.7% full — red) | South Gate |
| Zone C | 300 | 80 (26.7% full — green) | East Field |

Emergency contacts:
- 🚔 Police Control — 100
- 🚑 First Aid / Ambulance — 108
- 🚒 Fire Service — 101
- 📞 Jatre Help Desk — 9900112233

#### Connections
All data is used exclusively by `Routing.kt` (file 28) which returns it in response to app requests.

---

### 28. Serialization Plugin — `Serialization.kt`

**File location:** `server/src/main/kotlin/com/nammapride/server/plugins/Serialization.kt`

#### What is this file?
A small configuration file that teaches the server **how to speak JSON** — the text format used to send data back to the Android app.

#### Real-world analogy
Like setting the language and formatting rules for a typewriter before you start writing documents. Once configured, every document that comes out of that typewriter follows those rules automatically — you don't need to set them again per document.

#### What is JSON?
JSON (JavaScript Object Notation) is a standard text format for structured data. It looks like this:

```
{
  "name": "Rathotsava Procession",
  "time": "10:00 AM",
  "status": "ongoing"
}
```

Every API on the internet uses some version of this format. The Android app and server both understand it. Without JSON, the two programs could not communicate.

#### What the configuration does
The `configureSerialization()` function installs a plugin called **ContentNegotiation** with two settings:

| Setting | Value | What it means |
|---|---|---|
| `prettyPrint` | `true` | Adds line breaks and indentation to JSON output, making it human-readable in developer tools |
| `isLenient` | `true` | Forgives minor formatting mistakes in incoming JSON (extra commas, unquoted strings, etc.) — makes the server more robust |

Without this plugin, the server would not know how to automatically convert the Kotlin data objects (like `Event`, `Alert`, etc.) into JSON text to send to the app, nor how to read JSON text from the app and convert it back into Kotlin objects.

#### Connections
- Called by `Application.kt` (file 25) during startup.
- Applied automatically to every request/response handled by `Routing.kt` (file 28).

---

### 29. Routing — `Routing.kt`

**File location:** `server/src/main/kotlin/com/nammapride/server/plugins/Routing.kt`

#### What is this file?
The **complete menu of requests** the server knows how to answer. It defines seven endpoints — seven specific types of questions the Android app can ask, and exactly what the server does in each case.

#### Real-world analogy
Like a telephone switchboard in a large company. When a call comes in, the operator looks at the caller's request ("I need to speak to Finance", "I need to report a delivery"), routes it to the right department, waits for the answer, and sends it back to the caller. This file is that switchboard.

#### How requests work
Each endpoint is defined by two things:
- **The method:** `GET` (asking for information) or `POST` (sending information to do something).
- **The path:** The URL address of the endpoint (e.g., `/auth/login`, `/api/events`).

When a request arrives at the server, Ktor checks its method and path, finds the matching rule in this file, and runs the code for it.

#### The in-memory user store
At the top of the file, before any endpoint is defined, two storage maps are declared:

```
users  : email  →  (password, name)
tokens : token  →  email
```

These are like two filing cabinets — one stores every registered user's email, password, and name; the other stores all active login tokens and which email they belong to. They are held in RAM (the computer's working memory), not a database. This means **all registered users are lost if the server restarts**.

`ConcurrentHashMap` is used for both because the server handles many requests simultaneously — using this type of map prevents two requests from corrupting each other's data at the same time (thread safety).

#### The seven endpoints in detail

---

**Endpoint 1: Register a new user**
- **Method:** `POST`
- **Path:** `/auth/register`
- **What the app sends:** `{ email, password, name }`
- **Step by step:**
  1. Read the email, password, and name from the request body.
  2. Is email or password blank? → Reply with **400 Bad Request** and error: "Email and password required."
  3. Is this email already in the `users` filing cabinet? → Reply with **409 Conflict** and error: "Email already registered."
  4. Save the user: `users[email] = (password, name)`. If name was blank, use the part of the email before `@` as the name.
  5. Generate a random unique token (UUID — a universally unique ID, e.g., `"a3b7c1d2-..."`).
  6. Save the token: `tokens[token] = email`.
  7. Reply with **200 OK** and `{ token, name }`.

---

**Endpoint 2: Log in an existing user**
- **Method:** `POST`
- **Path:** `/auth/login`
- **What the app sends:** `{ email, password }`
- **Step by step:**
  1. Read email and password.
  2. Look up the email in `users`. Not found, or password doesn't match? → Reply with **401 Unauthorized** and error: "Invalid credentials."
  3. Generate a new random token.
  4. Save the token: `tokens[token] = email`.
  5. Reply with **200 OK** and `{ token, name }`.

---

**Endpoint 3: Get events for a day**
- **Method:** `GET`
- **Path:** `/api/events?day=0`
- **What the app sends:** A query parameter `day` (a number, e.g., `0` for Friday).
- **Step by step:**
  1. Read the `day` query parameter. If missing or not a number → default to `0`.
  2. Clamp the value: if `day < 0`, use 0. If `day > 3` (beyond the last day), use 3.
  3. Return `DummyData.events[day]` — the list of events for that day.

---

**Endpoint 4: Get all alerts**
- **Method:** `GET`
- **Path:** `/api/alerts`
- **What the app sends:** Nothing.
- **Step by step:**
  1. Return `DummyData.alerts` — all six alert objects.

---

**Endpoint 5: Get all lost & found posts**
- **Method:** `GET`
- **Path:** `/api/lostfound`
- **What the app sends:** Nothing.
- **Step by step:**
  1. Return `DummyData.lostFound` — all four lost/found posts.

---

**Endpoint 6: Get all cultural stories**
- **Method:** `GET`
- **Path:** `/api/cultural`
- **What the app sends:** Nothing.
- **Step by step:**
  1. Return `DummyData.cultural` — all four cultural stories.

---

**Endpoint 7: Get parking data**
- **Method:** `GET`
- **Path:** `/api/parking`
- **What the app sends:** Nothing.
- **Step by step:**
  1. Return `DummyData.parking` — a `ParkingResponse` bundle with three parking zones and four emergency contacts.

---

#### What the server does NOT currently do
- There is no endpoint to submit feedback (the app's Feedback screen collects ratings but does not send them to the server yet).
- There is no endpoint to submit a lost/found report (the Report tab on the Lost & Found screen is a visual placeholder).
- There is no endpoint to mark a lost/found post as resolved.
- Passwords are stored in plain text (not hashed) — this is acceptable for a prototype but must be changed before public deployment.

#### Connections
- Called by `Application.kt` (file 25) during startup.
- Reads all data from `DummyData.kt` (file 27).
- Sends/receives data in the shapes defined in `Models.kt` (file 26).

---

## Summary — All 29 Files at a Glance

### Android Client (app/ module)

| # | File | Category | What it does |
|---|---|---|---|
| 1 | `Color.kt` | Theme | Defines 13 named colours |
| 2 | `Type.kt` | Theme | Defines 8 text size/weight styles |
| 3 | `Theme.kt` | Theme | Combines colours + text into the app-wide theme |
| 4 | `TopBar.kt` | Component | Reusable header bar with title, back arrow, right icon |
| 5 | `JatreCard.kt` | Component | Reusable white rounded card container |
| 6 | `Badge.kt` | Component | Small coloured label pill |
| 7 | `BottomNav.kt` | Component | Five-item bottom navigation bar |
| 8 | `SplashScreen.kt` | Screen | 2.5s branded loading screen with animated dots |
| 9 | `LoginScreen.kt` | Screen | Email + password sign-in form |
| 10 | `RegisterScreen.kt` | Screen | New account creation form |
| 11 | `HomeScreen.kt` | Screen | Dashboard with hero banner, quick-actions, live events |
| 12 | `ScheduleScreen.kt` | Screen | Four-day event timeline |
| 13 | `MapScreen.kt` | Screen | Schematic fairground map with 9 tappable markers |
| 14 | `AlertsScreen.kt` | Screen | Filterable announcements and emergency alerts |
| 15 | `FeedbackScreen.kt` | Screen | Star-rating survey + Kannada thank-you screen |
| 16 | `LostFoundScreen.kt` | Screen | Browse/Report lost and found items |
| 17 | `CulturalScreen.kt` | Screen | Cultural story list with detail view |
| 18 | `ParkingScreen.kt` | Screen | Animated parking availability + emergency contacts |
| 19 | `Models.kt` | Data | 8 data shapes (Event, Alert, Story, etc.) |
| 20 | `JatreApi.kt` | Data | 7 server request definitions |
| 21 | `JatreRepository.kt` | Data | Central data fetcher with error handling |
| 22 | `SessionManager.kt` | Auth | Saves/loads login token from phone storage |
| 23 | `NavGraph.kt` | Navigation | Screen map + routing rules |
| 24 | `MainActivity.kt` | Entry | App starting point; sets up theme + navigation |

### Backend Server (server/ module)

| # | File | Category | What it does |
|---|---|---|---|
| 25 | `Application.kt` | Entry | Server starting point; sets port, CORS, and plugins |
| 26 | `Models.kt` | Data | Mirror of Android's 8 data shapes for server-side use |
| 27 | `DummyData.kt` | Data | Hardcoded events, alerts, stories, parking, lost/found |
| 28 | `Serialization.kt` | Plugin | Configures JSON encoding/decoding for all responses |
| 29 | `Routing.kt` | Plugin | Defines all 7 API endpoints and their logic |

---

*The server is deployed at `https://jatre-server.onrender.com` on Render's free tier. Because it uses in-memory storage (no database), all registered users are cleared on each server restart.*
