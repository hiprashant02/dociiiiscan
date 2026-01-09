package com.microsoft.graph.security.models;

import com.google.android.gms.actions.SearchIntents;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MailClusterEvidence extends AlertEvidence {
    @a
    @c(alternate = {"ClusterBy"}, value = "clusterBy")

    /* renamed from: j  reason: collision with root package name */
    public String f39822j;
    @a
    @c(alternate = {"ClusterByValue"}, value = "clusterByValue")

    /* renamed from: k  reason: collision with root package name */
    public String f39823k;
    @a
    @c(alternate = {"EmailCount"}, value = "emailCount")

    /* renamed from: l  reason: collision with root package name */
    public Long f39824l;
    @a
    @c(alternate = {"NetworkMessageIds"}, value = "networkMessageIds")

    /* renamed from: m  reason: collision with root package name */
    public List<String> f39825m;
    @a
    @c(alternate = {"Query"}, value = SearchIntents.EXTRA_QUERY)

    /* renamed from: n  reason: collision with root package name */
    public String f39826n;
    @a
    @c(alternate = {"Urn"}, value = "urn")

    /* renamed from: o  reason: collision with root package name */
    public String f39827o;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
