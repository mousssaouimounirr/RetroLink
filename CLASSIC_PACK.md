# Optional classic resource pack (local only)

RetroLink deliberately ships original fallback artwork and sounds. Microsoft artwork, icons, sounds, photos and logos are not included. A public GitHub repository does not establish a license for third-party media. Only import resources you have the right to use. This ZIP stays in app-private storage; no uploads, network requests or executable files.

## Import
Create a ZIP with flat filenames (no directories), select Herramientas → Importar recursos clásicos. Restart is not needed. Herramientas → Quitar recursos importados restores the fallback assets. Each import replaces the previous pack. Maximum 4 MB per file and 30 MB total uncompressed, 300 ZIP entries. Images up to 2048×2048. PNG/GIF/WebP (GIF currently shown as first frame); WAV/MP3/OGG for audio. Unrecognized files ignored.

| Filename base | Use |
| --- | --- |
| logo | Internal logo (launcher remains RetroLink) |
| login | Sign-in display picture |
| buddy0 / buddy1 / buddy2 / buddy3 | Online / away / busy / offline buddy |
| avatar0 ... avatar15 | Display pictures (first 12 selectable) |
| mail, file, font, buzz, wink, chat, video, voice, games, activities | Toolbar art |
| message, online, buzz, wink | Sounds (audio extensions) |
| emoticon0 ... emoticon23 | In picker and inline text |

Emoticon order: 0 = :-); 1 = :-D; 2 = ;-) ; 3 = :-P; 4 = :-O; 5 = :-(; 6 = ;_;; 7 = :-@; 8 = B-); 9 = (L); 10 = (U); 11 = (Y); 12 = (N); 13 = (K); 14 = (H); 15 = (A); 16 = (6); 17 = (Z); 18 = (F); 19 = (G); 20 = (8); 21 = :-|; 22 = :-S; 23 = :-*.

## References
- https://www.shahabjafri.com/2005/07/24/msn-messenger-75-reviewed/ (contemporary reference)
- https://github.com/Lisandro46/retroskin-msn-icq-for-wsp (desktop 7.5-inspired reference, not copied)
- https://github.com/gmorb/msn-messenger-android-public (Android 8-inspired bring-your-own-assets approach, not copied)
- https://github.com/bernzrdo/msn-emoticons (original emoticon archive, not included or licensed here)
- https://www.microsoft.com/en-us/legal/intellectualproperty/trademarks (brand policy)

## Limitations
Import is for prepared ZIPs, not an MSI/EXE extractor. No original resource ZIP is supplied. Animated GIF/SWF winks not yet supported; local winks use the existing vector animation. Screens need physical device comparison. Production app identity must remain independent.
