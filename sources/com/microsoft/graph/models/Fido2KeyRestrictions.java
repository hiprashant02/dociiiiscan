package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Fido2KeyRestrictions implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33784a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33785b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AaGuids"}, value = "aaGuids")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<String> f33786c;
    @a
    @c(alternate = {"EnforcementType"}, value = "enforcementType")

    /* renamed from: d  reason: collision with root package name */
    public Fido2RestrictionEnforcementType f33787d;
    @a
    @c(alternate = {"IsEnforced"}, value = "isEnforced")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33788e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33785b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
