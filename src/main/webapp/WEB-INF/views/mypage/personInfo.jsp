<%@ page language="java" contentType="text/html; charset=UTF-8"
    pageEncoding="UTF-8" isELIgnored="false" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<c:set var="contextPath"  value="${pageContext.request.contextPath}" />
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
</head>
<body>
<h1>개인정보 동의내역 수정</h1>
        <form action="${contextPath}/member/modInfo.do" method="post">
            <table>
                <tr class="dot_line">
                    <td class="fixed_join">쇼핑몰에서 발송하는 SMS 소식 수신 동의</td>
                    <td>
                                <input type="checkbox" name="smssts_yn" value="Y" /> 수신
                                <input type="checkbox" name="smssts_yn" value="N" /> 수신 안함
                    </td>
                </tr>
                <tr class="dot_line">
                    <td class="fixed_join">쇼핑몰에서 발송하는 이메일 소식 수신 동의</td>
                    <td>
                                <input type="checkbox" name="emailsts_yn" value="Y" /> 수신
                                <input type="checkbox" name="emailsts_yn" value="N" /> 수신 안함
                    </td>
                </tr>
                <tr class="dot_line">
                	<td>
                		<input type="submit" value="변경 하기"/>
                	</td>
                	</tr>
                </table>
        </form>
</body>
</html>