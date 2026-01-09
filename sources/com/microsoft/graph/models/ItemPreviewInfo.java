package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ItemPreviewInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34350a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34351b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"GetUrl"}, value = "getUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f34352c;
    @a
    @c(alternate = {"PostParameters"}, value = "postParameters")

    /* renamed from: d  reason: collision with root package name */
    public String f34353d;
    @a
    @c(alternate = {"PostUrl"}, value = "postUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f34354e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34351b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
