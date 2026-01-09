package com.inmobi.media;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
/* loaded from: classes4.dex */
public class D7 {

    /* renamed from: a  reason: collision with root package name */
    public final String f21385a;

    /* renamed from: b  reason: collision with root package name */
    public final String f21386b;

    /* renamed from: c  reason: collision with root package name */
    public final String f21387c;

    /* renamed from: d  reason: collision with root package name */
    public final E7 f21388d;

    /* renamed from: e  reason: collision with root package name */
    public Object f21389e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f21390f;

    /* renamed from: g  reason: collision with root package name */
    public String f21391g;

    /* renamed from: h  reason: collision with root package name */
    public String f21392h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f21393i;

    /* renamed from: j  reason: collision with root package name */
    public byte f21394j;

    /* renamed from: k  reason: collision with root package name */
    public byte f21395k;

    /* renamed from: l  reason: collision with root package name */
    public byte f21396l;

    /* renamed from: m  reason: collision with root package name */
    public byte f21397m;

    /* renamed from: n  reason: collision with root package name */
    public int f21398n;

    /* renamed from: o  reason: collision with root package name */
    public int f21399o;

    /* renamed from: p  reason: collision with root package name */
    public String f21400p;

    /* renamed from: q  reason: collision with root package name */
    public String f21401q;

    /* renamed from: r  reason: collision with root package name */
    public H7 f21402r;

    /* renamed from: s  reason: collision with root package name */
    public final ArrayList f21403s;

    /* renamed from: t  reason: collision with root package name */
    public final HashMap f21404t;

    /* renamed from: u  reason: collision with root package name */
    public Object f21405u;

    /* renamed from: v  reason: collision with root package name */
    public int f21406v;

    /* renamed from: w  reason: collision with root package name */
    public D7 f21407w;

    public D7(String assetId, String assetName, String assetType, E7 assetStyle, List trackers) {
        kotlin.jvm.internal.r.g(assetId, "assetId");
        kotlin.jvm.internal.r.g(assetName, "assetName");
        kotlin.jvm.internal.r.g(assetType, "assetType");
        kotlin.jvm.internal.r.g(assetStyle, "assetStyle");
        kotlin.jvm.internal.r.g(trackers, "trackers");
        this.f21385a = assetId;
        this.f21386b = assetName;
        this.f21387c = assetType;
        this.f21388d = assetStyle;
        this.f21391g = "NO_ACTION";
        this.f21392h = "";
        this.f21397m = (byte) 2;
        this.f21398n = -1;
        this.f21400p = "";
        this.f21401q = "";
        ArrayList arrayList = new ArrayList();
        this.f21403s = arrayList;
        this.f21404t = new HashMap();
        arrayList.addAll(trackers);
    }

    public static void a(C1102u8 tracker, HashMap hashMap, C0971l7 c0971l7, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(tracker, "tracker");
        C1096u2.f22993a.a(C1033p9.a(tracker.f23030d, hashMap), tracker.f23029c, true, c0971l7, V9.f22024b, interfaceC0879f5);
    }

    public static void d(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
    }

    public final void b(byte b10) {
        this.f21397m = b10;
    }

    public final void c(String str) {
        kotlin.jvm.internal.r.g(str, "<set-?>");
    }

    public final void b(int i10) {
        this.f21398n = i10;
    }

    public final void b(String str) {
        String str2;
        if (str != null) {
            int length = str.length() - 1;
            int i10 = 0;
            boolean z10 = false;
            while (i10 <= length) {
                boolean z11 = kotlin.jvm.internal.r.i(str.charAt(!z10 ? i10 : length), 32) <= 0;
                if (z10) {
                    if (!z11) {
                        break;
                    }
                    length--;
                } else if (z11) {
                    i10++;
                } else {
                    z10 = true;
                }
            }
            str2 = str.subSequence(i10, length + 1).toString();
        } else {
            str2 = null;
        }
        this.f21400p = str2;
    }

    public final void a(byte b10) {
        this.f21394j = b10;
    }

    public final void a(int i10) {
        this.f21399o = i10;
    }

    public final void a(H7 h72) {
        this.f21402r = h72;
    }

    public final HashMap a() {
        return this.f21404t;
    }

    public final void a(String eventType, HashMap hashMap, C0971l7 c0971l7, InterfaceC0879f5 interfaceC0879f5) {
        kotlin.jvm.internal.r.g(eventType, "eventType");
        Iterator it2 = this.f21403s.iterator();
        while (it2.hasNext()) {
            C1102u8 c1102u8 = (C1102u8) it2.next();
            if (kotlin.jvm.internal.r.b(eventType, c1102u8.f23028b)) {
                a(c1102u8, hashMap, c0971l7, interfaceC0879f5);
            }
        }
    }

    public /* synthetic */ D7(String str, String str2, String str3, E7 e72, int i10) {
        this((i10 & 1) != 0 ? "" : str, (i10 & 2) != 0 ? "root" : str2, (i10 & 4) != 0 ? "CONTAINER" : str3, (i10 & 8) != 0 ? new E7() : e72, new LinkedList());
    }

    public final void a(String value) {
        kotlin.jvm.internal.r.g(value, "value");
        int length = value.length() - 1;
        int i10 = 0;
        boolean z10 = false;
        while (i10 <= length) {
            boolean z11 = kotlin.jvm.internal.r.i(value.charAt(!z10 ? i10 : length), 32) <= 0;
            if (z10) {
                if (!z11) {
                    break;
                }
                length--;
            } else if (z11) {
                i10++;
            } else {
                z10 = true;
            }
        }
        this.f21401q = value.subSequence(i10, length + 1).toString();
    }
}
