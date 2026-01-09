package zendesk.belvedere;

import android.os.Build;
import android.view.View;
import android.view.ViewGroup;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import zendesk.belvedere.f;
import zendesk.belvedere.i;
import zendesk.belvedere.v;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: ImageStreamPresenter.java */
/* loaded from: classes5.dex */
public class m {

    /* renamed from: a  reason: collision with root package name */
    private final k f55975a;

    /* renamed from: b  reason: collision with root package name */
    private final l f55976b;

    /* renamed from: c  reason: collision with root package name */
    private final zendesk.belvedere.e f55977c;

    /* renamed from: d  reason: collision with root package name */
    private final f.b f55978d = new e();

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamPresenter.java */
    /* loaded from: classes5.dex */
    public class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            m.this.f55976b.h(m.this.f55975a.a(), m.this.f55977c);
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamPresenter.java */
    /* loaded from: classes5.dex */
    public class b implements View.OnClickListener {
        b() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            if (Build.VERSION.SDK_INT >= 33) {
                m.this.m();
            } else {
                m.this.f55976b.h(m.this.f55975a.l(), m.this.f55977c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamPresenter.java */
    /* loaded from: classes5.dex */
    public class c implements v.c {
        c() {
        }

        @Override // zendesk.belvedere.v.c
        public void a(Map<String, Boolean> map) {
            for (Map.Entry<String, Boolean> entry : map.entrySet()) {
                if (!Objects.equals(entry.getKey(), "android.permission.READ_MEDIA_AUDIO") || !entry.getValue().booleanValue()) {
                    m.this.h();
                } else {
                    m.this.f55976b.h(m.this.f55975a.l(), m.this.f55977c);
                }
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    /* compiled from: ImageStreamPresenter.java */
    /* loaded from: classes5.dex */
    public class d implements View.OnClickListener {
        d() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            z.d(new WeakReference(m.this.f55977c.getActivity()));
        }
    }

    /* compiled from: ImageStreamPresenter.java */
    /* loaded from: classes5.dex */
    class e implements f.b {
        e() {
        }

        @Override // zendesk.belvedere.f.b
        public boolean a(i.b bVar) {
            t d10 = bVar.d();
            long b10 = m.this.f55975a.b();
            if ((d10 != null && d10.l() <= b10) || b10 == -1) {
                bVar.f(!bVar.e());
                List p10 = m.this.p(d10, bVar.e());
                m.this.f55976b.i(p10.size());
                m.this.f55976b.a(p10.size());
                ArrayList arrayList = new ArrayList();
                arrayList.add(d10);
                if (bVar.e()) {
                    m.this.f55977c.y(arrayList);
                    return true;
                }
                m.this.f55977c.x(arrayList);
                return true;
            }
            m.this.f55976b.e(zendesk.belvedere.ui.R$string.belvedere_image_stream_file_too_large);
            return false;
        }

        @Override // zendesk.belvedere.f.b
        public void b() {
            if (m.this.f55975a.d()) {
                m.this.f55976b.h(m.this.f55975a.h(), m.this.f55977c);
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(k kVar, l lVar, zendesk.belvedere.e eVar) {
        this.f55975a = kVar;
        this.f55976b = lVar;
        this.f55977c = eVar;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void h() {
        z.f((ViewGroup) this.f55977c.getActivity().findViewById(16908290), this.f55977c.getString(zendesk.belvedere.ui.R$string.belvedere_permissions_rationale), zendesk.belvedere.b.f55908a.longValue(), this.f55977c.getString(zendesk.belvedere.ui.R$string.belvedere_navigate_to_settings), new d());
    }

    private void j() {
        if (this.f55975a.j()) {
            this.f55976b.d(new a());
        }
        if (this.f55975a.c()) {
            l();
        }
    }

    private void l() {
        this.f55976b.c(new b());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public void m() {
        this.f55977c.D(Arrays.asList("android.permission.READ_MEDIA_AUDIO"), new c());
    }

    private void n() {
        boolean z10;
        if (!this.f55975a.g() && !this.f55976b.f()) {
            z10 = false;
        } else {
            z10 = true;
        }
        boolean z11 = z10;
        this.f55976b.g(z11);
        this.f55976b.b(this.f55975a.k(), this.f55975a.f(), z11, this.f55975a.d(), this.f55978d);
        this.f55977c.C();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public List<t> p(t tVar, boolean z10) {
        if (z10) {
            return this.f55975a.i(tVar);
        }
        return this.f55975a.e(tVar);
    }

    public void g() {
        this.f55977c.E(null, null);
        this.f55977c.B(0, 0, 0.0f);
        this.f55977c.w();
    }

    public void i() {
        n();
        j();
        this.f55976b.i(this.f55975a.f().size());
        this.f55976b.a(this.f55975a.f().size());
    }

    public void k(int i10, int i11, float f10) {
        if (f10 >= 0.0f) {
            this.f55977c.B(i10, i11, f10);
        }
    }

    public void o() {
        this.f55977c.z(this.f55975a.f());
    }
}
