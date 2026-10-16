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
        <title>Proposer une recette - Les Meilleures Recettes</title>
        <link rel="stylesheet" href="<c:url value='/assets/style/style.css'/>">
    </head>
    <body>
        
        <main class="conteneur conteneur-etroit">
            
            <form class="formulaire" method="post" action="<c:url value='/nouvelleRecette'/>" enctype="multipart/form-data">
                <h1>Proposer une recette</h1>
                <p>Partagez votre recette avec la communauté. Elle pourra être votée pendant 30 jours.</p>

                <div class="champ">
                    <label for="titre">Titre <span class="mandatory">*</span></label>
                    <input type="text" id="titre" name="titre" maxlength="60"
                           value='<c:out value="${requestScope.recette.titre}"/>'>
                    <span class="error">${requestScope.form.errors.titre}</span>
                </div>

                <div class="champ">
                    <label for="ingredients">Ingrédients <span class="mandatory">*</span></label>
                    <textarea id="ingredients" name="ingredients" rows="5"
                              placeholder="Un ingrédient par ligne"><c:out value="${requestScope.recette.ingredients}"/></textarea>
                    <span class="error">${requestScope.form.errors.ingredients}</span>
                </div>

                <div class="champ">
                    <label for="difficulte">Difficulté <span class="mandatory">*</span></label>
                    <select id="difficulte" name="difficulte">
                        <option value="">Choisir une difficulté</option>
                        <c:forEach begin="1" end="5" var="i">
                            <option value="${i}" ${requestScope.recette.difficulte == i ? 'selected' : ''}>${i} / 5</option>
                        </c:forEach>
                    </select>
                    <span class="error">${requestScope.form.errors.difficulte}</span>
                </div>

                <div class="champ">
                    <label for="description">Description de la recette <span class="mandatory">*</span></label>
                    <textarea id="description" name="description" rows="8"
                              placeholder="Décrivez les étapes de la préparation"><c:out value="${requestScope.recette.description}"/></textarea>
                    <span class="error">${requestScope.form.errors.description}</span>
                </div>

                <div class="champ">
                    <label for="photo">Photo (facultative)</label>
                    <input type="file" id="photo" name="photo" accept="image/*">
                    <span class="error">${requestScope.form.errors.photo}</span>
                </div>

                <button type="submit" class="bouton">Publier la recette</button>
                <p class="aide">Les champs marqués d'un <span class="mandatory">*</span> sont obligatoires.</p>

                <c:if test="${!empty requestScope.form.errors}">
                    <p class="message error"><c:out value="${requestScope.form.result}"/></p>
                </c:if>
            </form>
        </main>
    </body>
</html>