package com.inmobi.media;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.os.Handler;
import android.os.Looper;
import android.text.TextUtils;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.C0853d9;
import com.inmobi.media.C1047q8;
import com.squareup.picasso.Callback;
import com.squareup.picasso.RequestCreator;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Stack;
/* renamed from: com.inmobi.media.d9  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C0853d9 {

    /* renamed from: c  reason: collision with root package name */
    public static final HashMap f22403c;

    /* renamed from: d  reason: collision with root package name */
    public static volatile WeakReference f22404d;

    /* renamed from: e  reason: collision with root package name */
    public static WeakReference f22405e;

    /* renamed from: f  reason: collision with root package name */
    public static int f22406f;

    /* renamed from: g  reason: collision with root package name */
    public static int f22407g;

    /* renamed from: a  reason: collision with root package name */
    public int f22408a;

    /* renamed from: b  reason: collision with root package name */
    public final HashMap f22409b;

    static {
        HashMap i10;
        i10 = yj.m0.i(xj.u.a(C0942j8.class, (byte) 0), xj.u.a(Ib.class, (byte) 1), xj.u.a(Hb.class, (byte) 2), xj.u.a(J7.class, (byte) 3), xj.u.a(ImageView.class, (byte) 6), xj.u.a(M8.class, (byte) 7), xj.u.a(P8.class, (byte) 4), xj.u.a(Button.class, (byte) 5), xj.u.a(C1088t8.class, (byte) 8), xj.u.a(Ya.class, (byte) 9), xj.u.a(C1140x4.class, (byte) 10));
        f22403c = i10;
        f22405e = new WeakReference(null);
        f22406f = 1;
        f22407g = 1;
    }

    public C0853d9(Context context) {
        HashMap i10;
        f22405e = new WeakReference(context);
        i10 = yj.m0.i(xj.u.a((byte) 0, new W8(this)), xj.u.a((byte) 3, new S8(this)), xj.u.a((byte) 1, new C0823b9(this)), xj.u.a((byte) 2, new X8(this)), xj.u.a((byte) 6, new V8(this)), xj.u.a((byte) 10, new U8(this)), xj.u.a((byte) 7, new C0808a9(this)), xj.u.a((byte) 4, new Y8(this)), xj.u.a((byte) 5, new T8(this)), xj.u.a((byte) 8, new Z8(this)), xj.u.a((byte) 9, new C0838c9(this)));
        this.f22409b = i10;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:32:0x006c, code lost:
        if (r3.equals("IMAGE") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:39:0x0080, code lost:
        if (r3.equals("ICON") == false) goto L54;
     */
    /* JADX WARN: Code restructure failed: missing block: B:41:0x0083, code lost:
        r3 = 6;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View a(android.content.Context r9, com.inmobi.media.D7 r10, com.inmobi.commons.core.configs.AdConfig r11) {
        /*
            Method dump skipped, instructions count: 278
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C0853d9.a(android.content.Context, com.inmobi.media.D7, com.inmobi.commons.core.configs.AdConfig):android.view.View");
    }

    public final void b(View view) {
        byte b10;
        Byte b11 = (Byte) f22403c.get(view.getClass());
        if (b11 != null) {
            b10 = b11.byteValue();
        } else {
            b10 = -1;
        }
        if (-1 == b10) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            view.toString();
            return;
        }
        R8 r82 = (R8) this.f22409b.get(Byte.valueOf(b10));
        if (r82 == null) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            return;
        }
        if (this.f22408a >= 300) {
            int i10 = 0;
            R8 r83 = null;
            for (Map.Entry entry : this.f22409b.entrySet()) {
                R8 r84 = (R8) entry.getValue();
                if (r84.f21931a.size() > i10) {
                    i10 = r84.f21931a.size();
                    r83 = r84;
                }
            }
            if (r83 != null && r83.f21931a.size() > 0) {
                yj.w.A(r83.f21931a);
            }
        }
        r82.a(view);
    }

    public static final void a(C0853d9 c0853d9, Button button, D7 d72) {
        c0853d9.getClass();
        E7 e72 = d72.f21388d;
        kotlin.jvm.internal.r.e(e72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeCtaAsset.NativeCtaAssetStyle");
        K7 k72 = (K7) e72;
        button.setLayoutParams(new ViewGroup.LayoutParams(N8.a(k72.f21440a.x), N8.a(k72.f21440a.y)));
        Object obj = d72.f21389e;
        button.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        button.setTextSize(1, N8.a(k72.f22714l));
        int parseColor = Color.parseColor("#ff000000");
        try {
            String str = k72.f22716n;
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            parseColor = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e10) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
        button.setTextColor(parseColor);
        int parseColor2 = Color.parseColor("#00000000");
        try {
            parseColor2 = Color.parseColor(k72.a());
        } catch (IllegalArgumentException e11) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            C1127w5 c1127w52 = C1127w5.f23075a;
            C0846d2 event2 = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event2, "event");
            C1127w5.f23078d.a(event2);
        }
        button.setBackgroundColor(parseColor2);
        button.setTextAlignment(4);
        button.setGravity(17);
        N8.a(button, k72.f22717o);
        N8.a(button, k72);
    }

    public static final void a(C0853d9 c0853d9, ImageView imageView, D7 d72) {
        int i10;
        int i11;
        int i12;
        boolean x10;
        String str;
        c0853d9.getClass();
        Object obj = d72.f21389e;
        String str2 = obj instanceof String ? (String) obj : null;
        if (str2 != null) {
            int a10 = N8.a(d72.f21388d.f21440a.x);
            int a11 = N8.a(d72.f21388d.f21440a.y);
            String str3 = d72.f21388d.f21446g;
            if (kotlin.jvm.internal.r.b(str3, "aspectFit")) {
                imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
            } else if (kotlin.jvm.internal.r.b(str3, "aspectFill")) {
                imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
            } else {
                imageView.setScaleType(ImageView.ScaleType.FIT_XY);
            }
            Context context = (Context) f22405e.get();
            if (context != null && a10 > 0 && a11 > 0) {
                int length = str2.length() - 1;
                int i13 = 0;
                boolean z10 = false;
                while (i13 <= length) {
                    boolean z11 = kotlin.jvm.internal.r.i(str2.charAt(!z10 ? i13 : length), 32) <= 0;
                    if (z10) {
                        if (!z11) {
                            break;
                        }
                        length--;
                    } else if (z11) {
                        i13++;
                    } else {
                        z10 = true;
                    }
                }
                if (str2.subSequence(i13, length + 1).toString().length() > 0) {
                    R9 r92 = R9.f21935a;
                    RequestCreator load = r92.a(context).load(str2);
                    Object a12 = r92.a(new Q8(context, imageView, d72));
                    kotlin.jvm.internal.r.e(a12, "null cannot be cast to non-null type com.squareup.picasso.Callback");
                    load.into(imageView, (Callback) a12);
                    x10 = kotlin.text.u.x("cross_button", d72.f21386b, true);
                    if (x10 && ((str = d72.f21400p) == null || str.length() == 0)) {
                        new Handler(Looper.getMainLooper()).postDelayed(new O8(context, imageView), 2000L);
                    }
                }
            }
            H7 h72 = d72.f21402r;
            if (h72 == null || !kotlin.jvm.internal.r.b("line", h72.f21388d.f21444e)) {
                i10 = 0;
                i11 = 0;
                i12 = 0;
            } else {
                E7 e72 = h72.f21388d;
                int i14 = e72.f21442c.x == d72.f21388d.f21442c.x ? 1 : 0;
                i11 = N8.a(e72.f21440a.x) == N8.a(d72.f21388d.f21440a.x) + d72.f21388d.f21442c.x ? 1 : 0;
                i12 = N8.a(h72.f21388d.f21442c.y) == N8.a(d72.f21388d.f21442c.y) ? 1 : 0;
                r3 = N8.a(h72.f21388d.f21440a.y) == N8.a(d72.f21388d.f21442c.y) + N8.a(d72.f21388d.f21440a.y) ? 1 : 0;
                if (N8.a(h72.f21388d.f21440a.x) == N8.a(d72.f21388d.f21440a.x)) {
                    i10 = r3;
                    i11 = 1;
                    r3 = 1;
                } else {
                    i10 = r3;
                    r3 = i14;
                }
            }
            imageView.setPaddingRelative(r3, i12, i11, i10);
            N8.a(imageView, d72.f21388d);
        }
    }

    public static final void a(C0853d9 c0853d9, TextView textView, D7 d72) {
        c0853d9.getClass();
        E7 e72 = d72.f21388d;
        kotlin.jvm.internal.r.e(e72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTextAsset.NativeTextAssetStyle");
        C0987m8 c0987m8 = (C0987m8) e72;
        textView.setLayoutParams(new ViewGroup.LayoutParams(N8.a(c0987m8.f21440a.x), N8.a(c0987m8.f21440a.y)));
        Object obj = d72.f21389e;
        textView.setText(obj instanceof CharSequence ? (CharSequence) obj : null);
        textView.setTypeface(Typeface.DEFAULT);
        byte b10 = c0987m8.f22715m;
        if (b10 == 0) {
            textView.setGravity(8388627);
        } else if (b10 == 1) {
            textView.setGravity(8388629);
        } else if (b10 == 2) {
            textView.setGravity(17);
        } else {
            textView.setGravity(8388627);
        }
        textView.setTextSize(1, N8.a(c0987m8.f22714l));
        int parseColor = Color.parseColor("#ff000000");
        try {
            String str = c0987m8.f22716n;
            Locale US = Locale.US;
            kotlin.jvm.internal.r.f(US, "US");
            String lowerCase = str.toLowerCase(US);
            kotlin.jvm.internal.r.f(lowerCase, "this as java.lang.String).toLowerCase(locale)");
            parseColor = Color.parseColor(lowerCase);
        } catch (IllegalArgumentException e10) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            C1127w5 c1127w5 = C1127w5.f23075a;
            C0846d2 event = new C0846d2(e10);
            kotlin.jvm.internal.r.g(event, "event");
            C1127w5.f23078d.a(event);
        }
        textView.setTextColor(parseColor);
        int parseColor2 = Color.parseColor("#00000000");
        try {
            parseColor2 = Color.parseColor(c0987m8.a());
        } catch (IllegalArgumentException e11) {
            kotlin.jvm.internal.r.f("d9", "TAG");
            C1127w5 c1127w52 = C1127w5.f23075a;
            C0846d2 event2 = new C0846d2(e11);
            kotlin.jvm.internal.r.g(event2, "event");
            C1127w5.f23078d.a(event2);
        }
        textView.setBackgroundColor(parseColor2);
        textView.setTextAlignment(1);
        N8.a(textView, c0987m8.f22717o);
        textView.setEllipsize(TextUtils.TruncateAt.END);
        textView.setHorizontallyScrolling(true);
        textView.setFocusable(true);
        textView.setFocusableInTouchMode(true);
        N8.a(textView, c0987m8);
    }

    public final void a(View view) {
        kotlin.jvm.internal.r.g(view, "view");
        if (!(view instanceof C0942j8) && !(view instanceof J7)) {
            b(view);
            return;
        }
        J7 j72 = (J7) view;
        if (j72.getChildCount() == 0) {
            b(view);
            return;
        }
        Stack stack = new Stack();
        stack.push(j72);
        while (!stack.isEmpty()) {
            J7 j73 = (J7) stack.pop();
            int childCount = j73.getChildCount();
            while (true) {
                childCount--;
                if (-1 < childCount) {
                    View childAt = j73.getChildAt(childCount);
                    j73.removeViewAt(childCount);
                    if (childAt instanceof J7) {
                        stack.push(childAt);
                    } else {
                        kotlin.jvm.internal.r.d(childAt);
                        b(childAt);
                    }
                }
            }
            kotlin.jvm.internal.r.d(j73);
            b(j73);
        }
    }

    public static void a(final C1088t8 c1088t8, D7 d72) {
        long a10;
        c1088t8.setVisibility(4);
        kotlin.jvm.internal.r.e(d72, "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeTimerAsset");
        final C1047q8 c1047q8 = (C1047q8) d72;
        C1032p8 c1032p8 = c1047q8.f22847x;
        C1017o8 c1017o8 = c1032p8.f22824a;
        C1017o8 c1017o82 = c1032p8.f22825b;
        if (c1017o8 != null) {
            try {
                a10 = c1017o8.a();
            } catch (Exception e10) {
                kotlin.jvm.internal.r.f("d9", "TAG");
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
                return;
            }
        } else {
            a10 = 0;
        }
        long a11 = c1017o82 != null ? c1017o82.a() : 0L;
        if (a11 >= 0) {
            c1088t8.setTimerValue(a11);
            new Handler(Looper.getMainLooper()).postDelayed(new Runnable() { // from class: af.i5
                @Override // java.lang.Runnable
                public final void run() {
                    C0853d9.a(C1047q8.this, c1088t8);
                }
            }, a10 * 1000);
        }
    }

    public static final void a(C1047q8 timerAsset, C1088t8 timerView) {
        kotlin.jvm.internal.r.g(timerAsset, "$timerAsset");
        kotlin.jvm.internal.r.g(timerView, "$timerView");
        if (f22405e.get() != null) {
            if (timerAsset.f22848y) {
                timerView.setVisibility(0);
            }
            timerView.d();
        }
    }
}
