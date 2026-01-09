package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppLogCollectionDownloadDetails implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31310a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31311b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppLogDecryptionAlgorithm"}, value = "appLogDecryptionAlgorithm")

    /* renamed from: c  reason: collision with root package name */
    public AppLogDecryptionAlgorithm f31312c;
    @a
    @c(alternate = {"DecryptionKey"}, value = "decryptionKey")

    /* renamed from: d  reason: collision with root package name */
    public String f31313d;
    @a
    @c(alternate = {"DownloadUrl"}, value = "downloadUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f31314e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31311b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
