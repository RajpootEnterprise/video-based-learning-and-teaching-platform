<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
        <link rel="stylesheet" href="static/css/style.css">
        <link rel="stylesheet" href="static/css/learner_dashboard.css">
    </head>

    <body class="container-fluid">
        <c:import url="/header.jsp"></c:import>
        <main class="row my-4">
            <div class="container-fluid">
                <div class="row shadow-lg">
                    <nav class=" col-md-3  py-4 px-2 d-flex flex-column h-auto" id="sidebar">
                        <div class="text-center">
                            <span><img src="static/media/images/30x30.jpg" class="rounded-circle me-2 pb-0" alt="..."
                                    style="width: 35px;"></span>
                            <span class="text-uppercase  fs-4 mt-2" id="logged_user_name">${user.name}</span>
                        </div>
                        <div class="fs-3 mt-4 fw-bold">
                            <div class="fs-3 mt-4 fw-bold">
                                <div class="btn d-block" data-target="home_container"><i class="bi bi-house"></i>
                                    <span>Home</span>
                                </div>
                                <div class="btn d-block my-1" data-target="messages_container"><i
                                        class="bi bi-envelope"></i> <span>Messages</span></div>
                                <div class="btn d-block" data-target="courses_container"><i class="bi bi-view-list"></i>
                                    <span>Courses</span>
                                </div>
                                <div class="btn d-block my-1" data-target="timetable_container"><i
                                        class="bi bi-table"></i> <span>TimeTable</span></div>
                                <div class="btn d-block" data-target="progress_container"><i class="bi bi-graph-up"></i>
                                    <span>Progress</span>
                                </div>
                            </div>
                        </div>
                    </nav>
                    <div class=" col-md-9 col-12">

                        <div class="container d-none" id="home_container">
                            <div class="row g-1 my-1">
                                <div class="col-md-3">
                                    <div class="card text-center p-3 custom-black-shadow bg-dark text-warning  ">
                                        <h6>Hours Spent</h6>
                                        <p class="fw-bold">46%</p>
                                        <small>44 of 96 hours</small>
                                    </div>
                                </div>
                                <div class="col-md-3 my-1">
                                    <div class="card text-center p-3 custom-black-shadow bg-dark text-warning   ">
                                        <h6>Parts Completed</h6>
                                        <p class="fw-bold">35%</p>
                                        <small>2 of 5 parts</small>
                                    </div>
                                </div>
                                <div class="col-md-3 my-1">
                                    <div class="card text-center p-3 custom-black-shadow bg-dark text-warning   ">
                                        <h6>Lessons Completed</h6>
                                        <p class="fw-bold">43%</p>
                                        <small>25 of 60 lessons</small>
                                    </div>
                                </div>
                                <div class="col-md-3 my-1">
                                    <div class="card text-center p-3 custom-black-shadow bg-dark text-warning   ">
                                        <h6>Hometasks Completed</h6>
                                        <p class="fw-bold">39%</p>
                                        <small>23 of 60 hometasks</small>
                                    </div>
                                </div>
                            </div>

                            <div class="row">
                                <div class="col-md-6">
                                    <div class="card p-3 custom-black-shadow bg-dark text-warning my-1   ">
                                        <h5 class="fw-bold">Schedule</h5>
                                        <div class="d-flex justify-content-between my-1">
                                            <p>March 21, 2023</p>
                                            <p class="text-muted">Tue</p>
                                        </div>
                                        <ul class="list-group">
                                            <li class="list-group-item">
                                                <strong>Upcoming Class</strong> - 19:00 <br>
                                                <small>Interactive prototype</small>
                                            </li>
                                            <li class="list-group-item">
                                                <strong>Task Deadline</strong> - 23:00 <br>
                                                <small>Landing page / Mobile version</small>
                                            </li>
                                        </ul>
                                    </div>
                                </div>

                                <!-- Active Tasks -->
                                <div class="col-md-6">
                                    <div class="card p-3 custom-black-shadow bg-dark text-warning my-1   ">
                                        <h5 class="fw-bold">Active Tasks</h5>
                                        <ul class="list-group">
                                            <li class="list-group-item d-flex justify-content-between">
                                                Upload hometask "Landing Page"
                                                <span class="text-warning">In progress</span>
                                            </li>
                                            <li class="list-group-item d-flex justify-content-between">
                                                Review new lesson "Interactive Prototype"
                                                <span class="text-warning">In progress</span>
                                            </li>
                                            <li class="list-group-item d-flex justify-content-between">
                                                Complete a test "Interactive Prototype"
                                                <span class="text-danger">Not started</span>
                                            </li>
                                        </ul>
                                    </div>
                                </div>

                                <!-- Time Spending Chart (Placeholder) -->
                                <div class="col-md-6">
                                    <div class="card p-3 custom-black-shadow bg-dark text-warning my-1   ">
                                        <h5 class="fw-bold">Time Spendings</h5>
                                        <p class="">Weekly</p>
                                        <div class="p-3 text-center">
                                            <i class="bi bi-bar-chart fs-1"></i>
                                            <p>Graph Placeholder</p>
                                        </div>
                                    </div>
                                </div>

                                <!-- Course Statistics -->
                                <div class="col-md-6">
                                    <div class="card p-3 custom-black-shadow bg-dark text-warning my-1   ">
                                        <h5 class="fw-bold">Course Statistics</h5>
                                        <p class="fw-bold text-center">UI/UX Course</p>
                                        <div class="p-3 text-center">
                                            <i class="bi bi-pie-chart fs-1"></i>
                                            <p>Graph Placeholder</p>
                                        </div>
                                    </div>
                                </div>
                            </div>
                            <div class="row">
                                <div class="col-md-12 my-1">
                                    <div class="card p-3 custom-black-shadow bg-dark text-warning   ">
                                        <h5 class="fw-bold">Team Activity</h5>
                                        <ul class="list-group">
                                            <li class="list-group-item">
                                                <i class="bi bi-person-circle"></i> Max - Uploaded hometask "Landing
                                                Page" <span class="text-muted">10 min ago</span>
                                            </li>
                                            <li class="list-group-item">
                                                <i class="bi bi-person-circle"></i> Anna - Uploaded hometask "Landing
                                                Page" <span class="text-muted">12 min ago</span>
                                            </li>
                                            <li class="list-group-item">
                                                <i class="bi bi-person-circle"></i> Kate - Passed a test "Interactive
                                                Prototype" <span class="text-muted">47 min ago</span>
                                            </li>
                                        </ul>
                                    </div>
                                </div>
                            </div>
                        </div>
                        <div class="container d-none" id="messages_container">message</div>
                        <div class="container d-none" id="courses_container">Courses</div>
                        <div class="container d-none" id="timetable_container">TimeTable</div>
                        <div class="container d-none" id="progress_container">progress</div>
                    </div>

                </div>
        </main>
        <c:import url="/footer.jsp"></c:import>

        <script src="static/js/learner_dashboard.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>