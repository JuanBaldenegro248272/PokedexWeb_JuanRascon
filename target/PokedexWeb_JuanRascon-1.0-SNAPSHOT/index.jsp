<%-- 
    Document   : index.jsp
    Created on : Oct 31, 2025, 3:50:44 PM
    Author     : jrasc
--%>

<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="styles/styles.css">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Pokedex</title>
    </head>
    <body>
        <main class="container">
            <h1>Ingresa tu pokemon</h1>
            <div class="form-container">
                <form action="welcome" method="POST">
                    <div class="form-input">
                        <label for="nombre">Ingresa el nombre del pokemon</label>
                        <input id="nombre" name="nombre" type="text">
                    </div>
                    <div class="form-input">
                        <label for="numero">Ingresa el numero del pokemon</label>
                        <input id="numero" name="numero" type="text">
                    </div>
                    <div class="form-input">
                        <label for="tipo">Ingresa el tipo del pokemon</label>
                        <input id="tipo" name="tipo" type="text">
                    </div>
                    <div class="form-input">
                        <label for="url">Ingresa la imagen (En url) del Pokemon</label>
                        <input id="url" name="url" type="url">
                    </div>
                    <div>
                        <div class="form-actions">
                             <button name="registrar" type="submit" class="btn-submit">
                                 Registrar pokemon</button>
                        </div>
                        <a href="welcome.jsp" class="btn-redirect">
                            Ver lista de pokemones
                        </a>
                </form>
                <c:if test="${error != null}">
                    <span>
                        <c:out value="${error}"/>
                    </span>
                </c:if>
            </div>

        </main>
    </body>
</html>
