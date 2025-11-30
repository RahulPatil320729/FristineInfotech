package com.FristineInfotechTest.ServiceImpl;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import com.FristineInfotechTest.Bean1.ProjectProposalBean;
import com.FristineInfotechTest.Bean1.ProjectTeamMemberBean;
import com.FristineInfotechTest.Entity.Employee;
import com.FristineInfotechTest.Entity.ProjectProposal;
import com.FristineInfotechTest.Entity.ProjectTeamMember;
import com.FristineInfotechTest.Repository.EmployeeRepo;
import com.FristineInfotechTest.Repository.ProjectProposalRepo;
import com.FristineInfotechTest.Service.ProjectProposalService;

import jakarta.persistence.EntityNotFoundException;

@Service
public class ProjectProposalServiceImpl implements ProjectProposalService {

    @Autowired
    private ProjectProposalRepo projectProposalRepo;

    @Autowired
    private EmployeeRepo employeeRepo;

    @Override
    public String saveProjectProposal(ProjectProposalBean request) {
        ProjectProposal proposal = new ProjectProposal();
        proposal.setProjectName(request.getProjectName());
        proposal.setBudget(request.getBudget());
        proposal.setSubmissionDate(request.getSubmissionDate());

        if (request.getProjectManagerId() != null) {
            Employee manager = employeeRepo.findById(request.getProjectManagerId())
                    .orElseThrow(() -> new EntityNotFoundException("Project Manager not found"));
            proposal.setProjectManager(manager);
        }

        // Team Members
        List<ProjectTeamMember> members = new ArrayList<>();
        if (request.getTeamMembers() != null) {
            for (ProjectTeamMemberBean memberBean : request.getTeamMembers()) {
                Employee emp = employeeRepo.findById(memberBean.getEmployeeId())
                        .orElseThrow(() -> new EntityNotFoundException("Employee not found for Team Member"));
                ProjectTeamMember member = new ProjectTeamMember();
                member.setEmployee(emp);
                member.setRole(memberBean.getRole());
                member.setProject(proposal);
                members.add(member);
            }
        }
        proposal.setTeamMembers(members);

        projectProposalRepo.save(proposal);
        return "Project Proposal saved successfully";
    }

    @Override
    public ProjectProposal getById(Long id) {
        return projectProposalRepo.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Project Proposal not found with id: " + id));
    }

    @Override
    public String deleteProjectProposal(Long id) {
        projectProposalRepo.deleteById(id);
        return "Project Proposal deleted successfully";
    }

    @Override
    public String updateProjectProposal(ProjectProposalBean reqBean) {
        Optional<ProjectProposal> proposalOpt = projectProposalRepo.findById(reqBean.getId());
        if (proposalOpt.isPresent()) {
            ProjectProposal existing = proposalOpt.get();
            existing.setProjectName(reqBean.getProjectName());
            existing.setBudget(reqBean.getBudget());
            existing.setSubmissionDate(reqBean.getSubmissionDate());

            if (reqBean.getProjectManagerId() != null) {
                Employee manager = employeeRepo.findById(reqBean.getProjectManagerId())
                        .orElseThrow(() -> new EntityNotFoundException("Project Manager not found"));
                existing.setProjectManager(manager);
            }

            // Reset and update Team Members
            List<ProjectTeamMember> members = new ArrayList<>();
            if (reqBean.getTeamMembers() != null) {
                for (ProjectTeamMemberBean memberBean : reqBean.getTeamMembers()) {
                    Employee emp = employeeRepo.findById(memberBean.getEmployeeId())
                            .orElseThrow(() -> new EntityNotFoundException("Employee not found for Team Member"));
                    ProjectTeamMember member = new ProjectTeamMember();
                    member.setEmployee(emp);
                    member.setRole(memberBean.getRole());
                    member.setProject(existing);
                    members.add(member);
                }
            }
            existing.getTeamMembers().clear();
            existing.getTeamMembers().addAll(members);

            projectProposalRepo.save(existing);
            return "Project Proposal updated successfully";
        } else {
            return "Project Proposal not found";
        }
    }

    @Override
    public Page<ProjectProposal> getAll(Pageable pageable) {
        return projectProposalRepo.findAll(pageable);
    }
}
