package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecommendedAction implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36295a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36296b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ActionWebUrl"}, value = "actionWebUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f36297c;
    @a
    @c(alternate = {"PotentialScoreImpact"}, value = "potentialScoreImpact")

    /* renamed from: d  reason: collision with root package name */
    public Double f36298d;
    @a
    @c(alternate = {"Title"}, value = b9.h.D0)

    /* renamed from: e  reason: collision with root package name */
    public String f36299e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36296b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
