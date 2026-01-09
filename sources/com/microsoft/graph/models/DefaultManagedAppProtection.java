package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ManagedMobileAppCollectionPage;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DefaultManagedAppProtection extends ManagedAppProtection {
    @a
    @c(alternate = {"AppDataEncryptionType"}, value = "appDataEncryptionType")
    public ManagedAppDataEncryptionType J;
    @a
    @c(alternate = {"CustomSettings"}, value = "customSettings")
    public java.util.List<KeyValuePair> K;
    @a
    @c(alternate = {"DeployedAppCount"}, value = "deployedAppCount")
    public Integer L;
    @a
    @c(alternate = {"DisableAppEncryptionIfDeviceEncryptionIsEnabled"}, value = "disableAppEncryptionIfDeviceEncryptionIsEnabled")
    public Boolean M;
    @a
    @c(alternate = {"EncryptAppData"}, value = "encryptAppData")
    public Boolean N;
    @a
    @c(alternate = {"FaceIdBlocked"}, value = "faceIdBlocked")
    public Boolean O;
    @a
    @c(alternate = {"MinimumRequiredPatchVersion"}, value = "minimumRequiredPatchVersion")
    public String P;
    @a
    @c(alternate = {"MinimumRequiredSdkVersion"}, value = "minimumRequiredSdkVersion")
    public String Q;
    @a
    @c(alternate = {"MinimumWarningPatchVersion"}, value = "minimumWarningPatchVersion")
    public String R;
    @a
    @c(alternate = {"ScreenCaptureBlocked"}, value = "screenCaptureBlocked")
    public Boolean S;
    @a
    @c(alternate = {"Apps"}, value = "apps")
    public ManagedMobileAppCollectionPage T;
    @a
    @c(alternate = {"DeploymentSummary"}, value = "deploymentSummary")
    public ManagedAppPolicyDeploymentSummary U;

    @Override // com.microsoft.graph.models.ManagedAppProtection, com.microsoft.graph.models.ManagedAppPolicy, com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("apps")) {
            this.T = (ManagedMobileAppCollectionPage) g0Var.b(kVar.s("apps"), ManagedMobileAppCollectionPage.class);
        }
    }
}
