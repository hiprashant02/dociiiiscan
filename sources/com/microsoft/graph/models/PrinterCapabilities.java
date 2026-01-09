package com.microsoft.graph.models;

import com.google.gson.k;
import com.microsoft.graph.serializer.f0;
import com.microsoft.graph.serializer.g0;
import md.a;
import md.c;
/* loaded from: classes4.dex */
public class PrinterCapabilities implements f0 {
    @a
    @c(alternate = {"TopMargins"}, value = "topMargins")
    public java.util.List<Integer> A;
    @a
    @c("@odata.type")

    /* renamed from: a  reason: collision with root package name */
    public String f36010a;

    /* renamed from: b  reason: collision with root package name */
    private transient com.microsoft.graph.serializer.a f36011b = new com.microsoft.graph.serializer.a(this);
    @a
    @c(alternate = {"BottomMargins"}, value = "bottomMargins")

    /* renamed from: c  reason: collision with root package name */
    public java.util.List<Integer> f36012c;
    @a
    @c(alternate = {"Collation"}, value = "collation")

    /* renamed from: d  reason: collision with root package name */
    public Boolean f36013d;
    @a
    @c(alternate = {"ColorModes"}, value = "colorModes")

    /* renamed from: e  reason: collision with root package name */
    public java.util.List<PrintColorMode> f36014e;
    @a
    @c(alternate = {"ContentTypes"}, value = "contentTypes")

    /* renamed from: f  reason: collision with root package name */
    public java.util.List<String> f36015f;
    @a
    @c(alternate = {"CopiesPerJob"}, value = "copiesPerJob")

    /* renamed from: g  reason: collision with root package name */
    public IntegerRange f36016g;
    @a
    @c(alternate = {"Dpis"}, value = "dpis")

    /* renamed from: h  reason: collision with root package name */
    public java.util.List<Integer> f36017h;
    @a
    @c(alternate = {"DuplexModes"}, value = "duplexModes")

    /* renamed from: i  reason: collision with root package name */
    public java.util.List<PrintDuplexMode> f36018i;
    @a
    @c(alternate = {"FeedOrientations"}, value = "feedOrientations")

    /* renamed from: j  reason: collision with root package name */
    public java.util.List<PrinterFeedOrientation> f36019j;
    @a
    @c(alternate = {"Finishings"}, value = "finishings")

    /* renamed from: k  reason: collision with root package name */
    public java.util.List<PrintFinishing> f36020k;
    @a
    @c(alternate = {"InputBins"}, value = "inputBins")

    /* renamed from: l  reason: collision with root package name */
    public java.util.List<String> f36021l;
    @a
    @c(alternate = {"IsColorPrintingSupported"}, value = "isColorPrintingSupported")

    /* renamed from: m  reason: collision with root package name */
    public Boolean f36022m;
    @a
    @c(alternate = {"IsPageRangeSupported"}, value = "isPageRangeSupported")

    /* renamed from: n  reason: collision with root package name */
    public Boolean f36023n;
    @a
    @c(alternate = {"LeftMargins"}, value = "leftMargins")

    /* renamed from: o  reason: collision with root package name */
    public java.util.List<Integer> f36024o;
    @a
    @c(alternate = {"MediaColors"}, value = "mediaColors")

    /* renamed from: p  reason: collision with root package name */
    public java.util.List<String> f36025p;
    @a
    @c(alternate = {"MediaSizes"}, value = "mediaSizes")

    /* renamed from: q  reason: collision with root package name */
    public java.util.List<String> f36026q;
    @a
    @c(alternate = {"MediaTypes"}, value = "mediaTypes")

    /* renamed from: r  reason: collision with root package name */
    public java.util.List<String> f36027r;
    @a
    @c(alternate = {"MultipageLayouts"}, value = "multipageLayouts")

    /* renamed from: s  reason: collision with root package name */
    public java.util.List<PrintMultipageLayout> f36028s;
    @a
    @c(alternate = {"Orientations"}, value = "orientations")

    /* renamed from: t  reason: collision with root package name */
    public java.util.List<PrintOrientation> f36029t;
    @a
    @c(alternate = {"OutputBins"}, value = "outputBins")

    /* renamed from: u  reason: collision with root package name */
    public java.util.List<String> f36030u;
    @a
    @c(alternate = {"PagesPerSheet"}, value = "pagesPerSheet")

    /* renamed from: v  reason: collision with root package name */
    public java.util.List<Integer> f36031v;
    @a
    @c(alternate = {"Qualities"}, value = "qualities")

    /* renamed from: w  reason: collision with root package name */
    public java.util.List<PrintQuality> f36032w;
    @a
    @c(alternate = {"RightMargins"}, value = "rightMargins")

    /* renamed from: x  reason: collision with root package name */
    public java.util.List<Integer> f36033x;
    @a
    @c(alternate = {"Scalings"}, value = "scalings")

    /* renamed from: y  reason: collision with root package name */
    public java.util.List<PrintScaling> f36034y;
    @a
    @c(alternate = {"SupportsFitPdfToPage"}, value = "supportsFitPdfToPage")

    /* renamed from: z  reason: collision with root package name */
    public Boolean f36035z;

    @Override // com.microsoft.graph.serializer.f0
    public final com.microsoft.graph.serializer.a c() {
        return this.f36011b;
    }

    @Override // com.microsoft.graph.serializer.f0
    public void d(g0 g0Var, k kVar) {
    }
}
