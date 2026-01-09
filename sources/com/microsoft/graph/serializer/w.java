package com.microsoft.graph.serializer;

import com.microsoft.graph.http.BaseCollectionPage;
import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class w implements com.google.gson.h {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40104a;

    public /* synthetic */ w(ng.b bVar) {
        this.f40104a = bVar;
    }

    @Override // com.google.gson.h
    public final Object deserialize(com.google.gson.i iVar, Type type, com.google.gson.g gVar) {
        BaseCollectionPage A;
        A = e0.A(this.f40104a, iVar, type, gVar);
        return A;
    }
}
