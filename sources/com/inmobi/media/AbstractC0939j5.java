package com.inmobi.media;

import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.AbstractC0939j5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.atomic.AtomicBoolean;
/* renamed from: com.inmobi.media.j5  reason: case insensitive filesystem */
/* loaded from: classes4.dex */
public abstract class AbstractC0939j5 {

    /* renamed from: a  reason: collision with root package name */
    public static final CopyOnWriteArrayList f22608a = new CopyOnWriteArrayList();

    /* renamed from: b  reason: collision with root package name */
    public static final AtomicBoolean f22609b = new AtomicBoolean(false);

    /* renamed from: c  reason: collision with root package name */
    public static final C0924i5 f22610c = new C0924i5();

    public static void a(G6 finishListener) {
        kotlin.jvm.internal.r.g(finishListener, "finishListener");
        if (!f22609b.getAndSet(true)) {
            b();
        }
        CopyOnWriteArrayList copyOnWriteArrayList = f22608a;
        copyOnWriteArrayList.add(new WeakReference(finishListener));
        try {
            Iterator it2 = copyOnWriteArrayList.iterator();
            while (it2.hasNext()) {
                WeakReference weakReference = (WeakReference) it2.next();
                if (weakReference.get() == null) {
                    f22608a.remove(weakReference);
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
    }

    public static void b() {
        Runnable runnable = new Runnable() { // from class: af.a6
            @Override // java.lang.Runnable
            public final void run() {
                AbstractC0939j5.c();
            }
        };
        ScheduledExecutorService scheduledExecutorService = Xc.f22080a;
        kotlin.jvm.internal.r.g(runnable, "runnable");
        Xc.f22080a.execute(runnable);
    }

    public static final void c() {
        A6 d10 = Db.d();
        C0924i5 listener = f22610c;
        d10.getClass();
        kotlin.jvm.internal.r.g(listener, "listener");
        d10.f21304b = listener;
    }

    public static ArrayList a() {
        ArrayList arrayList = new ArrayList();
        CopyOnWriteArrayList copyOnWriteArrayList = K6.f21617a;
        ArrayList arrayList2 = new ArrayList();
        try {
            Iterator it2 = K6.f21617a.iterator();
            while (it2.hasNext()) {
                Ca ca2 = (Ca) ((WeakReference) it2.next()).get();
                if (ca2 != null) {
                    arrayList2.add(ca2);
                }
            }
        } catch (Exception e10) {
            C1127w5 c1127w5 = C1127w5.f23075a;
            C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
        }
        CopyOnWriteArrayList copyOnWriteArrayList2 = K6.f21617a;
        arrayList2.toString();
        Iterator it3 = arrayList2.iterator();
        while (it3.hasNext()) {
            arrayList.add(new C1119vb((Ca) it3.next()));
        }
        return arrayList;
    }
}
