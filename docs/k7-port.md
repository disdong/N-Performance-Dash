# K7 Premier 포팅: 이름과 설명을 바꾸는 곳

이 앱은 [L3V3L-Z3R0](https://github.com/L3V3L-Z3R0)의
[N Performance Dash](https://github.com/L3V3L-Z3R0/N-Performance-Dash)를 바탕으로 합니다.
원작은 2020 더 뉴 그랜저 IGPE 3.0 LPI용이고, 이 포팅판은 K7 프리미어(YG) 3.0 GDI,
8단 자동, 한국형 Gen5W V039에 맞췄습니다. 이름이나 설명을 바꿀 때도 원작자 표기는 남겨 두세요.

## 어디에 무엇이 있나

| 보이는 곳 | 파일 | 고칠 줄 | 바꿔도 되나 |
|---|---|---|---|
| NEMESIS 패키지 스토어의 이름·설명·버전 | `packaging/nemesis/ko.data`, `packaging/nemesis/en.data` | `name=`, `short-desc=`, `detailed-desc=`, `package-version=` | 바꿔도 되지만 글자 수 제한 있음 (아래 참고) |
| 런처(앱 목록)에 보이는 앱 이름 | `app/AndroidManifest.xml` | `android:label="N 퍼포먼스 대시"` | 바꿔도 됨. 영어판 이름은 `english/strings.json`에 번역을 같이 넣어야 함 |
| 앱 버전 (설정 화면 등) | `app/AndroidManifest.xml` | `android:versionCode`, `android:versionName` | 다시 빌드할 때마다 `versionCode`를 1씩 올려야 덮어쓰기 설치가 됨 |
| 화면 상단 차종명 | `app/assets/theme-backgrounds/*.png` 등 테마 이미지 20장 | 글자가 이미지 안에 그려져 있음 | 이미지를 다시 그려야 해서 직접 고치기는 어려움 |
| 저장소 소개 | `README.md` | 맨 위 소개, `## 설치`의 사양 표, `## English` 아래 같은 부분 | 자유롭게 바꿔도 됨 |
| 빌드 설명 | `docs/build.md` | 5번째 줄, 33번째 줄의 차량 설명 | 자유롭게 바꿔도 됨 |

## 이름 정리 (1.0.36-yg.3부터)

| 항목 | 원작 | 이 포팅판 |
|---|---|---|
| 안드로이드 패키지 | `com.grandeur5w.performance` | `com.k7pe.performance` |
| 자바 폴더 | `app/src/com/grandeur5w/` | `app/src/com/k7pe/` |
| 화면 스크립트 연결 이름 | `window.GrandeurLive` | `window.K7PELive` |
| NEMESIS 패키지 ID | `n.performance.dash` | `n.performance.dash` (바꾸지 않음, 아래 참고) |

패키지 이름이 달라서 원작 앱이나 이전 테스트판(yg.1, yg.2)과는 **별개의 앱**으로 설치됩니다.
둘 다 깔려 있으면 같은 차량 데이터를 동시에 읽으므로, 새 판을 설치하기 전에 NEMESIS에서 이전 패키지를 Uninstall하세요.
테마, 브레이크 기준값 같은 설정은 새 앱에서 다시 정해야 합니다.

NEMESIS 패키지 ID(`.data` 파일의 `id=`)는 원작과 같은 `n.performance.dash`로 둡니다.
이 값은 패키지 스토어 안에서만 쓰는 이름이라 앱 동작과는 관계없습니다.

## NEMESIS.data 글자 수 제한

NEMESIS는 아래 제한을 넘는 패키지를 거부합니다. 거부되면 패키지 스토어에 이름과 Package ID가 빈칸으로 뜨고, 설치하면 "Operation failed"가 나옵니다.
1.0.40~1.0.42가 이 증상이었고, 원인은 `detailed-desc`가 369자였던 것입니다.

| 항목 | 제한 |
|---|---|
| `short-desc` | 64자 이하 (따옴표 제외) |
| `detailed-desc` | 256자 이하 (따옴표 제외) |
| `id` | 영문, 숫자, `.` `_` `-`만, 64자 이하 |
| `package-version` | 숫자와 점만 (예: `1.0.43`) |

`packaging/make_nemesis.py`가 패키지를 만들기 전에 이 제한을 검사하고, 넘으면 어떤 항목이 몇 자인지 알려주고 멈춥니다.

## 바꾸지 말아야 할 것

| 항목 | 위치 | 이유 |
|---|---|---|
| `com.grandeur5w.activesound` | `app/AndroidManifest.xml`, `ActiveSoundLink.java` | 원작자의 N 액티브 사운드 앱 이름. 이 포팅판에서는 쓰지 않지만 다른 앱을 가리키는 이름이라 그대로 둠 |
| `com.grandeur5w.modecontrol` | `ModeScreenService.java` | 원작자의 모드 버튼 연동 앱 이름. 원작자 서명으로만 연결되므로 테스트 키 빌드에서는 원래부터 동작하지 않음 |
| `IGPE21`, `YGPE` 같은 프로필 이름 | `Profile.java` 등 | 헤드유닛 펌웨어를 구분하는 값이라 바꾸면 차량 확인이 깨짐 |

## NEMESIS 패키지 다시 만들기

서명된 APK가 있으면 아래 명령으로 USB 패키지를 만듭니다.

```bash
python3 packaging/make_nemesis.py build/N-Performance-Dash-yg-ko.apk ko build/N-Performance-Dash-USB-K7-KO.zip
```

`.data` 파일만 고쳤으면 APK는 다시 빌드할 필요가 없습니다. 같은 APK로 패키지만 다시 만들면 됩니다.
그래도 `package-version=`은 올려야 NEMESIS가 새 버전으로 인식합니다. 만든 zip은 압축을 풀어서 USB 루트에 넣어야 합니다.

## 서명 (1.0.36-yg.4부터)

배포판은 테스트 키가 아닌 이 포팅판 전용 릴리스 키로 서명합니다.

| 항목 | 값 |
|---|---|
| 인증서 | `CN=K7PE N Performance Dash, O=K7PE` (RSA 4096, 2076년까지 유효) |
| 인증서 SHA-256 | `a7b991941015843d6605ef26b72aaba746c892a8d5b8ad12a7bf6cedce822c9e` |

- 키 파일(`k7pe-release.jks`)과 비밀번호는 저장소에 올리지 않습니다. `.gitignore`가 `*.jks`와 `/build/`를 막고 있습니다.
- 앞으로 나오는 모든 업데이트는 **같은 키로** 서명해야 기존 설치 위에 덮어쓰기가 됩니다. 키를 잃어버리면 사용자가 앱을 지우고 다시 설치해야 합니다.
- 서명 명령 (`zipalign` 후):

```bash
apksigner sign --ks k7pe-release.jks --ks-key-alias k7pe-release --min-sdk-version 19 --out signed.apk aligned.apk
```
