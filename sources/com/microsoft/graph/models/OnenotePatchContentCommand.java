package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OnenotePatchContentCommand implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35348a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35349b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Action"}, value = "action")

    /* renamed from: c  reason: collision with root package name */
    public OnenotePatchActionType f35350c;
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: d  reason: collision with root package name */
    public String f35351d;
    @a
    @c(alternate = {"Position"}, value = b9.h.L)

    /* renamed from: e  reason: collision with root package name */
    public OnenotePatchInsertPosition f35352e;
    @a
    @c(alternate = {"Target"}, value = "target")

    /* renamed from: f  reason: collision with root package name */
    public String f35353f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35349b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
