package com.ironsource.mediationsdk;

import com.ironsource.f5;
import com.ironsource.mediationsdk.IronSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
/* loaded from: classes4.dex */
public final class i {

    /* renamed from: a  reason: collision with root package name */
    private final IronSource.AD_UNIT f25694a;

    /* renamed from: b  reason: collision with root package name */
    private final ArrayList<f5> f25695b;

    /* renamed from: c  reason: collision with root package name */
    private boolean f25696c;

    /* renamed from: d  reason: collision with root package name */
    private String f25697d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f25698e;

    /* renamed from: f  reason: collision with root package name */
    private Map<String, Object> f25699f;

    /* renamed from: g  reason: collision with root package name */
    private List<String> f25700g;

    /* renamed from: h  reason: collision with root package name */
    private int f25701h;

    /* renamed from: i  reason: collision with root package name */
    private h f25702i;

    /* renamed from: j  reason: collision with root package name */
    private IronSourceSegment f25703j;

    /* renamed from: k  reason: collision with root package name */
    private String f25704k;

    /* renamed from: l  reason: collision with root package name */
    private ISBannerSize f25705l;

    /* renamed from: m  reason: collision with root package name */
    private boolean f25706m;

    /* renamed from: n  reason: collision with root package name */
    private boolean f25707n;

    /* renamed from: o  reason: collision with root package name */
    private boolean f25708o;

    /* renamed from: p  reason: collision with root package name */
    private String f25709p;

    /* renamed from: q  reason: collision with root package name */
    private String f25710q;

    /* renamed from: r  reason: collision with root package name */
    private Boolean f25711r;

    public i(IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        this.f25694a = adUnit;
        this.f25695b = new ArrayList<>();
        this.f25697d = "";
        this.f25699f = new HashMap();
        this.f25700g = new ArrayList();
        this.f25701h = -1;
        this.f25704k = "";
    }

    public final IronSource.AD_UNIT a() {
        return this.f25694a;
    }

    public final String b() {
        return this.f25710q;
    }

    public final IronSource.AD_UNIT c() {
        return this.f25694a;
    }

    public final String d() {
        return this.f25709p;
    }

    public final h e() {
        return this.f25702i;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof i) && this.f25694a == ((i) obj).f25694a) {
            return true;
        }
        return false;
    }

    public final ISBannerSize f() {
        return this.f25705l;
    }

    public final Map<String, Object> g() {
        return this.f25699f;
    }

    public int hashCode() {
        return this.f25694a.hashCode();
    }

    public final String i() {
        return this.f25697d;
    }

    public final ArrayList<f5> j() {
        return this.f25695b;
    }

    public final List<String> k() {
        return this.f25700g;
    }

    public final IronSourceSegment m() {
        return this.f25703j;
    }

    public final int n() {
        return this.f25701h;
    }

    public final boolean o() {
        return this.f25707n;
    }

    public final boolean p() {
        return this.f25708o;
    }

    public final String q() {
        return this.f25704k;
    }

    public final boolean r() {
        return this.f25706m;
    }

    public final boolean s() {
        return this.f25698e;
    }

    public final Boolean t() {
        return this.f25711r;
    }

    public String toString() {
        return "AuctionRequestParams(adUnit=" + this.f25694a + ')';
    }

    public final boolean u() {
        return this.f25696c;
    }

    public final i a(IronSource.AD_UNIT adUnit) {
        kotlin.jvm.internal.r.g(adUnit, "adUnit");
        return new i(adUnit);
    }

    public final void b(String str) {
        this.f25709p = str;
    }

    public final void c(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f25697d = str;
    }

    public final void d(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
        this.f25704k = str;
    }

    public final void e(boolean z10) {
        this.f25708o = z10;
    }

    public static /* synthetic */ i a(i iVar, IronSource.AD_UNIT ad_unit, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            ad_unit = iVar.f25694a;
        }
        return iVar.a(ad_unit);
    }

    public final void b(boolean z10) {
        this.f25698e = z10;
    }

    public final void c(boolean z10) {
        this.f25696c = z10;
    }

    public final void d(boolean z10) {
        this.f25707n = z10;
    }

    public final void a(int i10) {
        this.f25701h = i10;
    }

    public final void a(f5 instanceInfo) {
        kotlin.jvm.internal.r.g(instanceInfo, "instanceInfo");
        this.f25695b.add(instanceInfo);
    }

    public final void a(ISBannerSize iSBannerSize) {
        this.f25705l = iSBannerSize;
    }

    public final void a(IronSourceSegment ironSourceSegment) {
        this.f25703j = ironSourceSegment;
    }

    public final void a(h hVar) {
        this.f25702i = hVar;
    }

    public final void a(Boolean bool) {
        this.f25711r = bool;
    }

    public final void a(String str) {
        this.f25710q = str;
    }

    public final void a(List<String> list) {
        kotlin.jvm.internal.r.g(list, "<set-?>");
        this.f25700g = list;
    }

    public final void a(Map<String, Object> map) {
        kotlin.jvm.internal.r.g(map, "<set-?>");
        this.f25699f = map;
    }

    public final void a(boolean z10) {
        this.f25706m = z10;
    }

    public static /* synthetic */ void h() {
    }

    public static /* synthetic */ void l() {
    }
}
