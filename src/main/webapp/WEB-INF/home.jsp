<%-- 
    Document   : home
    Created on : 12 oct. 2026, 12:02:32
    Author     : Guillaume Vergnaud
--%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Accueil - Les Meilleures Recettes</title>
        <link rel="stylesheet" href="<c:url value='/assets/style/style.css'/>">
    </head>
    <body>

        <main class="conteneur">
            <section class="bandeau">
                <h1>Les meilleures recettes du moment</h1>
                <p>Découvrez, votez et partagez les recettes de la communauté.</p>
            </section>

            <section>
                <h2>Le top 3 des 30 derniers jours</h2>
                <c:if test="${empty requestScope.top3}">
                    <p class="vide">Aucune recette récente n'a encore reçu de vote.</p>
                </c:if>
                <c:if test="${!empty requestScope.top3}">
                    <div class="grille">
                        <c:forEach items="${requestScope.top3}" var="recette">
                            <%@include file="/WEB-INF/jspf/lesrecettes.jspf"%>
                        </c:forEach>
                    </c:if>
                </div>

            </section>

            <section>
                <h2>Les dernières recettes</h2>
                    <c:if test="${empty requestScope.recettes}">
                        <p class="vide">Aucune recette pour le moment. Soyez le premier à en proposer une !</p>
                    </c:if>
                    <c:if test="${!empty requestScope.recettes}">
                        <div class="grille">
                            <c:forEach items="${requestScope.recettes}" var="recette">
                                <%@include file="/WEB-INF/jspf/lesrecettes.jspf"%>
                            </c:forEach>
                        </div>
                    </c:if>
            </section>
        </main>

    </body>
</html>