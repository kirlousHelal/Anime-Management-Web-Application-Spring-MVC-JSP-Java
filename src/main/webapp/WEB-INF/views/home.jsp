<%@ page contentType="text/html;charset=UTF-8" %>
<!DOCTYPE html>
<html>
<head>
    <title>Anime Hub</title>

  <link rel="stylesheet"
        href="${pageContext.request.contextPath}/css/home.css">
</head>

<body>

<div class="container">

    <h2>
        Your Anime.<br>
        Your <span>Universe.</span>
    </h2>

    <p>
        Discover, explore and manage your favorite anime.
        Your personal anime collection starts here.
    </p>

    <div class="actions">

         <a class="primary-link"
               href="${pageContext.request.contextPath}/anime_list">
                Explore Collection →
            </a>

            <a class="secondary-link"
               href="#search">
                Find by ID
            </a>

            <a class="add-link"
               href="${pageContext.request.contextPath}/add_anime">
                + Add Anime
            </a>

    </div>

    <div class="search-section" id="search">

        <label for="animeId">QUICK SEARCH</label>

        <form onsubmit="event.preventDefault();
            window.location.href =
            '${pageContext.request.contextPath}/animes/' + this.id.value;">

            <input
                type="number"
                id="animeId"
                name="id"
                min="1"
                placeholder="Enter anime ID..."
                required
            >

            <button type="submit">Search →</button>

        </form>

    </div>

</div>

</body>
</html>
