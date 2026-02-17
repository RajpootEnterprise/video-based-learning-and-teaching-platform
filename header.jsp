<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <header class="row sticky-top shadow-lg">
        <nav class="navbar navbar-expand-xl bg-secondary-subtle border-bottom border-body" data-bs-theme="white">
            <div class="container-fluid px-0">
                <a class="navbar-brand" id="logolink" href="index.do">
                    <img src="static/media/images/logo.png" alt="" width="200" height="64"
                        class="d-inline-block align-text-top">

                </a>
                <div class="d-flex align-items-center">
                    <button class="navbar-toggler bg-info-subtle me-2" type="button" data-bs-toggle="collapse"
                        data-bs-target="#navbarSupportedContent" aria-controls="navbarSupportedContent"
                        aria-expanded="false" aria-label="Toggle navigation">
                        <span class="navbar-toggler-icon"></span>
                    </button>
                </div>

                <div class="collapse navbar-collapse justify-content-center" id="navbarSupportedContent">
                    <ul class="navbar-nav me-auto mb-2 mb-lg-0 ">
                        <li class="nav-item">
                            <a class="nav-link active" aria-current="page" href="home.do">Home</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link active" aria-current="page" href="about.do">About</a>
                        </li>
                        <li class="nav-item">
                            <a class="nav-link active" aria-current="page" href="">Explore</a>
                        </li>
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown"
                                aria-expanded="false">
                                Courses
                            </a>
                            <ul class="dropdown-menu dropdown-menu-end custom-black-shadow bg-secondary-subtle">
                                <li><a class="dropdown-item" href="#">Block Chain</a></li>
                                <li><a class="dropdown-item" href="#">DSA</a></li>
                                <li><a class="dropdown-item" href="#">Backend</a></li>
                                <li><a class="dropdown-item" href="#">Frontend</a></li>
                                <li>
                                    <hr class="dropdown-divider">
                                </li>
                                <li><a class="dropdown-item" href="#">Something else here</a></li>
                            </ul>
                        </li>
                        <li class="nav-item dropdown">
                            <a class="nav-link dropdown-toggle" href="#" role="button" data-bs-toggle="dropdown"
                                aria-expanded="false">
                                Pages
                            </a>
                            <ul class="dropdown-menu custom-black-shadow bg-secondary-subtle">
                                <li><a class="dropdown-item" href="#">Page 1</a></li>
                                <li><a class="dropdown-item" href="#">Page 2</a></li>
                                <li><a class="dropdown-item" href="#">Page 3</a></li>
                                <li>
                                    <hr class="dropdown-divider">
                                </li>
                                <li><a class="dropdown-item" href="#">Something else here</a></li>
                            </ul>
                        </li>
                    </ul>
                    <form class="d-flex" role="search">
                        <input class="form-control me-2" type="search" placeholder="Search" aria-label="Search">
                        <button class="btn btn-dark " type="submit"><i class="bi bi-search"></i></button>
                    </form>
                    <div class="mx-xxl-4 mx-xl-3 mx-lg-2 mx-md-1  d-flex justify-content-center">
                        <c:choose>
                            <c:when test="${not empty user}">
                                <c:choose>
                                    <c:when test="${not empty trainer}">
                                        <a href="mentor_dashboard.do"
                                            class="btn btn-primary px-4 border rounded-1 ms-2 me-1 my-2">Teach</a>
                                    </c:when>
                                    <c:otherwise>
                                        <a href="mentor_registration.do"
                                            class="btn btn-primary px-4 border rounded-1 ms-2 me-1 my-2">Teach</a>
                                    </c:otherwise>
                                </c:choose>
                                <!-- Profile Dropdown -->
                                <div class="dropdown">
                                    <button class="btn btn-dark dropdown-toggle px-4 border rounded-1 ms-2 me-0 my-2"
                                        type="button" id="profileDropdown" data-bs-toggle="dropdown"
                                        aria-expanded="false">
                                        <i class="bi bi-person-circle"></i>
                                        <c:out value="${user.name}" />
                                    </button>
                                    <ul class="dropdown-menu custom-black-shadow bg-secondary-subtle"
                                        aria-labelledby="profileDropdown">
                                        <li><a class="dropdown-item" href="learner_dashboard.do">Dashboard</a></li>
                                        <li><a class="dropdown-item" href="settings.do">Settings</a></li>
                                        <li>
                                            <hr class="dropdown-divider">
                                        </li>
                                        <li><a class="dropdown-item text-danger" href="logout.do">Logout</a></li>
                                    </ul>
                                </div>
                            </c:when>
                            <c:otherwise>
                                <a href="mentor_registration.do "
                                    class="btn btn-primary px-4 border rounded-1 ms-2 me-1 my-2">Teach</a>
                                <!-- Signup and Signin Buttons -->
                                <a href="signup.do"
                                    class="btn btn-danger px-4 border rounded-1 ms-2 me-0 my-2">Signup</a>
                                <a href="login.do"
                                    class="btn btn-danger px-4 border rounded-1 ms-2 me-0 my-2">Signin</a>
                            </c:otherwise>
                        </c:choose>
                    </div>
                </div>
            </div>
        </nav>

        <div class="btn btn-primary bg-secondary" type="button" data-bs-toggle="offcanvas"
            data-bs-target="#cartOffcanvas" aria-controls="cartOffcanvas">
            <i class="bi bi-cart"></i>
        </div>
        <div class="offcanvas offcanvas-end bg-dark" tabindex="-1" id="cartOffcanvas"
            aria-labelledby="cartOffcanvasLabel">
            <div class="offcanvas-header bg-warning">
                <h5 class="offcanvas-title text-center" id="cartOffcanvasLabel">Your Cart</h5>
                <button type="button" class="btn-close" data-bs-dismiss="offcanvas" aria-label="Close"></button>
            </div>
            <div class="offcanvas-body bg-secondary">
                <div id="cart-item-container">
                    
                </div>
            </div>
        </div>
    </header>