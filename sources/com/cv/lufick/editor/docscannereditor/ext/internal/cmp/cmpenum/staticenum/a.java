package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpenum.staticenum;
/* compiled from: CurrentActiveMode.java */
/* loaded from: classes2.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public final String f14112a;

    /* renamed from: b  reason: collision with root package name */
    private final int f14113b;

    /* renamed from: c  reason: collision with root package name */
    public static final a f14100c = new a("TRANSFORM");

    /* renamed from: d  reason: collision with root package name */
    public static final a f14101d = new a("CROP");

    /* renamed from: e  reason: collision with root package name */
    public static final a f14102e = new a("FRAME");

    /* renamed from: f  reason: collision with root package name */
    public static final a f14103f = new a("BRUSH");

    /* renamed from: g  reason: collision with root package name */
    public static final a f14104g = new a("DOODLE_BRUSH");

    /* renamed from: i  reason: collision with root package name */
    public static final a f14106i = new a("MARKER_BRUSH");

    /* renamed from: j  reason: collision with root package name */
    public static final a f14107j = new a("FOCUS");

    /* renamed from: k  reason: collision with root package name */
    public static final a f14108k = new a("NORMAL");

    /* renamed from: l  reason: collision with root package name */
    public static final a f14109l = new a("COPY_PASTE");

    /* renamed from: m  reason: collision with root package name */
    public static final a f14110m = new a("STICKER");

    /* renamed from: h  reason: collision with root package name */
    public static final a f14105h = new a("ERASER_BRUSH");

    /* renamed from: n  reason: collision with root package name */
    private static int f14111n = 0;

    protected a(String str) {
        this.f14112a = str;
        int i10 = f14111n;
        f14111n = i10 + 1;
        this.f14113b = i10;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj != null && getClass() == obj.getClass() && this.f14113b == ((a) obj).f14113b) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        String str = this.f14112a;
        if (str != null) {
            return str.hashCode();
        }
        return 0;
    }
}
