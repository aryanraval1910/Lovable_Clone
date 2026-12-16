package com.my_project.lovable_clone.controller;


import com.my_project.lovable_clone.dto.member.InviteMemberRequest;
import com.my_project.lovable_clone.dto.member.MemberResponse;
import com.my_project.lovable_clone.dto.member.UpdateMemberRoleRequest;
import com.my_project.lovable_clone.service.ProjectMemberService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/projects/{projectId}/members")
public class ProjectMemberController {

    private final ProjectMemberService projectMemberService;

    @GetMapping
    public ResponseEntity<List<MemberResponse>> getAllProjectMembers(
            @PathVariable Long projectId
    ) {

        return ResponseEntity.ok(projectMemberService.getAllProjectMembers(projectId));
    }

    @PostMapping
    public ResponseEntity<MemberResponse> inviteMember(
            @PathVariable Long projectId,
            @RequestBody @Valid InviteMemberRequest request
    ) {

        return ResponseEntity.status(HttpStatus.CREATED).body(
            projectMemberService.inviteMember(projectId, request));

    }

    @PostMapping("/accept")
    public ResponseEntity<MemberResponse> acceptInviteRequest(
            @PathVariable Long projectId
    ) {

        return ResponseEntity.ok(projectMemberService.acceptInvite(projectId));
    }

    @PatchMapping("/{memberId}")
    public ResponseEntity<MemberResponse> updateMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long memberId,
            @RequestBody @Valid UpdateMemberRoleRequest request
            ) {


        return ResponseEntity.ok(projectMemberService.updateMemberRole(projectId, memberId, request));
    }

    // To removeProjectMember
    @DeleteMapping("/{memberId}")
    public ResponseEntity<Void> removeMemberRole(
            @PathVariable Long projectId,
            @PathVariable Long memberId
    ) {

        projectMemberService.removeProjectMember(projectId, memberId);
        return ResponseEntity.noContent().build();
    }
}