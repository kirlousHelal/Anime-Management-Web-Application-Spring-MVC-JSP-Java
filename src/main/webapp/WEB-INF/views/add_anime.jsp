<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="form" uri="http://www.springframework.org/tags/form" %>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Add Anime</title>

    <link rel="stylesheet"
          href="${pageContext.request.contextPath}/css/add_anime.css">

    <style>
        .error {
            display: block;
            color: #e74c3c;
            font-size: 13px;
            margin-top: 5px;
        }
    </style>
</head>
<body>

<div class="container">

    <h1>Add New Anime</h1>

    <form action="${pageContext.request.contextPath}/add"
          method="post"
          enctype="multipart/form-data">

        <div class="form-group">
            <label for="name">Anime Name</label>

            <input type="text"
                   id="name"
                   name="name"
                   placeholder="Enter anime name"
                   value="${anime.name}"
                   required>

            <form:errors path="name" cssClass="error"/>
        </div>

        <div class="form-group">
            <label for="episode">Episode Count</label>

            <input type="number"
                   id="episode"
                   name="episode"
                   placeholder="Enter episode count"
                   value="${anime.episode}"
                   min="1"
                   required>

            <form:errors path="episode" cssClass="error"/>
        </div>

        <div class="form-group">
            <label for="image">Anime Image</label>

            <input type="file"
                   id="image"
                   name="image"
                   accept="image/*">
        </div>

        <button type="submit">Add Anime</button>

    </form>

</div>

</body>
</html>
