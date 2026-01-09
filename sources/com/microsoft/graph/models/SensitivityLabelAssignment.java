package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SensitivityLabelAssignment implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36837a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36838b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AssignmentMethod"}, value = "assignmentMethod")

    /* renamed from: c  reason: collision with root package name */
    public SensitivityLabelAssignmentMethod f36839c;
    @a
    @c(alternate = {"SensitivityLabelId"}, value = "sensitivityLabelId")

    /* renamed from: d  reason: collision with root package name */
    public String f36840d;
    @a
    @c(alternate = {"TenantId"}, value = "tenantId")

    /* renamed from: e  reason: collision with root package name */
    public String f36841e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36838b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
