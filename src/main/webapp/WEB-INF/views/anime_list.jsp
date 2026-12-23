
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Anime Collection</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/anime_list.css">
</head>

<body>

<div class="container">

    <h2>Anime Collection</h2>

    <table>
        <thead>
            <tr>
                <th>ID</th>
                <th>Name</th>
                <th>Episodes</th>
                <th>Poster</th>
            </tr>
        </thead>

        <tbody>
            <c:forEach var="anime" items="${animeList}">
                <tr>
                    <td>${anime.id}</td>

                    <td>
                        <a class="anime-link"
                           href="${pageContext.request.contextPath}/animes/${anime.id}">
                            ${anime.name}
                        </a>
                    </td>

                    <td>${anime.episode}</td>

                    <td>
                        <c:if test="${not empty anime.imageUrl}">
                            <img
                                src="${pageContext.request.contextPath}${anime.imageUrl}"
                                alt="${anime.name} Poster"
                                width="120">
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <a class="back-link"
       href="${pageContext.request.contextPath}/home">
        ← Back to Home
    </a>

</div>

</body>
</html>
