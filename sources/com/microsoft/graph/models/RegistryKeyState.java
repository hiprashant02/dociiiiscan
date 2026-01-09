package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RegistryKeyState implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36333a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36334b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Hive"}, value = "hive")

    /* renamed from: c  reason: collision with root package name */
    public RegistryHive f36335c;
    @a
    @c(alternate = {"Key"}, value = b9.h.W)

    /* renamed from: d  reason: collision with root package name */
    public String f36336d;
    @a
    @c(alternate = {"OldKey"}, value = "oldKey")

    /* renamed from: e  reason: collision with root package name */
    public String f36337e;
    @a
    @c(alternate = {"OldValueData"}, value = "oldValueData")

    /* renamed from: f  reason: collision with root package name */
    public String f36338f;
    @a
    @c(alternate = {"OldValueName"}, value = "oldValueName")

    /* renamed from: g  reason: collision with root package name */
    public String f36339g;
    @a
    @c(alternate = {"Operation"}, value = "operation")

    /* renamed from: h  reason: collision with root package name */
    public RegistryOperation f36340h;
    @a
    @c(alternate = {"ProcessId"}, value = "processId")

    /* renamed from: i  reason: collision with root package name */
    public Integer f36341i;
    @a
    @c(alternate = {"ValueData"}, value = "valueData")

    /* renamed from: j  reason: collision with root package name */
    public String f36342j;
    @a
    @c(alternate = {"ValueName"}, value = "valueName")

    /* renamed from: k  reason: collision with root package name */
    public String f36343k;
    @a
    @c(alternate = {"ValueType"}, value = "valueType")

    /* renamed from: l  reason: collision with root package name */
    public RegistryValueType f36344l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36334b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
