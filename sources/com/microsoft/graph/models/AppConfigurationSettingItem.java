package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AppConfigurationSettingItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31284a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31285b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppConfigKey"}, value = "appConfigKey")

    /* renamed from: c  reason: collision with root package name */
    public String f31286c;
    @a
    @c(alternate = {"AppConfigKeyType"}, value = "appConfigKeyType")

    /* renamed from: d  reason: collision with root package name */
    public MdmAppConfigKeyType f31287d;
    @a
    @c(alternate = {"AppConfigKeyValue"}, value = "appConfigKeyValue")

    /* renamed from: e  reason: collision with root package name */
    public String f31288e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31285b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
