package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AutomaticRepliesSetting implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31712a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31713b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ExternalAudience"}, value = "externalAudience")

    /* renamed from: c  reason: collision with root package name */
    public ExternalAudienceScope f31714c;
    @a
    @c(alternate = {"ExternalReplyMessage"}, value = "externalReplyMessage")

    /* renamed from: d  reason: collision with root package name */
    public String f31715d;
    @a
    @c(alternate = {"InternalReplyMessage"}, value = "internalReplyMessage")

    /* renamed from: e  reason: collision with root package name */
    public String f31716e;
    @a
    @c(alternate = {"ScheduledEndDateTime"}, value = "scheduledEndDateTime")

    /* renamed from: f  reason: collision with root package name */
    public DateTimeTimeZone f31717f;
    @a
    @c(alternate = {"ScheduledStartDateTime"}, value = "scheduledStartDateTime")

    /* renamed from: g  reason: collision with root package name */
    public DateTimeTimeZone f31718g;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: h  reason: collision with root package name */
    public AutomaticRepliesStatus f31719h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31713b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
