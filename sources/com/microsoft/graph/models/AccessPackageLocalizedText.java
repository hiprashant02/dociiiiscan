package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageLocalizedText implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30856a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30857b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"LanguageCode"}, value = "languageCode")

    /* renamed from: c  reason: collision with root package name */
    public String f30858c;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: d  reason: collision with root package name */
    public String f30859d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30857b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
