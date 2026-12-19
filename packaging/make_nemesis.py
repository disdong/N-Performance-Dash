#!/usr/bin/env python3
"""Wrap a signed APK into a NEMESIS USB package.

usage: python3 packaging/make_nemesis.py <signed.apk> <ko|en> <out.zip>

The text the NEMESIS Package Store shows (name, version, descriptions) comes
from packaging/nemesis/<ko|en>.data. Edit that file, not this script.
Unzip the resulting zip onto the root of the USB drive before installing.

NEMESIS refuses a package whose text breaks its limits, and then shows a
blank Package Store entry and "Operation failed". check() stops the build
before that happens.
"""
import io
import re
import sys
import zipfile
from pathlib import Path

HERE = Path(__file__).resolve().parent


LIMITS = {'short-desc': 64, 'detailed-desc': 256, 'changelog': 64}


def check(info):
    fields = {}
    for line in info.splitlines():
        if '=' in line and not line.startswith('['):
            key, value = line.split('=', 1)
            fields.setdefault(key.strip(), value.strip())
    problems = []
    for key, limit in LIMITS.items():
        if key in fields:
            text = fields[key].strip('"')
            if len(text) > limit:
                problems.append(f'{key} is {len(text)} characters, NEMESIS allows {limit}')
    pid = fields.get('id', '')
    if not re.fullmatch(r'[A-Za-z0-9_][A-Za-z0-9._-]{0,63}', pid) or '..' in pid:
        problems.append(f'id "{pid}" may use only letters, digits, . _ - (max 64)')
    if not re.fullmatch(r'\d+(\.\d+)*', fields.get('package-version', '')):
        problems.append('package-version must be dotted numbers, e.g. 1.0.43')
    if problems:
        sys.exit('NEMESIS.data problems:\n  ' + '\n  '.join(problems))


def main():
    if len(sys.argv) != 4 or sys.argv[2] not in ('ko', 'en'):
        sys.exit(__doc__)
    apk, lang, out = Path(sys.argv[1]), sys.argv[2], Path(sys.argv[3])
    info = (HERE / 'nemesis' / f'{lang}.data').read_text(encoding='utf-8')
    check(info)
    version = next(line.split('=', 1)[1].strip() for line in info.splitlines()
                   if line.startswith('package-version='))
    inner_name = f'N-Performance-Dash-K7-{version}-{lang.upper()}-Nemesis.zip'
    inner = io.BytesIO()
    with zipfile.ZipFile(inner, 'w', zipfile.ZIP_DEFLATED) as z:
        z.writestr('NEMESIS.data', info)
        z.write(apk, 'app/N-Performance-Dash.apk')
    outer = f'[nemesis]\nversion=1.1\ntype=install\npath=packages/{inner_name}\n'
    with zipfile.ZipFile(out, 'w', zipfile.ZIP_DEFLATED) as z:
        z.writestr('NEMESIS.data', outer)
        folder = zipfile.ZipInfo('packages/')
        folder.external_attr = (0o40755 << 16) | 0x10
        z.writestr(folder, b'', compress_type=zipfile.ZIP_STORED)
        z.writestr(f'packages/{inner_name}', inner.getvalue())
    print(out)


if __name__ == '__main__':
    main()
