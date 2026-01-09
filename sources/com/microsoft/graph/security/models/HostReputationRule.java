package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class HostReputationRule implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39685a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39686b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Description"}, value = BoxItem.FIELD_DESCRIPTION)

    /* renamed from: c  reason: collision with root package name */
    public String f39687c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f39688d;
    @a
    @c(alternate = {"RelatedDetailsUrl"}, value = "relatedDetailsUrl")

    /* renamed from: e  reason: collision with root package name */
    public String f39689e;
    @a
    @c(alternate = {"Severity"}, value = "severity")

    /* renamed from: f  reason: collision with root package name */
    public HostReputationRuleSeverity f39690f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39686b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
