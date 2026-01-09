package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxComment;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BrowserSharedCookieHistory implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31917a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31918b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Comment"}, value = BoxComment.TYPE)

    /* renamed from: c  reason: collision with root package name */
    public String f31919c;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: d  reason: collision with root package name */
    public String f31920d;
    @a
    @c(alternate = {"HostOnly"}, value = "hostOnly")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f31921e;
    @a
    @c(alternate = {"HostOrDomain"}, value = "hostOrDomain")

    /* renamed from: f  reason: collision with root package name */
    public String f31922f;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: g  reason: collision with root package name */
    public IdentitySet f31923g;
    @a
    @c(alternate = {"Path"}, value = "path")

    /* renamed from: h  reason: collision with root package name */
    public String f31924h;
    @a
    @c(alternate = {"PublishedDateTime"}, value = "publishedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f31925i;
    @a
    @c(alternate = {"SourceEnvironment"}, value = "sourceEnvironment")

    /* renamed from: j  reason: collision with root package name */
    public BrowserSharedCookieSourceEnvironment f31926j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31918b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
