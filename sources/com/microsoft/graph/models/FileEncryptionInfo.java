package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class FileEncryptionInfo implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33799a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33800b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"EncryptionKey"}, value = "encryptionKey")

    /* renamed from: c  reason: collision with root package name */
    public byte[] f33801c;
    @a
    @c(alternate = {"FileDigest"}, value = "fileDigest")

    /* renamed from: d  reason: collision with root package name */
    public byte[] f33802d;
    @a
    @c(alternate = {"FileDigestAlgorithm"}, value = "fileDigestAlgorithm")

    /* renamed from: e  reason: collision with root package name */
    public String f33803e;
    @a
    @c(alternate = {"InitializationVector"}, value = "initializationVector")

    /* renamed from: f  reason: collision with root package name */
    public byte[] f33804f;
    @a
    @c(alternate = {"Mac"}, value = "mac")

    /* renamed from: g  reason: collision with root package name */
    public byte[] f33805g;
    @a
    @c(alternate = {"MacKey"}, value = "macKey")

    /* renamed from: h  reason: collision with root package name */
    public byte[] f33806h;
    @a
    @c(alternate = {"ProfileIdentifier"}, value = "profileIdentifier")

    /* renamed from: i  reason: collision with root package name */
    public String f33807i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33800b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
