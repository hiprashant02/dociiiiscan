package com.microsoft.graph.models;

import com.google.android.gms.ads.RequestConfiguration;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RgbColor implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36501a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36502b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"B"}, value = "b")

    /* renamed from: c  reason: collision with root package name */
    public Byte f36503c;
    @a
    @c(alternate = {RequestConfiguration.MAX_AD_CONTENT_RATING_G}, value = "g")

    /* renamed from: d  reason: collision with root package name */
    public Byte f36504d;
    @a
    @c(alternate = {"R"}, value = "r")

    /* renamed from: e  reason: collision with root package name */
    public Byte f36505e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36502b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
