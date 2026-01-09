package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentApprovalSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30765a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30766b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"IsApprovalRequiredForAdd"}, value = "isApprovalRequiredForAdd")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f30767c;
    @a
    @c(alternate = {"IsApprovalRequiredForUpdate"}, value = "isApprovalRequiredForUpdate")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30768d;
    @a
    @c(alternate = {"Stages"}, value = "stages")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<AccessPackageApprovalStage> f30769e;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30766b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
