package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ColumnValidation implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f32316a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f32317b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DefaultLanguage"}, value = "defaultLanguage")

    /* renamed from: c  reason: collision with root package name */
    public String f32318c;
    @a
    @c(alternate = {"Descriptions"}, value = "descriptions")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<DisplayNameLocalization> f32319d;
    @a
    @c(alternate = {"Formula"}, value = "formula")

    /* renamed from: e  reason: collision with root package name */
    public String f32320e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f32317b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
