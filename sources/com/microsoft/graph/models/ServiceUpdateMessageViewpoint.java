package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ServiceUpdateMessageViewpoint implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36948a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36949b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsArchived"}, value = "isArchived")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f36950c;
    @a
    @c(alternate = {"IsFavorited"}, value = "isFavorited")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36951d;
    @a
    @c(alternate = {"IsRead"}, value = "isRead")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36952e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36949b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
