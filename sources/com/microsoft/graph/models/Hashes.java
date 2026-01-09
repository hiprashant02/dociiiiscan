package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Hashes implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33929a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33930b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Crc32Hash"}, value = "crc32Hash")

    /* renamed from: c  reason: collision with root package name */
    public String f33931c;
    @a
    @c(alternate = {"QuickXorHash"}, value = "quickXorHash")

    /* renamed from: d  reason: collision with root package name */
    public String f33932d;
    @a
    @c(alternate = {"Sha1Hash"}, value = "sha1Hash")

    /* renamed from: e  reason: collision with root package name */
    public String f33933e;
    @a
    @c(alternate = {"Sha256Hash"}, value = "sha256Hash")

    /* renamed from: f  reason: collision with root package name */
    public String f33934f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33930b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
