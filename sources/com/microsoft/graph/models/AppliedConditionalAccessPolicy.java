package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppliedConditionalAccessPolicy implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31390a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31391b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f31392c;
    @a
    @c(alternate = {"EnforcedGrantControls"}, value = "enforcedGrantControls")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f31393d;
    @a
    @c(alternate = {"EnforcedSessionControls"}, value = "enforcedSessionControls")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<String> f31394e;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: f  reason: collision with root package name */
    public String f31395f;
    @a
    @c(alternate = {"Result"}, value = "result")

    /* renamed from: g  reason: collision with root package name */
    public AppliedConditionalAccessPolicyResult f31396g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31391b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
