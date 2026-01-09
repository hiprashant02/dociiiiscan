package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TargetResource implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37498a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37499b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f37500c;
    @a
    @c(alternate = {"GroupType"}, value = "groupType")

    /* renamed from: d  reason: collision with root package name */
    public GroupType f37501d;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: e  reason: collision with root package name */
    public String f37502e;
    @a
    @c(alternate = {"ModifiedProperties"}, value = "modifiedProperties")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<ModifiedProperty> f37503f;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: g  reason: collision with root package name */
    public String f37504g;
    @a
    @c(alternate = {"UserPrincipalName"}, value = "userPrincipalName")

    /* renamed from: h  reason: collision with root package name */
    public String f37505h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37499b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
