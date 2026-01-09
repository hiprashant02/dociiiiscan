package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.uc;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DocumentSetContent implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33295a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33296b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: c  reason: collision with root package name */
    public ContentTypeInfo f33297c;
    @a
    @c(alternate = {"FileName"}, value = uc.c.f27944b)

    /* renamed from: d  reason: collision with root package name */
    public String f33298d;
    @a
    @c(alternate = {"FolderName"}, value = "folderName")

    /* renamed from: e  reason: collision with root package name */
    public String f33299e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33296b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
