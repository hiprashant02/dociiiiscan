package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class n implements com.google.gson.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40098a;

    public /* synthetic */ n(ng.b bVar) {
        this.f40098a = bVar;
    }

    @Override // com.google.gson.o
    public final com.google.gson.i serialize(Object obj, Type type, com.google.gson.n nVar) {
        com.google.gson.i J;
        J = e0.J(this.f40098a, (byte[]) obj, type, nVar);
        return J;
    }
}
