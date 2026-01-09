package com.inmobi.media;

import android.os.Handler;
import android.os.Looper;
import android.util.SparseArray;
import com.box.androidsdk.content.models.BoxEvent;
import com.inmobi.media.E1;
import java.lang.ref.WeakReference;
import java.util.Queue;
/* loaded from: classes4.dex */
public abstract class E1 implements Runnable {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f21422b;

    /* renamed from: a  reason: collision with root package name */
    public final String f21421a = E1.class.getSimpleName();

    /* renamed from: c  reason: collision with root package name */
    public final Handler f21423c = new Handler(Looper.getMainLooper());

    public E1(Object obj) {
        this.f21422b = new WeakReference(obj);
    }

    public static final void a(E1 this$0) {
        kotlin.jvm.internal.r.g(this$0, "this$0");
        Object obj = this$0.f21422b.get();
        if (obj != null) {
            A a10 = A.f21288a;
            int hashCode = obj.hashCode();
            try {
                SparseArray sparseArray = A.f21289b;
                Queue queue = (Queue) sparseArray.get(hashCode);
                if (queue != null) {
                    queue.poll();
                    E1 e12 = (E1) queue.peek();
                    if (queue.size() > 0 && e12 != null) {
                        try {
                            A.f21290c.execute(e12);
                        } catch (OutOfMemoryError unused) {
                            e12.c();
                        }
                    }
                    if (queue.size() == 0) {
                        sparseArray.remove(hashCode);
                    }
                }
            } catch (Exception e10) {
                C1127w5 c1127w5 = C1127w5.f23075a;
                C1127w5.f23078d.a(AbstractC0834c5.a(e10, BoxEvent.TYPE));
            }
        }
    }

    public abstract void a();

    public final void b() {
        this.f21423c.post(new Runnable() { // from class: af.m
            @Override // java.lang.Runnable
            public final void run() {
                E1.a(E1.this);
            }
        });
    }

    public void c() {
        String TAG = this.f21421a;
        kotlin.jvm.internal.r.f(TAG, "TAG");
        I6.a((byte) 1, TAG, "Could not execute runnable due to OutOfMemory.");
        Object obj = this.f21422b.get();
        if (obj != null) {
            A a10 = A.f21288a;
            int hashCode = obj.hashCode();
            SparseArray sparseArray = A.f21289b;
            sparseArray.remove(hashCode);
            kotlin.jvm.internal.r.f("A", "TAG");
            sparseArray.size();
        }
    }

    @Override // java.lang.Runnable
    public final void run() {
        a();
        b();
    }
}
