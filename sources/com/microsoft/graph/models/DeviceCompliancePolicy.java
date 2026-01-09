package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.requests.DeviceComplianceDeviceStatusCollectionPage;
import com.microsoft.graph.requests.DeviceCompliancePolicyAssignmentCollectionPage;
import com.microsoft.graph.requests.DeviceComplianceScheduledActionForRuleCollectionPage;
import com.microsoft.graph.requests.DeviceComplianceUserStatusCollectionPage;
import com.microsoft.graph.requests.SettingStateDeviceSummaryCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DeviceCompliancePolicy extends Entity {
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f32887d;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: e  reason: collision with root package name */
    public String f32888e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32889f;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32890g;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: h  reason: collision with root package name */
    public Integer f32891h;
    @a
    @c(alternate = {"Assignments"}, value = "assignments")

    /* renamed from: i  reason: collision with root package name */
    public DeviceCompliancePolicyAssignmentCollectionPage f32892i;
    @a
    @c(alternate = {"DeviceSettingStateSummaries"}, value = "deviceSettingStateSummaries")

    /* renamed from: j  reason: collision with root package name */
    public SettingStateDeviceSummaryCollectionPage f32893j;
    @a
    @c(alternate = {"DeviceStatuses"}, value = "deviceStatuses")

    /* renamed from: k  reason: collision with root package name */
    public DeviceComplianceDeviceStatusCollectionPage f32894k;
    @a
    @c(alternate = {"DeviceStatusOverview"}, value = "deviceStatusOverview")

    /* renamed from: l  reason: collision with root package name */
    public DeviceComplianceDeviceOverview f32895l;
    @a
    @c(alternate = {"ScheduledActionsForRule"}, value = "scheduledActionsForRule")

    /* renamed from: m  reason: collision with root package name */
    public DeviceComplianceScheduledActionForRuleCollectionPage f32896m;
    @a
    @c(alternate = {"UserStatuses"}, value = "userStatuses")

    /* renamed from: n  reason: collision with root package name */
    public DeviceComplianceUserStatusCollectionPage f32897n;
    @a
    @c(alternate = {"UserStatusOverview"}, value = "userStatusOverview")

    /* renamed from: o  reason: collision with root package name */
    public DeviceComplianceUserOverview f32898o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("assignments")) {
            this.f32892i = (DeviceCompliancePolicyAssignmentCollectionPage) g0Var.b(kVar.s("assignments"), DeviceCompliancePolicyAssignmentCollectionPage.class);
        }
        if (kVar.v("deviceSettingStateSummaries")) {
            this.f32893j = (SettingStateDeviceSummaryCollectionPage) g0Var.b(kVar.s("deviceSettingStateSummaries"), SettingStateDeviceSummaryCollectionPage.class);
        }
        if (kVar.v("deviceStatuses")) {
            this.f32894k = (DeviceComplianceDeviceStatusCollectionPage) g0Var.b(kVar.s("deviceStatuses"), DeviceComplianceDeviceStatusCollectionPage.class);
        }
        if (kVar.v("scheduledActionsForRule")) {
            this.f32896m = (DeviceComplianceScheduledActionForRuleCollectionPage) g0Var.b(kVar.s("scheduledActionsForRule"), DeviceComplianceScheduledActionForRuleCollectionPage.class);
        }
        if (kVar.v("userStatuses")) {
            this.f32897n = (DeviceComplianceUserStatusCollectionPage) g0Var.b(kVar.s("userStatuses"), DeviceComplianceUserStatusCollectionPage.class);
        }
    }
}
