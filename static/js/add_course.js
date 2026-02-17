// Validation function for each step
function validateStep(step) {
    let isValid = true;

    // Get all required inputs in the current step
    const stepContainer = document.getElementById("step" + step);
    const requiredInputs = stepContainer.querySelectorAll("input[required], select[required], textarea[required]");

    requiredInputs.forEach(input => {
        if (input.type === "file") {
            if (!input.files.length) {
                isValid = false;
            }
        } else {
            if (input.value.trim() === "") {
                isValid = false;
            }
        }
    });

    return isValid;
}

// Declare currentStep globally
let currentStep = 1;

document.addEventListener("DOMContentLoaded", function () {
    const nextButtons = document.querySelectorAll(".next");
    const prevButtons = document.querySelectorAll(".prev");
    const totalSteps = document.querySelectorAll(".step").length;

    // Update progress bar
    function updateProgressBar() {
        let progress = (currentStep / totalSteps) * 100;
        document.getElementById("progressBar").style.width = progress + "%";
        document.getElementById("progressBar").innerText = Math.round(progress) + "%";
    }

    // Attach input listeners to enable/disable next button dynamically
    document.querySelectorAll("input, select, textarea").forEach(element => {
        element.addEventListener("input", function () {
            const nextButton = document.querySelector(`#step${currentStep} .next`);
            if (nextButton) {
                nextButton.disabled = !validateStep(currentStep);
            }
        });
    });

    // "Next" button functionality
    nextButtons.forEach(button => {
        button.addEventListener("click", function () {
            if (!this.disabled && validateStep(currentStep)) { // Only proceed if validation passed
                document.getElementById("step" + currentStep).classList.add("d-none");
                currentStep++;
                document.getElementById("step" + currentStep).classList.remove("d-none");
                updateProgressBar();
                const nextButton = document.querySelector(`#step${currentStep} .next`);
                if (nextButton) {
                    nextButton.disabled = !validateStep(currentStep);
                }
            }
        });
    });

    // "Previous" button functionality
    prevButtons.forEach(button => {
        button.addEventListener("click", function () {
            document.getElementById("step" + currentStep).classList.add("d-none");
            currentStep--;
            document.getElementById("step" + currentStep).classList.remove("d-none");
            updateProgressBar();
            const nextButton = document.querySelector(`#step${currentStep} .next`);
            if (nextButton) {
                nextButton.disabled = !validateStep(currentStep);
            }
        });
    });

    // Validate the first step on page load
    const firstNextButton = document.querySelector(`#step${currentStep} .next`);
    if (firstNextButton) {
        firstNextButton.disabled = !validateStep(currentStep);
    }
});

document.getElementById("addModuleBtn").addEventListener("click", function () {
    const moduleContainer = document.getElementById("moduleContainer");

    // Create a new module section
    const newModule = document.createElement("div");
    newModule.classList.add("mb-4");
    newModule.innerHTML = `
        <div class="module-section" style="border: 2px solid #ccc; padding: 10px; border-radius: 5px; position: relative;">
            <button type="button" class="btn btn-danger btn-sm deleteModuleBtn" style="position: absolute; top: 5px; right: 5px;">
                <i class="bi bi-x"></i>
            </button>
            <label class="form-label">Module Name</label>
            <input type="text" class="form-control mb-2 module-name" placeholder="Enter module name" name="moduleName" required>
            <button type="button" class="btn btn-warning addSubModuleBtn">Add Sub-Module</button>
            <div class="subModuleContainer"></div>
        </div>
    `;
    moduleContainer.appendChild(newModule);

    // Attach event listener to delete the module
    newModule.querySelector(".deleteModuleBtn").addEventListener("click", function () {
        moduleContainer.removeChild(newModule);
    });

    // Add functionality to add sub-modules
    newModule.querySelector(".addSubModuleBtn").addEventListener("click", function () {
        const subModuleContainer = newModule.querySelector(".subModuleContainer");
        const subModuleInput = document.createElement("div");
        subModuleInput.classList.add("mb-3");
        subModuleInput.innerHTML = `
            <div class="mt-3" style="border: 1px solid #0f0; padding: 10px; border-radius: 5px; position: relative;">
                <button type="button" class="btn btn-danger btn-sm deleteSubModuleBtn" style="position: absolute; top: 5px; right: 5px;">
                    <i class="bi bi-x"></i>
                </button>
                <input type="text" class="form-control mb-2" placeholder="Enter sub-module name" name="subModuleName" required>
                <label class="form-label">Upload Video</label>
                <input type="file" class="form-control mb-2 subModuleVideo" name="subModuleVideo" accept="video/*">
                <label class="form-label">Upload Thumbnail</label>
                <input type="file" class="form-control mb-2 subModuleThumbnail" name="subModuleThumbnail" accept="image/*">
                <div class="thumbnail-preview mb-3"></div>
                <div class="video-preview mb-3"></div>
            </div>
        `;
        subModuleContainer.appendChild(subModuleInput);

        // Attach event listener to delete the submodule
        subModuleInput.querySelector(".deleteSubModuleBtn").addEventListener("click", function () {
            subModuleContainer.removeChild(subModuleInput);
        });

        // Video preview functionality
        const videoInput = subModuleInput.querySelector(".subModuleVideo");
        videoInput.addEventListener("change", function (event) {
            const videoPreview = subModuleInput.querySelector(".video-preview");
            const videoFile = event.target.files[0];
            const videoURL = URL.createObjectURL(videoFile);
            videoPreview.innerHTML = `<video width="100%" controls><source src="${videoURL}" type="video/mp4">Your browser does not support the video tag.</video>`;
        });

        // Thumbnail preview functionality
        const thumbnailInput = subModuleInput.querySelector(".subModuleThumbnail");
        thumbnailInput.addEventListener("change", function (event) {
            const thumbnailPreview = subModuleInput.querySelector(".thumbnail-preview");
            const thumbnailFile = event.target.files[0];
            const thumbnailURL = URL.createObjectURL(thumbnailFile);
            thumbnailPreview.innerHTML = `<img src="${thumbnailURL}" class="img-fluid" width="100%" alt="Thumbnail Preview">`;
        });
    });
});

document.getElementById("addCourseForm").addEventListener("submit", function (event) {
    event.preventDefault(); // Prevent default form submission

    if (validateStep(currentStep)) {
        const modules = [];
        const moduleElements = document.querySelectorAll("#moduleContainer .module-section");

        moduleElements.forEach((moduleElement, moduleIndex) => {
            const moduleName = moduleElement.querySelector(".module-name").value;
            const subModules = [];
            const subModuleElements = moduleElement.querySelectorAll(".subModuleContainer > div");

            subModuleElements.forEach((subModuleElement, subModuleIndex) => {
                const subModuleName = subModuleElement.querySelector("input[name='subModuleName']").value;
                const videoInput = subModuleElement.querySelector("input[name='subModuleVideo']");
                const thumbnailInput = subModuleElement.querySelector("input[name='subModuleThumbnail']");

                const videoFileName = videoInput.files[0] ? videoInput.files[0].name : null;
                const thumbnailFileName = thumbnailInput.files[0] ? thumbnailInput.files[0].name : null;

                subModules.push({
                    subModuleName: subModuleName,
                    video: videoFileName,
                    thumbnail: thumbnailFileName
                });
            });

            modules.push({
                moduleName: moduleName,
                subModules: subModules
            });
        });

        const courseData = {
            courseName: document.getElementById("courseName").value,
            learningOutcomes: document.getElementById("learningOutcomes").value,
            courseDescription: document.getElementById("courseDescription").value,
            courseTopics: Array.from(document.getElementById("courseTopics").selectedOptions).map(option => option.value),
            keyFeatures: document.getElementById("keyFeatures").value,
            certification: document.getElementById("certification").value,
            prerequisites: document.getElementById("prerequisites").value,
            validityTill: document.getElementById("validityTill").value,
            refundPolicy: document.getElementById("refundPolicy").value,
            price: document.getElementById("price").value,
            discount: document.getElementById("discount").value,
            modules: modules
        };

        const formData = new FormData(this);
        formData.append("courseData", JSON.stringify(courseData));

        fetch("add_course.do", {
            method: "POST",
            body: formData
        })
        .then(response => response.json())
        .then(data => {
            if (data.success) {
                alert("Course added successfully!");
                window.location.reload();
            } else {
                alert("Failed to add course: " + data.message);
            }
        })
        .catch(error => {
            console.error("Error:", error);
            alert("An error occurred while submitting the form.");
        });
    } else {
        alert("Please fill in all required fields before submitting.");
    }
});

document.getElementById("addCourseForm").addEventListener("reset", function () {
    // Reset progress bar and step visibility
    currentStep = 1;
    document.querySelectorAll(".step").forEach(step => step.classList.add("d-none"));
    document.getElementById("step" + currentStep).classList.remove("d-none");
    updateProgressBar();
});