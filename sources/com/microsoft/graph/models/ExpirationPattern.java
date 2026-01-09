package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ExpirationPattern implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f33730a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f33731b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: c  reason: collision with root package name */
    public Duration f33732c;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f33733d;
    @a
    @c(alternate = {"Type"}, value = "type")

    /* renamed from: e  reason: collision with root package name */
    public ExpirationPatternType f33734e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f33731b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
