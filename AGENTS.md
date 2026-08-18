# AGENTS.md

## 프로젝트 목적

이 프로젝트는 간단한 운동 기록 서비스를 만드는 Mini Project이다.

현재 목표 기능은 다음 두 가지다.

1. 운동 기록 등록
2. 운동 기록 목록 조회

프로젝트는 학습과 실습을 목적으로 하며, 요구사항에 필요한 최소한의 구조와 코드만 유지한다.

## 프로젝트 구성

- `front/`: Frontend 프로젝트
- `back/`: Backend 프로젝트

Frontend와 Backend는 각각 독립적으로 실행할 수 있어야 한다.

## Frontend 기술

- React
- Vite
- JavaScript

Frontend는 Backend의 REST API를 호출하여 운동 기록을 등록하고 목록을 조회한다.

불필요한 상태 관리, UI 프레임워크, 라우팅 라이브러리는 요구사항이 생기기 전까지 추가하지 않는다.

## Backend 기술

- Java 21
- Spring Boot
- Gradle
- Oracle Database 21c

현재 시스템에 설치된 전역 Gradle에 의존하지 않고 프로젝트에 포함된 Gradle Wrapper를 사용한다.

Windows 환경의 기본 명령어는 다음과 같다.

```powershell
.\gradlew.bat build
.\gradlew.bat bootRun
```

## Backend 기본 구조

Backend 코드는 `com.example.exercise` 패키지를 기준으로 구성한다.

기본 구조는 다음과 같다.

```text
com.example.exercise
├── ExerciseApplication.java
├── Exercise.java
├── ExerciseRepository.java
└── ExerciseController.java
```

각 파일의 역할은 다음과 같다.

- `ExerciseApplication`: Spring Boot 애플리케이션 진입점
- `Exercise`: 운동 기록 엔티티
- `ExerciseRepository`: 운동 기록 저장 및 조회
- `ExerciseController`: REST API 요청 및 응답 처리

현재 기능 규모에서는 별도의 Service와 DTO 계층을 필수로 두지 않는다. 업무 규칙이나 요청·응답 변환이 복잡해질 때 추가한다.

## REST API 사용

Frontend와 Backend 간 통신에는 REST API를 사용한다.

기본 API 형태는 다음을 기준으로 한다.

- `POST /api/exercises`: 운동 기록 등록
- `GET /api/exercises`: 운동 기록 목록 조회

API 요청 및 응답에는 JSON을 사용한다.

기능을 구현할 때 HTTP 상태 코드를 용도에 맞게 사용하고, Frontend에 데이터베이스 엔티티의 불필요한 내부 정보를 노출하지 않는다.

## 의존성 관리

현재 요구사항에 꼭 필요한 Library만 추가한다.

새 Library를 추가하기 전 다음 사항을 확인한다.

- 기존 기술이나 표준 기능으로 해결할 수 있는가?
- 현재 요구사항에서 실제로 필요한가?
- 프로젝트 복잡도와 빌드 크기를 불필요하게 증가시키지 않는가?

단순한 편의를 위한 Library는 추가하지 않는다. Library를 추가했다면 작업 결과에 추가 이유를 설명한다.

## Secret 관리

데이터베이스 비밀번호, API Key, Token 등의 Secret을 소스 코드나 Git으로 관리되는 설정 파일에 직접 작성하지 않는다.

Secret은 환경 변수 또는 Git에서 제외된 로컬 설정 파일을 통해 주입한다.

예시:

```properties
spring.datasource.username=${DB_USERNAME}
spring.datasource.password=${DB_PASSWORD}
```

실제 Secret이 포함된 파일은 `.gitignore`에 등록한다. 예제 설정이 필요하면 실제 값 대신 명확한 placeholder를 사용한다.

## 기존 파일 보호

기존 파일은 사용자의 작업일 수 있으므로 함부로 덮어쓰거나 대량으로 삭제하지 않는다.

특히 다음 작업은 변경 범위를 먼저 확인한다.

- 여러 파일의 일괄 삭제 또는 이동
- 프로젝트 구조의 대규모 변경
- 기존 설정 파일의 전면 교체
- 의존성 또는 빌드 설정의 광범위한 변경

요구사항과 관계없는 기존 변경 사항은 수정하거나 되돌리지 않는다.

## 변경 계획 공유

구조 변경, 다수 파일 수정, 데이터 모델 변경 등 큰 변경을 시작하기 전에 다음 내용을 먼저 설명한다.

- 변경 목적
- 변경할 주요 파일
- 예상되는 구조 또는 동작 변화
- 추가하거나 제거할 의존성
- 주의할 점이나 가능한 영향

작고 명확한 변경은 바로 진행할 수 있지만, 작업 범위가 불분명하거나 결과가 크게 달라질 수 있다면 먼저 확인한다.

## 구현 후 검증

구현을 완료한 뒤 변경 범위에 맞는 Build 또는 테스트를 실행한다.

Frontend 기본 검증:

```powershell
cd front
npm run build
```

Backend 기본 검증:

```powershell
cd back
.\gradlew.bat build
```

필요한 경우 Frontend와 Backend를 직접 실행하여 HTTP 응답도 확인한다.

검증에 실패하면 실패 사실을 숨기지 않고 다음 내용을 설명한다.

- 실패한 명령어
- 주요 오류 메시지
- 예상 원인
- 해결 여부 또는 남은 문제

## 작업 결과 보고

작업 마지막에는 다음 내용을 정리한다.

- 구현하거나 변경한 내용
- 새로 생성한 파일
- 수정한 파일
- 삭제한 파일
- 추가하거나 제거한 Library와 이유
- 실행한 Build 또는 테스트 명령어
- 검증 결과
- 해결되지 않은 오류나 주의 사항

변경하지 않은 기능을 구현한 것처럼 설명하지 않는다.
