package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BaseItem extends Entity {
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f31743d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31744e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f31745f;
    @a
    @c(alternate = {"ETag"}, value = "eTag")

    /* renamed from: g  reason: collision with root package name */
    public String f31746g;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f31747h;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f31748i;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: j  reason: collision with root package name */
    public String f31749j;
    @a
    @c(alternate = {"ParentReference"}, value = "parentReference")

    /* renamed from: k  reason: collision with root package name */
    public ItemReference f31750k;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: l  reason: collision with root package name */
    public String f31751l;
    @a
    @c(alternate = {"CreatedByUser"}, value = "createdByUser")

    /* renamed from: m  reason: collision with root package name */
    public User f31752m;
    @a
    @c(alternate = {"LastModifiedByUser"}, value = "lastModifiedByUser")

    /* renamed from: n  reason: collision with root package name */
    public User f31753n;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
