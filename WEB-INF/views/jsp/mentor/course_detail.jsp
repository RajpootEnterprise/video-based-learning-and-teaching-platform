<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <title>Course Details</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body class="bg-dark text-light">

<!-- Header -->
<c:import url="/header.jsp" />

<main class="container mt-5 mb-5">

    <!-- Course Overview Section -->
    <div class="row g-4 align-items-start mb-5">
        <!-- Course Image -->
        <div class="col-lg-5">
            <img src="${pageContext.request.contextPath}/image.do?path=uploads/courses/course_${course.courseId}/courseImage/${course.thumbnail}" 
                 alt="Course Thumbnail" class="img-fluid rounded shadow">
        </div>

        <!-- Course Info -->
        <div class="col-lg-7">
            <h2 class="text-info">${course.courseName}</h2>
            <ul class="list-group list-group-flush bg-dark">
                <li class="list-group-item bg-dark text-light"><strong>Description:</strong> ${course.description}</li>
                <li class="list-group-item bg-dark text-light"><strong>Learning Outcomes:</strong> ${course.learningOutcomes}</li>
                <li class="list-group-item bg-dark text-light"><strong>Key Features:</strong> ${course.keyFeatures}</li>
                <li class="list-group-item bg-dark text-light"><strong>Prerequisites:</strong> ${course.prerequisites}</li>
                <li class="list-group-item bg-dark text-light"><strong>Certification:</strong> ${course.certification}</li>
                <li class="list-group-item bg-dark text-light"><strong>Validity Till:</strong> ${course.validityTill}</li>
                <li class="list-group-item bg-dark text-light"><strong>Refund Policy:</strong> ${course.refundPolicy}</li>
                <li class="list-group-item bg-dark text-light">
                    <strong>Price:</strong> $${course.price}
                    <span class="text-info">(Discount: ${course.discount}%)</span>
                </li>
                <li class="list-group-item bg-dark text-light"><strong>Total Hours:</strong> ${course.totalHours}</li>
                <li class="list-group-item bg-dark text-light"><strong>Subscribers:</strong> ${course.subscribers}</li>
                <li class="list-group-item bg-dark text-light"><strong>Total Clicks:</strong> ${course.totalClicks}</li>
                <li class="list-group-item bg-dark text-light"><strong>Star Rank:</strong> ${course.starRank}</li>
            </ul>
            <a href="edit_course.do?courseId=${course.courseId}" class="btn btn-warning mt-3">Edit Course</a>
        </div>
    </div>

    <!-- Course Content Section -->
    <div class="mb-4">
        <h4 class="text-center text-info mb-4">Course Content</h4>
        <c:forEach var="courseTopic" items="${course.courseTopicsList}">
            <div class="card bg-secondary text-light mb-4 shadow">
                <div class="card-header d-flex justify-content-between align-items-center bg-info text-dark">
                    <h5 class="mb-0">${courseTopic.topicName}</h5>
                    <button class="btn btn-sm btn-dark" type="button" data-bs-toggle="collapse" data-bs-target="#topic-${courseTopic.courseTopicId}" aria-expanded="false" aria-controls="topic-${courseTopic.courseTopicId}">
                        View Details
                    </button>
                </div>
                <div id="topic-${courseTopic.courseTopicId}" class="collapse">
                    <div class="card-body">
                        <p><strong>Videos:</strong> ${courseTopic.videos}</p>
                        <p><strong>Preview:</strong> ${courseTopic.preview ? 'Yes' : 'No'}</p>
                        <p><strong>Total Hours:</strong> ${courseTopic.totalHours}</p>

                        <ul class="list-group">
                            <c:forEach var="subTopic" items="${courseTopic.subTopicsList}">
                                <li class="list-group-item bg-dark text-light">
                                    <div class="d-flex justify-content-between align-items-center">
                                        <div>
                                            <div>${subTopic.title}</div>
                                            <small class="text-white">(duration => ${subTopic.duration})</small>
                                        </div>
                                        <div class="btn-group">
                                            <a href="edit_subtopic.do?subTopicId=${subTopic.subTopicId}" class="btn btn-sm btn-outline-warning">Edit</a>
                                            <button class="btn btn-sm btn-outline-danger delete-subtopic-btn" data-subtopic-id="${subTopic.subTopicId}">Delete</button>
                                        </div>
                                    </div>
                                    <c:if test="${not empty subTopic.video}">
                                        <div class="mt-3">
                                            <video controls class="w-100" style="max-height: 300px;">
                                                <source src="${pageContext.request.contextPath}/file.do?path=uploads/courses/course_${course.courseId}/${subTopic.video}" type="video/mp4">
                                                Your browser does not support the video tag.
                                            </video>
                                        </div>
                                    </c:if>
                                </li>
                            </c:forEach>
                        </ul>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</main>

<!-- Footer -->
<c:import url="/footer.jsp" />

<script src="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/js/bootstrap.bundle.min.js"></script>
<script>
    // Delete confirmation for subtopics
    document.querySelectorAll('.delete-subtopic-btn').forEach(button => {
        button.addEventListener('click', () => {
            const id = button.getAttribute('data-subtopic-id');
            if (confirm('Are you sure you want to delete this subtopic?')) {
                window.location.href = `delete_subtopic.do?subTopicId=${id}`;
            }
        });
    });
</script>
</body>
</html>