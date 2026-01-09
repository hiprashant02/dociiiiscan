package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BlobEvidence extends AlertEvidence {
    @a
    @c(alternate = {"BlobContainer"}, value = "blobContainer")

    /* renamed from: j  reason: collision with root package name */
    public BlobContainerEvidence f39439j;
    @a
    @c(alternate = {"Etag"}, value = BoxItem.FIELD_ETAG)

    /* renamed from: k  reason: collision with root package name */
    public String f39440k;
    @a
    @c(alternate = {"FileHashes"}, value = "fileHashes")

    /* renamed from: l  reason: collision with root package name */
    public List<FileHash> f39441l;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: m  reason: collision with root package name */
    public String f39442m;
    @a
    @c(alternate = {"Url"}, value = "url")

    /* renamed from: n  reason: collision with root package name */
    public String f39443n;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
