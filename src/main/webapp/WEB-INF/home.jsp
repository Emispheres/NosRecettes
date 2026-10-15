<%-- 
    Document   : home
    Created on : 28 sept. 2026, 11:41:47
    Author     : Guillaume Vergnaud
--%>

<%@page import="entites.Recette"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Accueil</title>
        <link rel="stylesheet" href="assets/style/style.css">
    </head>
<body>
        <h1>Bienvenue sur le site</h1>

        <h2>Top 3 des 30 derniers jours</h2>
        <c:if test="${empty requestScope.top3}">
            <p>Aucune recette n'a encore été votée ce mois-ci.</p>
        </c:if>
        <div class="top">
            <c:forEach items="${requestScope.top3}" var="recette">
                <%@ include file="/WEB-INF/jspf/lesrecettes.jspf" %>
            </c:forEach>
        </div>

        <h2>Les 10 dernières recettes</h2>
        <c:if test="${empty requestScope.recettes}">
            <p>Aucune recette pour le moment.</p>
        </c:if>
        <div class="recettes_liste">
            <div class="gauche">
                <c:forEach items="${requestScope.recettes}" var="recette">
                    <%@ include file="/WEB-INF/jspf/lesrecettes.jspf" %>
                </c:forEach>
            </div>
        </div>
    </body>
</html>
