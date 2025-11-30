package com.FristineInfotechTest.Service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import com.FristineInfotechTest.Bean1.ProjectProposalBean;
import com.FristineInfotechTest.Entity.ProjectProposal;

public interface ProjectProposalService {

    String saveProjectProposal(ProjectProposalBean request);

    ProjectProposal getById(Long id);

    String deleteProjectProposal(Long id);

    String updateProjectProposal(ProjectProposalBean reqBean);

    Page<ProjectProposal> getAll(Pageable pageable);
}
