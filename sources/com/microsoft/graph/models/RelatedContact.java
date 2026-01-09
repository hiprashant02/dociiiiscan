package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RelatedContact implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36346a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36347b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccessConsent"}, value = "accessConsent")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f36348c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f36349d;
    @a
    @c(alternate = {"EmailAddress"}, value = "emailAddress")

    /* renamed from: e  reason: collision with root package name */
    public String f36350e;
    @a
    @c(alternate = {"MobilePhone"}, value = "mobilePhone")

    /* renamed from: f  reason: collision with root package name */
    public String f36351f;
    @a
    @c(alternate = {"Relationship"}, value = "relationship")

    /* renamed from: g  reason: collision with root package name */
    public ContactRelationship f36352g;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36347b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
