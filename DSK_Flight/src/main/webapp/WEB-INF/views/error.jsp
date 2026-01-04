<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
<head>
    <meta charset="UTF-8">
    <title>Erreur - VoyageConnect</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.2/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<jsp:include page="/WEB-INF/views/fragments/header.jsp" />

<div class="container text-center py-5" style="margin-top:80px;">
    <h1 style="margin-top: 50">⚠️ Une erreur est survenue</h1>
    <c:if test="${not empty errorMessage}">
        <p class="alert alert-danger">${errorMessage}</p>
    </c:if>
    <c:if test="${not empty param.message}">
        <p class="alert alert-info">${param.message}</p>
    </c:if>
    <a href="${pageContext.request.contextPath}/home" class="btn btn-primary mt-3">Retour à l'accueil</a>
</div>

<jsp:include page="/WEB-INF/views/fragments/footer.jsp" />
</body>
</html>