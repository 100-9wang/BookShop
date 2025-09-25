<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib uri="http://www.springframework.org/tags/form" prefix="form"%>
<%@ taglib prefix="fmt" uri="http://java.sun.com/jsp/jstl/fmt" %>
<%@ taglib prefix="c" uri= "http://java.sun.com/jsp/jstl/core" %>
<c:set var="contextPath"  value="${pageContext.request.contextPath}"  />

<!DOCTYPE html>
<html lang="ko">
<head>
    <meta charset="UTF-8">
    <meta http-equiv="X-UA-Compatible" content="IE=edge">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <link rel="stylesheet" href="<c:url value='/resources/css/styles.css'/>">
</head>
<body>
 <h2>나의 주소록</h2>
    <c:if test="${not empty addressList}">
        <table border="1">
            <thead>
                <tr>            
                	<th>번 호</th>      
                    <th>주소 이름</th>
                    <th>주소 정보</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="address" items="${addressList}">
                    <tr>
                    	<td>${address.address_id}</td>
                        <td>${address.address_name}</td>
                        <td>${address.zipcode}<br>
                        ${address.roadAddress}<br>
                        ${address.jibunAddress}<br>
                        ${address.namujiAddress}
                        </td>
                    </tr>
                </c:forEach>
            </tbody>
        </table>
        <a href="${contextPath}/mypage/modMyAddressList.do?member_id=${member_id}"><input type="button" value="수정 하기"></a>
    </c:if>
    <c:if test="${empty addressList}">
        <p>추가 배송지가 없습니다.</p>
    </c:if>
</body>
</html>
