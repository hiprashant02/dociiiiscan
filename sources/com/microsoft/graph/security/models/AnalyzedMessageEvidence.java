package com.microsoft.graph.security.models;

import com.box.androidsdk.content.models.BoxUser;
import com.google.gson.k;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import java.util.List;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class AnalyzedMessageEvidence extends AlertEvidence {
    @a
    @c(alternate = {"Urn"}, value = "urn")
    public String A;
    @a
    @c(alternate = {"AntiSpamDirection"}, value = "antiSpamDirection")

    /* renamed from: j  reason: collision with root package name */
    public String f39401j;
    @a
    @c(alternate = {"AttachmentsCount"}, value = "attachmentsCount")

    /* renamed from: k  reason: collision with root package name */
    public Long f39402k;
    @a
    @c(alternate = {"DeliveryAction"}, value = "deliveryAction")

    /* renamed from: l  reason: collision with root package name */
    public String f39403l;
    @a
    @c(alternate = {"DeliveryLocation"}, value = "deliveryLocation")

    /* renamed from: m  reason: collision with root package name */
    public String f39404m;
    @a
    @c(alternate = {"InternetMessageId"}, value = "internetMessageId")

    /* renamed from: n  reason: collision with root package name */
    public String f39405n;
    @a
    @c(alternate = {"Language"}, value = BoxUser.FIELD_LANGUAGE)

    /* renamed from: o  reason: collision with root package name */
    public String f39406o;
    @a
    @c(alternate = {"NetworkMessageId"}, value = "networkMessageId")

    /* renamed from: p  reason: collision with root package name */
    public String f39407p;
    @a
    @c(alternate = {"P1Sender"}, value = "p1Sender")

    /* renamed from: q  reason: collision with root package name */
    public EmailSender f39408q;
    @a
    @c(alternate = {"P2Sender"}, value = "p2Sender")

    /* renamed from: r  reason: collision with root package name */
    public EmailSender f39409r;
    @a
    @c(alternate = {"ReceivedDateTime"}, value = "receivedDateTime")

    /* renamed from: s  reason: collision with root package name */
    public OffsetDateTime f39410s;
    @a
    @c(alternate = {"RecipientEmailAddress"}, value = "recipientEmailAddress")

    /* renamed from: t  reason: collision with root package name */
    public String f39411t;
    @a
    @c(alternate = {"SenderIp"}, value = "senderIp")

    /* renamed from: u  reason: collision with root package name */
    public String f39412u;
    @a
    @c(alternate = {"Subject"}, value = "subject")

    /* renamed from: v  reason: collision with root package name */
    public String f39413v;
    @a
    @c(alternate = {"ThreatDetectionMethods"}, value = "threatDetectionMethods")

    /* renamed from: w  reason: collision with root package name */
    public List<String> f39414w;
    @a
    @c(alternate = {"Threats"}, value = "threats")

    /* renamed from: x  reason: collision with root package name */
    public List<String> f39415x;
    @a
    @c(alternate = {"UrlCount"}, value = "urlCount")

    /* renamed from: y  reason: collision with root package name */
    public Long f39416y;
    @a
    @c(alternate = {"Urls"}, value = "urls")

    /* renamed from: z  reason: collision with root package name */
    public List<String> f39417z;

    @Override // com.microsoft.graph.security.models.AlertEvidence, com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
