<%-- 
    Document   : home
    Created on : 12 oct. 2026, 12:02:32
    Author     : Guillaume Vergnaud
--%>
<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<!DOCTYPE html>
<html lang="fr">
    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title><c:out value="${requestScope.recette.titre}"/> - Les Meilleures Recettes</title>
        <link rel="stylesheet" href="<c:url value='/assets/style/style.css'/>">
    </head>
    <body>

        <main class="conteneur conteneur-recette">
            <article class="recette-page">
                <h1><c:out value="${requestScope.recette.titre}"/></h1>
                <p class="meta">
                    <span class="etoiles" title="Difficulté"><c:out value="${requestScope.recette.difficulte}"/></span>
                    · Difficulté <c:out value="${requestScope.recette.difficulte}"/>/5
                    · publiée le <c:out value="${requestScope.recette.date}"/>
                    · par Utilisateur N°<c:out value="${requestScope.recette.id_utilisateur}"/>
                </p>

                <c:if test="${!empty requestScope.recette.photo}">
                    <img class="recette-photo" src="<c:url value='/assets/images/${requestScope.recette.photo}'/>"
                         alt="<c:out value='${requestScope.recette.titre}'/>">
                </c:if>


                <c:if test="${requestScope.nombreVotes == 0}">
                    <p class="score score-vide">Aucun vote pour le moment</p>
                </c:if>

                <c:if test="${requestScope.nombreVotes != 0}">
                    <p class="score score-grand">👍 <c:out value="${requestScope.score}"/> % de votes positifs
                        <span class="nb-votes">(<c:out value="${requestScope.nombreVotes}"/> votes)</span></p>
                    </c:if>

                <h2>Ingrédients</h2>
                <p class="texte-recette"><c:out value="${requestScope.recette.ingredients}"/></p>

                <h2>Préparation</h2>
                <p class="texte-recette"><c:out value="${requestScope.recette.description}"/></p>


                <div class="vote">
                    <c:if test="${requestScope.etatVote == 'PEUT_VOTER'}">
                        <p>Cette recette vous plaît ?</p>
                        <div class="vote-boutons">
                            <form method="post" action="<c:url value='/recette'/>">
                                <input type="hidden" name="id" value="${requestScope.recette.id}">
                                <input type="hidden" name="vote" value="true">
                                <button type="submit" class="bouton bouton-vote">👍 Pouce en l'air</button>
                            </form>
                            <form method="post" action="<c:url value='/recette'/>">
                                <input type="hidden" name="id" value="${requestScope.recette.id}">
                                <input type="hidden" name="vote" value="false">
                                <button type="submit" class="bouton bouton-secondaire bouton-vote">👎 Pouce en bas</button>
                            </form>
                        </div>
                    </c:if>
                    <c:if test="${requestScope.etatVote == 'DEJA_VOTE'}">
                        <p class="message info">Vous avez déjà voté pour cette recette.</p>
                    </c:if>
                    <c:if test="${requestScope.etatVote == 'TERMINE'}">
                        <p class="message info">Les votes sont clos : cette recette a été publiée il y a plus de 30 jours.</p>
                    </c:if>
                    <c:if test="${requestScope.etatVote == 'AUTEUR'}">
                        <p class="message info">Vous ne pouvez pas voter pour votre propre recette.</p>
                    </c:if>
                    <c:if test="${requestScope.etatVote == 'ADMIN'}">
                        <p class="message info">L'administrateur ne peut pas voter.</p>
                    </c:if>
                    <c:if test="${requestScope.etatVote == 'VISITEUR'}">
                        <p class="message info">
                            <a href="<c:url value='/connexion'/>">Connectez-vous</a>
                            ou <a href="<c:url value='/inscription'/>">inscrivez-vous</a> pour voter.
                        </p>
                    </c:if>
                </div>
            </article>

            <section class="commentaires">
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
            </section>
        </main>

    </body>
</html>
