# RetroLink Messenger
Native Android recreation of the 2005 MSN Messenger experience. Independent project, not affiliated with Microsoft or Telegram.

## 0.2.0-local
This is an explicitly offline interactive demo. No Telegram credentials, network permissions, real messages or contacts are used. Synthetic contacts, history, replies and simulated nudges are local. Later a Telegram transport can replace the local store. Original vector artwork and synthesized sounds are used instead of extracted proprietary assets.

Build without Android Studio: Actions → RetroLink Android → latest successful run → RetroLink-debug-APK. Unzip and install the APK. The AAB artifact is unsigned and is not ready for Play submission.

Android 8+; SDK 36. Java 17, AGP 8.13, Gradle 8.13. No third-party runtime dependencies. Local preferences contain demo data only.

## Verification checklist
- Launch, change display name, message and presence; restart.
- Search, switch contact list/recent view, collapse groups and open conversations.
- Send messages, insert emoticons, select font and color, revisit history.
- Test send/receive demo nudges, sound and haptic toggle, winks, keyboard and back navigation.
- Verify small and large portrait screens, landscape, accessibility, and compare with MSN 7.5 screenshots.
- Telegram transport, push notifications, real attachments, voice/video calls, real contact presence, production privacy review and signed release are not yet implemented.
