package com.microsoft.graph.serializer;

import java.lang.reflect.Type;
import java.util.UUID;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class l implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40096a;

    public /* synthetic */ l(ng.b bVar) {
        this.f40096a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        UUID K;
        K = e0.K(this.f40096a, iVar, type, gVar);
        return K;
    }
}
