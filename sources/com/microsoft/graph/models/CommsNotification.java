package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CommsNotification implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32326a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32327b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ChangeType"}, value = "changeType")

    /* renamed from: c  reason: collision with root package name */
    public ChangeType f32328c;
    @a
    @c(alternate = {"ResourceUrl"}, value = "resourceUrl")

    /* renamed from: d  reason: collision with root package name */
    public String f32329d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32327b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
