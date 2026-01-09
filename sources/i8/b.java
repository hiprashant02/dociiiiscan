package i8;

import android.os.Bundle;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import j6.j;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.internal.r;
import yj.z;
/* compiled from: GalleryBSBucketHelper.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    private NewGalleryActivity f44993a;

    /* renamed from: b  reason: collision with root package name */
    private h8.g f44994b;

    /* renamed from: c  reason: collision with root package name */
    public j f44995c;

    /* renamed from: d  reason: collision with root package name */
    private final ug.a<c> f44996d;

    /* renamed from: e  reason: collision with root package name */
    private final yg.a<c> f44997e;

    public b(NewGalleryActivity galleryActivity) {
        r.g(galleryActivity, "galleryActivity");
        this.f44993a = galleryActivity;
        this.f44996d = new ug.a<>();
        this.f44997e = new yg.a<>();
        e();
    }

    private final void e() {
        this.f44996d.r(this.f44997e);
        this.f44997e.F(false);
        this.f44997e.I(true);
        this.f44997e.E(false);
        this.f44997e.H(true);
        try {
            String e10 = q3.e(R.string.all_system_folder);
            String e11 = q3.e(R.string.select_a_folder);
            dh.c k10 = m6.e.k(CommunityMaterial.Icon2.cmd_folder).k(com.lufick.globalappsmodule.theme.b.d());
            r.f(k10, "color(...)");
            d(new j(this.f44993a, e10));
            b().f47003a = true;
            b().J((w4.z0() * 60) / 100);
            h8.g gVar = null;
            b().H(null, k10);
            b().K(e11);
            this.f44994b = new h8.g(this.f44993a, b());
            j b10 = b();
            h8.g gVar2 = this.f44994b;
            if (gVar2 == null) {
                r.x("galleryBottomSheet");
            } else {
                gVar = gVar2;
            }
            b10.n(gVar);
        } catch (Exception e12) {
            o6.a.h(e12);
        }
    }

    public final ug.a<c> a() {
        return this.f44996d;
    }

    public final j b() {
        j jVar = this.f44995c;
        if (jVar != null) {
            return jVar;
        }
        r.x("dsBottomSheet");
        return null;
    }

    public final void c() {
        List<c> i02;
        boolean z10;
        try {
            Collection<c> values = this.f44993a.f14996r.values();
            r.f(values, "<get-values>(...)");
            i02 = z.i0(values);
            this.f44996d.E0();
            this.f44996d.D0(this.f44993a.f14995q);
            this.f44996d.C0(i02);
            List<c> I0 = this.f44996d.I0();
            r.f(I0, "getAdapterItems(...)");
            List<c> list = I0;
            if (!(list instanceof Collection) || !list.isEmpty()) {
                for (c cVar : list) {
                    if (cVar.isSelected()) {
                        z10 = true;
                        break;
                    }
                }
            }
            z10 = false;
            if (!z10) {
                this.f44997e.y(0);
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public final void d(j jVar) {
        r.g(jVar, "<set-?>");
        this.f44995c = jVar;
    }

    public final void f(Bundle bundle) {
        try {
            b().s().show();
            if (bundle != null) {
                this.f44997e.o();
                yg.a<c> aVar = this.f44997e;
                h8.g gVar = this.f44994b;
                if (gVar == null) {
                    r.x("galleryBottomSheet");
                    gVar = null;
                }
                aVar.y(gVar.g());
            }
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }
}
