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
        <link rel="stylesheet" href="static/css/mentor_dashboard.css">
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
                                <div class="btn d-block" data-target="revenue_container"><i class="bi bi-house"></i>
                                    <span>Revenue</span>
                                </div>
                                <div class="btn d-block my-1" data-target="messages_container"><i
                                        class="bi bi-envelope"></i> <span>Messages</span></div>
                                <div class="btn d-block" data-target="courses_container"><i class="bi bi-view-list"></i>
                                    <span>Courses</span>
                                </div>
                                <div class="btn d-block my-1" data-target="timetable_container"><i
                                        class="bi bi-table"></i> <span>TimeTable</span></div>
                                <div class="btn d-block mb-4" data-target="progress_container"><i
                                        class="bi bi-graph-up"></i>
                                    <span>Progress</span>
                                </div>
                            </div>
                        </div>
                    </nav>
                    <div class=" col-md-9 col-12">

                        <div class="container d-none" id="revenue_container">
                            <c:import url="/WEB-INF/views/jsp/mentor/revenue_container.jsp"></c:import>
                        </div>
                        <div class="container d-none" id="messages_container">
                            <c:import url="/WEB-INF/views/jsp/mentor/message_container.jsp"></c:import>
                        </div>
                        <div class="container d-none" id="courses_container">
                            <c:import url="/WEB-INF/views/jsp/mentor/course_container.jsp"></c:import>
                        </div>
                        <div class="container d-none" id="timetable_container">
                            <c:import url="/WEB-INF/views/jsp/mentor/timetable_container.jsp"></c:import>
                        </div>
                        <div class="container d-none" id="progress_container">
                            <c:import url="/WEB-INF/views/jsp/mentor/progress_container.jsp"></c:import>
                        </div>
                    </div>

                </div>
            </div>
        </main>
        <c:import url="/footer.jsp"></c:import>

        <script src="static/js/mentor_dashboard.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>