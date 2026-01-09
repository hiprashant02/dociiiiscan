package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.util.UUID;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SynchronizationTemplate extends Entity {
    @a
    @c(alternate = {"ApplicationId"}, value = "applicationId")

    /* renamed from: d  reason: collision with root package name */
    public UUID f37485d;
    @a
    @c(alternate = {AuthenticationConstants.Broker.ACCOUNT_DEFAULT_NAME}, value = "default")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f37486e;
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: f  reason: collision with root package name */
    public String f37487f;
    @a
    @c(alternate = {"Discoverable"}, value = "discoverable")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f37488g;
    @a
    @c(alternate = {"FactoryTag"}, value = "factoryTag")

    /* renamed from: h  reason: collision with root package name */
    public String f37489h;
    @a
    @c(alternate = {"Metadata"}, value = "metadata")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<SynchronizationMetadataEntry> f37490i;
    @a
    @c(alternate = {"Schema"}, value = "schema")

    /* renamed from: j  reason: collision with root package name */
    public SynchronizationSchema f37491j;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
