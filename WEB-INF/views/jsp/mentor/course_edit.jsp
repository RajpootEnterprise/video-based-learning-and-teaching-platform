<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>

    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1.0">
        <title>Document</title>
        <link rel="stylesheet" href="static/css/style.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
    </head>

    <body class="container-fluid">
        <c:import url="/header.jsp"></c:import>

        <main class="row mb-4">
            <div class="container">
                <div class="row justify-content-center">
                    <div class="col">
                        <h2 class="my-4">Edit Course</h2>

                        <c:if test="${not empty courseToEdit}">

                            <form id="addCourseForm" action="add_course.do" method="post"
                                class="shadow-lg p-4 rounded bg-light" enctype="multipart/form-data">

                                <input type="hidden" name="courseId" value="${courseToEdit.courseId}">
                                <h3 class="form-label mb-4 text-center text-primary fw-bold">Update Course</h3>

                                <!-- Course Image -->
                                <div class="mb-3">
                                    <label for="courseImage" class="form-label fw-semibold">Upload Course Image</label>
                                    <input type="file" class="form-control" name="courseImage" id="courseImage"
                                        required>
                                </div>

                                <!-- Course Name -->
                                <div class="form-floating mb-3">
                                    <input type="text" class="form-control border-primary" id="courseName"
                                        name="courseName" placeholder="Course Name" value="${courseToEdit.courseName}" required>
                                    <label for="courseName">Course Name*</label>
                                </div>

                                <!-- Learning Outcomes -->
                                <div class="form-floating mb-3">
                                    <textarea class="form-control border-primary" id="learningOutcomes"
                                        name="learningOutcomes" placeholder="Learning Outcomes" style="height: 100px;"
                                        required></textarea>
                                    <label for="learningOutcomes">Learning Outcomes</label>
                                </div>

                                <!-- Course Description -->
                                <div class="form-floating mb-3">
                                    <textarea class="form-control border-primary" id="courseDescription"
                                        name="courseDescription" placeholder="Course Description" style="height: 120px;"
                                        required></textarea>
                                    <label for="courseDescription">Course Description</label>
                                </div>

                                <!-- Course Topics (Multi-Select) -->
                                <div class="mb-3">
                                    <label for="courseTopics" class="form-label fw-semibold">Select Course
                                        Topics</label>
                                    <select class="form-select border-primary" id="courseTopics" name="courseTopics"
                                        multiple required>
                                        <c:forEach var="topic" items="${courseTopics}">
                                            <option value="${topic.key}">${topic.value}</option>
                                        </c:forEach>
                                    </select>
                                </div>

                                <!-- Key Features -->
                                <div class="form-floating mb-3">
                                    <textarea class="form-control border-primary" id="keyFeatures" name="keyFeatures"
                                        placeholder="Key Features" style="height: 100px;" required></textarea>
                                    <label for="keyFeatures">Key Features</label>
                                </div>

                                <!-- Certification -->
                                <div class="form-floating mb-3">
                                    <input type="text" class="form-control border-primary" id="certification"
                                        name="certification" placeholder="Certification Provided" required>
                                    <label for="certification">Certification (if any)</label>
                                </div>

                                <!-- Prerequisites -->
                                <div class="form-floating mb-3">
                                    <input type="text" class="form-control border-primary" id="prerequisites"
                                        name="prerequisites" placeholder="Prerequisites" required>
                                    <label for="prerequisites">Prerequisites</label>
                                </div>

                                <!-- Validity Period -->
                                <div class="mb-3">
                                    <label for="validityTill" class="form-label fw-semibold">Course Validity</label>
                                    <select class="form-select border-primary" id="validityTill" name="validityTill"
                                        required>
                                        <option value="1">1 Month</option>
                                        <option value="3">3 Months</option>
                                        <option value="6">6 Months</option>
                                        <option value="12">12 Months</option>
                                        <option value="-1">Lifetime</option>
                                    </select>
                                </div>

                                <!-- Refund Policy -->
                                <div class="form-floating mb-3">
                                    <textarea class="form-control border-primary" id="refundPolicy" name="refundPolicy"
                                        placeholder="Refund Policy" style="height: 100px;" required></textarea>
                                    <label for="refundPolicy">Refund Policy</label>
                                </div>

                                <!-- Price & Discount -->
                                <div class="row">
                                    <div class="col-md-6">
                                        <div class="form-floating mb-3">
                                            <input type="number" class="form-control border-primary" id="price"
                                                name="price" placeholder="Price" required>
                                            <label for="price">Course Price (&#8377;)</label>
                                        </div>
                                    </div>
                                    <div class="col-md-6">
                                        <div class="form-floating mb-3">
                                            <input type="number" class="form-control border-primary" id="discount"
                                                name="discount" placeholder="Discount" value="0" required>
                                            <label for="discount">Discount (%)</label>
                                        </div>
                                    </div>
                                </div>

                                <!-- Trainer ID -->
                                <input type="hidden" name="trainerId" value="${sessionScope.userId}">

                                <!-- Add Course Button -->
                                <input type="submit" value="Save Course" class="btn btn-success w-100 py-2 fw-bold">
                            </form>
                        </c:if>
                        <c:if test="${empty courseToEdit}">
                            <p class="text-danger">Error: No course data available to edit.</p>
                        </c:if>
                    </div>
                </div>
            </div>
        </main>

        <c:import url="/footer.jsp"></c:import>
        <script src="static/js/header.js"></script>
        <script src="static/js/scripts.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
    </body>

    </html>