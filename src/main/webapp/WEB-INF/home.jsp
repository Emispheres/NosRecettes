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
        <h2>Voici les recettes : <c:out value="${sessionScope.utilisateur.statut}"/></h2>


        <div class="top">
            <div class="top1">
                <c:forEach items="${requestScope.top3}" var="recette">
                    <div class="article">
                        <h3><c:out value="${top3.titre}"/></h3>
                        <p class="contenu"><c:out value="${top3.description}"/></p>
                        <p class="signature"><c:out value="${top3.date}"/> <c:out value="${top3.id_utilisateur}"/></p>
                    </div>
                </c:forEach>
            </div>
            <div class="top2">
                <p>TOP2</p>
            </div>
            <div class="top3">
                <p>TOP3</p>
            </div>
        </div>
    </div>



    <div class="recettes_liste">
        <div class="gauche">
            GAUCHE
            <c:forEach items="${requestScope.recettes}" var="recette">
                <div class="article">
                    <h3><c:out value="${recette.titre}"/></h3>
                    <p class="contenu"><c:out value="${recette.description}"/></p>
                    <p class="signature"><c:out value="${recette.date}"/> <c:out value="${recette.id_utilisateur}"/></p>
                </div>
            </c:forEach>
        </div>

        <div class="droite">
            DROITE
            <c:forEach items="${requestScope.recettes}" var="recette">
                <div class="article">
                    <h3><c:out value="${recette.titre}"/></h3>
                    <p class="contenu"><c:out value="${recette.description}"/></p>
                    <p class="signature"><c:out value="${recette.date}"/> <c:out value="${recette.id_utilisateur}"/></p>
                </div>
            </c:forEach>
        </div>

    </div>
</body>
</html>
