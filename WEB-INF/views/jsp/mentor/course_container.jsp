<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<div class="mt-4 p-4 bg-white shadow rounded">
    <h2 class="mb-3 text-center text-md-start">Courses</h2>

    <!-- Buttons: Stack on small screens -->
    <div class="d-flex flex-column flex-md-row justify-content-start mb-3 gap-2">
        <a class="btn btn-primary w-100 w-md-auto" href="add_course.do">Add Course</a>
        <button class="btn btn-secondary disabled w-100 w-md-auto">Add from Marketplace</button>
    </div>

    <!-- Bootstrap Grid for Cards -->
    <div class="row row-cols-1 row-cols-md-3 g-4">
        <c:forEach var="course" items="${trainer_courses}">
            <div class="col">
                <div class="card h-100 shadow-sm">
                    <!-- Fixed Image Container -->
                    <div class="overflow-hidden" style="height: 200px;">
                        <img src="${pageContext.request.contextPath}/image.do?path=uploads/courses/course_${course.courseId}/courseImage/${course.thumbnail}"
                             onerror="this.onerror=null; this.src='${pageContext.request.contextPath}/static/media/images/course_placeholder.jpeg';" 
                             class="card-img-top object-fit-cover w-100 h-100" alt="${course.courseName}">
                    </div>
                    <div class="card-body d-flex flex-column">
                        <h5 class="card-title">${course.courseName}</h5>
                        <p class="card-text flex-grow-1">
                            Subscribers: ${course.subscribers}<br>
                            Total Clicks: ${course.totalClicks}<br>
                            Star Rank: ${course.starRank}
                        </p>
                        <button class="btn btn-primary mt-auto view-details-btn" data-id="${course.courseId}">View Details</button>
                    </div>
                </div>
            </div>
        </c:forEach>
    </div>
</div>

<script src="static/js/course_container.js"></script>