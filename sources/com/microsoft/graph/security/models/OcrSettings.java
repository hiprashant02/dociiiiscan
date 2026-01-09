package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.f4;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class OcrSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39847a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39848b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsEnabled"}, value = "isEnabled")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f39849c;
    @a
    @c(alternate = {"MaxImageSize"}, value = "maxImageSize")

    /* renamed from: d  reason: collision with root package name */
    public Integer f39850d;
    @a
    @c(alternate = {"Timeout"}, value = f4.f24321f)

    /* renamed from: e  reason: collision with root package name */
    public Duration f39851e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39848b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
