# ⌚ Wayfinder Ultra Black **v2** — 갤럭시 워치 울트라용 Watch Face Format 시계판

Apple Watch Ultra **Wayfinder(웨이파인더)** 의 나침반·눈금 다이얼 감성을 **올블랙 + 애플 울트라 인터내셔널 오렌지 + 화이트**로 재해석한
480×480 원형 Wear OS용 **Google Watch Face Format (WFF v2)** 시계판입니다.
Java/Kotlin 코드 없이 리소스(XML + PNG)만으로 동작하는 정식 WFF APK 구조입니다.

> **v2 리디자인 요약** — 실물 Wayfinder 사진과 비교 피드백("좀 다른것 같은디", "시침 분침 초침도 색갈이 다르고")을 반영했습니다.
> 1. **진짜 Wayfinder 이중 나침반 베젤**: 반경 **138~168px** 에 두툼한 오렌지 나침반 링 + **180개 촘촘한 방위 눈금(2° 간격)** + 회전 배치 방위 숫자(`30 · 60 · E · 120 · 150 · S · 210 · 240 · W · 300 · 330 · N`) + 상단 오렌지 삼각형 마커.
> 2. **바깥 4모서리 위젯을 링 바깥쪽으로 이동**: slot 4~7 이 반경 `173~231px` 코너(10·2·8·4시)에 배치됨 (`중심거리+반지름 ≤ 232px`, `내곽 ≥ 170px`).
> 3. **안쪽 다이얼(r < 136px) 콤팩트 구성**: 12시 아래 디지털 `HH:MM` + 가운데 3개 원형 슬롯(r=32, `중심거리+반지름 ≤ 134px`).
> 4. **바늘 분리**: 시침·분침 = 흰색 굵은 아웃라인 + 어두운 반투명 **스켈레톤(hollow)** 인레이 / 초침 = 선명한 오렌지 `#FF5A1F` 얇은 바늘 + 허브 점.
> 5. **나이트 모드**: 동일 형상을 크림슨 레드 `#FF3B30` 톤으로 (`bezel_ring_night.png`, `hand_*_night.png`, `hand_second_night.png`).

| 항목 | 값 |
|---|---|
| 해상도 | 480 × 480 (원형, `clipShape="CIRCLE"`) |
| 대상 기기 | 갤럭시 워치 울트라 (Wear OS 5 / 6, API 34+) |
| Watch Face Format | **버전 2** (`com.google.wear.watchface.format.version = 2`) |
| minSdk / targetSdk / compileSdk | 34 / 34 / 34 |
| 패키지 | `com.exup.wayfinder` |
| 버전 | versionCode **2** / versionName **2.0** (v2 리디자인) |
| AGP / Gradle | 8.7.3 / 8.9 (wrapper 포함) |
| APK 이름(워치 목록) | **Wayfinder Ultra Black** |

> **왜 WFF 버전 2(minSdk 34)인가요?**
> 요구 사양에 포함된 `GOAL_PROGRESS` 컴플리케이션 유형과 날씨 데이터(`WEATHER.*`) 기본 표시는
> WFF **버전 2(Wear OS 5, API 34)** 부터 제공됩니다. 공식 WFF v1 스키마에는 `GOAL_PROGRESS`가 없어
> v1으로 선언하면 스키마 검증에 실패하고 해당 슬롯이 동작하지 않습니다.
> 갤럭시 워치 울트라는 Wear OS 5 출시 기기이고 Wear OS 6까지 올라가므로 v2 + minSdk 34로 선언했습니다.
> (Google 안내: `format.version`과 `minSdk`를 일치시킬 것)

---

## 1. 화면 구성 한눈에 보기

```
                     ▼ (상단 오렌지 삼각형 마커)
   [slot4] 10시                           2시 [slot5]   ← r 173~231 바깥 코너 58×58
       ╭────────────── 138~168 베젤 존 ──────────────╮
       │  ▓▓ 두툼한 오렌지 나침반 링 138.5~146 ▓▓      │
       │   N · 30 · 60 · E · 120 · 150 · S · 210 ·  │  ← 방위 숫자 r≈152 (회전 배치)
       │   240 · W · 300 · 330  + 180개 미세 눈금    │  ← 눈금 r 156~167, 프레임 r=167.4
       │  ╭─────────── 안쪽 다이얼 r < 136 ─────────╮  │  ← 강조 헤어라인 링 r=136
       │  │              10:08  (Bold 40)         │  │  ← 디지털 HH:MM (y=140)
       │  │                ────                    │  │     밑줄 장식 y=165
       │  │  [slot1]      ╲   ╱      [slot3]      │  │  ← 64×64 가운데 3개 (r=32)
       │  │  (버즈)        ╳ (스켈레톤 침)  (톡)   │  │     중심거리+반지름 = 133
       │  │               ╱│╲                     │  │
       │  │             [slot2]                   │  │
       │  │             (뮤직)                    │  │
       │  ╰───────────────────────────────────────╯  │
       ╰───────────────────────────────────────────────╯
   [slot6] 8시                            4시 [slot7]
```

### 컬러 & 저조도(나이트) 모드 — 워치 `꾸미기`에서 설정

| 설정 | id | 값 |
|---|---|---|
| **강조 색상** (`ColorConfiguration`) | `accent_color` | `0` **울트라 오렌지 `#FF5A1F`** (기본) · `1` 나이트 레드 `#FF3B30` · `2` 일렉트릭 시안 `#00D2FF` · `3` 티타늄 실버 `#D1D5DB` |
| **저조도 나이트 모드** (`BooleanConfiguration`) | `night_mode` | 기본 `FALSE` · 켜면 화면 전체(오렌지·화이트 요소, 베젤 눈금, 글자, 게이지, 손목침)가 **크림슨 레드 `#FF3B30` / `#D92B22`** 로 전환되고 베젤 이미지도 `bezel_ring_night.png` 로 교체 |

나이트 모드는 `<Condition>` 분기(`[CONFIGURATION.night_mode] == "TRUE"`)로 색 팔레트가 통째로 바뀌는 방식입니다.
강조 색상은 액센트 링·밑줄·컴플리케이션 강조(게이지·아이콘·`+`) 에 반영됩니다. (초침은 Wayfinder 디자인대로 주간 `#FF5A1F` / 나이트 `#FF3B30` 고정)

### 시계 표시 — 아날로그 + 디지털 동시 + AOD

- **아날로그 (`AnalogClock`) — v2 스켈레톤 바늘**:
  - **시침·분침**: 흰색(**나이트: 크림슨 레드**) 굵은 아웃라인 + 가운데가 어둡게 비어 있는 **스켈레톤(hollow) 인레이** (`hand_hour.png` L=84px · `hand_minute.png` L=126px, 나이트 `hand_hour_night.png` · `hand_minute_night.png`) — 안쪽이 반투명 어두운 인레이라 아래 디지털 시간·위젯을 덜 가립니다.
  - **초침**: 선명한 **오렌지 `#FF5A1F`** 얇은 바늘(2.6px) + 중앙 오렌지 허브 점 (`hand_second.png`, L=130px, `<Sweep frequency="SYNC_TO_DEVICE"/>` 스윕). 나이트 모드는 `hand_second_night.png` (크림슨 `#FF3B30`).
- **디지털 시간**: 12시 아래 중앙(x=168, y=116, 144×48 / 중심 240,140)에 `HH:MM` (Bold **40px**). `[IS_24_HOUR_MODE]` 로 자동 분기 —
  24시간 모드 `HOUR_0_23_Z:MINUTE_Z`, 12시간 모드 `HOUR_1_12_Z:MINUTE_Z`.
- **AOD (`AMBIENT`)**: 화면이 꺼져도
  - 디지털 `HH:MM` 은 그대로 표시,
  - **저전력 얇은 아웃라인 시·분침**(`hand_hour_aod.png`, `hand_minute_aod.png`, `hands_ambient` 그룹; 속은 투명한 2.6px 아웃라인)만 표시,
  - **초침·베젤 링·강조 링·밑줄 장식은 모두 숨김** (`bezel_layer`, `decor_rings`, `hands_active` 그룹에 `<Variant mode="AMBIENT" target="alpha" value="0"/>`).

### 컴플리케이션 7개 슬롯

| 슬롯 | 이름 (꾸미기 화면) | 위치·크기 (x, y, w×h) | 중심 | 배치 규칙 | 지원 유형 | 비어 있을 때(EMPTY) |
|---|---|---|---|---|---|---|
| **slot 1** | 좌측 · 앱 바로가기 (버즈 등) | (107, 208) 64×64 | (139, 240), r=32 | 안쪽 다이얼 좌측(9시), 중심거리+반지름 **133 ≤ 134** | SHORT_TEXT, RANGED_VALUE, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 2** | 중앙 하단 · 앱 바로가기 (스포티파이 등) | (208, 309) 64×64 | (240, 341), r=32 | 안쪽 다이얼 중앙 하단(6시), **133 ≤ 134** | SHORT_TEXT, RANGED_VALUE, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 3** | 우측 · 앱 바로가기 (카톡·네이버페이 등) | (309, 208) 64×64 | (341, 240), r=32 | 안쪽 다이얼 우측(3시), **133 ≤ 134** | SHORT_TEXT, RANGED_VALUE, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 4** | 좌상단 · 자유 설정 | (68, 68) 58×58 | (97, 97), r=29 | 링 바깥 10시 코너: 내곽 **173.23 ≥ 170**, 외곽 **231.23 ≤ 232** | SHORT_TEXT, RANGED_VALUE, GOAL_PROGRESS, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 5** | 우상단 · 자유 설정 | (354, 68) 58×58 | (383, 97), r=29 | 링 바깥 2시 코너: 내곽 173.23 / 외곽 231.23 | SHORT_TEXT, RANGED_VALUE, GOAL_PROGRESS, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 6** | 좌하단 · 자유 설정 | (68, 354) 58×58 | (97, 383), r=29 | 링 바깥 8시 코너: 내곽 173.23 / 외곽 231.23 | SHORT_TEXT, RANGED_VALUE, GOAL_PROGRESS, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |
| **slot 7** | 우하단 · 자유 설정 | (354, 354) 58×58 | (383, 383), r=29 | 링 바깥 4시 코너: 내곽 173.23 / 외곽 231.23 | SHORT_TEXT, RANGED_VALUE, GOAL_PROGRESS, MONOCHROMATIC_IMAGE, SMALL_IMAGE, EMPTY | 빈 원형 플레이트 + 강조색 `+` |

- **가운데 3개(좌·중앙 하단·우측)** 는 앱 바로가기/위젯용으로, 두툼한 오렌지 링 안쪽(r<134)에 오밀조밀하게 들어가며, 비어 있을 때는 깔끔한 빈 원형 플레이트와 `+` 만 표시합니다.
- **바깥 코너 4개** 는 두툼한 오렌지 링 **바깥쪽**(r 173~231) 4모서리에 배치되며 자유 설정용이고 `GOAL_PROGRESS`(걸음 목표 등)까지 지원합니다.
- 각 유형별 렌더링: `RANGED_VALUE`·`GOAL_PROGRESS` 는 원형 게이지 호 + 값, `SHORT_TEXT` 는 아이콘/제목/본문 조합, `MONOCHROMATIC_IMAGE` 는 강조색 틴트 아이콘, `SMALL_IMAGE` 는 작은 이미지.

---

## 2. 준비물

- **방법 A (PC)**: Android Studio (Ladybug 2024.2.1 이상 권장, JDK 17 포함) + Galaxy Watch Ultra + 같은 Wi‑Fi
- **방법 B (PC 없이 모바일)**: GitHub 계정, 안드로이드 폰(ADB 앱 사용), 워치 Wi‑Fi 연결

## 3. 방법 A — Android Studio(PC)로 설치

### 3.1 프로젝트 열기
1. Android Studio 실행 → **File ▸ Open…** → 이 폴더(`wayfinder-wff`) 선택 → **OK**
2. Gradle Sync가 끝날 때까지 기다립니다 (처음 한 번 Gradle 8.9 · AGP 8.7.3 다운로드).

```
wayfinder-wff/
├── settings.gradle.kts · build.gradle.kts · gradle.properties
├── gradlew · gradlew.bat · gradle/wrapper/… (Gradle 8.9)
├── .github/workflows/build.yml          ← GitHub Actions 자동 APK 빌드
└── app/
    ├── build.gradle.kts
    └── src/main/
        ├── AndroidManifest.xml          ← hasCode="false", WFF format.version=2
        └── res/
            ├── xml/watch_face_info.xml  ← Preview / Editable / MultipleInstancesAllowed
            ├── raw/watchface.xml        ← 시계판 본체 (WFF 레이아웃)
            ├── drawable/
            │   ├── preview.png            ← 480×480 미리보기 (4배 슈퍼샘플링)
            │   ├── bezel_ring.png         ← 주간 베젤 (r 138~168 두툼한 오렌지 나침반 링 + 180눈금 + 방위 숫자 + 삼각형)
            │   ├── bezel_ring_night.png   ← 나이트 베젤 (동일 형상 크림슨 레드)
            │   ├── hand_hour.png · hand_minute.png      ← 주간 스켈레톤(흰 아웃라인 + 어두운 인레이)
            │   ├── hand_second.png                      ← 주간 초침 (오렌지 #FF5A1F)
            │   ├── hand_hour_night.png · hand_minute_night.png · hand_second_night.png  ← 나이트 (크림슨)
            │   └── hand_hour_aod.png · hand_minute_aod.png  ← AOD 얇은 아웃라인
            └── values/strings.xml       ← 시계판 이름·설정·슬롯 이름 (한국어)
```

### 3.2 워치 개발자 모드 · 무선 디버깅
1. 워치 **설정 ▸ 워치 정보 ▸ 소프트웨어 정보 ▸ 빌드 번호**를 7번 연속 탭 → "개발자 모드가 켜졌습니다"
2. **설정 ▸ 개발자 옵션**에서 **ADB 디버깅**과 **무선 디버깅**을 켭니다 (삼성 워치에 "네트워크를 통한 디버깅"이 있으면 함께 켬).
3. 워치를 **Wi‑Fi에 연결** (설정 ▸ 연결 ▸ Wi‑Fi). PC와 같은 네트워크여야 합니다.

### 3.3 PC에서 워치 페어링
```bash
# 1) 페어링 — 워치 '무선 디버깅 ▸ 페어링 코드로 기기 페어링'에 표시된 IP:포트 / 6자리 코드
adb pair 192.168.0.25:37123
#    Enter pairing code: 123456

# 2) 연결 — 워치 '무선 디버깅' 메인 화면의 IP:포트 (페어링 포트와 다름!)
adb connect 192.168.0.25:45678

# 3) 확인
adb devices
# 192.168.0.25:45678  device
```

### 3.4 빌드 & 설치
- **Android Studio Run**: 실행 구성 `app` · 기기 `Galaxy Watch Ultra (무선)` 선택 → **▶ Run** (설치 후 바로 적용)
- 또는 터미널:
```bash
./gradlew :app:assembleDebug
# 결과: app/build/outputs/apk/debug/app-debug.apk
adb install -r app/build/outputs/apk/debug/app-debug.apk
```

---

## 4. 방법 B — GitHub Actions로 PC 없이 모바일에서 APK 받아 설치

`.github/workflows/build.yml` 이 포함되어 있어, GitHub에 올리기만 하면 클라우드에서
`./gradlew :app:assembleDebug` 를 실행하고 **APK를 아티팩트로 올려 줍니다.**

### 4.1 프로젝트를 GitHub에 올리기 (휴대폰/PC 아무거나)
1. GitHub에서 **New repository** → 저장소 이름 예: `wayfinder-wff` → Create repository.
2. 저장소 페이지에서 **Add file ▸ Upload files** 로 이 프로젝트 폴더의 **모든 파일과 `.github` 폴더**를 업로드하고 **Commit changes**.
   - 휴대폰 브라우저는 데스크톱 사이트 모드로 열면 폴더 업로드가 됩니다. 또는 GitHub 웹에서 파일을 하나씩 **Add file ▸ Create new file** 로 만들어도 되며, 파일 경로에 `.github/workflows/build.yml` 을 그대로 입력하면 폴더가 자동 생성됩니다.
   - ZIP을 통째로 올리지 말고 **ZIP을 풀어서 그 안의 파일들**을 올려야 Actions가 실행됩니다.
3. 업로드(push, `main` 또는 `master` 브랜치)되면 자동으로 빌드가 시작됩니다.

### 4.2 Actions 실행 & APK 다운로드
1. 저장소 상단 **Actions** 탭 → **Build Wayfinder Ultra Black APK** 워크플로 선택
2. 자동 시작되지 않았으면 **Run workflow ▸ Run workflow** 로 수동 실행
3. 몇 분 뒤 초록색 체크 완료 → 실행 결과 화면 아래 **Artifacts** 의
   **`wayfinder-ultra-black-debug-apk`** 를 탭해 ZIP 다운로드
4. 휴대폰 파일 관리자에서 ZIP을 압축 해제 → 안에 있는 **`app-debug.apk`** 가 설치할 APK입니다.
   (GitHub 모바일 앱에서는 Artifacts 다운로드가 제한될 수 있으니 브라우저에서 받으세요.)

### 4.3 휴대폰만으로 워치에 APK 설치
1. 워치: **설정 ▸ 워치 정보 ▸ 소프트웨어 정보 ▸ 빌드 번호** 7번 탭 → **개발자 옵션 ▸ ADB 디버깅 / 무선 디버깅** 켜기 → 워치 Wi‑Fi 연결
2. 워치 **무선 디버깅** 화면의 **IP 주소 및 포트** 확인 (예: `192.168.0.25:45678`)
3. 휴대폰과 워치를 **같은 Wi‑Fi**에 연결하고, 휴대폰에 ADB 앱(예: Bugjaeger 등)을 설치해 그 IP:포트로 연결
4. 앱의 **Install APK / Package** 기능에서 다운로드해 둔 `app-debug.apk` 선택 → 설치
   - (대안) 같은 Wi‑Fi의 PC가 있다면 PC에서 `adb install -r app-debug.apk` 로 설치해도 됩니다.
5. 설치가 끝나면 워치 시계판 목록에 **Wayfinder Ultra Black** 이 나타납니다.

> GitHub Actions에서 만든 `app-debug.apk` 는 디버그 키로 서명되어 있으므로 사이드로드 설치에 그대로 사용할 수 있습니다.
> Play 스토어 배포용이 필요하면 release 빌드와 서명 키를 별도로 설정해야 합니다.

---

## 5. 워치에서 시계판 적용 · 꾸미기 (앱 바로가기 꽂는 법)

1. 워치 홈 화면을 길게 눌러 **시계판 목록** → 맨 오른쪽 **＋** → **Wayfinder Ultra Black** 선택
2. 시계판을 길게 눌러 **꾸미기(편집)** 진입. 아래 항목을 바꿀 수 있습니다.
   - **강조 색상**: 울트라 오렌지(기본) · 나이트 레드 · 일렉트릭 시안 · 티타늄 실버
   - **저조도 나이트 모드 (크림슨 레드)**: ON/OFF 토글 (기본 OFF)
   - **컴플리케이션 7개 슬롯**: 슬롯을 탭해 원하는 앱/데이터 선택
3. **좌·중앙 하단·우측 슬롯에 앱 바로가기 꽂기**
   - `좌측 · 앱 바로가기 (버즈 등)` 슬롯을 탭 → 목록에서 **Galaxy Buds / 버즈 컨트롤러** 관련 컴플리케이션을 선택
   - `중앙 하단 · 앱 바로가기 (스포티파이 등)` 슬롯을 탭 → 목록에서 **Spotify** 컴플리케이션 선택
   - `우측 · 앱 바로가기 (카톡·네이버페이 등)` 슬롯을 탭 → 목록에서 **카카오톡 / 네이버페이** 관련 항목(또는 앱 바로가기) 선택
   - 꾸미기 목록에는 워치에 설치된 앱 중 **컴플리케이션(또는 앱 바로가기)을 제공하는 앱만** 표시됩니다.
     Wear OS WFF 규격상 특정 서드파티 앱 패키지명을 XML에 강제로 고정(`DefaultProviderPolicy` 제한)할 수 없기 때문에,
     이 시계판은 슬롯을 열어 두고 사용자가 직접 고르는 방식입니다.
     해당 앱이 컴플리케이션을 제공하지 않으면 목록에 보이지 않을 수 있습니다(그 경우 앱 자체의 Wear OS 타일/위젯 사용).
   - 아무것도 고르지 않았거나 EMPTY 로 두면 빈 원형 플레이트와 강조색 `+` 가 보입니다.
4. **좌상단·우상단·좌하단·우하단 슬롯** 은 날짜, 배터리, 날씨, 걸음 수, 심박수 등 취향대로 자유롭게 지정할 수 있습니다.

---

## 6. 검증 결과 (v2)

프로젝트 생성 시 `verify_wayfinder.py` 로 자동 검증했고 모두 통과했습니다(`Errors: none`, exit 0).

| 검증 | 결과 |
|---|---|
| `xml.etree.ElementTree` 파싱: `AndroidManifest.xml`(6) · `watch_face_info.xml`(4) · `strings.xml`(15) · `watchface.xml`(2,627 요소) | 4/4 OK |
| Google 공식 WFF v2 XSD(`google/watchface` `documents/2/watchface.xsd`, XML Schema 1.1) 검증 | **VALID** |
| XSD 음성 테스트 5종(잘못된 컴플리케이션 유형 · 미존재 Compare 참조 · Condition 내 중복 Expression 이름 · 잘못된 색 리터럴 · 필수 slotId 누락) | 5/5 거부 확인 |
| **안쪽 다이얼 3개 슬롯(slot 1~3)**: 반지름 32px(29~32 범위) · `중심거리+반지름 = 133.00 ≤ 134px` | 3/3 통과 |
| **바깥 코너 4개 슬롯(slot 4~7)**: `내곽 173.23 ≥ 170px` · `외곽 231.23 ≤ 232px` · 화면 원 240px 안 | 4/4 통과 |
| 슬롯 21쌍 상호 거리 `> 두 반지름의 합` (겹침 없음, 최소 간격 78.84px: slot 1↔2) | 21/21 통과 |
| 베젤 반경 대역: 본체 `r 137.89~168.08` (삼각형 마커만 r 176.66까지) · 두툼한 링 두께 **8.5px** (138.5~146) · 연속성 1.0 | 통과 |
| 미세 눈금: 2° 간격 **180개** 배치, r=164 원주 샘플링에서 **177개** 런 검출(≥120 요구 충족) · 프레임 헤어라인 r=167.4 (1.0) | 통과 |
| 베젤 ↔ 슬롯 이격: 베젤 픽셀과 가장 가까운 슬롯(1) 간 **5.50px** 여유 (겹침 0) | 통과 |
| 베젤 배경 순수 `#000000`(모서리·중앙·내부 10점) · 주간 오렌지 비율 0.567 / 흰색 방위 숫자 0.035 · 나이트 적색 우세 0.75 (평균 RGB 187.6, 48.9, 40.7) | 통과 |
| 디지털 `HH:MM`: 중심(240,140) Bold 40px, 글리프 박스 116×31.2px → 최외곽 반경 **129.33 ≤ 136** (다이얼 내부), 슬롯과 겹침 0 | 통과 |
| 안쪽 다이얼 헤어라인 링 r=136(135.25~136.75) ↔ 슬롯 외곽 133 (여유 2.25px) | 통과 |
| 스켈레톤 시·분침: 백색(나이트 크림슨) 아웃라인 ≥500px + 블레이드 중심 픽셡 RGBA `[0,0,0,110]` (나이트 `[29,4,2,120]`) 어두운 반투명 hollow 인레이 | 통과 |
| 초침: `hand_second.png` 허브 `[255,90,31]` `#FF5A1F` · `hand_second_night.png` `[255,59,48]` `#FF3B30` · 바늘 두께 r=60에서 2px · 최대 반경 132.02 ≤ 134 | 통과 |
| AOD 시·분침: 속 투명(alpha 0) 2.6px 아웃라인만, 최대 반경 81.01 / 121.0, 12시 방향·피벗 불투명 | 통과 |
| Condition 82개: 모든 `Compare` 가 정의된 `Expression` 참조 · Condition 내 중복 이름 0 · 이름 있는 요소 316개 중복 없음 · Template 206개 자리표시자/`Parameter` 수 일치 | 통과 |
| 슬롯 `supportedTypes` 와 `<Complication type>` 블록 일치 (7개 슬롯) | 통과 |
| `strings.xml` 참조(13개) 누락 0 · 드로어블 11개 참조 모두 존재, 480×480 | 통과 |
| 나이트 모드 분기 44개 · `accent_color` 4옵션(`#FF5A1F/#FF3B30/#00D2FF/#D1D5DB`, 기본 0) · `night_mode` 기본 FALSE | 통과 |
| AOD: `bezel_layer`·`decor_rings`·`hands_active` AMBIENT alpha 0, `digital_time` 유지, `hands_ambient`(AMBIENT alpha 255)에 AOD 시·분침 2개(초침 없음) | 통과 |
| 활성 `AnalogClock` 2개(주간/나이트): 주간 `hand_hour/minute/second`, 나이트 `hand_*_night` + `Sweep` · 디지털 시간 24h/12h × 주간/나이트 4분기 | 통과 |
| `hasCode="false"` · `format.version=2` · publisher `wayfinder-ultra-black-wff-2.0` · versionCode 2 / versionName 2.0 · `watch_face_info`(Preview/Editable/MultipleInstancesAllowed) · Gradle 8.9 wrapper · `.github/workflows/build.yml` | 통과 |

슬롯 기하 (v2 — 안쪽 다이얼 r≤134 / 바깥 코너 170≤r≤232):

| 슬롯 | 좌표(x,y) 크기 | 중심 | 중심 거리 | 반지름 | 내곽 | 외곽(거리+반지름) | 판정 |
|---|---|---|---|---|---|---|---|
| 1 좌측 `slot_left` (버즈) | (107,208) 64×64 | (139, 240) | 101.00 | 32.00 | 69.00 | **133.00** ≤ 134 | ✅ |
| 2 중앙 하단 `slot_center_low` (스포티파이) | (208,309) 64×64 | (240, 341) | 101.00 | 32.00 | 69.00 | **133.00** ≤ 134 | ✅ |
| 3 우측 `slot_right` (카톡·네이버페이) | (309,208) 64×64 | (341, 240) | 101.00 | 32.00 | 69.00 | **133.00** ≤ 134 | ✅ |
| 4 좌상단 `slot_top_left` (10시) | (68,68) 58×58 | (97, 97) | 202.23 | 29.00 | **173.23** ≥ 170 | **231.23** ≤ 232 | ✅ |
| 5 우상단 `slot_top_right` (2시) | (354,68) 58×58 | (383, 97) | 202.23 | 29.00 | **173.23** ≥ 170 | **231.23** ≤ 232 | ✅ |
| 6 좌하단 `slot_bottom_left` (8시) | (68,354) 58×58 | (97, 383) | 202.23 | 29.00 | **173.23** ≥ 170 | **231.23** ≤ 232 | ✅ |
| 7 우하단 `slot_bottom_right` (4시) | (354,354) 58×58 | (383, 383) | 202.23 | 29.00 | **173.23** ≥ 170 | **231.23** ≤ 232 | ✅ |

---

## 7. 자주 겪는 문제

| 증상 | 해결 |
|---|---|
| `adb devices`에 워치가 안 보임 | 워치와 PC가 같은 Wi‑Fi인지, 화면이 켜져 있는지 확인 → `adb connect <IP>:<포트>` (포트는 *무선 디버깅* 메인 화면 값) |
| `adb pair` 실패 | 페어링 창이 닫히면 코드가 바뀝니다. 워치에서 페어링 창을 다시 열고 6자리 코드 재입력 |
| Run 시 "No target device" | Device Manager 새로고침 또는 `./gradlew :app:assembleDebug` 후 `adb install -r` |
| 설치 실패 `INSTALL_FAILED_OLDER_SDK` | 워치가 Wear OS 4 이하(API 33)입니다. 갤럭시 워치 울트라는 Wear OS 5+라 해당 없음 |
| 시계판 목록에 안 보임 | 워치 재부팅 후 목록 새로고침, 설정 ▸ 앱 ▸ Wayfinder Ultra Black 설치 여부 확인 |
| 슬롯에 원하는 앱이 안 보임 | 그 앱이 Wear OS 컴플리케이션(또는 앱 바로가기)을 제공하지 않는 경우입니다. 다른 유형(아이콘·텍스트 등)으로 대체하거나 앱 자체 위젯을 사용하세요 |
| GitHub Actions 빌드 실패 | 저장소에 `.github/workflows/build.yml` 과 `gradlew` 가 그대로 올라갔는지 확인. Actions 로그의 오류 메시지 확인 |
| 빌드 오류 `Unsupported Gradle version` | `gradle/wrapper/gradle-wrapper.properties` 의 Gradle 8.9 배포판을 그대로 사용하고 Android Studio를 최신으로 업데이트 |

## 8. 커스터마이즈 팁

- 강조 색 변경: `watchface.xml` 의 `<ColorConfiguration id="accent_color">` `colors` 값 수정
- 나이트 모드 색 변경: `gen_wayfinder_xml.py` 의 `NIGHT` 팔레트(`#FFFF3B30`, `#FFD92B22`) 와 `gen_wayfinder_images.py` 의 `RED`/`RED_SOFT`/`INLAY_NIGHT` 재생성
- 슬롯 위치 변경: `<ComplicationSlot … x y width height>` 수정 (안쪽 3개는 `중심거리+반지름 ≤ 134px`, 바깥 4모서리는 `내곽 ≥ 170px & 외곽 ≤ 232px` 유지)
- 베젤 디자인 변경: `gen_wayfinder_images.py` 의 `BEZEL_*` 상수(링 138.5~146, 숫자 r=151.8, 눈금 156~167.4, 2° 간격 180개, 삼각형 164.5~176) 후 재생성
- 이미지 교체: `res/drawable/` 의 베젤·침 PNG (480×480, 손목침은 중심 240,240 피벗·12시 방향)
- 재생성 스크립트(개발용): `gen_wayfinder_images.py` → `gen_wayfinder_xml.py` → `verify_wayfinder.py`
