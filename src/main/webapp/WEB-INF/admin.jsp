<%-- 
    Document   : admin
    Created on : 13 oct. 2026, 12:02:32
    Author     : David
--%>
<%@page import="entites.Recette"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Administration</title>
        <link rel="stylesheet" href="<c:url value='/assets/style/style.css'/>"
    </head>
     <body>
        <h1>Administration</h1>
        
        <h2>Recettes</h2>
        <c:if test="${empty requestScope.recettes}">
            <p>Aucune recette.</p>
        </c:if>
        <c:if test="${!empty requestScope.recettes}">
            <table>
                <tr><th>Titre</th><th>Date</th><th>Auteur (n°)</th><th>Actions</th></tr>
                <c:forEach items="${requestScope.recettes}" var="recette">
                    <tr>
                        <td><c:out value="${recette.titre}"/></td>
                        <td><c:out value="${recette.date}"/></td>
                        <td><c:out value="${recette.id_utilisateur}"/></td>
                        <td>
                            <a href="<c:url value='/recette'><c:param name='id' value='${recette.id}'/></c:url>">Voir</a>
                            <form method="post" action="<c:url value='/admin'/>" style="display:inline"
                                  onsubmit="return confirm('Supprimer définitivement cette recette, ses votes et ses commentaires ?');">
                                <input type="hidden" name="action" value="supprimerRecette">
                                <input type="hidden" name="id" value="${recette.id}">
                                <input type="submit" value="Supprimer">
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
            
            
        <h2>Commentaires</h2>
        <c:if test="${empty requestScope.commentairesSignales}">
            <p>Aucun commentaire signalé.</p>
        </c:if>
        <c:if test="${!empty requestScope.commentairesSignales}">
            <table>
                <tr><th>Auteur</th><th>Commentaire</th><th>Recette</th><th>Actions</th></tr>
                <c:forEach items="${requestScope.commentairesSignales}" var="commentaire">
                    <tr>
                        <td><c:out value="${commentaire.emailAuteur}"/></td>
                        <td><c:out value="${commentaire.contenu}"/></td>
                        <td><a href="<c:url value='/recette'><c:param name='id' value='${commentaire.idRecette}'/></c:url>">Voir la recette</a></td>
                        <td>
                            <form method="post" action="<c:url value='/admin'/>" style="display:inline">
                                <input type="hidden" name="action" value="validerCommentaire">
                                <input type="hidden" name="id" value="${commentaire.id}">
                                <input type="submit" value="Valider">
                            </form>
                            <form method="post" action="<c:url value='/admin'/>" style="display:inline"
                                  onsubmit="return confirm('Supprimer ce commentaire ?');">
                                <input type="hidden" name="action" value="supprimerCommentaire">
                                <input type="hidden" name="id" value="${commentaire.id}">
                                <input type="submit" value="Supprimer">
                            </form>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
            
        <h2>Inscrits</h2>
        <c:if test="${empty requestScope.utilisateurs}">
            <p>Aucun inscrit.</p>
        </c:if>
        <c:if test="${!empty requestScope.utilisateurs}">
            <table>
                <tr><th>Email</th><th>Statut</th><th>Actions</th></tr>
                <c:forEach items="${requestScope.utilisateurs}" var="utilisateur">
                    <tr>
                        <td><c:out value="${utilisateur.email}"/></td>
                        <td><c:out value="${utilisateur.statut}"/></td>
                        <td>
                            <%-- statut.name() = nom technique de l'enum (ACTIF...),
                                 alors que ${utilisateur.statut} affiche le libellé ("Actif") --%>
                            <c:set var="statut" value="${utilisateur.statut.name()}"/>

                            <c:if test="${statut == 'ACTIF'}">
                                <form method="post" action="<c:url value='/admin'/>" style="display:inline">
                                    <input type="hidden" name="action" value="desactiverUtilisateur">
                                    <input type="hidden" name="id" value="${utilisateur.id}">
                                    <input type="submit" value="Désactiver">
                                </form>
                            </c:if>
                            <c:if test="${statut == 'DESACTIVE'}">
                                <form method="post" action="<c:url value='/admin'/>" style="display:inline">
                                    <input type="hidden" name="action" value="reactiverUtilisateur">
                                    <input type="hidden" name="id" value="${utilisateur.id}">
                                    <input type="submit" value="Réactiver">
                                </form>
                            </c:if>
                            <%-- Un compte supprimé n'a plus aucun bouton --%>
                            <c:if test="${statut == 'ACTIF' || statut == 'DESACTIVE'}">
                                <form method="post" action="<c:url value='/admin'/>" style="display:inline"
                                      onsubmit="return confirm('Supprimer ce compte ? Il ne pourra plus se réinscrire.');">
                                    <input type="hidden" name="action" value="supprimerUtilisateur">
                                    <input type="hidden" name="id" value="${utilisateur.id}">
                                    <input type="submit" value="Supprimer">
                                </form>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
            </table>
        </c:if>
    </body>
</html>
