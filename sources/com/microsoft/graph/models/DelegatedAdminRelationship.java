package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.microsoft.graph.requests.DelegatedAdminAccessAssignmentCollectionPage;
import com.microsoft.graph.requests.DelegatedAdminRelationshipOperationCollectionPage;
import com.microsoft.graph.requests.DelegatedAdminRelationshipRequestCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import javax.xml.datatype.Duration;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class DelegatedAdminRelationship extends Entity {
    @a
    @c(alternate = {"AccessDetails"}, value = "accessDetails")

    /* renamed from: d  reason: collision with root package name */
    public DelegatedAdminAccessDetails f32764d;
    @a
    @c(alternate = {"ActivatedDateTime"}, value = "activatedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f32765e;
    @a
    @c(alternate = {"AutoExtendDuration"}, value = "autoExtendDuration")

    /* renamed from: f  reason: collision with root package name */
    public Duration f32766f;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: g  reason: collision with root package name */
    public OffsetDateTime f32767g;
    @a
    @c(alternate = {"Customer"}, value = "customer")

    /* renamed from: h  reason: collision with root package name */
    public DelegatedAdminRelationshipCustomerParticipant f32768h;
    @a
    @c(alternate = {"DisplayName"}, value = "displayName")

    /* renamed from: i  reason: collision with root package name */
    public String f32769i;
    @a
    @c(alternate = {"Duration"}, value = IronSourceConstants.EVENTS_DURATION)

    /* renamed from: j  reason: collision with root package name */
    public Duration f32770j;
    @a
    @c(alternate = {"EndDateTime"}, value = "endDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f32771k;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f32772l;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: m  reason: collision with root package name */
    public DelegatedAdminRelationshipStatus f32773m;
    @a
    @c(alternate = {"AccessAssignments"}, value = "accessAssignments")

    /* renamed from: n  reason: collision with root package name */
    public DelegatedAdminAccessAssignmentCollectionPage f32774n;
    @a
    @c(alternate = {"Operations"}, value = "operations")

    /* renamed from: o  reason: collision with root package name */
    public DelegatedAdminRelationshipOperationCollectionPage f32775o;
    @a
    @c(alternate = {"Requests"}, value = "requests")

    /* renamed from: p  reason: collision with root package name */
    public DelegatedAdminRelationshipRequestCollectionPage f32776p;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("accessAssignments")) {
            this.f32774n = (DelegatedAdminAccessAssignmentCollectionPage) g0Var.b(kVar.s("accessAssignments"), DelegatedAdminAccessAssignmentCollectionPage.class);
        }
        if (kVar.v("operations")) {
            this.f32775o = (DelegatedAdminRelationshipOperationCollectionPage) g0Var.b(kVar.s("operations"), DelegatedAdminRelationshipOperationCollectionPage.class);
        }
        if (kVar.v("requests")) {
            this.f32776p = (DelegatedAdminRelationshipRequestCollectionPage) g0Var.b(kVar.s("requests"), DelegatedAdminRelationshipRequestCollectionPage.class);
        }
    }
}
