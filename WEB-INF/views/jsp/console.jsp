<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Home</title>
        <link rel="stylesheet" href="static/css/console.css">
        <link rel="stylesheet" href="static/css/style.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
    </head>

    <body class="container-fluid" style="background-color: rgba(249, 249, 249, 0.822);">
        <c:import url="/header.jsp"></c:import>

        <main class="row my-5">
            <div class="container">
                <!-- Hero Section -->
                <section class="text-center text-white py-5" style="background-color: #111;">
                    <h1 class="fs-1 text-success">Level Up Your Skills, Secure Your Future</h1>
                    <button class="btn btn-lg mt-4" style="background-color: #0f0; color: #000;"
                        onclick="window.location.href='login.do'">Join Us</button>
                </section>
            </div>

            <div class="container">
                <!-- Featured Missions -->
                <section class="my-5">
                    <h2 class="text-center mb-4 text-warning">Featured Missions</h2>
                    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4 justify-content-center">
                        <!-- 6 Cards -->
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            </div>

            <div class="container">
                <!-- New Courses -->
                <section class="my-5">
                    <h2 class="text-center mb-4 text-warning">New Courses</h2>
                    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4 justify-content-center">
                        <!-- 6 Cards (Duplicate Above) -->
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            </div>

            <div class="container">
                <!-- Coming Soon -->
                <section class="my-5">
                    <h2 class="text-center mb-4 text-warning">Coming Soon</h2>
                    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4 justify-content-center">
                        <!-- 6 Cards (Duplicate Above) -->
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="col" * 6>
                            <div class="card shadow-lg">
                                <div class="card-header d-flex align-items-center justify-content-center"
                                    style="height: 100px; background-color: #ccc;">
                                    <div class="border bg-dark text-white d-flex align-items-center justify-content-center"
                                        style="width: 4rem; height: 4rem;">4x4</div>
                                </div>
                                <div class="card-body my-4">
                                    <div class="d-flex justify-content-between">
                                        <div><i class="bi bi-bar-chart"></i> Level</div>
                                        <div><i class="bi bi-clock"></i> Duration</div>
                                    </div>
                                    <h5 class="card-title fw-bolder mt-3">Sample Title</h5>
                                    <div class="d-flex align-items-center">
                                        <span class="border border-dark rounded-4 p-1 bg-dark text-white">img</span>
                                        <span class="ms-2">Instructor</span>
                                    </div>
                                </div>
                                <div class="card-footer d-flex justify-content-between">
                                    <div>
                                        &#9733;&#9733;&#9733;&#9733;&#9733;
                                    </div>
                                    <div>
                                        <a href="#">Know Details <i class="bi bi-arrow-right"></i></a>
                                    </div>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            </div>

            <div class="container">
                <section class="my-5">
                    <h2 class="text-center mb-4">Famous Mentors</h2>
                    <div class="row row-cols-1 row-cols-md-2 row-cols-lg-3 g-4 justify-content-center">
                        <!-- Mentor Card -->
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>

                        <!-- Duplicate this card 5 more times -->
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>
                        <div class="col">
                            <div class="card shadow-lg border-0 text-center">
                                <div class="card-header bg-dark text-white position-relative p-4">
                                    <div class="rounded-circle bg-secondary d-flex align-items-center justify-content-center"
                                        style="width: 100px; height: 100px; position: absolute; left: 50%; transform: translateX(-50%) translateY(-50%);">
                                        <span>Img</span>
                                    </div>
                                </div>
                                <div class="card-body mt-4">
                                    <h5 class="card-title fw-bold">Mentor Name</h5>
                                    <p class="card-text text-muted">Expert in Cybersecurity, AI & ML</p>
                                </div>
                                <div class="card-footer bg-light border-0">
                                    <a href="#" class="btn btn-warning w-75">View Profile</a>
                                </div>
                            </div>
                        </div>
                    </div>
                </section>
            </div>

        </main>


        <c:import url="/footer.jsp"></c:import>


        <script src="static/js/header.js"></script>
        <script src="static/js/console.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>