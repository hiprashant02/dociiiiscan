package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ComplianceManagementPartner extends Entity {
    @a
    @c(alternate = {"AndroidEnrollmentAssignments"}, value = "androidEnrollmentAssignments")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<ComplianceManagementPartnerAssignment> f32357d;
    @a
    @c(alternate = {"AndroidOnboarded"}, value = "androidOnboarded")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f32358e;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: f  reason: collision with root package name */
    public String f32359f;
    @a
    @c(alternate = {"IosEnrollmentAssignments"}, value = "iosEnrollmentAssignments")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<ComplianceManagementPartnerAssignment> f32360g;
    @a
    @c(alternate = {"IosOnboarded"}, value = "iosOnboarded")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f32361h;
    @a
    @c(alternate = {"LastHeartbeatDateTime"}, value = "lastHeartbeatDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f32362i;
    @a
    @c(alternate = {"MacOsEnrollmentAssignments"}, value = "macOsEnrollmentAssignments")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<ComplianceManagementPartnerAssignment> f32363j;
    @a
    @c(alternate = {"MacOsOnboarded"}, value = "macOsOnboarded")

    /* renamed from: k  reason: collision with root package name */
    public Boolean f32364k;
    @a
    @c(alternate = {"PartnerState"}, value = "partnerState")

    /* renamed from: l  reason: collision with root package name */
    public DeviceManagementPartnerTenantState f32365l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
