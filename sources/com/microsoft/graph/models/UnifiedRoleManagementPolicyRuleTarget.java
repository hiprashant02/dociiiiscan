package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UnifiedRoleManagementPolicyRuleTarget implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38017a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38018b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Caller"}, value = "caller")

    /* renamed from: c  reason: collision with root package name */
    public String f38019c;
    @a
    @c(alternate = {"EnforcedSettings"}, value = "enforcedSettings")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f38020d;
    @a
    @c(alternate = {"InheritableSettings"}, value = "inheritableSettings")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f38021e;
    @a
    @c(alternate = {"Level"}, value = "level")

    /* renamed from: f  reason: collision with root package name */
    public String f38022f;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: g  reason: collision with root package name */
    public java.util.List<UnifiedRoleManagementPolicyRuleTargetOperations> f38023g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38018b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
