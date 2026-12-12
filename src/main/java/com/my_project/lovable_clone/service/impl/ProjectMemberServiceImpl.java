package com.my_project.lovable_clone.service.impl;

import com.my_project.lovable_clone.dto.member.InviteMemberRequest;
import com.my_project.lovable_clone.dto.member.MemberResponse;
import com.my_project.lovable_clone.dto.member.UpdateMemberRoleRequest;
import com.my_project.lovable_clone.entity.Project;
import com.my_project.lovable_clone.entity.ProjectMember;
import com.my_project.lovable_clone.entity.ProjectMemberId;
import com.my_project.lovable_clone.entity.User;
import com.my_project.lovable_clone.mapper.ProjectMemberMapper;
import com.my_project.lovable_clone.repository.ProjectMemberRepository;
import com.my_project.lovable_clone.repository.ProjectRepository;
import com.my_project.lovable_clone.repository.UserRepository;
import com.my_project.lovable_clone.service.ProjectMemberService;
import com.my_project.lovable_clone.service.ProjectService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@FieldDefaults(makeFinal = true, level = AccessLevel.PRIVATE)
public class ProjectMemberServiceImpl implements ProjectMemberService {

    ProjectMemberRepository projectMemberRepository;
    ProjectRepository projectRepository;
    ProjectMemberMapper projectMemberMapper;
    UserRepository userRepository;

    @Override
    public List<MemberResponse> getAllProjectMembers(Long projectId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);
        List<MemberResponse> memberResponseList = new ArrayList<>();
        memberResponseList.add(projectMemberMapper.toProjectMemberResponseFromUser(project.getOwner()));
        List<ProjectMember> projectMembers = projectMemberRepository.findByIdProjectId(projectId);
        memberResponseList.addAll(
                projectMembers.stream()
                        .map(projectMemberMapper::toProjectMemberResponseFromMember)
                        .toList()
        );

        return memberResponseList;
    }

    @Override
    public MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId) {

        var project = getAccessibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Not Allowed to invite members");
        }

        User invitee = userRepository.findByEmail(request.email()).orElseThrow();
        if(invitee.getId().equals(userId)) {
            throw new RuntimeException("Cannot invite yourself");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, invitee.getId());

        if(projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("Cannot invite once again");
        }
        ProjectMember projectMember = ProjectMember.builder()
                .id(projectMemberId)
                .project(project)
                .user(invitee)
                .projectRole(request.role())
                .invitedAt(Instant.now())
                .build();

        projectMember = projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public MemberResponse acceptInvite(Long projectId, Long userId) {
        // check if user has invite request for the given project Id
        ProjectMemberId memberId = new ProjectMemberId(projectId, userId);
        if(!projectMemberRepository.existsById(memberId)) {
            throw new RuntimeException("No Invite request for the given project found");
        }

        ProjectMember projectMember = projectMemberRepository.findById(memberId).orElseThrow();

        if(projectMember.getAcceptedAt() != null) {
            throw new RuntimeException("You're already member of the project");
        }

        projectMember.setAcceptedAt(Instant.now());
        projectMember = projectMemberRepository.save(projectMember);

        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);

    }

    @Override
    public MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId) {

        Project project = getAccessibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Not Allowed to update member roles");
        }
        if(!userRepository.existsById(memberId)) {
            throw new RuntimeException("No User Found with Id: "+ memberId);
        }
        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("User is not the member of the project");
        }

        ProjectMember projectMember = projectMemberRepository.findById(projectMemberId).orElseThrow();

        if(projectMember.getProjectRole().equals(request.role())) {
            throw new RuntimeException("Same role update isn't allowed");
        }

        projectMember.setProjectRole(request.role());
        projectMember = projectMemberRepository.save(projectMember);
        return projectMemberMapper.toProjectMemberResponseFromMember(projectMember);
    }

    @Override
    public void removeProjectMember(Long projectId, Long memberId, Long userId) {
        Project project = getAccessibleProjectById(projectId, userId);

        if(!project.getOwner().getId().equals(userId)) {
            throw new RuntimeException("Not Allowed to remove member");
        }

        ProjectMemberId projectMemberId = new ProjectMemberId(projectId, memberId);
        if(!projectMemberRepository.existsById(projectMemberId)) {
            throw new RuntimeException("Member not found in the project");
        }
        projectMemberRepository.deleteById(projectMemberId);
    }

    /// INTERNAL FUNCTION
    public Project getAccessibleProjectById(Long projectId, Long userId) {
        return projectRepository.findAccessibleProjectById(projectId, userId).orElseThrow();
    }
}
