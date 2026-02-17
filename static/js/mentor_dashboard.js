const switchSidebarOption = (optionId = "revenue_container") => {
    // Hide all content containers
    document.querySelectorAll(".container").forEach((container) => {
        container.classList.add("d-none");
    });

    // Show the selected container
    let element = document.getElementById(optionId);
    if (element) {
        element.classList.remove("d-none");
        localStorage.setItem("mentorSelectedSidebarOption", optionId); // Store in localStorage
    } else {
        console.error(`Element with ID '${optionId}' not found.`);
    }
};

// Add event listeners to sidebar buttons
document.querySelectorAll("#sidebar .btn").forEach((button) => {
    button.addEventListener("click", function () {
        // Remove active state from all buttons
        document.querySelectorAll("#sidebar .btn").forEach((btn) => {
            btn.classList.remove("active", "border-1");
        });

        // Add active state to clicked button
        this.classList.add("active", "border-1");

        // Get target container ID from `data-target`
        const targetContainer = this.dataset.target;
        switchSidebarOption(targetContainer);
    });
});

// Load the last selected option from localStorage
document.addEventListener("DOMContentLoaded", () => {
    const savedOption = localStorage.getItem("mentorSelectedSidebarOption") || "revenue_container";
    switchSidebarOption(savedOption);

    // Set the active class on the correct button
    document.querySelectorAll("#sidebar .btn").forEach((button) => {
        if (button.dataset.target === savedOption) {
            button.classList.add("active", "border-1");
        }
    });
});