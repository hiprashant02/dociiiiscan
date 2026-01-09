package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Thumbnail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37791a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37792b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Height"}, value = "height")

    /* renamed from: c  reason: collision with root package name */
    public Integer f37793c;
    @a
    @c(alternate = {"SourceItemId"}, value = "sourceItemId")

    /* renamed from: d  reason: collision with root package name */
    public String f37794d;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: e  reason: collision with root package name */
    public String f37795e;
    @a
    @c(alternate = {"Width"}, value = "width")

    /* renamed from: f  reason: collision with root package name */
    public Integer f37796f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37792b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
