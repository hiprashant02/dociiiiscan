package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxIterator;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class CollapseProperty implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32288a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32289b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Fields"}, value = "fields")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f32290c;
    @a
    @c(alternate = {"Limit"}, value = BoxIterator.FIELD_LIMIT)

    /* renamed from: d  reason: collision with root package name */
    public Integer f32291d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32289b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
