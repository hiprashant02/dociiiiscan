package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DeviceConfigurationAssignmentCollectionPage;
import com.microsoft.graph.requests.DeviceConfigurationDeviceStatusCollectionPage;
import com.microsoft.graph.requests.DeviceConfigurationUserStatusCollectionPage;
import com.microsoft.graph.requests.SettingStateDeviceSummaryCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceConfiguration extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32965d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32966e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32967f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32968g;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: h  reason: collision with root package name */
    public Integer f32969h;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: i  reason: collision with root package name */
    public DeviceConfigurationAssignmentCollectionPage f32970i;
    @a
    @c(alternate = {"DeviceSettingStateSummaries"}, value = "deviceSettingStateSummaries")

    /* renamed from: j  reason: collision with root package name */
    public SettingStateDeviceSummaryCollectionPage f32971j;
    @a
    @c(alternate = {"DeviceStatuses"}, value = "deviceStatuses")

    /* renamed from: k  reason: collision with root package name */
    public DeviceConfigurationDeviceStatusCollectionPage f32972k;
    @a
    @c(alternate = {"DeviceStatusOverview"}, value = "deviceStatusOverview")

    /* renamed from: l  reason: collision with root package name */
    public DeviceConfigurationDeviceOverview f32973l;
    @a
    @c(alternate = {"UserStatuses"}, value = "userStatuses")

    /* renamed from: m  reason: collision with root package name */
    public DeviceConfigurationUserStatusCollectionPage f32974m;
    @a
    @c(alternate = {"UserStatusOverview"}, value = "userStatusOverview")

    /* renamed from: n  reason: collision with root package name */
    public DeviceConfigurationUserOverview f32975n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f32970i = (DeviceConfigurationAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), DeviceConfigurationAssignmentCollectionPage.class);
        }
        if (kVar.v("deviceSettingStateSummaries")) {
            this.f32971j = (SettingStateDeviceSummaryCollectionPage) g0Var.b(kVar.s("deviceSettingStateSummaries"), SettingStateDeviceSummaryCollectionPage.class);
        }
        if (kVar.v("deviceStatuses")) {
            this.f32972k = (DeviceConfigurationDeviceStatusCollectionPage) g0Var.b(kVar.s("deviceStatuses"), DeviceConfigurationDeviceStatusCollectionPage.class);
        }
        if (kVar.v("userStatuses")) {
            this.f32974m = (DeviceConfigurationUserStatusCollectionPage) g0Var.b(kVar.s("userStatuses"), DeviceConfigurationUserStatusCollectionPage.class);
        }
    }
}
