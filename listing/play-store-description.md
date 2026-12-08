# TextPilot - Play Store Listing

Updated December 8, 2026. Paste the short and full description into Play Console as written.
Each block of the full description must stay under 4,000 characters in total.

## Short description (80 characters max)

Fast, private SMS and MMS app with optional AI reply suggestions you control.

## Full description

TextPilot is an SMS and MMS messaging app for Android, based on the open source QKSMS project. Send and receive texts, pictures, videos and group messages, with optional AI help writing replies.

SMS AND MMS
• Text, picture, video and group conversations with full threading
• Quick reply from the notification shade
• Dual-SIM support and fast message search
• Scheduled messages, pinned and archived chats, swipe actions
• Block unwanted senders
• Themes, colours, light and dark modes

OPTIONAL AI REPLY SUGGESTIONS
• Get reply suggestions in a conversation when you ask for them
• Choose an on-device AI model (downloaded once, then works on your phone), or your own Ollama server
• Optional auto-reply for when you're busy. It is off by default, asks for your agreement first, adds an "AI" signature to every reply, and never replies to group chats or short codes
• Long-press any AI suggestion to report it
• AI can make mistakes. Check suggestions before you send them

OPTIONAL WEB SYNC FOR SELF-HOSTERS
• Read and send your texts from a browser using a TextPilot web server that you run yourself
• Off by default. When you turn it on, the app explains what it uploads to your server and asks for your agreement

ADS AND THE UPGRADE
• The free version shows ads from Google AdMob
• Messenger+ (one-time in-app purchase) removes ads and unlocks extra features

PRIVACY
• Your messages and contacts stay on your phone unless you turn on Web Sync or an Ollama server, and then they only go to the server you enter
• The app uses Google AdMob for ads and Google Firebase for analytics and crash reports. They never receive your messages or contacts
• Full privacy policy: https://chartmann1590.github.io/textpilot/privacy-policy.html

TextPilot needs to be your default SMS app to send and receive messages.

## Notes for Play Console
- Category: Communication. Contains ads: Yes. In-app purchases: Yes.
- SMS and Call Log permissions declaration: default SMS handler.
- Foreground service declaration: dataSync, for restoring a message backup the user starts (demo video in docs/).
- AI-generated content: yes (reply suggestions); in-app reporting by long-press.
