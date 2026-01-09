package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PayloadDetail implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35602a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35603b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Coachmarks"}, value = "coachmarks")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<PayloadCoachmark> f35604c;
    @a
    @c(alternate = {"Content"}, value = "content")

    /* renamed from: d  reason: collision with root package name */
    public String f35605d;
    @a
    @c(alternate = {"PhishingUrl"}, value = "phishingUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f35606e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35603b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
