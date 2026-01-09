package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentRequestRequirements implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30800a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30801b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowCustomAssignmentSchedule"}, value = "allowCustomAssignmentSchedule")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f30802c;
    @a
    @c(alternate = {"IsApprovalRequiredForAdd"}, value = "isApprovalRequiredForAdd")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30803d;
    @a
    @c(alternate = {"IsApprovalRequiredForUpdate"}, value = "isApprovalRequiredForUpdate")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30804e;
    @a
    @c(alternate = {"PolicyDescription"}, value = "policyDescription")

    /* renamed from: f  reason: collision with root package name */
    public String f30805f;
    @a
    @c(alternate = {"PolicyDisplayName"}, value = "policyDisplayName")

    /* renamed from: g  reason: collision with root package name */
    public String f30806g;
    @a
    @c(alternate = {"PolicyId"}, value = "policyId")

    /* renamed from: h  reason: collision with root package name */
    public String f30807h;
    @a
    @c(alternate = {"Schedule"}, value = "schedule")

    /* renamed from: i  reason: collision with root package name */
    public EntitlementManagementSchedule f30808i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30801b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
