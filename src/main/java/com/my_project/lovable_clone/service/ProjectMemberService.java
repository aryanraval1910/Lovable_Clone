package com.my_project.lovable_clone.service;

import com.my_project.lovable_clone.dto.member.InviteMemberRequest;
import com.my_project.lovable_clone.dto.member.MemberResponse;
import com.my_project.lovable_clone.dto.member.UpdateMemberRoleRequest;
import org.jspecify.annotations.Nullable;

import java.util.List;

public interface ProjectMemberService {
    List<MemberResponse> getAllProjectMembers(Long projectId, Long userId);

    MemberResponse inviteMember(Long projectId, InviteMemberRequest request, Long userId);


    MemberResponse acceptInvite(Long projectId, Long userId);
    MemberResponse updateMemberRole(Long projectId, Long memberId, UpdateMemberRoleRequest request, Long userId);

    void removeProjectMember(Long projectId, Long memberId, Long userId);
}
