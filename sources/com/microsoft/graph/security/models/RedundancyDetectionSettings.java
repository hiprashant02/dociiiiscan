package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RedundancyDetectionSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39868a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39869b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39870c;
    @a
    @c(alternate = {"MaxWords"}, value = "maxWords")

    /* renamed from: d  reason: collision with root package name */
    public Integer f39871d;
    @a
    @c(alternate = {"MinWords"}, value = "minWords")

    /* renamed from: e  reason: collision with root package name */
    public Integer f39872e;
    @a
    @c(alternate = {"SimilarityThreshold"}, value = "similarityThreshold")

    /* renamed from: f  reason: collision with root package name */
    public Integer f39873f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39869b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
