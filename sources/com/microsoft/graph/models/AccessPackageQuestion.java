package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageQuestion extends Entity {
    @a
    @c(alternate = {"IsAnswerEditable"}, value = "isAnswerEditable")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30862d;
    @a
    @c(alternate = {"IsRequired"}, value = "isRequired")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30863e;
    @a
    @c(alternate = {"Localizations"}, value = "localizations")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<AccessPackageLocalizedText> f30864f;
    @a
    @c(alternate = {"Sequence"}, value = "sequence")

    /* renamed from: g  reason: collision with root package name */
    public Integer f30865g;
    @a
    @c(alternate = {"Text"}, value = b9.h.K0)

    /* renamed from: h  reason: collision with root package name */
    public String f30866h;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
