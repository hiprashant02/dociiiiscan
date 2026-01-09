package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class Process implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36162a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36163b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"AccountName"}, value = "accountName")

    /* renamed from: c  reason: collision with root package name */
    public String f36164c;
    @a
    @c(alternate = {"CommandLine"}, value = "commandLine")

    /* renamed from: d  reason: collision with root package name */
    public String f36165d;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: e  reason: collision with root package name */
    public OffsetDateTime f36166e;
    @a
    @c(alternate = {"FileHash"}, value = "fileHash")

    /* renamed from: f  reason: collision with root package name */
    public FileHash f36167f;
    @a
    @c(alternate = {"IntegrityLevel"}, value = "integrityLevel")

    /* renamed from: g  reason: collision with root package name */
    public ProcessIntegrityLevel f36168g;
    @a
    @c(alternate = {"IsElevated"}, value = "isElevated")

    /* renamed from: h  reason: collision with root package name */
    public Boolean f36169h;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: i  reason: collision with root package name */
    public String f36170i;
    @a
    @c(alternate = {"ParentProcessCreatedDateTime"}, value = "parentProcessCreatedDateTime")

    /* renamed from: j  reason: collision with root package name */
    public OffsetDateTime f36171j;
    @a
    @c(alternate = {"ParentProcessId"}, value = "parentProcessId")

    /* renamed from: k  reason: collision with root package name */
    public Integer f36172k;
    @a
    @c(alternate = {"ParentProcessName"}, value = "parentProcessName")

    /* renamed from: l  reason: collision with root package name */
    public String f36173l;
    @a
    @c(alternate = {"Path"}, value = "path")

    /* renamed from: m  reason: collision with root package name */
    public String f36174m;
    @a
    @c(alternate = {"ProcessId"}, value = "processId")

    /* renamed from: n  reason: collision with root package name */
    public Integer f36175n;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36163b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
