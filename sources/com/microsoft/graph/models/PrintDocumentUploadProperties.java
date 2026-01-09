package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintDocumentUploadProperties implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35908a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35909b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: c  reason: collision with root package name */
    public String f35910c;
    @a
    @c(alternate = {"DocumentName"}, value = "documentName")

    /* renamed from: d  reason: collision with root package name */
    public String f35911d;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: e  reason: collision with root package name */
    public Long f35912e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35909b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
