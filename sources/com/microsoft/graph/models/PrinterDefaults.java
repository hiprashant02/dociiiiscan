package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrinterDefaults implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36038a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36039b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"ColorMode"}, value = "colorMode")

    /* renamed from: c  reason: collision with root package name */
    public PrintColorMode f36040c;
    @a
    @c(alternate = {"ContentType"}, value = "contentType")

    /* renamed from: d  reason: collision with root package name */
    public String f36041d;
    @a
    @c(alternate = {"CopiesPerJob"}, value = "copiesPerJob")

    /* renamed from: e  reason: collision with root package name */
    public Integer f36042e;
    @a
    @c(alternate = {"Dpi"}, value = "dpi")

    /* renamed from: f  reason: collision with root package name */
    public Integer f36043f;
    @a
    @c(alternate = {"DuplexMode"}, value = "duplexMode")

    /* renamed from: g  reason: collision with root package name */
    public PrintDuplexMode f36044g;
    @a
    @c(alternate = {"Finishings"}, value = "finishings")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<PrintFinishing> f36045h;
    @a
    @c(alternate = {"FitPdfToPage"}, value = "fitPdfToPage")

    /* renamed from: i  reason: collision with root package name */
    public Boolean f36046i;
    @a
    @c(alternate = {"InputBin"}, value = "inputBin")

    /* renamed from: j  reason: collision with root package name */
    public String f36047j;
    @a
    @c(alternate = {"MediaColor"}, value = "mediaColor")

    /* renamed from: k  reason: collision with root package name */
    public String f36048k;
    @a
    @c(alternate = {"MediaSize"}, value = "mediaSize")

    /* renamed from: l  reason: collision with root package name */
    public String f36049l;
    @a
    @c(alternate = {"MediaType"}, value = "mediaType")

    /* renamed from: m  reason: collision with root package name */
    public String f36050m;
    @a
    @c(alternate = {"MultipageLayout"}, value = "multipageLayout")

    /* renamed from: n  reason: collision with root package name */
    public PrintMultipageLayout f36051n;
    @a
    @c(alternate = {"Orientation"}, value = b9.h.f23634n)

    /* renamed from: o  reason: collision with root package name */
    public PrintOrientation f36052o;
    @a
    @c(alternate = {"OutputBin"}, value = "outputBin")

    /* renamed from: p  reason: collision with root package name */
    public String f36053p;
    @a
    @c(alternate = {"PagesPerSheet"}, value = "pagesPerSheet")

    /* renamed from: q  reason: collision with root package name */
    public Integer f36054q;
    @a
    @c(alternate = {"Quality"}, value = "quality")

    /* renamed from: r  reason: collision with root package name */
    public PrintQuality f36055r;
    @a
    @c(alternate = {"Scaling"}, value = "scaling")

    /* renamed from: s  reason: collision with root package name */
    public PrintScaling f36056s;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36039b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
