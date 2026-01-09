package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AuditActivityInitiator implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31592a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31593b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"App"}, value = "app")

    /* renamed from: c  reason: collision with root package name */
    public AppIdentity f31594c;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public UserIdentity f31595d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31593b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
