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
        <link type="text/css" rel="stylesheet" href="<c:url value="/assets/css/style.css"/>"/>
    </head>
    <body>
        <h1>Bienvenue sur le site</h1>
        <h2>Voici les recette :</h2>
        
        <div class="articles">
            <c:forEach items="${requestScope.articles}" var="article" varStatus="status">
                <article>
                    <h3><c:out value="Post N°${status.count} | "/> <c:out value="${article.titre}"/></h3>
                    <p>Article créé le <c:out value="${article.date}"/> par <c:out value="${article.authorBean.name}"/></p>
                    <p><c:out value="${article.contenu}"/></p>
                </article>
            </c:forEach>
        </div>
    </body>
</html>
