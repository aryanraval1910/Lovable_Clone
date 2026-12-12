package com.my_project.lovable_clone.dto.subscription;

public record UsageTodayResponse(
        // The total number of AI tokens the user has already consumed today
        Integer tokensUsed,

        // The maximum number of AI tokens the user is allowed to consume per day under their active subscription Plan
        Integer tokensLimit,

        // The number of live app preview instances/containers the user currently has running at this moment
        Integer previewRunning,

        // The maximum number of concurrent running previews permitted by the user's current subscription Plan
        Integer previewLimit
) {
}
