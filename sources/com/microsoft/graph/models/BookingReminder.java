package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import com.microsoft.identity.common.adal.internal.AuthenticationConstants;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class BookingReminder implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31841a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31842b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {AuthenticationConstants.BUNDLE_MESSAGE}, value = "message")

    /* renamed from: c  reason: collision with root package name */
    public String f31843c;
    @a
    @c(alternate = {"Offset"}, value = "offset")

    /* renamed from: d  reason: collision with root package name */
    public Duration f31844d;
    @a
    @c(alternate = {"Recipients"}, value = "recipients")

    /* renamed from: e  reason: collision with root package name */
    public BookingReminderRecipients f31845e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31842b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
