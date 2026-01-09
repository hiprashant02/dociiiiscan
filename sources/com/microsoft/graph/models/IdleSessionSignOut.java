package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class IdleSessionSignOut implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34006a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34007b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34008c;
    @a
    @c(alternate = {"SignOutAfterInSeconds"}, value = "signOutAfterInSeconds")

    /* renamed from: d  reason: collision with root package name */
    public Long f34009d;
    @a
    @c(alternate = {"WarnAfterInSeconds"}, value = "warnAfterInSeconds")

    /* renamed from: e  reason: collision with root package name */
    public Long f34010e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34007b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
