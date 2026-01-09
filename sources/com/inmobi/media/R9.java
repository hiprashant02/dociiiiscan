package com.inmobi.media;

import android.content.Context;
import com.squareup.picasso.Callback;
import com.squareup.picasso.Picasso;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Proxy;
import java.util.ArrayList;
/* loaded from: classes4.dex */
public final class R9 {

    /* renamed from: b  reason: collision with root package name */
    public static volatile Picasso f21936b;

    /* renamed from: a  reason: collision with root package name */
    public static final R9 f21935a = new R9();

    /* renamed from: c  reason: collision with root package name */
    public static final Object f21937c = new Object();

    /* renamed from: d  reason: collision with root package name */
    public static final ArrayList f21938d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    public static final Q9 f21939e = new Q9();

    public static final /* synthetic */ String d() {
        return "R9";
    }

    public static final WeakReference a(R9 r92, Context context) {
        r92.getClass();
        int size = f21938d.size();
        for (int i10 = 0; i10 < size; i10++) {
            ArrayList arrayList = f21938d;
            Context context2 = (Context) ((WeakReference) arrayList.get(i10)).get();
            if (context2 != null && kotlin.jvm.internal.r.b(context2, context)) {
                return (WeakReference) arrayList.get(i10);
            }
        }
        return null;
    }

    public final Picasso a(Context context) {
        WeakReference weakReference;
        Picasso picasso;
        kotlin.jvm.internal.r.g(context, "context");
        synchronized (f21937c) {
            int size = f21938d.size();
            int i10 = 0;
            while (true) {
                if (i10 >= size) {
                    weakReference = null;
                    break;
                }
                ArrayList arrayList = f21938d;
                Context context2 = (Context) ((WeakReference) arrayList.get(i10)).get();
                if (context2 != null && kotlin.jvm.internal.r.b(context2, context)) {
                    weakReference = (WeakReference) arrayList.get(i10);
                    break;
                }
                i10++;
            }
            if (weakReference == null) {
                f21938d.add(new WeakReference(context));
            }
            picasso = f21936b;
            if (picasso == null) {
                picasso = new Picasso.Builder(context).build();
                f21936b = picasso;
                Kb.a(context, f21939e);
            }
        }
        kotlin.jvm.internal.r.f(picasso, "synchronized(...)");
        return picasso;
    }

    public final Object a(InvocationHandler connectionCallbackHandler) {
        kotlin.jvm.internal.r.g(connectionCallbackHandler, "connectionCallbackHandler");
        try {
            return Proxy.newProxyInstance(Callback.class.getClassLoader(), new Class[]{Callback.class}, connectionCallbackHandler);
        } catch (Exception unused) {
            return null;
        }
    }
}
