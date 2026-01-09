package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentRequest extends Entity {
    @a
    @c(alternate = {"Answers"}, value = "answers")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AccessPackageAnswer> f30785d;
    @a
    @c(alternate = {"CompletedDateTime"}, value = "completedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f30786e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f30787f;
    @a
    @c(alternate = {"CustomExtensionCalloutInstances"}, value = "customExtensionCalloutInstances")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<CustomExtensionCalloutInstance> f30788g;
    @a
    @c(alternate = {"RequestType"}, value = "requestType")

    /* renamed from: h  reason: collision with root package name */
    public AccessPackageRequestType f30789h;
    @a
    @c(alternate = {"Schedule"}, value = "schedule")

    /* renamed from: i  reason: collision with root package name */
    public EntitlementManagementSchedule f30790i;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: j  reason: collision with root package name */
    public AccessPackageRequestState f30791j;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: k  reason: collision with root package name */
    public String f30792k;
    @a
    @c(alternate = {"AccessPackage"}, value = "accessPackage")

    /* renamed from: l  reason: collision with root package name */
    public AccessPackage f30793l;
    @a
    @c(alternate = {"Assignment"}, value = "assignment")

    /* renamed from: m  reason: collision with root package name */
    public AccessPackageAssignment f30794m;
    @a
    @c(alternate = {"Requestor"}, value = "requestor")

    /* renamed from: n  reason: collision with root package name */
    public AccessPackageSubject f30795n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
