package com.FristineInfotechTest.Bean1;

import java.time.LocalDate;
import java.util.List;

import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ProjectProposalBean {
    private Long id;
    private String projectName;
    private Long projectManagerId;
    private Double budget;
    private LocalDate submissionDate;
    private List<ProjectTeamMemberBean> teamMembers;
}
