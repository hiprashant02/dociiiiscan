package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BrowserSharedCookie extends Entity {
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: d  reason: collision with root package name */
    public String f31905d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31906e;
    @a
    @c(alternate = {"DeletedDateTime"}, value = "deletedDateTime")

    /* renamed from: f  reason: collision with root package name */
    public OffsetDateTime f31907f;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: g  reason: collision with root package name */
    public String f31908g;
    @a
    @c(alternate = {"History"}, value = "history")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<BrowserSharedCookieHistory> f31909h;
    @a
    @c(alternate = {"HostOnly"}, value = "hostOnly")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f31910i;
    @a
    @c(alternate = {"HostOrDomain"}, value = "hostOrDomain")

    /* renamed from: j  reason: collision with root package name */
    public String f31911j;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: k  reason: collision with root package name */
    public IdentitySet f31912k;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f31913l;
    @a
    @c(alternate = {"Path"}, value = "path")

    /* renamed from: m  reason: collision with root package name */
    public String f31914m;
    @a
    @c(alternate = {"SourceEnvironment"}, value = "sourceEnvironment")

    /* renamed from: n  reason: collision with root package name */
    public BrowserSharedCookieSourceEnvironment f31915n;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: o  reason: collision with root package name */
    public BrowserSharedCookieStatus f31916o;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
