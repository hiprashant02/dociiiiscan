package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.time.OffsetDateTime;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class i implements com.google.gson.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40091a;

    public /* synthetic */ i(ng.b bVar) {
        this.f40091a = bVar;
    }

    @Override // com.google.gson.o
    public final com.google.gson.i serialize(Object obj, Type type, com.google.gson.n nVar) {
        com.google.gson.i x10;
        x10 = e0.x(this.f40091a, (OffsetDateTime) obj, type, nVar);
        return x10;
    }
}
