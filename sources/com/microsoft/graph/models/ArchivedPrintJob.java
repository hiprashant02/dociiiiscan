package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class ArchivedPrintJob implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f31412a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f31413b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AcquiredByPrinter"}, value = "acquiredByPrinter")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f31414c;
    @a
    @c(alternate = {"AcquiredDateTime"}, value = "acquiredDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f31415d;
    @a
    @c(alternate = {"CompletionDateTime"}, value = "completionDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f31416e;
    @a
    @c(alternate = {"CopiesPrinted"}, value = "copiesPrinted")

    /* renamed from: f  reason: collision with root package name */
    public Integer f31417f;
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: g  reason: collision with root package name */
    public UserIdentity f31418g;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: h  reason: collision with root package name */
    public OffsetDateTime f31419h;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: i  reason: collision with root package name */
    public String f31420i;
    @a
    @c(alternate = {"PrinterId"}, value = "printerId")

    /* renamed from: j  reason: collision with root package name */
    public String f31421j;
    @a
    @c(alternate = {"PrinterName"}, value = "printerName")

    /* renamed from: k  reason: collision with root package name */
    public String f31422k;
    @a
    @c(alternate = {"ProcessingState"}, value = "processingState")

    /* renamed from: l  reason: collision with root package name */
    public PrintJobProcessingState f31423l;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f31413b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
