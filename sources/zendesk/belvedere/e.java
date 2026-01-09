package zendesk.belvedere;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;
import androidx.fragment.app.Fragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import zendesk.belvedere.b;
import zendesk.belvedere.v;
/* compiled from: ImageStream.java */
/* loaded from: classes5.dex */
public class e extends Fragment {

    /* renamed from: a  reason: collision with root package name */
    private WeakReference<q> f55934a = new WeakReference<>(null);

    /* renamed from: b  reason: collision with root package name */
    private List<WeakReference<b>> f55935b = new ArrayList();

    /* renamed from: c  reason: collision with root package name */
    private List<WeakReference<d>> f55936c = new ArrayList();

    /* renamed from: d  reason: collision with root package name */
    private List<WeakReference<c>> f55937d = new ArrayList();

    /* renamed from: e  reason: collision with root package name */
    private o f55938e = null;

    /* renamed from: f  reason: collision with root package name */
    private b.c f55939f = null;

    /* renamed from: g  reason: collision with root package name */
    private boolean f55940g = false;

    /* renamed from: h  reason: collision with root package name */
    private v f55941h;

    /* renamed from: i  reason: collision with root package name */
    private zendesk.belvedere.d<List<t>> f55942i;

    /* compiled from: ImageStream.java */
    /* loaded from: classes5.dex */
    class a extends zendesk.belvedere.d<List<t>> {
        a() {
        }

        @Override // zendesk.belvedere.d
        public void success(List<t> list) {
            ArrayList arrayList = new ArrayList(list.size());
            for (t tVar : list) {
                if (tVar.l() <= e.this.f55939f.f() || e.this.f55939f.f() == -1) {
                    arrayList.add(tVar);
                }
            }
            if (arrayList.size() != list.size()) {
                Toast.makeText(e.this.getContext(), zendesk.belvedere.ui.R$string.belvedere_image_stream_file_too_large, 0).show();
            }
            e.this.y(arrayList);
        }
    }

    /* compiled from: ImageStream.java */
    /* loaded from: classes5.dex */
    public interface b {
        void onDismissed();

        void onMediaDeselected(List<t> list);

        void onMediaSelected(List<t> list);

        void onVisible();
    }

    /* compiled from: ImageStream.java */
    /* loaded from: classes5.dex */
    public interface c {
        void onScroll(int i10, int i11, float f10);
    }

    /* compiled from: ImageStream.java */
    /* loaded from: classes5.dex */
    public interface d {
        void a(List<t> list);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void B(int i10, int i11, float f10) {
        for (WeakReference<c> weakReference : this.f55937d) {
            c cVar = weakReference.get();
            if (cVar != null) {
                cVar.onScroll(i10, i11, f10);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void C() {
        for (WeakReference<b> weakReference : this.f55935b) {
            b bVar = weakReference.get();
            if (bVar != null) {
                bVar.onVisible();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void D(List<String> list, v.c cVar) {
        this.f55941h.d(this, list, cVar);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void E(o oVar, b.c cVar) {
        this.f55938e = oVar;
        if (cVar != null) {
            this.f55939f = cVar;
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void F(q qVar) {
        this.f55934a = new WeakReference<>(qVar);
    }

    public boolean G() {
        return this.f55940g;
    }

    public void dismiss() {
        if (v()) {
            this.f55938e.dismiss();
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        this.f55942i = new a();
        zendesk.belvedere.a.c(requireContext()).e(i10, i11, intent, this.f55942i, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setRetainInstance(true);
        this.f55941h = new v();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        o oVar = this.f55938e;
        if (oVar != null) {
            oVar.dismiss();
            this.f55940g = true;
            return;
        }
        this.f55940g = false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onRequestPermissionsResult(int i10, String[] strArr, int[] iArr) {
        if (!this.f55941h.j(i10, strArr, iArr)) {
            super.onRequestPermissionsResult(i10, strArr, iArr);
        }
    }

    public void r(b bVar) {
        this.f55935b.add(new WeakReference<>(bVar));
    }

    public void s(c cVar) {
        this.f55937d.add(new WeakReference<>(cVar));
    }

    public q t() {
        return this.f55934a.get();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void u(List<s> list, v.d dVar) {
        this.f55941h.i(this, list, dVar);
    }

    public boolean v() {
        if (this.f55938e != null) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void w() {
        this.f55942i = null;
        for (WeakReference<b> weakReference : this.f55935b) {
            b bVar = weakReference.get();
            if (bVar != null) {
                bVar.onDismissed();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void x(List<t> list) {
        for (WeakReference<b> weakReference : this.f55935b) {
            b bVar = weakReference.get();
            if (bVar != null) {
                bVar.onMediaDeselected(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void y(List<t> list) {
        for (WeakReference<b> weakReference : this.f55935b) {
            b bVar = weakReference.get();
            if (bVar != null) {
                bVar.onMediaSelected(list);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void z(List<t> list) {
        for (WeakReference<d> weakReference : this.f55936c) {
            d dVar = weakReference.get();
            if (dVar != null) {
                dVar.a(list);
            }
        }
    }
}
