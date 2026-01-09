package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExportFileMetadata implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39574a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39575b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"DownloadUrl"}, value = "downloadUrl")

    /* renamed from: c  reason: collision with root package name */
    public String f39576c;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: d  reason: collision with root package name */
    public String f39577d;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: e  reason: collision with root package name */
    public Long f39578e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39575b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
