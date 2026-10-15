<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <title><c:out value="${recette.titre}"/></title>
        <link type="text/css" rel="stylesheet" href="<c:url value="/assets/style/style.css"/>"/>
    </head>
    <body>

        <h1><c:out value="${recette.titre}"/></h1>
        <c:if test="${not empty recette.photo}">
            <img src="${pageContext.request.contextPath}/${recette.photo}"
                 alt="<c:out value='${recette.titre}'/>" width="300">
        </c:if>

        <p>Difficulté : <c:out value="${recette.difficulte}"/>/5</p>
        <c:choose>
            <c:when test="${nombreVotes == 0}">
                <p>Aucun vote pour le moment.</p>
            </c:when>

            <c:otherwise> 
                <p>Score : <c:out value="${score}"/> % (<c:out value="${nombreVotes}"/> votes)</p>
            </c:otherwise>
        </c:choose>

        <h2>Ingrédients</h2>
        <p><c:out value="${recette.ingredients}"/></p>
        <h2>Préparation</h2>
        <p><c:out value="${recette.description}"/></p>


        <form method="post" action="recette">
            <input type="hidden" name="id" value="${recette.id}">
            <input type="hidden" name="vote" value="true">
            <button type="submit" class="btn-contact">J'aime</button>
        </form>
        <form method="post" action="recette">
            <input type="hidden" name="id" value="${recette.id}">
            <input type="hidden" name="vote" value="false">
            <button type="submit" class="btn-contact">J'aime pas</button>
        </form>

        <br>

        <h2>Commentaires</h2>


        <c:if test="${not empty sessionScope.utilisateur}">
            <form method="post" action="${pageContext.request.contextPath}/commentaire">
                <input type="hidden" name="idRecette" value="${recette.id}">
                <fieldset>
                    <legend>Écrire un commentaire</legend>
                    <textarea name="contenu" rows="3" cols="40" maxlength="1000" required></textarea>
                    <br>
                    <button type="submit">Publier</button>
                </fieldset>
            </form>
        </c:if>

        <c:forEach var="commentaire" items="${commentaires}">
            <div>
                <strong>Utilisateur n°<c:out value="${commentaire.idAuteur}"/></strong> :
                <c:out value="${commentaire.contenuAffiche}"/>
                <c:out value="${commentaire.getDateCreation()}"/>

                <c:if test="${commentaire.signalable}">
                    <form method="post" action="${pageContext.request.contextPath}/signaler" style="display:inline">
                        <input type="hidden" name="idCommentaire" value="${commentaire.id}">
                        <input type="hidden" name="idRecette" value="${recette.id}">
                        <button type="submit">Signaler</button>
                    </form>
                </c:if>
            </div>
        </c:forEach>

        <c:if test="${empty commentaires}">
            <p>Aucun commentaire pour le moment.</p>
        </c:if>

    </body>
</html>
