package com.microsoft.graph.models;

import com.google.android.gms.actions.SearchIntents;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessReviewQueryScope extends AccessReviewScope {
    @a
    @c(alternate = {"Query"}, value = SearchIntents.EXTRA_QUERY)

    /* renamed from: c  reason: collision with root package name */
    public String f30988c;
    @a
    @c(alternate = {"QueryRoot"}, value = "queryRoot")

    /* renamed from: d  reason: collision with root package name */
    public String f30989d;
    @a
    @c(alternate = {"QueryType"}, value = "queryType")

    /* renamed from: e  reason: collision with root package name */
    public String f30990e;

    @Override // com.microsoft.graph.models.AccessReviewScope, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
