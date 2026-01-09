package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class File implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33789a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33790b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Hashes"}, value = "hashes")

    /* renamed from: c  reason: collision with root package name */
    public Hashes f33791c;
    @a
    @c(alternate = {"MimeType"}, value = "mimeType")

    /* renamed from: d  reason: collision with root package name */
    public String f33792d;
    @a
    @c(alternate = {"ProcessingMetadata"}, value = "processingMetadata")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f33793e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33790b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
