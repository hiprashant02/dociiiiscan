package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Folder implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33843a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33844b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ChildCount"}, value = "childCount")

    /* renamed from: c  reason: collision with root package name */
    public Integer f33845c;
    @a
    @c(alternate = {"View"}, value = "view")

    /* renamed from: d  reason: collision with root package name */
    public FolderView f33846d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33844b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
