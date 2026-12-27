# THARION.AI — PHASE 2: PREMIUM MAIN DASHBOARD & COMPLETE FRONTEND EXPERIENCE

## MASTER IMPLEMENTATION DIRECTIVE

You are working on an existing Android application named **Tharion.AI**.

Your task is to transform the current completely black screen displayed
after successful user registration/login into a fully designed,
premium-quality, professional financial intelligence workspace.

This is a serious product-development task. Do not approach it as a
basic dashboard creation exercise.

Act as a combination of:

- Senior Android UI/UX Architect
- Professional Fintech Product Designer
- Senior Native Android Developer
- Motion and Interaction Designer
- Design Systems Engineer
- Performance Optimization Engineer

The final result must look and behave like a carefully designed premium
commercial application, not a generic AI-generated dashboard.

------------------------------------------------------------------------

# 1. READ AND UNDERSTAND THE ENTIRE PROJECT FIRST

Before making any modifications:

1.  Read this entire prompt carefully, from beginning to end.
2.  Inspect the complete existing GitHub project and all relevant source
    files.
3.  Understand the existing Android architecture, programming language,
    UI framework, navigation system, Gradle configuration, dependencies,
    themes, assets and authentication implementation.
4.  Identify the existing splash screen, original Tharion.AI logo,
    onboarding/registration screens and authentication flow.
5.  Understand how the application currently transitions to the black
    screen after successful registration/login.
6.  Inspect existing reusable components and preserve compatible
    implementations.
7.  Identify potential conflicts before changing anything.

Do not begin implementation based on assumptions about the project
structure.

Use the existing architecture and technology wherever practical.

Do not unnecessarily migrate the project to another framework, replace
its architecture or rewrite working components.

**The existing project is the source of truth.**

------------------------------------------------------------------------

# 2. STRICT PROJECT SCOPE

This phase authorizes frontend design and implementation only.

You ARE authorized to:

- Replace the existing post-authentication black screen with the new
  main dashboard.
- Implement the main dashboard UI.
- Implement the bottom navigation system.
- Create the required frontend screens.
- Create profile and notification interfaces.
- Create market-selection and market-search interfaces.
- Create the Tharion Analysis workspace UI.
- Create the Watchlist, Tharion AI and Discover interfaces.
- Implement appropriate screen transitions, interactions and animations.
- Create reusable design components and a consistent design system.
- Improve visual consistency, spacing, typography and responsiveness.

You are NOT authorized to:

- Implement a live market data provider.
- Connect TradingView Lightweight Charts.
- Integrate GoCharting.
- Create a market data backend.
- Implement real market analysis.
- Implement the future AI analysis engine.
- Add Supabase.
- Modify Firebase authentication logic.
- Implement actual premium payments or subscriptions.
- Introduce trading execution, broker integrations or order-placement
  functionality.
- Add unrelated features not specified in this prompt.

Do not expand the scope independently.

If a feature is planned for a future phase, build only its required
presentational interface.

------------------------------------------------------------------------

# 3. CRITICAL PRESERVATION REQUIREMENTS

The existing working parts of Tharion.AI must remain intact.

## 3.1 Existing opening experience

Preserve the existing:

1.  Pure black splash screen.
2.  Original Tharion.AI logo animation.
3.  Existing logo appearance, proportions and visual identity.
4.  Existing THARION.AI wordmark and typography treatment.
5.  Existing Powered By Fx inti world footer.
6.  Registration/onboarding experience.
7.  Existing registration fields and interactions.
8.  Existing authentication and login functionality.
9.  Existing successful authentication-to-dashboard transition.

Do not redesign the existing logo.

Do not replace it with a newly generated logo.

Do not alter the original opening animation unless a technical conflict
makes it absolutely necessary.

After successful authentication, the user should now enter the newly
implemented main dashboard instead of the previous blank black screen.

## 3.2 Firebase preservation — MANDATORY

The existing Firebase configuration is essential to this project.

The exact file:

`app/google-services.json`

MUST remain present in the project.

Strict rules:

- Never delete this file.
- Never rename it.
- Never move it.
- Never overwrite it with a placeholder.
- Never replace it with a dummy configuration.
- Never create a new Firebase project or Firebase Android application.
- Never change the existing application ID to solve unrelated issues.
- Never remove the Google Services Gradle plugin.
- Never remove Firebase Authentication dependencies.
- Never disable the existing Firebase integration.
- Never modify Firebase configuration unnecessarily.

Before completing the task, explicitly verify that
`app/google-services.json` still exists at the exact original location.

If the file is already missing, stop and clearly report the issue
instead of silently creating a placeholder.

------------------------------------------------------------------------

# 4. OFFICIAL THARION.AI DESIGN IDENTITY

The entire new interface must follow the following visual direction.

**Design philosophy: Premium Apple-inspired aesthetics combined with a
professional institutional financial workspace.**

This is a hybrid design language.

It must combine:

- The visual refinement of premium consumer applications.
- The information architecture of professional financial software.
- The precision and discipline of a serious fintech product.
- The clarity and usability of a modern native Android application.

Do not copy Apple's interface or another financial application's design.

Create an original Tharion.AI identity.

## 4.1 Primary visual theme

The application must retain its pure black background identity.

Use the following proposed palette as the foundation:

- Main background: `#000000`
- Primary surface: `#101114`
- Secondary surface: `#181A1F`
- Elevated surface: `#202329`
- Subtle border: `#30343B`
- Primary text: `#F2F3F5`
- Secondary text: `#A1A7B0`
- Muted text: `#747B85`
- Primary accent: Platinum Silver `#C5CBD3`
- Bright silver highlight: `#E5E8EC`

These values are starting design tokens. Refine them carefully where
necessary while maintaining the same visual identity.

## 4.2 Accent colour discipline

Silver is the primary accent.

Use silver for:

- Selected navigation.
- Important actions.
- Active interface states.
- Selected market categories.
- Key interface highlights.
- Important icons and subtle borders.

Do not make every element silver.

Maintain a controlled contrast hierarchy.

The existing yellow Tharion AI identity icon may retain its yellow
colour as a dedicated signature element.

Yellow must not become a competing global accent colour.

Do not use unnecessary bright green LIVE labels.

## 4.3 Background and surfaces

The black background is intentional and must remain.

However, the application must not look like a collection of ordinary
white-text elements placed on a black screen.

Use sophisticated surface layering.

Create visual depth using:

- Carefully controlled charcoal surfaces.
- Subtle borders.
- Appropriate elevation.
- Consistent spacing.
- Carefully selected shadows where supported.
- Refined panel separation.

Avoid excessive gradients, excessive glassmorphism, glowing borders and
unnecessary decorative effects.

The result must feel elegant, restrained and expensive.

------------------------------------------------------------------------

# 5. TYPOGRAPHY SYSTEM — EXTREMELY IMPORTANT

One of the main reasons the previous design felt basic was its
typography.

Treat typography as a major part of the product identity.

Do not use the same font size, weight and styling everywhere.

Create a coordinated typography system with clearly defined roles.

Required hierarchy:

1.  Main brand wordmark.
2.  Primary screen headings.
3.  Section headings.
4.  Market names and important labels.
5.  Numerical information.
6.  Secondary descriptions.
7.  Small metadata.
8.  Status labels.

Typography requirements:

- Use a modern, refined sans-serif typeface.
- Explore high-quality options such as Manrope or Inter where compatible
  with the existing Android project.
- Use appropriate font weights.
- Maintain carefully controlled letter spacing.
- Use consistent line heights.
- Use tabular numerals for financial numerical information where
  appropriate.
- Ensure smaller text remains readable on actual mobile screens.
- Avoid unnecessarily tiny labels.
- Avoid excessive uppercase text.
- Avoid inconsistent font usage.

The THARION.AI wordmark must retain its existing identity.

Do not replace the existing brand typography with an ordinary generic
heading.

------------------------------------------------------------------------

# 6. MAIN DASHBOARD — COMPLETE DESIGN SPECIFICATION

The main dashboard is the central control centre of Tharion.AI.

A user should be able to understand the application's structure and
access its major sections without confusion.

Use an adaptive hybrid layout:

- The upper portion should feel spacious and premium.
- Important information should have strong visual hierarchy.
- Market information should be relatively compact.
- The Tharion Analysis area should be prominent.
- Market Movers should be easy to scan.
- The screen should scroll naturally to reveal additional future
  sections.

Do not overcrowd the initial viewport.

Do not force every possible feature into the first screen.

## 6.1 TOP HEADER

Create a refined top header.

LEFT SIDE:

Display:

**THARION.AI**

Use the existing brand identity where possible.

The wordmark should be visually prominent without dominating the screen.

Remove the previous generic heading "Market" from the top header.

Remove the green LIVE text that appeared next to the old header.

RIGHT SIDE:

Provide three primary controls:

1.  Search icon.
2.  Notification icon.
3.  Profile icon/avatar.

All three must have proper touch targets and interaction feedback.

### Search

Search should open a dedicated, visually refined search interface.

It will eventually support market and symbol discovery.

For this phase, implement the frontend interface only.

Do not connect a real market search API.

### Notifications

Create a dedicated notification screen.

Use a clean empty state when there are no notifications.

Do not invent real notifications.

### Profile

The profile icon must open a dedicated profile/account interface.

The profile section is a major account control centre.

It must include appropriate areas for:

- User profile information.
- Full name.
- Email address.
- Account details.
- Account status.
- Premium membership information.
- Premium upgrade entry point.
- Account settings.
- Appearance preferences.
- Privacy-related settings entry.
- Logout option.

Display the actual authenticated user's available information wherever
the existing authentication implementation exposes it.

Never hardcode a fictional user's personal details.

### Premium section

Create a visually premium membership area.

The interface may show:

- Current plan.
- Membership status.
- Premium benefits entry point.
- Upgrade to Premium action.

However, do not implement actual payment processing, subscription
creation or billing integration.

Any purchase-related action must remain a presentational navigation
element for this phase.

Do not claim that a user has purchased Premium unless the existing
system actually confirms it.

------------------------------------------------------------------------

# 7. MARKET CATEGORY SELECTOR

Immediately below the header, create the main market category section.

There must be exactly these three primary categories:

1.  Stocks
2.  Crypto
3.  Forex

Remove all other category shortcuts from this section for now.

Use refined category tabs or compact premium selectors.

The selected category must be clearly identifiable.

Use subtle silver styling for the selected state.

Do not make the selector look like three ordinary default Android
buttons.

The categories should be visually balanced.

------------------------------------------------------------------------

# 8. MARKET REGION SELECTOR

Provide the following region options:

- India
- US
- Global

These options must be easy to discover and interact with.

Create a sophisticated selection treatment.

The selected region should have a clear visual state.

For this phase, implement the frontend selection behavior only.

Do not connect exchange APIs or live regional market data.

Do not falsely indicate that market information is live.

------------------------------------------------------------------------

# 9. MARKET STATUS SECTION

Create a dedicated section named:

**Market Status**

The previous design's concept of displaying two market status areas was
liked and must be retained.

Keep exactly two market status presentation areas in the initial design.

Focus on:

- Clear information hierarchy.
- Elegant section heading.
- Refined status presentation.
- Proper alignment.
- Readable typography.
- Consistent card proportions.

Do not invent market opening/closing states.

Do not generate fake opening times, exchange states or market
statistics.

Because a real market data provider is not integrated yet, use an honest
neutral unavailable state wherever actual information would otherwise be
displayed.

The interface should still look intentionally designed rather than
broken or empty.

The word "Holiday", if required in a future market-status
implementation, must not appear as cheap bright text.

Use a carefully designed compact status treatment with appropriate
contrast and typography.

------------------------------------------------------------------------

# 10. THARION ANALYSIS — MAJOR FEATURE AREA

This section replaces the previous Trading Signals section.

Remove the previous:

- Trading Signals title.
- Active signal count.
- Profit count.
- Unnecessary yellow signal/status icon.
- Any fake trading performance information.

The new section title must be:

**THARION ANALYSIS**

This is one of the most important parts of the future Tharion.AI
product.

It should feel like the entrance to an intelligent market analysis
workspace.

## 10.1 Analysis entry

The section should contain:

- THARION ANALYSIS heading.
- A refined analysis-related visual identity.
- Appropriate iconography.
- A clear interaction to choose a market.

When the user taps this section, open a market-selection experience.

The user must be able to:

- Select a market category.
- Browse the available selection interface.
- Search for a symbol.
- Select a symbol.
- Open its dedicated analysis workspace.

Do not connect a real symbol search API.

Build the frontend architecture so that a real symbol catalogue can be
integrated later.

Do not invent a real market catalogue and claim that it is connected.

## 10.2 Dedicated analysis workspace

After a market is selected, open a dedicated full-screen analysis
interface.

The interface must be designed as a serious professional workspace.

It should include:

- Selected symbol title area.
- Market category information.
- A dedicated chart area.
- Space for future timeframe controls.
- Space for future chart tools.
- Space for future analysis information.
- Start Your Analysis interaction.

Do not implement an actual chart engine in this phase.

Do not use TradingView Lightweight Charts.

Do not use GoCharting.

Do not add a random chart image.

Do not draw fake candlesticks.

Do not generate fake market movement.

### Chart area — current phase

The chart area must remain completely black.

Place the following text in the centre:

**NO DATA FEED**

Requirements:

- Small typography.
- Low opacity.
- Refined letter spacing.
- Neutral silver-grey appearance.
- Proper centre alignment.

It must look like an intentional unavailable-data state, not an error
screen.

Do not display a large error icon.

Do not display a fake chart.

## 10.3 Start Your Analysis interaction

Below the chart area, create the:

**Start Your Analysis**

interaction.

The original Tharion.AI logo should be used as the visual identity of
this interaction wherever appropriate.

When the user activates it:

1.  Start a refined logo-centred animation.
2.  Use subtle scale, opacity and controlled visual motion.
3.  Make the interaction feel intelligent and premium.
4.  Provide appropriate loading feedback.
5.  Avoid excessive glowing effects or flashy particle animations.

IMPORTANT:

The actual analysis engine will be developed in future phases.

Do not fabricate analysis.

Do not return fictional market conclusions.

Do not pretend to perform real technical analysis.

Do not create a fake AI response.

If the user activates this interaction in the current phase, show a
carefully designed informative state explaining that the analysis engine
will be available in a future development phase.

The initial animation can be previewed as a UI interaction, but it must
never falsely claim that real analysis has completed.

The future analysis engine must be capable of being connected without
requiring a complete redesign of this workspace.

------------------------------------------------------------------------

# 11. MARKET MOVERS SECTION

The existing Market Movers section was liked and must be retained.

Keep its name:

**Market Movers**

It should appear below Tharion Analysis in the main dashboard.

Design it as a premium, easy-to-scan market information list.

Use:

- Clean item alignment.
- Proper typography.
- Appropriate row separation.
- Subtle interaction states.
- Consistent spacing.
- Carefully designed symbol/name presentation.

The section should be prepared for future market-data integration.

However:

- No live market feed is available in this phase.
- Do not invent prices.
- Do not invent percentage changes.
- Do not show fake gainers or losers.
- Do not use randomly generated financial values.
- Do not show fabricated live indicators.

Where market information is unavailable, use an intentional neutral
placeholder or an appropriate empty state.

The section should remain visually polished even without connected data.

The main dashboard must support vertical scrolling.

Future content may be added below Market Movers without requiring a
complete dashboard redesign.

------------------------------------------------------------------------

# 12. BOTTOM NAVIGATION — EXACT STRUCTURE

Remove the previous unnecessary navigation options:

- Portfolio
- Signals
- Unnecessary yellow warning-style icon
- Any unrelated shortcut

Create exactly these four main navigation destinations:

1.  Market
2.  Watchlist
3.  Tharion AI
4.  Discover

Use a sophisticated, custom-styled bottom navigation bar.

Requirements:

- Consistent icon style.
- Proper touch targets.
- Carefully aligned labels.
- Subtle selected-state animation.
- Silver accent for the selected normal navigation item.
- No oversized icons.
- No default Android navigation appearance.
- No unnecessary bright backgrounds.
- No inconsistent spacing.

The bottom navigation must remain visually integrated with the black
background.

It should not feel like a separate generic component attached to the
bottom.

## 12.1 MARKET

The Market destination opens the main dashboard.

This is the primary home destination.

## 12.2 WATCHLIST

Create a dedicated Watchlist screen.

This screen will eventually allow users to save and organize market
symbols.

For this phase:

- Build the visual interface.
- Create a refined empty state.
- Provide a visually appropriate add-symbol entry point.
- Prepare the screen for future watchlist functionality.

Do not connect a backend.

Do not save fake watchlist data permanently.

## 12.3 THARION AI

This is the dedicated personal AI assistant destination.

Retain the existing yellow Tharion AI signature identity icon.

The icon should be distinctive without making the entire navigation bar
yellow.

When the user taps it, open a dedicated screen.

The screen must display:

**UNDER CONSTRUCTION**

However, do not simply place plain text in the centre of an empty black
screen.

Create an intentionally designed premium Under Construction experience.

Use:

- Existing Tharion branding.
- Appropriate visual hierarchy.
- Refined typography.
- A subtle animation if appropriate.
- A short secondary explanation that this feature is being developed.

Do not implement a chatbot.

Do not create fake conversations.

Do not add a fake AI input field that pretends to work.

This feature will be implemented in a future phase.

## 12.4 DISCOVER

This section will eventually contain general financial news and relevant
market-related information.

It must be designed as a dedicated Discover/news destination.

For the current phase:

- Create the screen structure.
- Create an appropriate Discover heading.
- Prepare a refined content area.
- Keep the news list empty.
- Do not create fake headlines.
- Do not add fabricated news sources.
- Do not connect news APIs.
- Do not invent upcoming news.

The screen must look intentionally prepared for future news integration.

------------------------------------------------------------------------

# 13. PROFESSIONAL MOTION DESIGN

Motion is a major part of the visual quality of this application.

Do not use generic default Android screen transitions everywhere.

Create a consistent motion system.

## 13.1 General screen navigation

Use:

- Smooth fade transitions.
- Subtle scale movement.
- Carefully controlled easing.
- Appropriate transition duration.
- Consistent directional movement where suitable.

Suggested starting duration:

250–350 ms for ordinary screen transitions.

Do not apply one identical animation blindly to every interaction.

## 13.2 Profile opening

The profile interface should open with a polished transition.

The interaction should feel connected to the header profile icon.

## 13.3 Bottom navigation

When changing navigation destinations:

- Update selected-state styling smoothly.
- Avoid harsh visual jumps.
- Avoid unnecessary bouncing.
- Preserve screen state where appropriate.
- Prevent duplicate screen instances.

## 13.4 Card and button interactions

Use subtle press feedback.

Examples:

- Small scale response.
- Controlled opacity changes.
- Smooth state transitions.

Do not make every button bounce.

## 13.5 Performance

Target smooth 60 FPS performance on supported Android devices.

Use hardware-accelerated rendering where appropriate.

Avoid:

- Excessive blur.
- Huge shadows.
- Unnecessary particle effects.
- Continuous animations that consume resources.
- Excessive recomposition or unnecessary redraws.
- Expensive transitions that cause frame drops.

Performance is more important than decorative complexity.

------------------------------------------------------------------------

# 14. RESPONSIVE AND DEVICE-AWARE DESIGN

The app must be designed for actual Android mobile devices.

Do not design only for a large desktop preview.

Ensure:

- Correct status bar handling.
- Correct navigation bar handling.
- Proper safe-area spacing.
- No content hidden behind system UI.
- Proper touch targets.
- No horizontal overflow.
- No clipped text.
- No overlapping cards.
- No unexpected layout shifts.
- Smooth vertical scrolling.
- Appropriate keyboard handling.
- Proper responsiveness to different phone dimensions.

Use the project's existing device-mode architecture if present.

Do not implement the future PC Mode in this phase.

Do not introduce automatic device-mode switching.

Do not change the existing application orientation policy without
necessity.

------------------------------------------------------------------------

# 15. REUSABLE DESIGN SYSTEM

Do not create every screen independently with inconsistent styling.

Establish reusable components.

Where compatible with the existing architecture, create reusable
elements for:

- Brand header.
- Search button.
- Notification button.
- Profile button.
- Section headings.
- Market category selector.
- Region selector.
- Market status cards.
- Analysis entry card.
- Market mover rows.
- Bottom navigation.
- Empty states.
- Under Construction screen.
- Profile panels.
- Premium membership presentation.
- Search interface.
- Notification interface.

Use centralized design tokens for:

- Colors.
- Typography.
- Spacing.
- Corner radii.
- Borders.
- Elevation.
- Animation durations.
- Motion easing.

Avoid duplicating large blocks of styling code.

The component system must be maintainable and suitable for future
expansion.

Do not over-engineer simple components.

------------------------------------------------------------------------

# 16. FUNCTIONAL INTERACTION REQUIREMENTS

Every visible interactive element must have a meaningful response.

Do not create decorative controls that look clickable but do nothing.

Verify:

- Search opens the search interface.
- Notification opens the notification interface.
- Profile opens the profile screen.
- Premium entry opens the premium information interface.
- Market categories respond to selection.
- Region options respond to selection.
- Tharion Analysis opens market selection.
- Market selection opens the analysis workspace.
- Start Your Analysis activates the appropriate
  future-engine-unavailable state.
- Market Movers rows respond appropriately where designed as selectable
  elements.
- Watchlist opens its dedicated screen.
- Tharion AI opens the Under Construction screen.
- Discover opens the news destination.
- Bottom navigation works correctly.
- Back navigation behaves correctly.
- Screen transitions do not create duplicate destinations.
- Scrolling works correctly.

Do not add fake functionality simply to make the application appear
complete.

------------------------------------------------------------------------

# 17. STRICT VISUAL QUALITY REQUIREMENTS

The previous interface was considered too basic.

Avoid repeating that problem.

DO NOT:

- Use generic dashboard templates.
- Use ordinary default Material cards without refinement.
- Use random icon packs with inconsistent styles.
- Use excessive rounded rectangles everywhere.
- Use unnecessary bright colours.
- Use cheap-looking labels.
- Use inconsistent typography.
- Use randomly sized icons.
- Use poor spacing.
- Use huge empty areas without intentional composition.
- Use excessive gradients.
- Use unnecessary glass effects.
- Use generic loading spinners everywhere.
- Use placeholder content that looks like actual financial information.
- Use fabricated market statistics.
- Use fake analysis results.
- Use emoji as a substitute for professional icons.
- Use a basic web-dashboard layout inside the native Android app.

Every screen must have a clear design purpose.

Every visual element must have a reason to exist.

Professional quality does not mean adding more cards, colours or
effects. It means making every detail intentional.

------------------------------------------------------------------------

# 18. FUTURE-PHASE COMPATIBILITY

This is important.

The current interface will later connect with additional capabilities.

Design the architecture so that future implementation can add:

- Real market data.
- Historical market candles.
- Live market updates.
- Professional chart engine.
- Advanced charting tools.
- Technical indicators.
- Tharion analysis engine.
- Additional AI capabilities.
- News aggregation.
- Watchlist persistence.
- Premium subscription functionality.
- Additional workspace tools.

Do not implement these future features now.

Do not create fake versions of them.

Avoid tightly coupling UI components to nonexistent data providers.

Use suitable interfaces, state models and separation of responsibilities
where appropriate.

The UI must be ready for future integration without requiring a complete
redesign.

------------------------------------------------------------------------

# 19. CODE QUALITY — ZERO LAZY IMPLEMENTATION

This project must not contain rushed, incomplete or careless
implementation.

Strict requirements:

1.  No placeholder production code.
2.  No fake backend.
3.  No dummy market feed.
4.  No random generated financial information.
5.  No unnecessary TODO-based implementations for required current-phase
    functionality.
6.  No empty click handlers.
7.  No dead navigation controls.
8.  No duplicate components created unnecessarily.
9.  No unnecessary dependencies.
10. No unnecessary architecture migration.
11. No broken resource references.
12. No missing assets.
13. No hardcoded personal user information.
14. No fake premium membership state.
15. No fake authentication state.
16. No destructive replacement of existing working code.
17. No unrelated feature implementation.
18. No ignoring compiler warnings that indicate actual implementation
    problems.
19. No visual implementation that works only in preview but fails on the
    Android device.
20. No incomplete screens presented as finished work.

Write clean, maintainable, production-quality code.

Use meaningful naming.

Use appropriate separation of UI, state and navigation responsibilities.

Handle loading, empty and unavailable states intentionally.

Do not use shortcuts that reduce maintainability or visual quality.

------------------------------------------------------------------------

# 20. TESTING AND FINAL VERIFICATION

Before declaring completion:

### Project integrity

- Verify the original splash screen.
- Verify the original logo.
- Verify registration and login.
- Verify the Firebase authentication flow.
- Verify the exact existence of `app/google-services.json`.
- Verify the existing application ID.
- Verify the Google Services plugin.
- Verify Firebase dependencies remain intact.

### Dashboard verification

- Verify the dashboard opens after authentication.
- Verify all four bottom navigation destinations.
- Verify scrolling.
- Verify category selection.
- Verify region selection.
- Verify search.
- Verify notifications.
- Verify profile.
- Verify premium information screen.
- Verify Tharion Analysis navigation.
- Verify the black No Data Feed chart state.
- Verify Start Your Analysis interaction.
- Verify Watchlist.
- Verify Tharion AI Under Construction screen.
- Verify Discover empty state.

### Visual verification

Inspect the actual Android rendering.

Check:

- Typography.
- Alignment.
- Padding.
- Margins.
- Surface contrast.
- Icon consistency.
- Text readability.
- Safe areas.
- Animation smoothness.
- Screen transitions.
- Small-screen responsiveness.

Do not rely only on code inspection.

### Build verification

Run the appropriate existing Gradle build task.

Resolve actual compilation errors.

Do not hide errors by removing required functionality.

Do not modify unrelated project configuration to bypass build failures.

Verify that the project can produce a working Android APK.

------------------------------------------------------------------------

# 21. FINAL DELIVERY REPORT

After implementation, provide a concise but complete report containing:

1.  What was implemented.
2.  Which screens were created.
3.  Which existing screens and functionality were preserved.
4.  Which interactions were verified.
5.  Which features are intentionally reserved for future phases.
6.  Whether Firebase configuration remains intact.
7.  Whether the Android build succeeded.
8.  Any actual unresolved technical limitations.

Do not claim that something works unless it was actually verified.

------------------------------------------------------------------------

# FINAL INSTRUCTION

Read the complete prompt before beginning.

Inspect the entire existing project before changing code.

Follow the specified visual identity and exact feature scope.

The objective is not to produce a quick dashboard.

The objective is to create the foundation of a premium, original,
professional financial intelligence application called **Tharion.AI**.

Prioritize design excellence, interaction quality, maintainability,
performance and project stability.

Do not remove or damage existing working features.

Do not implement backend functionality.

Do not invent functionality.

Do not reduce the requirements to a generic dashboard template.

**Every screen, component, animation, interaction and design decision
must meet a professional product-development standard.**
