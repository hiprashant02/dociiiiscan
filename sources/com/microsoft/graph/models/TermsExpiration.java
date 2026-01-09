package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class TermsExpiration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f37767a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f37768b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Frequency"}, value = "frequency")

    /* renamed from: c  reason: collision with root package name */
    public Duration f37769c;
    @a
    @c(alternate = {"StartDateTime"}, value = "startDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f37770d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f37768b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
