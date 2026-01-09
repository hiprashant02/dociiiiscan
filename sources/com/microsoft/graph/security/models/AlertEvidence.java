package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxItem;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AlertEvidence implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f39388a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f39389b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: c  reason: collision with root package name */
    public OffsetDateTime f39390c;
    @a
    @c(alternate = {"DetailedRoles"}, value = "detailedRoles")

    /* renamed from: d  reason: collision with root package name */
    public List<String> f39391d;
    @a
    @c(alternate = {"RemediationStatus"}, value = "remediationStatus")

    /* renamed from: e  reason: collision with root package name */
    public EvidenceRemediationStatus f39392e;
    @a
    @c(alternate = {"RemediationStatusDetails"}, value = "remediationStatusDetails")

    /* renamed from: f  reason: collision with root package name */
    public String f39393f;
    @a
    @c(alternate = {"Roles"}, value = "roles")

    /* renamed from: g  reason: collision with root package name */
    public List<EvidenceRole> f39394g;
    @a
    @c(alternate = {"Tags"}, value = BoxItem.FIELD_TAGS)

    /* renamed from: h  reason: collision with root package name */
    public List<String> f39395h;
    @a
    @c(alternate = {"Verdict"}, value = "verdict")

    /* renamed from: i  reason: collision with root package name */
    public EvidenceVerdict f39396i;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f39389b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
