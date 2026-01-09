package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdentitySet implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33987a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33988b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Application"}, value = "application")

    /* renamed from: c  reason: collision with root package name */
    public Identity f33989c;
    @a
    @c(alternate = {"Device"}, value = b9.h.G)

    /* renamed from: d  reason: collision with root package name */
    public Identity f33990d;
    @a
    @c(alternate = {"User"}, value = BoxUser.TYPE)

    /* renamed from: e  reason: collision with root package name */
    public Identity f33991e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33988b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
