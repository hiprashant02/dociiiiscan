package s7;

import android.content.Context;
import com.cv.docscanner.R;
import com.cv.lufick.common.misc.ExportModeEnum;
import java.util.Iterator;
import s7.a;
import w7.e;
/* compiled from: GDLProcessRenderer.java */
/* loaded from: classes2.dex */
public class d implements a.InterfaceC0698a {

    /* renamed from: b  reason: collision with root package name */
    public int f52305b;

    /* renamed from: c  reason: collision with root package name */
    public int f52306c;

    /* renamed from: d  reason: collision with root package name */
    private b f52307d;

    /* renamed from: e  reason: collision with root package name */
    private boolean f52308e;

    /* renamed from: g  reason: collision with root package name */
    private boolean f52310g;

    /* renamed from: h  reason: collision with root package name */
    Context f52311h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f52312i = false;

    /* renamed from: a  reason: collision with root package name */
    public l7.e<s7.a> f52304a = new a();

    /* renamed from: f  reason: collision with root package name */
    private ExportModeEnum f52309f = ExportModeEnum.getDefault();

    /* compiled from: GDLProcessRenderer.java */
    /* loaded from: classes2.dex */
    class a extends l7.e<s7.a> {
        a() {
        }
    }

    /* compiled from: GDLProcessRenderer.java */
    /* loaded from: classes2.dex */
    public interface b {
        void e();
    }

    public d(Context context, int i10, int i11) {
        this.f52310g = false;
        this.f52311h = context;
        this.f52305b = i10;
        this.f52306c = i11;
        this.f52310g = false;
    }

    @Override // s7.a.InterfaceC0698a
    public void a(s7.a aVar) {
        b bVar = this.f52307d;
        if (bVar != null) {
            bVar.e();
        }
    }

    public to.c b() {
        return c().c();
    }

    public com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b c() {
        return com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(this.f52311h);
    }

    public void d() {
        Iterator<s7.a> it2 = this.f52304a.iterator();
        while (it2.hasNext()) {
            s7.a next = it2.next();
            next.d();
            c().l(next);
        }
        this.f52304a.clear();
    }

    public x6.a e(x6.a aVar, boolean z10) {
        if (this.f52312i) {
            return aVar;
        }
        return f(aVar, z10, false);
    }

    public x6.a f(x6.a aVar, boolean z10, boolean z11) {
        this.f52308e = z11;
        Iterator<s7.a> it2 = this.f52304a.iterator();
        while (it2.hasNext()) {
            s7.a next = it2.next();
            next.f52295n = this.f52308e;
            next.w(this.f52309f);
            next.t(this.f52310g);
            if (z11 || !this.f52310g || (next instanceof w7.a)) {
                aVar = next.s(aVar);
                if (z11) {
                    b().m(new e.b(R.string.applying_changes, 50 / this.f52304a.f()));
                }
            }
        }
        return aVar;
    }

    public void g(boolean z10) {
        this.f52310g = z10;
    }

    public void h(b bVar) {
        this.f52307d = bVar;
    }

    public final void i(boolean z10) {
        Iterator<s7.a> it2 = this.f52304a.iterator();
        while (it2.hasNext()) {
            it2.next().i(z10);
        }
    }

    public void j(ExportModeEnum exportModeEnum) {
        this.f52309f = exportModeEnum;
        Iterator<s7.a> it2 = this.f52304a.iterator();
        while (it2.hasNext()) {
            it2.next().w(this.f52309f);
        }
    }

    @SafeVarargs
    public final void k(Class<? extends s7.a>... clsArr) {
        this.f52304a.clear();
        for (Class<? extends s7.a> cls : clsArr) {
            s7.a newInstance = cls.newInstance();
            newInstance.z(c());
            newInstance.g(c());
            newInstance.y(this.f52305b, this.f52306c);
            newInstance.u(this);
            c().j(newInstance);
            this.f52304a.d(newInstance);
        }
    }

    public final void l(int i10, int i11) {
        this.f52305b = i10;
        this.f52306c = i11;
        Iterator<s7.a> it2 = this.f52304a.iterator();
        while (it2.hasNext()) {
            it2.next().y(i10, i11);
        }
    }
}
