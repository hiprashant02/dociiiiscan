package eh;

import android.content.Context;
import android.graphics.Canvas;
import android.view.View;
import androidx.core.view.g1;
import java.util.ArrayList;
import java.util.List;
/* compiled from: IconicsAnimatedDrawable.java */
/* loaded from: classes2.dex */
public class a extends dh.c {
    private List<i> F;

    /* compiled from: IconicsAnimatedDrawable.java */
    /* loaded from: classes2.dex */
    public static class b {

        /* renamed from: a  reason: collision with root package name */
        private boolean f42034a;

        /* renamed from: b  reason: collision with root package name */
        private View f42035b;

        /* renamed from: c  reason: collision with root package name */
        private a f42036c;

        /* renamed from: d  reason: collision with root package name */
        private View.OnAttachStateChangeListener f42037d;

        /* compiled from: IconicsAnimatedDrawable.java */
        /* renamed from: eh.a$b$a  reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        class View$OnAttachStateChangeListenerC0518a implements View.OnAttachStateChangeListener {

            /* compiled from: IconicsAnimatedDrawable.java */
            /* renamed from: eh.a$b$a$a  reason: collision with other inner class name */
            /* loaded from: classes2.dex */
            class RunnableC0519a implements Runnable {

                /* renamed from: a  reason: collision with root package name */
                final /* synthetic */ View f42039a;

                RunnableC0519a(View view) {
                    this.f42039a = view;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if (b.this.f42034a && b.this.f42036c != null) {
                        this.f42039a.invalidateDrawable(b.this.f42036c);
                        g1.h0(this.f42039a, this);
                    }
                }
            }

            View$OnAttachStateChangeListenerC0518a() {
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewAttachedToWindow(View view) {
                b.this.f42034a = true;
                g1.h0(view, new RunnableC0519a(view));
            }

            @Override // android.view.View.OnAttachStateChangeListener
            public void onViewDetachedFromWindow(View view) {
                b.this.f42034a = false;
            }
        }

        public void d(View view, a aVar) {
            e();
            if (view != null && aVar != null) {
                this.f42035b = view;
                this.f42036c = aVar;
                if (g1.S(view)) {
                    this.f42037d.onViewAttachedToWindow(view);
                }
                view.addOnAttachStateChangeListener(this.f42037d);
            }
        }

        public void e() {
            this.f42036c = null;
            View view = this.f42035b;
            if (view != null) {
                view.removeOnAttachStateChangeListener(this.f42037d);
                this.f42035b = null;
            }
            this.f42034a = false;
        }

        private b() {
            this.f42034a = false;
            this.f42037d = new View$OnAttachStateChangeListenerC0518a();
        }
    }

    public a(Context context) {
        super(context);
        this.F = new ArrayList();
    }

    public b W(View view) {
        b bVar = new b();
        bVar.d(view, this);
        return bVar;
    }

    public a X(i iVar) {
        if (iVar == null) {
            return this;
        }
        iVar.g(this);
        this.F.add(iVar);
        return this;
    }

    public a Y(i... iVarArr) {
        if (iVarArr != null && iVarArr.length != 0) {
            for (i iVar : iVarArr) {
                X(iVar);
            }
        }
        return this;
    }

    @Override // dh.c, android.graphics.drawable.Drawable
    public void draw(Canvas canvas) {
        for (int i10 = 0; i10 < this.F.size(); i10++) {
            this.F.get(i10).f(canvas, this.f41474e, this.f41476g, this.f41475f, this.f41478i);
        }
        super.draw(canvas);
        for (int size = this.F.size() - 1; size >= 0; size--) {
            this.F.get(size).e(canvas);
        }
    }

    @Override // dh.c, android.graphics.drawable.Drawable
    public int getAlpha() {
        return this.f41474e.b();
    }
}
