package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ImageInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34015a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34016b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AddImageQuery"}, value = "addImageQuery")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34017c;
    @a
    @c(alternate = {"AlternateText"}, value = "alternateText")

    /* renamed from: d  reason: collision with root package name */
    public String f34018d;
    @a
    @c(alternate = {"AlternativeText"}, value = "alternativeText")

    /* renamed from: e  reason: collision with root package name */
    public String f34019e;
    @a
    @c(alternate = {"IconUrl"}, value = "iconUrl")

    /* renamed from: f  reason: collision with root package name */
    public String f34020f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34016b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
