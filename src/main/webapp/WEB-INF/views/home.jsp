<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${title} - IndraInc</title>
    <!-- External CSS Files -->
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/main.css">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/responsive.css">
    <!-- Font Awesome for icons -->
    <link rel="stylesheet" href="https://cdnjs.cloudflare.com/ajax/libs/font-awesome/6.0.0/css/all.min.css">
</head>
<body>
    <div class="container">
        <header>
            <h1>${title}</h1>
            <p class="subtitle">${subtitle}</p>
        </header>

        <main>
            <c:forEach var="feature" items="${features}" varStatus="status">
                <div class="card">
                    <h2>
                        <c:if test="${not empty feature.icon}">
                            <i class="${feature.icon}"></i>
                        </c:if>
                        ${feature.title}
                    </h2>
                    <p>${feature.description}</p>
                    <c:if test="${not empty feature.actionText}">
                        <a href="${feature.actionUrl}" class="btn">${feature.actionText}</a>
                    </c:if>
                </div>
            </c:forEach>
        </main>

        <footer>
            <p>&copy; 2024 IndraInc. All rights reserved.</p>
            <div class="social-links">
                <c:forEach var="socialLink" items="${contactInfo.socialLinks}">
                    <a href="${socialLink.url}">
                        <c:if test="${not empty socialLink.icon}">
                            <i class="${socialLink.icon}"></i>
                        </c:if>
                        ${socialLink.platform}
                    </a>
                </c:forEach>
            </div>
        </footer>
    </div>

    <!-- External JavaScript Files -->
    <script src="${pageContext.request.contextPath}/js/utils.js"></script>
    <script src="${pageContext.request.contextPath}/js/main.js"></script>
</body>
</html>





