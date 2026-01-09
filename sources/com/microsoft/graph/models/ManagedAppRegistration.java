package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.ManagedAppOperationCollectionPage;
import com.microsoft.graph.requests.ManagedAppPolicyCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAppRegistration extends Entity {
    @a
    @c(alternate = {"AppIdentifier"}, value = "appIdentifier")

    /* renamed from: d  reason: collision with root package name */
    public MobileAppIdentifier f34741d;
    @a
    @c(alternate = {"ApplicationVersion"}, value = "applicationVersion")

    /* renamed from: e  reason: collision with root package name */
    public String f34742e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f34743f;
    @a
    @c(alternate = {"DeviceName"}, value = "deviceName")

    /* renamed from: g  reason: collision with root package name */
    public String f34744g;
    @a
    @c(alternate = {"DeviceTag"}, value = "deviceTag")

    /* renamed from: h  reason: collision with root package name */
    public String f34745h;
    @a
    @c(alternate = {"DeviceType"}, value = "deviceType")

    /* renamed from: i  reason: collision with root package name */
    public String f34746i;
    @a
    @c(alternate = {"FlaggedReasons"}, value = "flaggedReasons")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<ManagedAppFlaggedReason> f34747j;
    @a
    @c(alternate = {"LastSyncDateTime"}, value = "lastSyncDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f34748k;
    @a
    @c(alternate = {"ManagementSdkVersion"}, value = "managementSdkVersion")

    /* renamed from: l  reason: collision with root package name */
    public String f34749l;
    @a
    @c(alternate = {"PlatformVersion"}, value = "platformVersion")

    /* renamed from: m  reason: collision with root package name */
    public String f34750m;
    @a
    @c(alternate = {"UserId"}, value = "userId")

    /* renamed from: n  reason: collision with root package name */
    public String f34751n;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: o  reason: collision with root package name */
    public String f34752o;
    @a
    @c(alternate = {"AppliedPolicies"}, value = "appliedPolicies")

    /* renamed from: p  reason: collision with root package name */
    public ManagedAppPolicyCollectionPage f34753p;
    @a
    @c(alternate = {"IntendedPolicies"}, value = "intendedPolicies")

    /* renamed from: q  reason: collision with root package name */
    public ManagedAppPolicyCollectionPage f34754q;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: r  reason: collision with root package name */
    public ManagedAppOperationCollectionPage f34755r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("appliedPolicies")) {
            this.f34753p = (ManagedAppPolicyCollectionPage) g0Var.b(kVar.s("appliedPolicies"), ManagedAppPolicyCollectionPage.class);
        }
        if (kVar.v("intendedPolicies")) {
            this.f34754q = (ManagedAppPolicyCollectionPage) g0Var.b(kVar.s("intendedPolicies"), ManagedAppPolicyCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f34755r = (ManagedAppOperationCollectionPage) g0Var.b(kVar.s("operations"), ManagedAppOperationCollectionPage.class);
        }
    }
}
