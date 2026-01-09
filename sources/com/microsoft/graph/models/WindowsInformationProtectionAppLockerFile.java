package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WindowsInformationProtectionAppLockerFile extends Entity {
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f38933d;
    @a
    @c(alternate = {"File"}, value = "file")

    /* renamed from: e  reason: collision with root package name */
    public byte[] f38934e;
    @a
    @c(alternate = {"FileHash"}, value = "fileHash")

    /* renamed from: f  reason: collision with root package name */
    public String f38935f;
    @a
    @c(alternate = {"Version"}, value = "version")

    /* renamed from: g  reason: collision with root package name */
    public String f38936g;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
