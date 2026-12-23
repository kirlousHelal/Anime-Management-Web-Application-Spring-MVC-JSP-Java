<%@ page contentType="text/html;charset=UTF-8" %>

<!DOCTYPE html>
<html>
<head>
    <title>Anime Not Found</title>
    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/anime_not_found.css">
</head>
<body>

<div class="container">
    <h1>404</h1>
    <h2>Anime Not Found</h2>
    <p>${error}</p>

    <a href="${pageContext.request.contextPath}/home">
        Back to Home
    </a>
</div>

</body>
</html>
