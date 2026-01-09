package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DocumentSetVersionItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33305a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33306b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ItemId"}, value = "itemId")

    /* renamed from: c  reason: collision with root package name */
    public String f33307c;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: d  reason: collision with root package name */
    public String f33308d;
    @a
    @c(alternate = {"VersionId"}, value = "versionId")

    /* renamed from: e  reason: collision with root package name */
    public String f33309e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33306b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
