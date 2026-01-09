package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ManagedAppDiagnosticStatus implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f34700a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f34701b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"MitigationInstruction"}, value = "mitigationInstruction")

    /* renamed from: c  reason: collision with root package name */
    public String f34702c;
    @a
    @c(alternate = {"State"}, value = "state")

    /* renamed from: d  reason: collision with root package name */
    public String f34703d;
    @a
    @c(alternate = {"ValidationName"}, value = "validationName")

    /* renamed from: e  reason: collision with root package name */
    public String f34704e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f34701b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
