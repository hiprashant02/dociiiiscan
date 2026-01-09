package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class LoginPageLayoutConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34545a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34546b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsFooterShown"}, value = "isFooterShown")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f34547c;
    @a
    @c(alternate = {"IsHeaderShown"}, value = "isHeaderShown")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f34548d;
    @a
    @c(alternate = {"LayoutTemplateType"}, value = "layoutTemplateType")

    /* renamed from: e  reason: collision with root package name */
    public LayoutTemplateType f34549e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34546b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
