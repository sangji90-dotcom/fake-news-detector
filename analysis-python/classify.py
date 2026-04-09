import os
from openai import OpenAI

# 1. 클라이언트 설정 (API 키는 환경변수나 직접 입력을 통해 설정)
# 보안을 위해 직접 입력보다는 환경변수 설정을 권장하지만, 테스트용이라면 키를 직접 넣으셔도 됩니다.
client = OpenAI(api_key="YOUR_OPENAI_API_KEY") 

def classify_news(article_text):
    """
    입력받은 뉴스 본문을 분석하여 가짜뉴스 가능성을 점수로 반환합니다.
    """
    try:
        prompt = f"""
        당신은 전문 팩트체크 기자입니다. 
        다음 뉴스의 내용을 분석하여 가짜뉴스일 가능성을 0~100점 사이로 평가해 주세요.
        0점에 가까울수록 신뢰할 수 있는 뉴스, 100점에 가까울수록 가짜뉴스일 가능성이 높습니다.
        
        결과는 다른 설명 없이 오직 '숫자'로만 출력해 주세요.
        
        뉴스 내용:
        {article_text}
        """

        response = client.chat.completions.create(
            model="gpt-4o-mini", # 비용 효율적인 미니 모델 사용
            messages=[
                {"role": "system", "content": "너는 뉴스 공신력을 판단하는 AI 분석가야."},
                {"role": "user", "content": prompt}
            ],
            temperature=0, # 결과의 일관성을 위해 0으로 설정
        )

        score = response.choices[0].message.content.strip()
        return score

    except Exception as e:
        return f"오류 발생: {str(e)}"

# 테스트용 코드
if __name__ == "__main__":
    sample_news = "여기에 테스트할 뉴스 본문을 넣어보세요."
    result_score = classify_news(sample_news)
    print(f"가짜뉴스 가능성 점수: {result_score}")