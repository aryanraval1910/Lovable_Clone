package com.my_project.lovable_clone.service;

import com.my_project.lovable_clone.dto.subscription.CheckoutRequest;
import com.my_project.lovable_clone.dto.subscription.CheckoutResponse;
import com.my_project.lovable_clone.dto.subscription.PortalResponse;
import com.my_project.lovable_clone.dto.subscription.SubscriptionResponse;
import org.jspecify.annotations.Nullable;

public interface SubscriptionService {
    SubscriptionResponse getCurrentSubscription(Long userId);
    CheckoutResponse createCheckoutSessionurl(CheckoutRequest request, Long userId);
    PortalResponse openCustomerPortal(Long userId);
}
