package androidx.core.view;

import android.content.Context;
import android.os.Handler;
import android.view.GestureDetector;
import android.view.MotionEvent;
/* compiled from: GestureDetectorCompat.java */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a  reason: collision with root package name */
    private final a f4973a;

    /* compiled from: GestureDetectorCompat.java */
    /* loaded from: classes.dex */
    interface a {
        boolean a(MotionEvent motionEvent);
    }

    /* compiled from: GestureDetectorCompat.java */
    /* loaded from: classes.dex */
    static class b implements a {

        /* renamed from: a  reason: collision with root package name */
        private final GestureDetector f4974a;

        b(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
            this.f4974a = new GestureDetector(context, onGestureListener, handler);
        }

        @Override // androidx.core.view.w.a
        public boolean a(MotionEvent motionEvent) {
            return this.f4974a.onTouchEvent(motionEvent);
        }
    }

    public w(Context context, GestureDetector.OnGestureListener onGestureListener) {
        this(context, onGestureListener, null);
    }

    public boolean a(MotionEvent motionEvent) {
        return this.f4973a.a(motionEvent);
    }

    public w(Context context, GestureDetector.OnGestureListener onGestureListener, Handler handler) {
        this.f4973a = new b(context, onGestureListener, handler);
    }
}
