# 📰 AI 기반 가짜 뉴스 판별 시스템 (Fake News Detector)
> **Spring Boot 크롤러와 OpenAI API를 결합한 실시간 뉴스 진위 여부 분석 프로젝트**

## 📅 프로젝트 개요
- **일정**: 2025.03 (팀 프로젝트 및 개인 고도화)
- **핵심 기능**: 네이버 뉴스 URL 입력을 통한 본문 추출 및 LLM(GPT) 기반의 가짜 뉴스 점수(0~100) 산출

## 🛠 사용 기술 및 환경
- **Backend**: Java 17, Spring Boot 3.x
- **Analysis**: Python 3.x, OpenAI API (gpt-4o-mini)
- **Library**: Jsoup (Crawling), requests, python-dotenv
- **Tool**: VS Code, IntelliJ IDEA, Google Colab

## 📋 핵심 수행 내용 및 문제 해결
### 1. 정밀 크롤링 엔진 개발 (Java)
- **문제점**: 단순 HTTP 요청 시 포털 사이트의 보안 정책(봇 감지)으로 인해 접근 차단 발생.
- **해결책**: `Jsoup` 라이브러리에 `User-Agent` 및 `Referrer` 헤더를 설정하여 실제 브라우저 접속과 유사한 환경 구축.
- **정밀 추출**: `h2.media_end_head_headline` 등 최신 네이버 뉴스 HTML 구조에 맞춰 제목과 본문 영역을 정확히 타겟팅.

### 2. LLM 기반 팩트체크 로직 (Python)
- **API 연동**: OpenAI의 `gpt-4o-mini` 모델을 연동하여 텍스트의 논리적 개연성 및 신뢰도 분석.
- **프롬프트 엔지니어링**: 분석 결과의 일관성을 위해 출력 형식을 '숫자(점수)'로 제한하고, 페르소나(전문 팩트체크 기자)를 부여하여 정확도 향상.
- **직접 투자**: 프로젝트의 완성도를 위해 유료 API를 직접 결제하여 고품질의 데이터 분석 환경을 구축함.

## 🚀 실행 방법 (How to Run)
면접관님이나 사용자의 환경에서 실행하기 위해 다음 설정이 필요합니다.

### 1. API Key 설정
- `classify.py` 실행을 위해 OpenAI API Key가 필요합니다.
- 환경 변수(`OPENAI_API_KEY`)에 본인의 키를 설정해 주세요.

### 2. 라이브러리 설치
```bash
pip install -r requirements.txt
