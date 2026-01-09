package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.ManagedDeviceMobileAppConfigurationAssignmentCollectionPage;
import com.microsoft.graph.requests.ManagedDeviceMobileAppConfigurationDeviceStatusCollectionPage;
import com.microsoft.graph.requests.ManagedDeviceMobileAppConfigurationUserStatusCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedDeviceMobileAppConfiguration extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f34792d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f34793e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f34794f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f34795g;
    @a
    @c(alternate = {"TargetedMobileApps"}, value = "targetedMobileApps")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<String> f34796h;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: i  reason: collision with root package name */
    public Integer f34797i;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: j  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationAssignmentCollectionPage f34798j;
    @a
    @c(alternate = {"DeviceStatuses"}, value = "deviceStatuses")

    /* renamed from: k  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationDeviceStatusCollectionPage f34799k;
    @a
    @c(alternate = {"DeviceStatusSummary"}, value = "deviceStatusSummary")

    /* renamed from: l  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationDeviceSummary f34800l;
    @a
    @c(alternate = {"UserStatuses"}, value = "userStatuses")

    /* renamed from: m  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationUserStatusCollectionPage f34801m;
    @a
    @c(alternate = {"UserStatusSummary"}, value = "userStatusSummary")

    /* renamed from: n  reason: collision with root package name */
    public ManagedDeviceMobileAppConfigurationUserSummary f34802n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f34798j = (ManagedDeviceMobileAppConfigurationAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), ManagedDeviceMobileAppConfigurationAssignmentCollectionPage.class);
        }
        if (kVar.v("deviceStatuses")) {
            this.f34799k = (ManagedDeviceMobileAppConfigurationDeviceStatusCollectionPage) g0Var.b(kVar.s("deviceStatuses"), ManagedDeviceMobileAppConfigurationDeviceStatusCollectionPage.class);
        }
        if (kVar.v("userStatuses")) {
            this.f34801m = (ManagedDeviceMobileAppConfigurationUserStatusCollectionPage) g0Var.b(kVar.s("userStatuses"), ManagedDeviceMobileAppConfigurationUserStatusCollectionPage.class);
        }
    }
}
