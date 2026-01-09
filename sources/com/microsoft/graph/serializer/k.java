package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.time.OffsetDateTime;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class k implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40093a;

    public /* synthetic */ k(ng.b bVar) {
        this.f40093a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        OffsetDateTime y10;
        y10 = e0.y(this.f40093a, iVar, type, gVar);
        return y10;
    }
}
