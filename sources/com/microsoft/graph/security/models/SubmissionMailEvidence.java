package com.microsoft.graph.security.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class SubmissionMailEvidence extends AlertEvidence {
    @a
    @c(alternate = {"NetworkMessageId"}, value = "networkMessageId")

    /* renamed from: j  reason: collision with root package name */
    public String f39959j;
    @a
    @c(alternate = {"Recipient"}, value = "recipient")

    /* renamed from: k  reason: collision with root package name */
    public String f39960k;
    @a
    @c(alternate = {"ReportType"}, value = "reportType")

    /* renamed from: l  reason: collision with root package name */
    public String f39961l;
    @a
    @c(alternate = {"Sender"}, value = "sender")

    /* renamed from: m  reason: collision with root package name */
    public String f39962m;
    @a
    @c(alternate = {"SenderIp"}, value = "senderIp")

    /* renamed from: n  reason: collision with root package name */
    public String f39963n;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: o  reason: collision with root package name */
    public String f39964o;
    @a
    @c(alternate = {"SubmissionDateTime"}, value = "submissionDateTime")

    /* renamed from: p  reason: collision with root package name */
    public OffsetDateTime f39965p;
    @a
    @c(alternate = {"SubmissionId"}, value = "submissionId")

    /* renamed from: q  reason: collision with root package name */
    public String f39966q;
    @a
    @c(alternate = {"Submitter"}, value = "submitter")

    /* renamed from: r  reason: collision with root package name */
    public String f39967r;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
