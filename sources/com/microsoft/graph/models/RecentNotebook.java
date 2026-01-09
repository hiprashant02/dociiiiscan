package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecentNotebook implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36282a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36283b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: c  reason: collision with root package name */
    public String f36284c;
    @a
    @c(alternate = {"LastAccessedTime"}, value = "lastAccessedTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36285d;
    @a
    @c(alternate = {"Links"}, value = "links")

    /* renamed from: e  reason: collision with root package name */
    public RecentNotebookLinks f36286e;
    @a
    @c(alternate = {"SourceService"}, value = "sourceService")

    /* renamed from: f  reason: collision with root package name */
    public OnenoteSourceService f36287f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36283b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
