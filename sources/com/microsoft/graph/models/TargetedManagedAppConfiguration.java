package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ManagedMobileAppCollectionPage;
import com.microsoft.graph.requests.TargetedManagedAppPolicyAssignmentCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TargetedManagedAppConfiguration extends ManagedAppConfiguration {
    @a
    @c(alternate = {"DeployedAppCount"}, value = "deployedAppCount")

    /* renamed from: j  reason: collision with root package name */
    public Integer f37506j;
    @a
    @c(alternate = {"IsAssigned"}, value = "isAssigned")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f37507k;
    @a
    @c(alternate = {"Apps"}, value = "apps")

    /* renamed from: l  reason: collision with root package name */
    public ManagedMobileAppCollectionPage f37508l;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: m  reason: collision with root package name */
    public TargetedManagedAppPolicyAssignmentCollectionPage f37509m;
    @a
    @c(alternate = {"DeploymentSummary"}, value = "deploymentSummary")

    /* renamed from: n  reason: collision with root package name */
    public ManagedAppPolicyDeploymentSummary f37510n;

    @Override // com.microsoft.graph.models.ManagedAppConfiguration, com.microsoft.graph.models.ManagedAppPolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("apps")) {
            this.f37508l = (ManagedMobileAppCollectionPage) g0Var.b(kVar.s("apps"), ManagedMobileAppCollectionPage.class);
        }
        if (kVar.v("assignments")) {
            this.f37509m = (TargetedManagedAppPolicyAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), TargetedManagedAppPolicyAssignmentCollectionPage.class);
        }
    }
}
