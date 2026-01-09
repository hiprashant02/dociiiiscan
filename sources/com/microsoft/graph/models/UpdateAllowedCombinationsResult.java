package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.util.EnumSet;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class UpdateAllowedCombinationsResult implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38049a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38050b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AdditionalInformation"}, value = "additionalInformation")

    /* renamed from: c  reason: collision with root package name */
    public String f38051c;
    @a
    @c(alternate = {"ConditionalAccessReferences"}, value = "conditionalAccessReferences")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f38052d;
    @a
    @c(alternate = {"CurrentCombinations"}, value = "currentCombinations")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<EnumSet<AuthenticationMethodModes>> f38053e;
    @a
    @c(alternate = {"PreviousCombinations"}, value = "previousCombinations")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<EnumSet<AuthenticationMethodModes>> f38054f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38050b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
