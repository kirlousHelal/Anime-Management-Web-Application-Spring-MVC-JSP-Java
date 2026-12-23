<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Anime Details</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/anime_details.css">
</head>

<body>

<div class="container">

    <h2>Anime Details</h2>

    <table>
        <tr>
            <th>ID</th>
            <td>${anime.id}</td>
        </tr>

        <tr>
            <th>Name</th>
            <td>${anime.name}</td>
        </tr>

        <tr>
            <th>Episodes</th>
            <td>${anime.episode}</td>
        </tr>

        <tr>
            <th>Poster</th>
            <td>
                <img
                    src="${pageContext.request.contextPath}${anime.imageUrl}"
                    alt="${anime.name} Poster">
            </td>
        </tr>
    </table>

    <a class="back-link"
       href="${pageContext.request.contextPath}/anime_list">
        ← Back to Anime Collection
    </a>

</div>

</body>
</html>
