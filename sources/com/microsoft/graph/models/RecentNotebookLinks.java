package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RecentNotebookLinks implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36288a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36289b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"OneNoteClientUrl"}, value = "oneNoteClientUrl")

    /* renamed from: c  reason: collision with root package name */
    public ExternalLink f36290c;
    @a
    @c(alternate = {"OneNoteWebUrl"}, value = "oneNoteWebUrl")

    /* renamed from: d  reason: collision with root package name */
    public ExternalLink f36291d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36289b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
