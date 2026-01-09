package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.requests.EducationOutcomeCollectionPage;
import com.microsoft.graph.requests.EducationSubmissionResourceCollectionPage;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class EducationSubmission extends Entity {
    @a
    @c(alternate = {"ReassignedBy"}, value = "reassignedBy")

    /* renamed from: d  reason: collision with root package name */
    public IdentitySet f33552d;
    @a
    @c(alternate = {"ReassignedDateTime"}, value = "reassignedDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f33553e;
    @a
    @c(alternate = {"Recipient"}, value = "recipient")

    /* renamed from: f  reason: collision with root package name */
    public EducationSubmissionRecipient f33554f;
    @a
    @c(alternate = {"ResourcesFolderUrl"}, value = "resourcesFolderUrl")

    /* renamed from: g  reason: collision with root package name */
    public String f33555g;
    @a
    @c(alternate = {"ReturnedBy"}, value = "returnedBy")

    /* renamed from: h  reason: collision with root package name */
    public IdentitySet f33556h;
    @a
    @c(alternate = {"ReturnedDateTime"}, value = "returnedDateTime")

    /* renamed from: i  reason: collision with root package name */
    public OffsetDateTime f33557i;
    @a
    @c(alternate = {"Status"}, value = "status")

    /* renamed from: j  reason: collision with root package name */
    public EducationSubmissionStatus f33558j;
    @a
    @c(alternate = {"SubmittedBy"}, value = "submittedBy")

    /* renamed from: k  reason: collision with root package name */
    public IdentitySet f33559k;
    @a
    @c(alternate = {"SubmittedDateTime"}, value = "submittedDateTime")

    /* renamed from: l  reason: collision with root package name */
    public OffsetDateTime f33560l;
    @a
    @c(alternate = {"UnsubmittedBy"}, value = "unsubmittedBy")

    /* renamed from: m  reason: collision with root package name */
    public IdentitySet f33561m;
    @a
    @c(alternate = {"UnsubmittedDateTime"}, value = "unsubmittedDateTime")

    /* renamed from: n  reason: collision with root package name */
    public OffsetDateTime f33562n;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: o  reason: collision with root package name */
    public String f33563o;
    @a
    @c(alternate = {"Outcomes"}, value = "outcomes")

    /* renamed from: p  reason: collision with root package name */
    public EducationOutcomeCollectionPage f33564p;
    @a
    @c(alternate = {"Resources"}, value = "resources")

    /* renamed from: q  reason: collision with root package name */
    public EducationSubmissionResourceCollectionPage f33565q;
    @a
    @c(alternate = {"SubmittedResources"}, value = "submittedResources")

    /* renamed from: r  reason: collision with root package name */
    public EducationSubmissionResourceCollectionPage f33566r;

    @Override // com.microsoft.graph.models.Entity, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
        if (kVar.v("outcomes")) {
            this.f33564p = (EducationOutcomeCollectionPage) g0Var.b(kVar.s("outcomes"), EducationOutcomeCollectionPage.class);
        }
        if (kVar.v("resources")) {
            this.f33565q = (EducationSubmissionResourceCollectionPage) g0Var.b(kVar.s("resources"), EducationSubmissionResourceCollectionPage.class);
        }
        if (kVar.v("submittedResources")) {
            this.f33566r = (EducationSubmissionResourceCollectionPage) g0Var.b(kVar.s("submittedResources"), EducationSubmissionResourceCollectionPage.class);
        }
    }
}
