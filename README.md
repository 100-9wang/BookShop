# 프로젝트 개요

**프로젝트명:** BookTopia

**프로젝트 기간:** 2024.12.09 ~ 2024.12.23

**프로젝트 유형:** 4인 팀 프로젝트

**한 줄 소개:**

Spring Framework와 Oracle DB를 기반으로, Maven을 활용한 Spring MVC 구조의 쇼핑몰 웹 애플리케이션

---

## **역할**

- 전체 프로젝트 병합, 오류 분석 및 해결
- 사용자 권한 분리 및 기능 제어
- 회원관리 개발 (로그인,로그아웃, 회원 가입, 회원 탈퇴)
- 개인화 서비스 개발 (주문 내역 조회, 나의 주소록 관리, 개인정보 및 개인정보 수정 처리 동의 기능 구현)

---

## 사용 기술 스택

- **Language / Backend:** Java 1.6 (Spring Framework, Spring MVC)
- **WAS:** Apache Tomcat v9.0
- **Frontend / View Template:** JSP, HTML/CSS, JavaScript, Apache Tiles
- **Database:** Oracle SQL
- **Tools & ETC:** Git, Eclipse, SQL Developer
- **Collaboration Tools:** Discord, Github

---

## 주요 기능 목표

- **전체 프로젝트 병합, 오류 분석 및 해결**: 모듈 간 충돌 문제를 해결하고, Log4j를 활용한 오류 로그 추적을 통해 안정성 강화
- **사용자 권한 분리 및 기능 제어**: 회원/판매자/관리자 권한에 따른 접근 제어 및 기능 제한 처리
- **회원 관리 기능 개발**: 로그인/로그아웃, 회원 가입, 회원 탈퇴 등 기본 회원 관리 기능 구현
- **개인화 서비스 제공**: 주문 내역 조회, 나의 주소록 관리, 개인정보 수정 및 개인정보 처리 동의 기능 구현

---

## **성능 최적화**

- 상품 이미지 조회 SQL 최적화
<img width="878" height="554" alt="Image" src="https://github.com/user-attachments/assets/b169f036-18b4-4131-9629-c6544e406a57" />

---

## 트러블슈팅

**문제 :** MyBatis N+1 쿼리 문제 해결

상품 목록 조회 기능에서 각 상품마다 별도의 SQL 호출로 이미지를 조회하는 구조였기 때문에, 상품 데이터가 많아질수록 DB 호출 횟수가 급격히 증가하고 응답 속도가 지연되는 문제가 발생.

아래 구조처럼 DAO 계층에서 상품 조회 후 이미지 데이터를 개별적으로 조회하는 방식이 적용되어 있었음.

```java
// 기존 구조
List<GoodsDTO> goodsList = goodsDAO.selectGoodsList(goodsStatus);
for (GoodsDTO goods : goodsList) {
    goods.setImageList(imageDAO.selectImagesByGoodsId(goods.getGoodsId()));
}
```

---

**원인 분석 :**

DAO 호출 구조에서 상품 조회와 이미지 조회를 별도로 수행하면서, 상품 수 × 이미지 조회 쿼리 수 만큼 DB 호출이 발생하는 **N+1 쿼리 패턴**이 적용됨.

이로 인해 상품 데이터가 많을 경우 성능 저하 발생.

---

**해결 방법 :**

상품과 이미지를 JOIN하여 한 번의 쿼리로 조회하도록 Mapper XML 및 DAO 호출 구조를 변경.

`resultMap`을 활용해 상품과 이미지 정보를 객체 단위로 매핑하며, LEFT JOIN을 적용해 이미지가 없는 상품도 조회 가능하게 처리.

```xml
<select id="selectGoodsWithImages" resultMap="GoodsWithImageResultMap" parameterType="map">
    <![CDATA[
    SELECT g.goods_id, g.goods_name, g.goods_price, g.goods_status,
           i.file_name AS image_file_name, i.file_type
    FROM goods g
    LEFT JOIN image_goods i
        ON g.goods_id = i.goods_id AND i.file_type = 'main_image'
    WHERE g.goods_status = #{goods_status, jdbcType=VARCHAR}
      AND g.goods_category = #{goods_category, jdbcType=VARCHAR}
    ORDER BY g.goods_create_date DESC
    ]]>
</select>

<resultMap id="GoodsWithImageResultMap" type="GoodsDTO">
    <id property="goodsId" column="goods_id"/>
    <result property="goodsName" column="goods_name"/>
    <result property="goodsPrice" column="goods_price"/>
    <result property="goodsStatus" column="goods_status"/>
    <result property="imageFileName" column="image_file_name"/>
</resultMap>
```

```java
public List<GoodsDTO> getGoodsWithImages(String goodsStatus, String goodsCategory) {
    return sqlSession.selectList("GoodsMapper.selectGoodsWithImages",
        Map.of("goods_status", goodsStatus, "goods_category", goodsCategory));
}
```

---

**성과 :**

- DB 호출 횟수 대폭 감소 (상품 수 × 이미지 조회 → 1회 조회)
- 상품 목록 페이지 로딩 속도 개선
- 서버 부하 감소 및 사용자 경험 향상
- 유지보수 과정에서 동일 패턴의 성능 문제 예방

---

## 결과물 & 시연
메인페이지
<img width="304" height="421" alt="Image" src="https://github.com/user-attachments/assets/43cae861-d8a5-4e45-80b2-3df033b0fa1f" />

회원가입
<img width="574" height="724" alt="Image" src="https://github.com/user-attachments/assets/566876ad-bcf4-4011-92bc-1f3a84f0a481" />

마이페이지
<img width="606" height="436" alt="Image" src="https://github.com/user-attachments/assets/c8977758-fa45-4979-9fd7-9c5007d35bbd" />

개인정보 동의 내역
<img width="616" height="169" alt="Image" src="https://github.com/user-attachments/assets/a38b4cd3-ca23-445d-8a34-a7cd80026143" />

주소록 수정
<img width="605" height="190" alt="Image" src="https://github.com/user-attachments/assets/ae52bfad-8446-4921-ba83-ba4540b407dc" />
<img width="591" height="228" alt="Image" src="https://github.com/user-attachments/assets/16fb3a4d-01c4-4dc0-bece-10bace02c0c8" />
<img width="607" height="289" alt="Image" src="https://github.com/user-attachments/assets/d1da2556-7901-4813-9e34-8ff838cfc91d" />
<img width="618" height="223" alt="Image" src="https://github.com/user-attachments/assets/73c4c631-e0f1-464e-aa0c-46173ae37ea7" />

주문조회
<img width="492" height="481" alt="Image" src="https://github.com/user-attachments/assets/42de5124-9e90-4e6b-9348-3fa41e3dc357" />

주문내역
<img width="572" height="290" alt="Image" src="https://github.com/user-attachments/assets/5894cab8-9579-4cd1-9e1e-6fe9372e04cb" />

주문내역서
<img width="373" height="373" alt="Image" src="https://github.com/user-attachments/assets/a1dc183b-bd15-4043-9ea5-1fca5a67a47f" />

결제 창
<img width="445" height="495" alt="Image" src="https://github.com/user-attachments/assets/07a3bc03-4314-47a1-9912-a1f035b0204a" />

[Notion] https://www.notion.so/BookTopia-2796a2e81c4e8144a9bbe4d115a87317?source=copy_link
---

## 향후 개선 계획

**비동기 처리 도입**

- 이미지 로딩과 데이터 조회를 비동기 처리로 전환하여 사용자 경험(UX) 향상
- 프론트에서 로딩 지연 최소화
