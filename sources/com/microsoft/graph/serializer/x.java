package com.microsoft.graph.serializer;

import com.microsoft.graph.http.BaseCollectionResponse;
import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class x implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40105a;

    public /* synthetic */ x(ng.b bVar) {
        this.f40105a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        BaseCollectionResponse B;
        B = e0.B(this.f40105a, iVar, type, gVar);
        return B;
    }
}
