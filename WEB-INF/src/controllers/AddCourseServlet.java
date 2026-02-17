package controllers;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.fileupload.FileItem;
import org.apache.commons.fileupload.disk.DiskFileItemFactory;
import org.apache.commons.fileupload.servlet.ServletFileUpload;

import com.google.gson.Gson;
import com.google.gson.JsonArray;
import com.google.gson.JsonObject;

import models.Course;
import models.CourseTopic;
import models.SubTopic;
import models.Trainer;
import models.User;

@WebServlet("/add_course.do")
public class AddCourseServlet extends HttpServlet {
    public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        Trainer trainer = (Trainer) session.getAttribute("trainer");

        if (user == null || user.getUserType().getUserTypeId() != 2 || trainer == null) {
            response.sendRedirect("login.do");
            return;
        }
        request.getRequestDispatcher("WEB-INF/views/jsp/add_course.jsp").forward(request, response);
    }

    public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        User user = (User) request.getSession().getAttribute("user");
        Trainer trainer = (Trainer) request.getSession().getAttribute("trainer");

        if (user == null || user.getUserType().getUserTypeId() != 2 || trainer == null) {
            response.sendRedirect("login.jsp");
            return;
        }

        if (ServletFileUpload.isMultipartContent(request)) {
            try {
                ServletFileUpload upload = new ServletFileUpload(new DiskFileItemFactory());
                List<FileItem> items = upload.parseRequest(request);
                String uploadPath = getServletContext().getRealPath("/WEB-INF/uploads/courses");
                File uploadDir = new File(uploadPath);
                if (!uploadDir.exists()) {
                    uploadDir.mkdir();
                }

                String courseName = "", learningOutcomes = "", courseDescription = "", courseTopics = "",
                        keyFeatures = "", certification = "", prerequisites = "", refundPolicy = "", validityTill = "";
                Integer price = 0, discount = 0;
                String courseImage = null;
                FileItem courseImageItem = null;
                List<FileItem> videoItems = new ArrayList<>();
                List<FileItem> thumbnailItems = new ArrayList<>();
                String courseDataJson = null;

                for (FileItem item : items) {
                    if (item.isFormField()) {
                        switch (item.getFieldName()) {
                            case "courseName":
                                courseName = item.getString();
                                break;
                            case "learningOutcomes":
                                learningOutcomes = item.getString();
                                break;
                            case "courseDescription":
                                courseDescription = item.getString();
                                break;
                            case "courseTopics":
                                courseTopics = item.getString();
                                break;
                            case "keyFeatures":
                                keyFeatures = item.getString();
                                break;
                            case "certification":
                                certification = item.getString();
                                break;
                            case "prerequisites":
                                prerequisites = item.getString();
                                break;
                            case "validityTill":
                                validityTill = item.getString();
                                break;
                            case "refundPolicy":
                                refundPolicy = item.getString();
                                break;
                            case "price":
                                price = Integer.parseInt(item.getString());
                                break;
                            case "discount":
                                discount = Integer.parseInt(item.getString());
                                break;
                            case "courseData":
                                courseDataJson = item.getString(); // JSON string containing modules and sub-modules
                                break;
                        }
                    } else {
                        String fileName = item.getName();
                        if (!fileName.isEmpty()) {
                            String fileExtension = fileName.substring(fileName.lastIndexOf('.') + 1).toLowerCase();
                            if (fileExtension.matches("jpg|jpeg|png|gif")) {
                                courseImage = fileName;
                                courseImageItem = item;
                            } else if (fileExtension.matches("mp4|avi|mov|wmv|flv|mkv")) {
                                videoItems.add(item);
                            } else if (fileExtension.matches("jpg|jpeg|png")) {
                                thumbnailItems.add(item);
                            }
                        }
                    }
                }

                Course course = new Course(courseName, courseImage, learningOutcomes, courseDescription, courseTopics,
                        keyFeatures, certification, prerequisites, validityTill, refundPolicy, price, discount, trainer);
                int courseId = course.saveCourse();

                if (courseId > 0) {
                    File courseFolder = new File(uploadPath, "course_" + courseId);
                    if (!courseFolder.exists()) {
                        courseFolder.mkdir();
                    }

                    // Create a folder for the course image
                    File courseImageFolder = new File(courseFolder, "courseImage");
                    if (!courseImageFolder.exists()) {
                        courseImageFolder.mkdir();
                    }

                    // Save course image
                    if (courseImageItem != null) {
                        File imageFile = new File(courseImageFolder, courseImage);
                        courseImageItem.write(imageFile);
                    }

                    // Parse the JSON object for modules and sub-modules using Gson
                    if (courseDataJson != null) {
                        Gson gson = new Gson();
                        JsonObject courseData = gson.fromJson(courseDataJson, JsonObject.class);
                        JsonArray modules = courseData.getAsJsonArray("modules");

                        for (int i = 0; i < modules.size(); i++) {
                            JsonObject module = modules.get(i).getAsJsonObject();
                            String moduleName = module.get("moduleName").getAsString();

                            // Create a folder for the module
                            String moduleFolderName = "module_" + i + "_" + moduleName.replaceAll("\\s+", "_");
                            File moduleFolder = new File(courseFolder, moduleFolderName);
                            if (!moduleFolder.exists()) {
                                moduleFolder.mkdir();
                            }

                            CourseTopic courseTopic = new CourseTopic(moduleName, course);
                            int topicId = courseTopic.saveCourseTopic();

                            if (topicId > 0) {
                                JsonArray subModules = module.getAsJsonArray("subModules");
                                for (int j = 0; j < subModules.size(); j++) {
                                    JsonObject subModule = subModules.get(j).getAsJsonObject();
                                    String subModuleName = subModule.get("subModuleName").getAsString();
                                    String videoFileName = subModule.has("video") ? subModule.get("video").getAsString() : null;
                                    String thumbnailFileName = subModule.has("thumbnail") ? subModule.get("thumbnail").getAsString() : null;

                                    // Create a folder for the sub-module
                                    String subModuleFolderName = "submodule_" + j + "_" + subModuleName.replaceAll("\\s+", "_");
                                    File subModuleFolder = new File(moduleFolder, subModuleFolderName);
                                    if (!subModuleFolder.exists()) {
                                        subModuleFolder.mkdir();
                                    }

                                    // Create folders for videos and images
                                    File subModuleVideoFolder = new File(subModuleFolder, "videos");
                                    if (!subModuleVideoFolder.exists()) {
                                        subModuleVideoFolder.mkdir();
                                    }

                                    File subModuleImageFolder = new File(subModuleFolder, "images");
                                    if (!subModuleImageFolder.exists()) {
                                        subModuleImageFolder.mkdir();
                                    }

                                    // Save video file
                                    if (videoFileName != null) {
                                        for (FileItem videoItem : videoItems) {
                                            if (videoItem.getName().equals(videoFileName)) {
                                                File videoFile = new File(subModuleVideoFolder, videoFileName);
                                                videoItem.write(videoFile);

                                                // Save the video path in the database
                                                String videoPath = moduleFolderName + "/" + subModuleFolderName + "/videos/" + videoFileName;
                                                SubTopic subTopic = new SubTopic(subModuleName, videoPath, courseTopic);
                                                int subTopicId = subTopic.saveSubTopic();
                                                if (subTopicId <= 0) {
                                                    System.err.println("Failed to save sub-topic: " + subModuleName);
                                                }
                                                break;
                                            }
                                        }
                                    }

                                    // Save thumbnail file
                                    if (thumbnailFileName != null) {
                                        for (FileItem thumbnailItem : thumbnailItems) {
                                            if (thumbnailItem.getName().equals(thumbnailFileName)) {
                                                File thumbnailFile = new File(subModuleImageFolder, thumbnailFileName);
                                                thumbnailItem.write(thumbnailFile);

                                                // Save the thumbnail path in the database
                                                String thumbnailPath = moduleFolderName + "/" + subModuleFolderName + "/images/" + thumbnailFileName;
                                                SubTopic subTopic = new SubTopic(subModuleName, thumbnailPath, courseTopic);
                                                int subTopicId = subTopic.saveSubTopic();
                                                if (subTopicId <= 0) {
                                                    System.err.println("Failed to save sub-topic: " + subModuleName);
                                                }
                                                break;
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }

                    response.setContentType("application/json");
                    response.getWriter().write("{\"success\": true, \"message\": \"Course added successfully!\"}");
                } else {
                    request.setAttribute("error", "Failed to add course.");
                    request.getRequestDispatcher("WEB-INF/views/jsp/add_course.jsp").forward(request, response);
                }
            } catch (Exception e) {
                e.printStackTrace();
                request.setAttribute("error", "An error occurred while processing the form.");
                request.getRequestDispatcher("WEB-INF/views/jsp/add_course.jsp").forward(request, response);
            }
        }
    }
}
