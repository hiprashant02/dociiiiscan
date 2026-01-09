package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AutomaticRepliesMailTips implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31706a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31707b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: c  reason: collision with root package name */
    public String f31708c;
    @a
    @c(alternate = {"MessageLanguage"}, value = "messageLanguage")

    /* renamed from: d  reason: collision with root package name */
    public LocaleInfo f31709d;
    @a
    @c(alternate = {"ScheduledEndTime"}, value = "scheduledEndTime")

    /* renamed from: e  reason: collision with root package name */
    public DateTimeTimeZone f31710e;
    @a
    @c(alternate = {"ScheduledStartTime"}, value = "scheduledStartTime")

    /* renamed from: f  reason: collision with root package name */
    public DateTimeTimeZone f31711f;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31707b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
