package com.FristineInfotechTest.Controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import com.FristineInfotechTest.Bean1.ProjectProposalBean;
import com.FristineInfotechTest.Entity.ProjectProposal;
import com.FristineInfotechTest.Service.ProjectProposalService;

@RestController
@RequestMapping("/api")
public class ProjectProposalController {

    @Autowired
    private ProjectProposalService projectProposalService;

    @PostMapping("/proposals")
    public String saveProjectProposal(@RequestBody ProjectProposalBean request) {
        return projectProposalService.saveProjectProposal(request);
    }

    @GetMapping("/proposals/{id}")
    public ProjectProposal getById(@PathVariable Long id) {
        return projectProposalService.getById(id);
    }

    @DeleteMapping("/proposals/{id}")
    public String deleteProjectProposal(@PathVariable Long id) {
        return projectProposalService.deleteProjectProposal(id);
    }

    @PutMapping("/proposals/{id}")
    public String updateProjectProposal(@PathVariable Long id, @RequestBody ProjectProposalBean reqBean) {
        reqBean.setId(id);
        return projectProposalService.updateProjectProposal(reqBean);
    }

    @GetMapping("/proposals")
    public ResponseEntity<Page<ProjectProposal>> getProjectProposals(@RequestParam(defaultValue = "0") int page) {
        PageRequest request = PageRequest.of(page, 10);
        return ResponseEntity.ok(projectProposalService.getAll(request));
    }
}
