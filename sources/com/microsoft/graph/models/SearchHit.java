package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SearchHit implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36710a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36711b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentSource"}, value = "contentSource")

    /* renamed from: c  reason: collision with root package name */
    public String f36712c;
    @a
    @c(alternate = {"HitId"}, value = "hitId")

    /* renamed from: d  reason: collision with root package name */
    public String f36713d;
    @a
    @c(alternate = {"IsCollapsed"}, value = "isCollapsed")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f36714e;
    @a
    @c(alternate = {"Rank"}, value = "rank")

    /* renamed from: f  reason: collision with root package name */
    public Integer f36715f;
    @a
    @c(alternate = {"ResultTemplateId"}, value = "resultTemplateId")

    /* renamed from: g  reason: collision with root package name */
    public String f36716g;
    @a
    @c(alternate = {"Summary"}, value = "summary")

    /* renamed from: h  reason: collision with root package name */
    public String f36717h;
    @a
    @c(alternate = {"Resource"}, value = "resource")

    /* renamed from: i  reason: collision with root package name */
    public Entity f36718i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36711b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
