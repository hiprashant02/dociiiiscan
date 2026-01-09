package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class KubernetesServicePort implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39810a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39811b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AppProtocol"}, value = "appProtocol")

    /* renamed from: c  reason: collision with root package name */
    public String f39812c;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: d  reason: collision with root package name */
    public String f39813d;
    @a
    @c(alternate = {"NodePort"}, value = "nodePort")

    /* renamed from: e  reason: collision with root package name */
    public Integer f39814e;
    @a
    @c(alternate = {"Port"}, value = "port")

    /* renamed from: f  reason: collision with root package name */
    public Integer f39815f;
    @a
    @c(alternate = {"Protocol"}, value = b9.i.C)

    /* renamed from: g  reason: collision with root package name */
    public ContainerPortProtocol f39816g;
    @a
    @c(alternate = {"TargetPort"}, value = "targetPort")

    /* renamed from: h  reason: collision with root package name */
    public String f39817h;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39811b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
