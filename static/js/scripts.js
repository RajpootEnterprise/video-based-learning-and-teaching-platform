// Function to create a course card
function createCourseCard(id, imageSrc, title, difficulty, duration, tags, owner, category) {
    // Create main card container
    const cardContainer = document.createElement("div");
    cardContainer.className = "card col-xl-3 col-lg-4 col-md-6 col-sm-10 p-0 shadow-lg h-100"; // Added h-100 for consistent height
    cardContainer.id = `course-card-${id}`;
    cardContainer.setAttribute("data-category", category); // Add category for filtering
    cardContainer.setAttribute("data-id", id); // Add course ID for event handling

    // Card Header
    const cardHeader = document.createElement("div");
    cardHeader.className = "card-header position-relative p-0";

    // Image
    const img = document.createElement("img");
    img.className = "card-img-top fitcontent-width";
    img.src = `image.do?path=uploads/courses/course_${id}/courseImage/${imageSrc}`;
    img.alt = "Course Image";

    // Overlay for tags
    const imgOverlay = document.createElement("div");
    imgOverlay.className = "card-img-overlay d-flex flex-column justify-content-start align-items-start";

    tags.forEach(tag => {
        let tagSpan = document.createElement("span");
        tagSpan.className = `p-1 px-2 border rounded text-white ${tag.color} mb-1`; // Added margin for spacing
        tagSpan.textContent = tag.name;
        imgOverlay.appendChild(tagSpan);
    });

    // Free Button
    const freeBtn = document.createElement("div");
    freeBtn.className = "btn btn-success border w-100 p-2 mt-auto"; // mt-auto ensures it sticks to the bottom
    freeBtn.textContent = "Free";

    // Append elements to header
    cardHeader.appendChild(img);
    cardHeader.appendChild(imgOverlay);
    cardHeader.appendChild(freeBtn);

    // Card Body
    const cardBody = document.createElement("div");
    cardBody.className = "card-body d-flex flex-column justify-content-between"; // Flexbox for consistent spacing

    // Difficulty & Duration
    const cardText = document.createElement("div");
    cardText.className = "card-text d-flex justify-content-between";

    const difficultyDiv = document.createElement("div");
    difficultyDiv.innerHTML = `<i class="bi bi-bar-chart"></i> ${difficulty}`;

    const durationDiv = document.createElement("div");
    durationDiv.innerHTML = `<i class="bi bi-clock"></i> ${duration}`;

    cardText.appendChild(difficultyDiv);
    cardText.appendChild(durationDiv);

    // Course Title
    const cardTitle = document.createElement("h5");
    cardTitle.className = "card-title fw-bolder text-truncate"; // Text truncation for long titles
    cardTitle.textContent = title;

    // Owner Info
    const ownerText = document.createElement("div");
    ownerText.className = "card-text text-muted";
    ownerText.innerHTML = `<span class="border border-dark rounded-4 p-1 bg-dark text-white fitcontent-width">img</span> <span>${owner}</span>`;

    // Append elements to body
    cardBody.appendChild(cardText);
    cardBody.appendChild(cardTitle);
    cardBody.appendChild(ownerText);

    // Card Footer
    const cardFooter = document.createElement("div");
    cardFooter.className = "card-footer d-flex justify-content-between align-items-center";

    const ratingDiv = document.createElement("div");
    ratingDiv.innerHTML = "&#9733;&#9733;&#9733;&#9733;&#9733;";

    const detailsDiv = document.createElement("div");
    detailsDiv.innerHTML = `<p class="text-decoration-none btn btn-primary">Know Details <i class="bi bi-arrow-right"></i></p>`;

    cardFooter.appendChild(ratingDiv);
    cardFooter.appendChild(detailsDiv);

    // Append all sections to card container
    cardContainer.appendChild(cardHeader);
    cardContainer.appendChild(cardBody);
    cardContainer.appendChild(cardFooter);

    return cardContainer;
}

// Function to dynamically add multiple cards
function addCards(containerId, courses) {
    const container = document.getElementById(containerId);
    container.innerHTML = ""; // Clear existing cards

    courses.forEach((course, index) => {
        // Handle undefined or null tags
        const tags = (course.tags || "").split(",").map(tag => {
            return { name: tag.trim(), color: "bg-secondary" }; // Adjust tag color logic as needed
        });

        // Adjust validityTill display logic
        let validityDisplay = course.validityTill === -1 ? "Lifetime" : `${course.validityTill} Month${course.validityTill > 1 ? "s" : ""}`;

        const card = createCourseCard(
            course.courseId,
            course.thumbnail,
            course.courseName,
            course.prerequisites,
            validityDisplay,
            tags,
            course.trainer,
            "ai"
        );
        container.appendChild(card);
    });
}

// Function to filter cards by category
function filterCards(category) {
    const cards = document.querySelectorAll(".card");
    cards.forEach(card => {
        if (category === "all" || card.getAttribute("data-category") === category) {
            card.style.display = "block";
        } else {
            card.style.display = "none";
        }
    });
}

// Initialize offset for pagination
let offset = 0;

// Fetch data from the backend and populate cards
document.addEventListener("DOMContentLoaded", () => {
    const buttons = document.querySelectorAll("[data-category]");
    buttons.forEach(button => {
        button.addEventListener("click", () => {
            const category = button.getAttribute("data-category");
            filterCards(category);
        });
    });

    // Fetch courses from the backend
    fetch(`get_courses.do?offset=${offset}`, {
        method: "GET"
    })
        .then(response => response.json())
        .then(courses => {
            addCards("cards-container", courses);
        })
        .catch(error => console.error("Error fetching courses:", error));

    // Event delegation for dynamically created "Add to Cart" buttons
    document.body.addEventListener("click", (event) => {
        if (event.target.classList.contains("add-to-cart")) {
            const courseId = event.target.closest(".modal-content").getAttribute("data-id");
            console.log("Adding to cart:", courseId); // Debugging log

            fetch("add_to_cart.do", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({ courseId })
            })
                .then(response => {
                    if (response.ok) {
                        alert("Course added to cart successfully!");
                    } else {
                        alert("Failed to add course to cart.");
                    }
                })
                .catch(error => console.error("Error adding to cart:", error));
        }
    });

    // Event delegation for "Know Details" button
    document.getElementById("cards-container").addEventListener("click", (event) => {
        const target = event.target.closest(".btn-primary");
        if (target) {
            const card = target.closest(".card");
            const courseId = card.getAttribute("data-id");

            console.log("Selected courseId:", courseId); // Debugging log

            if (!courseId) {
                alert("Invalid course ID.");
                return;
            }

            fetch("detail_course.do", {
                method: "POST",
                headers: {
                    "Content-Type": "application/json"
                },
                body: JSON.stringify({ courseId })
            })
                .then(response => {
                    if (response.ok) {
                        return response.json();
                    } else if (response.status === 401) {
                        alert("Please log in first.");
                        throw new Error("Unauthorized access");
                    } else if (response.status === 404) {
                        alert("Course not found.");
                        throw new Error("Course not found");
                    } else if (response.status === 400) {
                        alert("Invalid course data.");
                        throw new Error("Invalid course data");
                    } else {
                        throw new Error("An unexpected error occurred");
                    }
                })
                .then(course => {
                    // Create modal container
                    const modalContainer = document.createElement("div");
                    modalContainer.className = "modal fade";
                    modalContainer.id = "courseModal";
                    modalContainer.tabIndex = "-1";
                    modalContainer.setAttribute("aria-labelledby", "courseModalLabel");
                    modalContainer.setAttribute("aria-hidden", "true");

                    // Modal content
                    modalContainer.innerHTML = `
                    <div class="modal-dialog modal-lg">
                        <div class="modal-content" data-id="${course.courseId}">
                            <div class="modal-header">
                                <h5 class="modal-title" id="courseModalLabel">${course.courseName}</h5>
                                <button type="button" class="btn-close" data-bs-dismiss="modal" aria-label="Close"></button>
                            </div>
                            <div class="modal-body">
                                <img src="image.do?path=uploads/courses/course_${course.courseId}/courseImage/${course.thumbnail}" class="img-fluid mb-3" alt="Course Image">
                                <p><strong>Learning Outcomes:</strong> ${course.learningOutcomes || "Not available"}</p>
                                <p><strong>Description:</strong> ${course.description || "No description available."}</p>
                                <p><strong>Key Features:</strong> ${course.keyFeatures || "Not available"}</p>
                                <p><strong>Certification:</strong> ${course.certification || "Not available"}</p>
                                <p><strong>Prerequisites:</strong> ${course.prerequisites || "None"}</p>
                                <p><strong>Validity:</strong> ${course.validityTill === -1 ? "Lifetime" : `${course.validityTill} Month${course.validityTill > 1 ? "s" : ""}`}</p>
                                <p><strong>Refund Policy:</strong> ${course.refundPolicy || "Not available"}</p>
                                <p><strong>Price:</strong> $${course.price}/${course.discount}</p>
                                <p><strong>Subscribers:</strong> ${course.subscribers}</p>
                                <p><strong>Star Rank:</strong> ${course.starRank} &#9733;</p>
                                <p><strong>Total Hours:</strong> ${course.totalHours} hours</p>
                                <p><strong>Status:</strong> ${course.status.name}</p>
                            </div>
                            <div class="modal-footer">
                                <button type="button" class="btn btn-secondary" data-bs-dismiss="modal">Close</button>
                                <button type="button" class="btn btn-primary add-to-cart">Add to Cart</button>
                            </div>
                        </div>
                    </div>
                `;

                    // Append modal to body
                    document.body.appendChild(modalContainer);

                    // Show the modal using Bootstrap's modal API
                    const modal = new bootstrap.Modal(modalContainer);
                    modal.show();

                    // Remove modal from DOM after it's hidden
                    modalContainer.addEventListener("hidden.bs.modal", () => {
                        modalContainer.remove();
                    });
                })
                .catch(error => {
                    console.error("Error:", error);
                });
        }
    });
});

document.getElementById('cart-item-container').addEventListener('click', () => {
    fetch('get_cart.do', { 
        headers: {
            "Content-Type": "application/json"
        }
    })
    .then(response => {
        if (!response.ok) {
            throw new Error("Network response was not ok");
        }
        return response.json(); // assuming get_cart.do returns JSON
    })
    .then(cartItems => {
        const cartList = document.getElementById('cart-list');
        cartList.innerHTML = ''; // clear previous items

        if (cartItems.length === 0) {
            cartList.innerHTML = '<p>Your cart is empty.</p>';
        } else {
            cartItems.forEach(item => {
                const itemDiv = document.createElement('div');
                itemDiv.className = 'cart-item';
                itemDiv.innerHTML = `
                    <h4>${item.name}</h4>
                    <p>Price: ₹${item.price}</p>
                    <p>Quantity: ${item.quantity}</p>
                `;
                cartList.appendChild(itemDiv);
            });
        }
    })
    .catch(error => {
        console.error('Error fetching cart items:', error);
        document.getElementById('cart-list').innerHTML = '<p>Failed to load cart items.</p>';
    });
});
