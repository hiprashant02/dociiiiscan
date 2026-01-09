package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ActivityBasedTimeoutPolicyCollectionPage;
import com.microsoft.graph.requests.AppManagementPolicyCollectionPage;
import com.microsoft.graph.requests.AuthenticationStrengthPolicyCollectionPage;
import com.microsoft.graph.requests.ClaimsMappingPolicyCollectionPage;
import com.microsoft.graph.requests.ConditionalAccessPolicyCollectionPage;
import com.microsoft.graph.requests.FeatureRolloutPolicyCollectionPage;
import com.microsoft.graph.requests.HomeRealmDiscoveryPolicyCollectionPage;
import com.microsoft.graph.requests.PermissionGrantPolicyCollectionPage;
import com.microsoft.graph.requests.TokenIssuancePolicyCollectionPage;
import com.microsoft.graph.requests.TokenLifetimePolicyCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleManagementPolicyAssignmentCollectionPage;
import com.microsoft.graph.requests.UnifiedRoleManagementPolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PolicyRoot extends Entity {
    @a
    @c(alternate = {"AuthenticationMethodsPolicy"}, value = "authenticationMethodsPolicy")

    /* renamed from: d  reason: collision with root package name */
    public AuthenticationMethodsPolicy f35839d;
    @a
    @c(alternate = {"AuthenticationStrengthPolicies"}, value = "authenticationStrengthPolicies")

    /* renamed from: e  reason: collision with root package name */
    public AuthenticationStrengthPolicyCollectionPage f35840e;
    @a
    @c(alternate = {"AuthenticationFlowsPolicy"}, value = "authenticationFlowsPolicy")

    /* renamed from: f  reason: collision with root package name */
    public AuthenticationFlowsPolicy f35841f;
    @a
    @c(alternate = {"ActivityBasedTimeoutPolicies"}, value = "activityBasedTimeoutPolicies")

    /* renamed from: g  reason: collision with root package name */
    public ActivityBasedTimeoutPolicyCollectionPage f35842g;
    @a
    @c(alternate = {"AppManagementPolicies"}, value = "appManagementPolicies")

    /* renamed from: h  reason: collision with root package name */
    public AppManagementPolicyCollectionPage f35843h;
    @a
    @c(alternate = {"AuthorizationPolicy"}, value = "authorizationPolicy")

    /* renamed from: i  reason: collision with root package name */
    public AuthorizationPolicy f35844i;
    @a
    @c(alternate = {"ClaimsMappingPolicies"}, value = "claimsMappingPolicies")

    /* renamed from: j  reason: collision with root package name */
    public ClaimsMappingPolicyCollectionPage f35845j;
    @a
    @c(alternate = {"CrossTenantAccessPolicy"}, value = "crossTenantAccessPolicy")

    /* renamed from: k  reason: collision with root package name */
    public CrossTenantAccessPolicy f35846k;
    @a
    @c(alternate = {"DefaultAppManagementPolicy"}, value = "defaultAppManagementPolicy")

    /* renamed from: l  reason: collision with root package name */
    public TenantAppManagementPolicy f35847l;
    @a
    @c(alternate = {"HomeRealmDiscoveryPolicies"}, value = "homeRealmDiscoveryPolicies")

    /* renamed from: m  reason: collision with root package name */
    public HomeRealmDiscoveryPolicyCollectionPage f35848m;
    @a
    @c(alternate = {"PermissionGrantPolicies"}, value = "permissionGrantPolicies")

    /* renamed from: n  reason: collision with root package name */
    public PermissionGrantPolicyCollectionPage f35849n;
    @a
    @c(alternate = {"TokenIssuancePolicies"}, value = "tokenIssuancePolicies")

    /* renamed from: o  reason: collision with root package name */
    public TokenIssuancePolicyCollectionPage f35850o;
    @a
    @c(alternate = {"TokenLifetimePolicies"}, value = "tokenLifetimePolicies")

    /* renamed from: p  reason: collision with root package name */
    public TokenLifetimePolicyCollectionPage f35851p;
    @a
    @c(alternate = {"FeatureRolloutPolicies"}, value = "featureRolloutPolicies")

    /* renamed from: q  reason: collision with root package name */
    public FeatureRolloutPolicyCollectionPage f35852q;
    @a
    @c(alternate = {"AdminConsentRequestPolicy"}, value = "adminConsentRequestPolicy")

    /* renamed from: r  reason: collision with root package name */
    public AdminConsentRequestPolicy f35853r;
    @a
    @c(alternate = {"ConditionalAccessPolicies"}, value = "conditionalAccessPolicies")

    /* renamed from: s  reason: collision with root package name */
    public ConditionalAccessPolicyCollectionPage f35854s;
    @a
    @c(alternate = {"IdentitySecurityDefaultsEnforcementPolicy"}, value = "identitySecurityDefaultsEnforcementPolicy")

    /* renamed from: t  reason: collision with root package name */
    public IdentitySecurityDefaultsEnforcementPolicy f35855t;
    @a
    @c(alternate = {"RoleManagementPolicies"}, value = "roleManagementPolicies")

    /* renamed from: u  reason: collision with root package name */
    public UnifiedRoleManagementPolicyCollectionPage f35856u;
    @a
    @c(alternate = {"RoleManagementPolicyAssignments"}, value = "roleManagementPolicyAssignments")

    /* renamed from: v  reason: collision with root package name */
    public UnifiedRoleManagementPolicyAssignmentCollectionPage f35857v;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("authenticationStrengthPolicies")) {
            this.f35840e = (AuthenticationStrengthPolicyCollectionPage) g0Var.b(kVar.s("authenticationStrengthPolicies"), AuthenticationStrengthPolicyCollectionPage.class);
        }
        if (kVar.v("activityBasedTimeoutPolicies")) {
            this.f35842g = (ActivityBasedTimeoutPolicyCollectionPage) g0Var.b(kVar.s("activityBasedTimeoutPolicies"), ActivityBasedTimeoutPolicyCollectionPage.class);
        }
        if (kVar.v("appManagementPolicies")) {
            this.f35843h = (AppManagementPolicyCollectionPage) g0Var.b(kVar.s("appManagementPolicies"), AppManagementPolicyCollectionPage.class);
        }
        if (kVar.v("claimsMappingPolicies")) {
            this.f35845j = (ClaimsMappingPolicyCollectionPage) g0Var.b(kVar.s("claimsMappingPolicies"), ClaimsMappingPolicyCollectionPage.class);
        }
        if (kVar.v("homeRealmDiscoveryPolicies")) {
            this.f35848m = (HomeRealmDiscoveryPolicyCollectionPage) g0Var.b(kVar.s("homeRealmDiscoveryPolicies"), HomeRealmDiscoveryPolicyCollectionPage.class);
        }
        if (kVar.v("permissionGrantPolicies")) {
            this.f35849n = (PermissionGrantPolicyCollectionPage) g0Var.b(kVar.s("permissionGrantPolicies"), PermissionGrantPolicyCollectionPage.class);
        }
        if (kVar.v("tokenIssuancePolicies")) {
            this.f35850o = (TokenIssuancePolicyCollectionPage) g0Var.b(kVar.s("tokenIssuancePolicies"), TokenIssuancePolicyCollectionPage.class);
        }
        if (kVar.v("tokenLifetimePolicies")) {
            this.f35851p = (TokenLifetimePolicyCollectionPage) g0Var.b(kVar.s("tokenLifetimePolicies"), TokenLifetimePolicyCollectionPage.class);
        }
        if (kVar.v("featureRolloutPolicies")) {
            this.f35852q = (FeatureRolloutPolicyCollectionPage) g0Var.b(kVar.s("featureRolloutPolicies"), FeatureRolloutPolicyCollectionPage.class);
        }
        if (kVar.v("conditionalAccessPolicies")) {
            this.f35854s = (ConditionalAccessPolicyCollectionPage) g0Var.b(kVar.s("conditionalAccessPolicies"), ConditionalAccessPolicyCollectionPage.class);
        }
        if (kVar.v("roleManagementPolicies")) {
            this.f35856u = (UnifiedRoleManagementPolicyCollectionPage) g0Var.b(kVar.s("roleManagementPolicies"), UnifiedRoleManagementPolicyCollectionPage.class);
        }
        if (kVar.v("roleManagementPolicyAssignments")) {
            this.f35857v = (UnifiedRoleManagementPolicyAssignmentCollectionPage) g0Var.b(kVar.s("roleManagementPolicyAssignments"), UnifiedRoleManagementPolicyAssignmentCollectionPage.class);
        }
    }
}
