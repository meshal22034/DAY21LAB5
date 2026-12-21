package org.example.lab5.Controller;

import org.example.lab5.Api.ApiResponse;
import org.example.lab5.Modle.Project;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;

@RestController
@RequestMapping("/api/v1/project")
public class ProjectController {
    ArrayList<Project> projects = new ArrayList<>();

    @PostMapping("/add")
    public ApiResponse add(@RequestBody Project project) {
        projects.add(project);
        return new ApiResponse("Project added successfully");
    }

    @GetMapping("/get")
    public ArrayList<Project> getProjects() {
        return projects;
    }

    @PutMapping("/update/{index}")
    public ApiResponse update(@PathVariable int index, @RequestBody Project project) {
        projects.set(index, project);
        return new ApiResponse("Project updated successfully");
    }

    @DeleteMapping("/delete/{index}")
    public ApiResponse delete(@PathVariable int index) {
        projects.remove(index);
        return new ApiResponse("Project deleted successfully");
    }

    @PutMapping("/put/status/{index}")
    public ApiResponse status(@PathVariable int index, @RequestBody boolean status) {
        Project p = projects.get(index);
        p.setStatus(status);
        return new ApiResponse("status updated successfully");
    }

    @GetMapping("/search/{title}")
    public Project getProjectByTitle(@PathVariable String title) {
        for (Project p : projects) {
            if (p.getTitle().equalsIgnoreCase(title)) {
                return p;
            }
        }
        return null;
    }

    @GetMapping("/company/{namecompany}")
    public ArrayList<Project> getProjectBynameCompany(@PathVariable String namecompany) {
        ArrayList<Project> companyProjects = new ArrayList<>();
        for (Project p : projects) {
            if (p.getCompanyName().equalsIgnoreCase(namecompany)) {
                companyProjects.add(p);
            }
        }
        return companyProjects;
    }


}
