package x3;

import android.content.Context;
import android.view.SurfaceHolder;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import x3.e;
/* loaded from: classes.dex */
public class f extends c implements SurfaceHolder.Callback, e {

    /* renamed from: c  reason: collision with root package name */
    private static final ArrayList<a> f54622c = new ArrayList<>();

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<d> f54623a;

    /* renamed from: b  reason: collision with root package name */
    private a f54624b;

    public f(Context context) {
        super(context);
        b();
    }

    private void b() {
        a aVar = new a(this);
        this.f54624b = aVar;
        f54622c.add(aVar);
    }

    @Override // x3.e
    public void Ry(int i10, int i11) {
        ViewGroup.LayoutParams layoutParams = getLayoutParams();
        layoutParams.height = i11;
        layoutParams.width = i10;
        setLayoutParams(layoutParams);
    }

    @Override // x3.e
    public void a(d dVar) {
        this.f54623a = new WeakReference<>(dVar);
        SurfaceHolder holder = getHolder();
        holder.setFormat(-3);
        Iterator<a> it2 = f54622c.iterator();
        while (it2.hasNext()) {
            a next = it2.next();
            if (next != null && next.a() == null) {
                holder.removeCallback(next);
                it2.remove();
            }
        }
        holder.addCallback(this.f54624b);
    }

    @Override // android.view.SurfaceView, android.view.View
    protected void onWindowVisibilityChanged(int i10) {
        super.onWindowVisibilityChanged(i10);
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceChanged(SurfaceHolder surfaceHolder, int i10, int i11, int i12) {
        WeakReference<d> weakReference = this.f54623a;
        if (weakReference != null && weakReference.get() != null) {
            this.f54623a.get().Ry(surfaceHolder, i10, i11, i12);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceCreated(SurfaceHolder surfaceHolder) {
        WeakReference<d> weakReference = this.f54623a;
        if (weakReference != null && weakReference.get() != null) {
            this.f54623a.get().Ry(surfaceHolder);
        }
    }

    @Override // android.view.SurfaceHolder.Callback
    public void surfaceDestroyed(SurfaceHolder surfaceHolder) {
        WeakReference<d> weakReference = this.f54623a;
        if (weakReference != null && weakReference.get() != null) {
            this.f54623a.get().tU(surfaceHolder);
        }
    }

    @Override // x3.e
    public View getView() {
        return this;
    }

    public void setWindowVisibilityChangedListener(e.a aVar) {
    }
}
