package com.microsoft.graph.models;

import com.box.androidsdk.content.models.BoxFolder;
import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import java.time.OffsetDateTime;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class RemoteItem implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36369a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36370b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"CreatedBy"}, value = "createdBy")

    /* renamed from: c  reason: collision with root package name */
    public IdentitySet f36371c;
    @a
    @c(alternate = {"CreatedDateTime"}, value = "createdDateTime")

    /* renamed from: d  reason: collision with root package name */
    public OffsetDateTime f36372d;
    @a
    @c(alternate = {"File"}, value = "file")

    /* renamed from: e  reason: collision with root package name */
    public File f36373e;
    @a
    @c(alternate = {"FileSystemInfo"}, value = "fileSystemInfo")

    /* renamed from: f  reason: collision with root package name */
    public FileSystemInfo f36374f;
    @a
    @c(alternate = {"Folder"}, value = BoxFolder.TYPE)

    /* renamed from: g  reason: collision with root package name */
    public Folder f36375g;
    @a
    @c(alternate = {"Id"}, value = "id")

    /* renamed from: h  reason: collision with root package name */
    public String f36376h;
    @a
    @c(alternate = {"Image"}, value = "image")

    /* renamed from: i  reason: collision with root package name */
    public Image f36377i;
    @a
    @c(alternate = {"LastModifiedBy"}, value = "lastModifiedBy")

    /* renamed from: j  reason: collision with root package name */
    public IdentitySet f36378j;
    @a
    @c(alternate = {"LastModifiedDateTime"}, value = "lastModifiedDateTime")

    /* renamed from: k  reason: collision with root package name */
    public OffsetDateTime f36379k;
    @a
    @c(alternate = {"Name"}, value = "name")

    /* renamed from: l  reason: collision with root package name */
    public String f36380l;
    @a
    @c(alternate = {"Package"}, value = "package")

    /* renamed from: m  reason: collision with root package name */
    public Package f36381m;
    @a
    @c(alternate = {"ParentReference"}, value = "parentReference")

    /* renamed from: n  reason: collision with root package name */
    public ItemReference f36382n;
    @a
    @c(alternate = {"Shared"}, value = "shared")

    /* renamed from: o  reason: collision with root package name */
    public Shared f36383o;
    @a
    @c(alternate = {"SharepointIds"}, value = "sharepointIds")

    /* renamed from: p  reason: collision with root package name */
    public SharepointIds f36384p;
    @a
    @c(alternate = {"Size"}, value = "size")

    /* renamed from: q  reason: collision with root package name */
    public Long f36385q;
    @a
    @c(alternate = {"SpecialFolder"}, value = "specialFolder")

    /* renamed from: r  reason: collision with root package name */
    public SpecialFolder f36386r;
    @a
    @c(alternate = {"Video"}, value = "video")

    /* renamed from: s  reason: collision with root package name */
    public Video f36387s;
    @a
    @c(alternate = {"WebDavUrl"}, value = "webDavUrl")

    /* renamed from: t  reason: collision with root package name */
    public String f36388t;
    @a
    @c(alternate = {"WebUrl"}, value = "webUrl")

    /* renamed from: u  reason: collision with root package name */
    public String f36389u;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36370b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
