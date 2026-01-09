package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
import rg.b;
/* loaded from: classes4.dex */
public class UploadSession implements f0, b {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38063a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38064b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExpirationDateTime"}, value = "expirationDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f38065c;
    @a
    @c(alternate = {"NextExpectedRanges"}, value = "nextExpectedRanges")

    /* renamed from: d  reason: collision with root package name */
    public java.util.List<String> f38066d;
    @a
    @c(alternate = {"UploadUrl"}, value = "uploadUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f38067e;

    @Override // rg.b
    public java.util.List<String> a() {
        return this.f38066d;
    }

    @Override // rg.b
    public String b() {
        return this.f38067e;
    }

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38064b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
