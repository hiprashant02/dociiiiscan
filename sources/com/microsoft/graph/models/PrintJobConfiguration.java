package com.microsoft.graph.models;

import com.google.gson.k;
import com.ironsource.b9;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrintJobConfiguration implements f0 {
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f35922a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f35923b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"Collate"}, value = "collate")

    /* renamed from: c  reason: collision with root package name */
    public Boolean f35924c;
    @a
    @c(alternate = {"ColorMode"}, value = "colorMode")

    /* renamed from: d  reason: collision with root package name */
    public PrintColorMode f35925d;
    @a
    @c(alternate = {"Copies"}, value = "copies")

    /* renamed from: e  reason: collision with root package name */
    public Integer f35926e;
    @a
    @c(alternate = {"Dpi"}, value = "dpi")

    /* renamed from: f  reason: collision with root package name */
    public Integer f35927f;
    @a
    @c(alternate = {"DuplexMode"}, value = "duplexMode")

    /* renamed from: g  reason: collision with root package name */
    public PrintDuplexMode f35928g;
    @a
    @c(alternate = {"FeedOrientation"}, value = "feedOrientation")

    /* renamed from: h  reason: collision with root package name */
    public PrinterFeedOrientation f35929h;
    @a
    @c(alternate = {"Finishings"}, value = "finishings")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<PrintFinishing> f35930i;
    @a
    @c(alternate = {"FitPdfToPage"}, value = "fitPdfToPage")

    /* renamed from: j  reason: collision with root package name */
    public Boolean f35931j;
    @a
    @c(alternate = {"InputBin"}, value = "inputBin")

    /* renamed from: k  reason: collision with root package name */
    public String f35932k;
    @a
    @c(alternate = {"Margin"}, value = "margin")

    /* renamed from: l  reason: collision with root package name */
    public PrintMargin f35933l;
    @a
    @c(alternate = {"MediaSize"}, value = "mediaSize")

    /* renamed from: m  reason: collision with root package name */
    public String f35934m;
    @a
    @c(alternate = {"MediaType"}, value = "mediaType")

    /* renamed from: n  reason: collision with root package name */
    public String f35935n;
    @a
    @c(alternate = {"MultipageLayout"}, value = "multipageLayout")

    /* renamed from: o  reason: collision with root package name */
    public PrintMultipageLayout f35936o;
    @a
    @c(alternate = {"Orientation"}, value = b9.h.f23634n)

    /* renamed from: p  reason: collision with root package name */
    public PrintOrientation f35937p;
    @a
    @c(alternate = {"OutputBin"}, value = "outputBin")

    /* renamed from: q  reason: collision with root package name */
    public String f35938q;
    @a
    @c(alternate = {"PageRanges"}, value = "pageRanges")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<IntegerRange> f35939r;
    @a
    @c(alternate = {"PagesPerSheet"}, value = "pagesPerSheet")

    /* renamed from: s  reason: collision with root package name */
    public Integer f35940s;
    @a
    @c(alternate = {"Quality"}, value = "quality")

    /* renamed from: t  reason: collision with root package name */
    public PrintQuality f35941t;
    @a
    @c(alternate = {"Scaling"}, value = "scaling")

    /* renamed from: u  reason: collision with root package name */
    public PrintScaling f35942u;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f35923b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
