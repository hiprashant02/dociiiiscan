package com.inmobi.media;

import android.content.Context;
import android.widget.ImageView;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.util.HashMap;
import java.util.Objects;
/* loaded from: classes4.dex */
public final class Q8 implements InvocationHandler {

    /* renamed from: a  reason: collision with root package name */
    public final D7 f21913a;

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21914b;

    /* renamed from: c  reason: collision with root package name */
    public final WeakReference f21915c;

    public Q8(Context context, ImageView imageView, D7 imageAsset) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(imageView, "imageView");
        kotlin.jvm.internal.r.g(imageAsset, "imageAsset");
        this.f21913a = imageAsset;
        this.f21914b = new WeakReference(context);
        this.f21915c = new WeakReference(imageView);
    }

    @Override // java.lang.reflect.InvocationHandler
    public final Object invoke(Object obj, Method method, Object[] objArr) {
        String str;
        boolean x10;
        boolean x11;
        String str2;
        int i10;
        boolean z10;
        HashMap hashMap = C0853d9.f22403c;
        kotlin.jvm.internal.r.f("d9", "access$getTAG$cp(...)");
        Objects.toString(method);
        if (method != null) {
            str = method.getName();
        } else {
            str = null;
        }
        x10 = kotlin.text.u.x("onError", str, true);
        if (x10) {
            Context context = (Context) this.f21914b.get();
            ImageView imageView = (ImageView) this.f21915c.get();
            D7 d72 = this.f21913a;
            if (context != null && imageView != null) {
                String str3 = d72.f21400p;
                x11 = kotlin.text.u.x("cross_button", d72.f21386b, true);
                if (x11) {
                    if (str3 != null) {
                        int length = str3.length() - 1;
                        int i11 = 0;
                        boolean z11 = false;
                        while (i11 <= length) {
                            if (!z11) {
                                i10 = i11;
                            } else {
                                i10 = length;
                            }
                            if (kotlin.jvm.internal.r.i(str3.charAt(i10), 32) <= 0) {
                                z10 = true;
                            } else {
                                z10 = false;
                            }
                            if (!z11) {
                                if (!z10) {
                                    z11 = true;
                                } else {
                                    i11++;
                                }
                            } else if (!z10) {
                                break;
                            } else {
                                length--;
                            }
                        }
                        str2 = AbstractC0926i7.a(length, 1, str3, i11);
                    } else {
                        str2 = null;
                    }
                    if (str2 == null || str2.length() == 0) {
                        N8.a(context, imageView);
                    }
                }
            }
            HashMap hashMap2 = new HashMap();
            hashMap2.put("[ERRORCODE]", "603");
            d72.a("error", hashMap2, (C0971l7) null, (InterfaceC0879f5) null);
        }
        return null;
    }
}
