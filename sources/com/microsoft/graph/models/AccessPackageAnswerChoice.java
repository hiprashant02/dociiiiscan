package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAnswerChoice implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30741a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30742b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ActualValue"}, value = "actualValue")

    /* renamed from: c  reason: collision with root package name */
    public String f30743c;
    @a
    @c(alternate = {"Localizations"}, value = "localizations")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<AccessPackageLocalizedText> f30744d;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: e  reason: collision with root package name */
    public String f30745e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30742b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
