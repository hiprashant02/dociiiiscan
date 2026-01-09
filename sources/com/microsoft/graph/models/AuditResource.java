package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuditResource implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31625a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31626b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AuditResourceType"}, value = "auditResourceType")

    /* renamed from: c  reason: collision with root package name */
    public String f31627c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f31628d;
    @a
    @c(alternate = {"ModifiedProperties"}, value = "modifiedProperties")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AuditProperty> f31629e;
    @a
    @c(alternate = {"ResourceId"}, value = "resourceId")

    /* renamed from: f  reason: collision with root package name */
    public String f31630f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31626b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
