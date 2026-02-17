<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>e-learning platform</title>
        <link rel="stylesheet" href="static/css/style.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
    </head>

    <body class="container-fluid" style="background-color: rgba(249, 249, 249, 0.822);">
        <script>
            const contextPath = '<%= request.getContextPath() %>';
          </script>
          
        <c:import url="/header.jsp"></c:import>

        <main class="row mb-4">
            <div class="container">
                <div class="row text-center" style="background-color: rgba(239, 238, 243, 0.822);">
                    <p class="fs-5 fw-bold text-danger">Your Future, Your Way</p>
                    <h1 class="">Learn the Skills you Need to Succeed</h1>

                    <div class="d-flex justify-content-center">
                        <div id="carousel-1" class="carousel slide w-100" data-bs-ride="carousel">
                            <div class="carousel-indicators bg-dark">
                                <button type="button" data-bs-target="#carousel-1" data-bs-slide-to="0" class="active"
                                    aria-current="true" aria-label="Slide 1"></button>
                                <button type="button" data-bs-target="#carousel-1" data-bs-slide-to="1"
                                    aria-label="Slide 2"></button>
                                <button type="button" data-bs-target="#carousel-1" data-bs-slide-to="2"
                                    aria-label="Slide 3"></button>
                                <button type="button" data-bs-target="#carousel-1" data-bs-slide-to="3"
                                    aria-label="Slide 4"></button>
                            </div>
                            <div class="carousel-inner mb-3">
                                <div class="carousel-item active">
                                    <img src="static/media/images/slide1.png" class="w-100" alt="Image 1">
                                </div>
                                <div class="carousel-item">
                                    <img src="static/media/images/slide2.png" class="w-100" alt="Image 2">
                                </div>
                                <div class="carousel-item">
                                    <img src="static/media/images/slide3.png" class="w-100" alt="Image 3">
                                </div>
                                <div class="carousel-item">
                                    <img src="static/media/images/slide4.png" class="w-100" alt="Image 4">
                                </div>
                            </div>
                            <button class="carousel-control-prev" type="button" data-bs-target="#carousel-1"
                                data-bs-slide="prev">
                                <span class="carousel-control-prev-icon bg-dark" aria-hidden="true"></span>
                                <span class="visually-hidden">Previous</span>
                            </button>
                            <button class="carousel-control-next" type="button" data-bs-target="#carousel-1"
                                data-bs-slide="next">
                                <span class="carousel-control-next-icon bg-dark" aria-hidden="true"></span>
                                <span class="visually-hidden">Next</span>
                            </button>
                        </div>
                    </div>

                    <div class="row justify-content-center gap-4 mt-5">
                        <div class="col-xl-2 col-lg-3 col-4 mb-2 btn btn-primary text-white fw-bolder fs-6 auto-width"
                            data-category="all">All Category</div>
                        <div class="col-xl-2 col-lg-3 col-4 mb-3 btn btn-dark-subtle text-black fw-bolder fs-6 auto-width"
                            data-category="ai">Artificial Intelligence</div>
                        <div class="col-xl-2 col-lg-3 col-4 mb-3 btn btn-dark-subtle text-black fw-bolder fs-6 auto-width"
                            data-category="business">Business Analysis</div>
                        <div class="col-xl-2 col-lg-3 col-4 mb-3 btn btn-dark-subtle text-black fw-bolder fs-6 auto-width"
                            data-category="cs">Computer Science</div>
                        <div class="col-xl-2 col-lg-3 col-4 mb-3 btn btn-dark-subtle text-black fw-bolder fs-6 auto-width"
                            data-category="design">Design Architect</div>
                    </div>
                    <div class="row justify-content-center gap-4 mt-4 mb-5" id="cards-container">
                        <!-- Cards will be dynamically loaded here -->
                    </div>
                </div>

                <div class="row my-4 d-flex justify-content-center">
                    <div class="col-10 col-md-5">
                        <img class="w-100" src="static/media/images/below_slide.png">
                    </div>
                    <div class="col-10 col-md-5">
                        <h1 class="text-danger">4-week FREE course and...</h1>
                        <ul class="text-dark">
                            <li><strong>Access to ALL our courses.</strong></li>
                            <li><strong>Supplementary learning materials.</strong></li>
                            <li><strong>Educator support.</strong></li>
                            <li><strong>Lorem ipsum, dolor sit amet consectetur adipisicing elit.</strong></li>
                        </ul>
                        <a class="btn btn-danger" href="">Start now for free <i class="bi bi-arrow-right"></i></a>
                    </div>
                </div>
            </div>

            <div class="container-fluid py-5" style="background-color: rgb(33, 11, 99);">
                <div class="row">
                    <div class="col-12">
                        <p class="text-danger text-center">At a glance</p>
                    </div>
                    <div class="col-12">
                        <p class="text-white text-center fs-1">Strength in Numbers</p>
                    </div>
                </div>
                <div class="row d-flex justify-content-around">
                    <div class="text-white text-center col-sm-4 col-md">
                        <h1>23M+</h1>
                        <p>Learners & counting</p>
                    </div>
                    <div class="text-white text-center col-sm-4 col-md">
                        <h1>130K+</h1>
                        <p>Total courses</p>
                    </div>
                    <div class="text-white text-center col-sm-4 col-md">
                        <h1>36+</h1>
                        <p>Languages</p>
                    </div>
                    <div class="text-white text-center col-sm-4 col-md">
                        <h1>89%</h1>
                        <p>Successful students</p>
                    </div>
                </div>
            </div>
        </main>

        <c:import url="footer.jsp"></c:import>

        <script src="static/js/header.js"></script>
        <script src="static/js/scripts.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>