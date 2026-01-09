package com.ironsource;

import android.os.Looper;
import android.util.Log;
/* loaded from: classes4.dex */
public final class p4 {

    /* renamed from: a  reason: collision with root package name */
    public static final a f26594a = new a(null);

    /* loaded from: classes4.dex */
    public static final class a {
        private a() {
        }

        public /* synthetic */ a(kotlin.jvm.internal.j jVar) {
            this();
        }

        public final void a() {
            if (kotlin.jvm.internal.r.b(Looper.myLooper(), Looper.getMainLooper())) {
                Log.e("AssertThread", "ALERT UI THREAD: " + Thread.currentThread().getStackTrace()[4].getMethodName());
            }
        }
    }

    public static final void a() {
        f26594a.a();
    }
}
