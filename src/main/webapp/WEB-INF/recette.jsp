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


        <form method="post" action="Recette">
            <input type="checkbox"  name="vote" class="hidden" checked/>
            <button type="submit" name="votePositif" value="Recette" class="btn-contact">Jaime</button>
        </form>
        <form method="post" action="Recette">
            <input type="checkbox"  name="vote" class="hidden"/>
            <button type="submit" name="voteNegatif" value="Recette" class="btn-contact">Jaime po</button>
        </form>

        <br>

        <h2>Commentaires</h2>
        <form method="post" action="inscription">

            <fieldset>
                <legend>Ecrire un commentaire </legend>
                <input type="text" id="commentaire" name="commentaire" 
                       value="<c:out value="${requestScope.commentaire}"/>" 
                       size="20" maxlength="60"/>
                <br />
            </fieldset>

        </form>
        <h2>Commentaires</h2>
        <c:forEach var="commentaire" items="${commentaires}">

            <p>
                <strong>Utilisateur n°<c:out value="${commentaire.idAuteur}"/></strong> :
                <c:out value="${commentaire.contenuAffiche}"/>
                <c:out value="${commentaire.getDateCreation()}"/>
            </p>

        </c:forEach>

        <c:if test="${empty commentaires}">
            <p>Aucun commentaire pour le moment.</p>
        </c:if>

    </body>
</html>