<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
    <!DOCTYPE html>
    <html lang="en">

    <head>
        <meta charset="UTF-8">
        <meta name="viewport" content="width=device-width, initial-scale=1">
        <title>Add Course</title>

        <link rel="stylesheet" href="static/css/style.css">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/css/bootstrap.min.css" rel="stylesheet">
        <link rel="stylesheet" href="https://cdn.jsdelivr.net/npm/bootstrap-icons/font/bootstrap-icons.css">
    </head>

    <body class="container-fluid" style="background-color: rgba(249, 249, 249, 0.822);">

        <c:import url="/header.jsp"></c:import>

        <div class="row justify-content-center">
            <div class="progress mb-3 col-12">
                <div id="progressBar" class="progress-bar bg-primary" style="width: 20%;">20%</div>
            </div>

            <div class="col-md-6 col-lg-8">
                <div class="container my-4">
                    <form id="addCourseForm" action="add_course.do" method="post" class="shadow-lg p-4 rounded bg-light"
                        enctype="multipart/form-data">

                        <!-- Step 1: Course Basics -->
                        <div class="step" id="step1">
                            <h3 class="form-label mb-4 text-center text-primary fw-bold">Add Course Basics</h3>

                            <!-- Course Image -->
                            <div class="mb-3">
                                <label for="courseImage" class="form-label fw-semibold">Upload Course Image</label>
                                <input type="file" class="form-control" name="courseImage" id="courseImage" required>
                            </div>

                            <!-- Course Name -->
                            <div class="form-floating mb-3">
                                <input type="text" class="form-control border-primary" id="courseName" name="courseName"
                                    placeholder="Course Name" required>
                                <label for="courseName">Course Name*</label>
                            </div>

                            <div class="btn btn-primary next w-100">Next</div>
                        </div>

                        <!-- Step 2: Course Details -->
                        <div class="step d-none" id="step2">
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

                            <div class="row mb-3 gap-2">
                                <div class="btn btn-secondary prev col">Previous</div>
                                <div class="btn btn-primary next col">Next</div>
                            </div>
                        </div>

                        <!-- Step 3: Course Properties -->
                        <div class="step d-none" id="step3">
                            <!-- Course Topics (Multi-Select) -->
                            <div class="mb-3">
                                <label for="courseTopics" class="form-label fw-semibold">Select Course Topics</label>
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

                            <div class="row mb-3 gap-2">
                                <div class="btn btn-secondary prev col">Previous</div>
                                <div class="btn btn-primary next col">Next</div>
                            </div>
                        </div>

                        <!-- Step 4: Course Prerequisites -->
                        <div class="step d-none" id="step4">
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

                            <div class="row mb-3 gap-2">
                                <div class="btn btn-secondary prev col">Previous</div>
                                <div class="btn btn-primary next col">Next</div>
                            </div>
                        </div>


                        <!-- Step 5: Video Lectures -->
                        <div class="step d-none" id="step5">
                            <h3 class="text-center text-primary fw-bold">Video Lectures</h3>
                            <div class="btn btn-success mb-3" id="addModuleBtn">Add Module</div>
                            <div id="moduleContainer"></div>
                            <div class="row mb-3 gap-2">
                                <div class="btn btn-secondary prev col">Previous</div>
                                <div class="btn btn-primary next col">Next</div>
                            </div>
                        </div>

                        <!-- Step 6: Course Price -->
                        <div class="step d-none" id="step6">
                            <!-- Price & Discount -->
                            <div class="row">
                                <div class="col-md-6">
                                    <div class="form-floating mb-3">
                                        <input type="number" class="form-control border-primary" id="price" name="price"
                                            placeholder="Price" required>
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
                            <div class="row gap-2">
                                <div class="btn btn-secondary prev col">Previous</div>
                                <!-- Add Course Button -->
                                <input type="submit" value="Save Course" class="btn btn-success col py-2 fw-bold"
                                    id="addCourseButton">
                            </div>
                        </div>
                    </form>
                </div>
            </div>
        </div>

        <c:import url="/footer.jsp"></c:import>

        <script src="static/js/header.js"></script>
        <script src="static/js/add_course.js"></script>
        <script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0/dist/js/bootstrap.bundle.min.js"></script>

    </body>

    </html>