package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.identitygovernance.models.LifecycleWorkflowsContainer;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentityGovernance implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33967a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33968b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"LifecycleWorkflows"}, value = "lifecycleWorkflows")

    /* renamed from: c  reason: collision with root package name */
    public LifecycleWorkflowsContainer f33969c;
    @a
    @c(alternate = {"AccessReviews"}, value = "accessReviews")

    /* renamed from: d  reason: collision with root package name */
    public AccessReviewSet f33970d;
    @a
    @c(alternate = {"AppConsent"}, value = "appConsent")

    /* renamed from: e  reason: collision with root package name */
    public AppConsentApprovalRoute f33971e;
    @a
    @c(alternate = {"TermsOfUse"}, value = "termsOfUse")

    /* renamed from: f  reason: collision with root package name */
    public TermsOfUseContainer f33972f;
    @a
    @c(alternate = {"EntitlementManagement"}, value = "entitlementManagement")

    /* renamed from: g  reason: collision with root package name */
    public EntitlementManagement f33973g;
    @a
    @c(alternate = {"PrivilegedAccess"}, value = "privilegedAccess")

    /* renamed from: h  reason: collision with root package name */
    public PrivilegedAccessRoot f33974h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33968b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
