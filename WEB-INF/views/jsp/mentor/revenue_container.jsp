<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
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