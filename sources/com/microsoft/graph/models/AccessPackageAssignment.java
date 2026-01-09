package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignment extends Entity {
    @a
    @c(alternate = {"CustomExtensionCalloutInstances"}, value = "customExtensionCalloutInstances")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<CustomExtensionCalloutInstance> f30757d;
    @a
    @c(alternate = {"ExpiredDateTime"}, value = "expiredDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30758e;
    @a
    @c(alternate = {"Schedule"}, value = "schedule")

    /* renamed from: f  reason: collision with root package name */
    public EntitlementManagementSchedule f30759f;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: g  reason: collision with root package name */
    public AccessPackageAssignmentState f30760g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public String f30761h;
    @a
    @c(alternate = {"AccessPackage"}, value = "accessPackage")

    /* renamed from: i  reason: collision with root package name */
    public AccessPackage f30762i;
    @a
    @c(alternate = {"AssignmentPolicy"}, value = "assignmentPolicy")

    /* renamed from: j  reason: collision with root package name */
    public AccessPackageAssignmentPolicy f30763j;
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: k  reason: collision with root package name */
    public AccessPackageSubject f30764k;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
