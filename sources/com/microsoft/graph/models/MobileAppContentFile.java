package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class MobileAppContentFile extends Entity {
    @a
    @c(alternate = {"AzureStorageUri"}, value = "azureStorageUri")

    /* renamed from: d  reason: collision with root package name */
    public String f35098d;
    @a
    @c(alternate = {"AzureStorageUriExpirationDateTime"}, value = "azureStorageUriExpirationDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f35099e;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f35100f;
    @a
    @c(alternate = {"IsCommitted"}, value = "isCommitted")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f35101g;
    @a
    @c(alternate = {"Manifest"}, value = "manifest")

    /* renamed from: h  reason: collision with root package name */
    public byte[] f35102h;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: i  reason: collision with root package name */
    public String f35103i;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: j  reason: collision with root package name */
    public Long f35104j;
    @a
    @c(alternate = {"SizeEncrypted"}, value = "sizeEncrypted")

    /* renamed from: k  reason: collision with root package name */
    public Long f35105k;
    @a
    @c(alternate = {"UploadState"}, value = "uploadState")

    /* renamed from: l  reason: collision with root package name */
    public MobileAppContentFileUploadState f35106l;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
