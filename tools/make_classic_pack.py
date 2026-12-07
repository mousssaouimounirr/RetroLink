#!/usr/bin/env python3
"""Build a local resource ZIP from already available, authorized image/audio files.
No downloads. Use only material you have the right to use.
"""
import argparse
from pathlib import Path
import zipfile
import re

NAMES = ["smile", "open-mouthed-smile", "winking-smile", "smile-with-tongue-out", "surprised-smile", "sad-smile", "crying-face", "angry-smile", "hot-smile", "red-heart", "broken-heart", "thumbs-up", "thumbs-down", "red-lips", "hot-smile", "angel", "devil", "sleepy-smile", "red-rose", "gift-with-a-bow", "note", "disappointed-smile", "confused-smile", "secret-telling-smile"]
ALLOWED = re.compile(r"(?:logo|login|watermark|buddy[0-4]|avatar(?:[0-9]|1[0-5])|emoticon(?:[0-9]|[1-9][0-9])|mail|file|font|buzz|wink|chat|video|voice|games|activities|add|message|online)\\.(?:png|gif|webp|wav|mp3|ogg)$")
def main():
    parser = argparse.ArgumentParser(description=__doc__)
    parser.add_argument("folder", type=Path, help="Local folder of resources, e.g. original/ from an authorized archive")
    parser.add_argument("output", type=Path)
    args = parser.parse_args()
    if not args.folder.is_dir():
        parser.error("Input folder is missing")
    if args.output.exists():
        parser.error("Output already exists; choose a fresh filename")
    files = {p.name.lower(): p for p in sorted(args.folder.iterdir()) if p.is_file()}
    selected = {n:p for n,p in files.items() if ALLOWED.fullmatch(n)}
    for index,name in enumerate(NAMES):
        for extension in ("gif","png","webp"):
            source = files.get(name+"."+extension)
            target = f"emoticon{index}.{extension}"
            if source and target not in selected:
                selected[target] = source
    if not selected:
        parser.error("No recognized assets")
    if any(p.stat().st_size>4*1024*1024 for p in selected.values()) or sum(p.stat().st_size for p in selected.values())>30*1024*1024:
        parser.error("Resource size exceeds app limits")
    with zipfile.ZipFile(args.output,"x",compression=zipfile.ZIP_DEFLATED) as z:
        for name,path in sorted(selected.items()):
            z.write(path,name)
    print(f"{len(selected)} assets written to {args.output}")
    missing=[i for i in range(len(NAMES)) if not any(n.startswith(f"emoticon{i}.") for n in selected)]
    if missing: print("Unfilled emoticon indices:",missing)
if __name__=="__main__":
    main()
