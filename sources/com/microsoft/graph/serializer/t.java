package com.microsoft.graph.serializer;

import com.microsoft.graph.http.BaseCollectionPage;
import java.lang.reflect.Type;
/* compiled from: R8$$SyntheticClass */
/* loaded from: classes4.dex */
public final /* synthetic */ class t implements com.google.gson.o {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ ng.b f40103a;

    public /* synthetic */ t(ng.b bVar) {
        this.f40103a = bVar;
    }

    @Override // com.google.gson.o
    public final com.google.gson.i serialize(Object obj, Type type, com.google.gson.n nVar) {
        com.google.gson.i z10;
        z10 = e0.z(this.f40103a, (BaseCollectionPage) obj, type, nVar);
        return z10;
    }
}
