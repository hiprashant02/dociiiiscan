package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PresenceStatusMessage implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35879a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35880b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExpiryDateTime"}, value = "expiryDateTime")

    /* renamed from: c  reason: collision with root package name */
    public DateTimeTimeZone f35881c;
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: d  reason: collision with root package name */
    public ItemBody f35882d;
    @a
    @c(alternate = {"PublishedDateTime"}, value = "publishedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f35883e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35880b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
