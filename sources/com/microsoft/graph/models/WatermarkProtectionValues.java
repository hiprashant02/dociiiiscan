package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class WatermarkProtectionValues implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f38602a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f38603b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsEnabledForContentSharing"}, value = "isEnabledForContentSharing")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f38604c;
    @a
    @c(alternate = {"IsEnabledForVideo"}, value = "isEnabledForVideo")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f38605d;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f38603b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
