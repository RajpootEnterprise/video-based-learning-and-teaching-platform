// Add event listener to handle button clicks
document.addEventListener('DOMContentLoaded', function () {
    const buttons = document.querySelectorAll('.view-details-btn');
    buttons.forEach(button => {
        button.addEventListener('click', function () {
            const courseId = this.getAttribute('data-id');

            // Create a form dynamically to send a POST request
            const form = document.createElement('form');
            form.method = 'POST';
            form.action = 'course_details.do';

            // Add courseId as a hidden input
            const input = document.createElement('input');
            input.type = 'hidden';
            input.name = 'courseId';
            input.value = courseId;
            form.appendChild(input);

            // Append the form to the body and submit it
            document.body.appendChild(form);
            form.submit();
        });
    });
});








// // Function to handle fetch requests
// function sendRequest(url, method, courseId) {
//     const options = {
//         method: method,
//         headers: { 'Content-Type': 'application/json' },
//     };

//     if (method !== 'GET') {
//         options.body = JSON.stringify({ courseId: courseId });
//     } else {
//         url += `?courseId=${courseId}`;
//     }

//     return fetch(url, options).then(response => response.json());
// }

// // Function to handle redirection based on URL
// function handleRedirection(url, courseId) {
//     const pageMap = {
//         'course_edit.do': 'course_edit_page.do',
//         'course_chart.do': 'course_chart_page.do',
//         'course_download.do': 'course_download_page.do',
//         'course_copy.do': 'course_copy_page.do',
//     };

//     if (pageMap[url]) {
//         const form = document.createElement('form');
//         form.method = 'POST';
//         form.action = pageMap[url];

//         const input = document.createElement('input');
//         input.type = 'hidden';
//         input.name = 'course_id';
//         input.value = courseId;

//         form.appendChild(input);
//         document.body.appendChild(form);
//         form.submit();
//     } else if (url === 'course_delete.do') {
//         window.location.reload();
//     }
// }

// // Main function to handle course table actions
// function handleCourseTableClick(url, courseId) {
//     const method = url === 'course_delete.do' ? 'DELETE' : 'POST';

//     sendRequest(url, method, courseId)
//         .then(data => {
//             if (data.success) {
//                 console.log("Course action successful:", data.message);
//                 handleRedirection(url, courseId);
//             }
//         })
//         .catch(error => console.error(error));
// }

// // Event listener for click events inside the course table
// document.getElementById("course_table").addEventListener('click', function (event) {
//     if (event.target.tagName === 'I') {
//         const action = event.target.getAttribute('data-action');
//         const courseId = event.target.closest('tr').getAttribute('data-course-id');

//         if (!courseId) {
//             console.error("No course ID found!");
//             return;
//         }

//         const actionMap = {
//             'edit': 'course_edit.do',
//             'chart': 'course_chart.do',
//             'download': 'course_download.do',
//             'copy': 'course_copy.do',
//             'delete': 'course_delete.do',
//         };

//         if (actionMap[action]) {
//             if (action === 'delete') {
//                 confirm("Are you sure you want to delete this course?") &&
//                     handleCourseTableClick(actionMap[action], courseId);
//             } else {
//                 handleCourseTableClick(actionMap[action], courseId);
//             }
//         } else {
//             console.log("No action matched.");
//         }
//     }
// });