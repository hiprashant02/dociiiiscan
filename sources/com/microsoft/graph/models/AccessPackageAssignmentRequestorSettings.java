package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AccessPackageAssignmentRequestorSettings implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f30814a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f30815b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AllowCustomAssignmentSchedule"}, value = "allowCustomAssignmentSchedule")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f30816c;
    @a
    @c(alternate = {"EnableOnBehalfRequestorsToAddAccess"}, value = "enableOnBehalfRequestorsToAddAccess")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f30817d;
    @a
    @c(alternate = {"EnableOnBehalfRequestorsToRemoveAccess"}, value = "enableOnBehalfRequestorsToRemoveAccess")

    /* renamed from: e  reason: collision with root package name */
    public Boolean f30818e;
    @a
    @c(alternate = {"EnableOnBehalfRequestorsToUpdateAccess"}, value = "enableOnBehalfRequestorsToUpdateAccess")

    /* renamed from: f  reason: collision with root package name */
    public Boolean f30819f;
    @a
    @c(alternate = {"EnableTargetsToSelfAddAccess"}, value = "enableTargetsToSelfAddAccess")

    /* renamed from: g  reason: collision with root package name */
    public Boolean f30820g;
    @a
    @c(alternate = {"EnableTargetsToSelfRemoveAccess"}, value = "enableTargetsToSelfRemoveAccess")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f30821h;
    @a
    @c(alternate = {"EnableTargetsToSelfUpdateAccess"}, value = "enableTargetsToSelfUpdateAccess")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f30822i;
    @a
    @c(alternate = {"OnBehalfRequestors"}, value = "onBehalfRequestors")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<SubjectSet> f30823j;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f30815b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
