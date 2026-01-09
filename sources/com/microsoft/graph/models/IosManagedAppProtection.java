package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ManagedMobileAppCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IosManagedAppProtection extends TargetedManagedAppProtection {
    @a
    @c(alternate = {"AppDataEncryptionType"}, value = "appDataEncryptionType")
    public ManagedAppDataEncryptionType L;
    @a
    @c(alternate = {"CustomBrowserProtocol"}, value = "customBrowserProtocol")
    public String M;
    @a
    @c(alternate = {"DeployedAppCount"}, value = "deployedAppCount")
    public Integer N;
    @a
    @c(alternate = {"FaceIdBlocked"}, value = "faceIdBlocked")
    public Boolean O;
    @a
    @c(alternate = {"MinimumRequiredSdkVersion"}, value = "minimumRequiredSdkVersion")
    public String P;
    @a
    @c(alternate = {"Apps"}, value = "apps")
    public ManagedMobileAppCollectionPage Q;
    @a
    @c(alternate = {"DeploymentSummary"}, value = "deploymentSummary")
    public ManagedAppPolicyDeploymentSummary R;

    @Override // com.microsoft.graph.models.TargetedManagedAppProtection, com.microsoft.graph.models.ManagedAppProtection, com.microsoft.graph.models.ManagedAppPolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("apps")) {
            this.Q = (ManagedMobileAppCollectionPage) g0Var.b(kVar.s("apps"), ManagedMobileAppCollectionPage.class);
        }
    }
}
