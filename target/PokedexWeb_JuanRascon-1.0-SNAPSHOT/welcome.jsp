<%-- 
    Document   : welcome
    Created on : Oct 31, 2025, 5:10:24 PM
    Author     : jrasc
--%>
<%@taglib prefix="c" uri="jakarta.tags.core" %>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <link rel="stylesheet" href="styles/styles.css">
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>Lista de pokemones</title>
    </head>
    <body>
        <c:set var="lista" value="${applicationScope.listaPokemones}" />
        <div class="table-wrap">
            <table class="tabla-pokemones">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Nombre</th>
                        <th>Numero</th>
                        <th>Tipo</th>
                        <th>Imagen</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="p" items="${lista}" varStatus="st">
                        <tr>
                            <td><c:out value="${st.index + 1}"/></td>
                            <td><c:out value="${p.nombre}"/></td>
                            <td><c:out value="${p.numero}"/></td>
                            <td><c:out value="${p.tipo}"/></td>
                            <td>
                                <c:if test="${not empty p.url}">
                                    <img src="${p.url}" alt="img" style="height:48px; width:auto;">
                                </c:if>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
            <a href="index.jsp" class="btn-redirect">
                Ingresar otro pokemon
            </a>
        </div>
    </body>
</html>
