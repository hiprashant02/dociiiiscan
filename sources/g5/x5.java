package g5;

import android.view.View;
import com.cv.docscanner.R;
import com.cv.docscanner.activity.AppMainActivity;
import com.cv.lufick.common.app_enums.BSMenu;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
/* compiled from: FloatingButtonUiHandler.java */
/* loaded from: classes2.dex */
public class x5 {

    /* renamed from: a */
    AppMainActivity f43597a;

    /* renamed from: b */
    IconicsImageView f43598b;

    /* renamed from: c */
    IconicsImageView f43599c;

    /* renamed from: d */
    View f43600d;

    /* renamed from: e */
    View f43601e;

    /* compiled from: FloatingButtonUiHandler.java */
    /* loaded from: classes2.dex */
    public class a implements l6 {
        a() {
            x5.this = r1;
        }

        @Override // g5.l6
        public void a() {
            x5.this.n();
        }

        @Override // g5.l6
        public void b() {
            x5.this.n();
        }
    }

    /* compiled from: FloatingButtonUiHandler.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a */
        static final /* synthetic */ int[] f43603a;

        static {
            int[] iArr = new int[BSMenu.values().length];
            f43603a = iArr;
            try {
                iArr[BSMenu.IMPORT_GALLERY.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f43603a[BSMenu.IMPORT_PDF_AS_IMAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f43603a[BSMenu.IMPORT_DOCUMENT.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f43603a[BSMenu.SCAN_CAMERA.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
        }
    }

    public x5(AppMainActivity appMainActivity) {
        this.f43597a = appMainActivity;
    }

    private void g(BSMenu bSMenu) {
        int i10 = b.f43603a[bSMenu.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        this.f43597a.f11092s.f();
                        this.f43597a.f11091r.k0();
                        return;
                    }
                    return;
                }
                f();
                return;
            }
            e2.H(this.f43597a);
            return;
        }
        i5.c.a(this.f43597a);
    }

    public /* synthetic */ void i(View view) {
        this.f43597a.f11092s.f();
        this.f43597a.f11091r.k0();
    }

    public /* synthetic */ void j(View view) {
        o();
    }

    public /* synthetic */ void k() {
        AppMainActivity appMainActivity = this.f43597a;
        appMainActivity.H.h(appMainActivity.G);
    }

    public /* synthetic */ void l(l6.c cVar) {
        g(cVar.f48275a);
    }

    public /* synthetic */ void m(j6.j jVar) {
        jVar.E(new w5(this));
        jVar.s().show();
    }

    private void o() {
        try {
            j6.j jVar = new j6.j(this.f43597a, com.cv.lufick.common.helper.q3.e(R.string.add_new_document));
            jVar.f47003a = true;
            jVar.K(com.cv.lufick.common.helper.q3.e(R.string.choose_from_below_options));
            jVar.I(true);
            jVar.G(null, R.drawable.add_import_icon);
            BSMenu bSMenu = BSMenu.IMPORT_GALLERY;
            jVar.p(bSMenu, bSMenu.title(), R.drawable.gallery_image);
            jVar.n(new l6.d(60).g(0));
            BSMenu bSMenu2 = BSMenu.SCAN_CAMERA;
            jVar.p(bSMenu2, bSMenu2.title(), R.drawable.camera_image);
            jVar.n(new l6.d(60).g(0));
            BSMenu bSMenu3 = BSMenu.IMPORT_PDF_AS_IMAGE;
            jVar.p(bSMenu3, bSMenu3.title(), R.drawable.import_pdf_as_image5).h(true);
            jVar.n(new l6.d(60).g(0));
            BSMenu bSMenu4 = BSMenu.IMPORT_DOCUMENT;
            jVar.p(bSMenu4, bSMenu4.title(), R.drawable.pdf_doc_icon2).h(true);
            jVar.n(new l6.d(60).g(0));
            com.cv.lufick.common.helper.w4.f13631g.b(new v5(this, jVar), 1000L);
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void f() {
        try {
            int f10 = com.cv.lufick.common.helper.c.d().f().f("DOCUMENT_DIALOG_KEY", 0);
            if (f10 >= 3) {
                n();
                return;
            }
            com.cv.lufick.common.helper.c.d().f().l("DOCUMENT_DIALOG_KEY", f10 + 1);
            e2.I(this.f43597a, com.cv.lufick.common.helper.q3.e(R.string.import_document_intro_dialog_title), com.cv.lufick.common.helper.q3.e(R.string.import_document_intro_dialog_description), R.drawable.intro_img_for_import_doc, com.lufick.globalappsmodule.theme.b.d(), new a());
        } catch (Exception e10) {
            o6.a.h(e10);
        }
    }

    public void h(int i10) {
        this.f43598b = (IconicsImageView) this.f43597a.findViewById(R.id.gallery_btn);
        this.f43599c = (IconicsImageView) this.f43597a.findViewById(R.id.gallery_btn_l);
        this.f43600d = this.f43597a.findViewById(R.id.fab_two_button);
        this.f43601e = this.f43597a.findViewById(R.id.fab_two_button_large);
        this.f43599c.setIcon(new dh.c(this.f43597a, CommunityMaterial.Icon3.cmd_plus).m(R.color.white).D(8));
        s5 s5Var = new s5(this);
        t5 t5Var = new t5(this);
        ((IconicsImageView) this.f43597a.findViewById(R.id.camera_btn)).setOnClickListener(s5Var);
        ((IconicsImageView) this.f43597a.findViewById(R.id.camera_btn_l)).setOnClickListener(s5Var);
        this.f43598b.setOnClickListener(t5Var);
        this.f43599c.setOnClickListener(t5Var);
        p(i10);
    }

    public void n() {
        com.cv.lufick.common.helper.w4.f13631g.b(new u5(this), 2000L);
    }

    public void p(int i10) {
        if (!this.f43597a.Z() && s6.a.f52285a != com.cv.lufick.common.model.f.f13849f && s6.a.f52285a != com.cv.lufick.common.model.f.f13848e) {
            if (sh.a.e(this.f43597a) <= com.cv.lufick.common.helper.q3.c(124) * 4) {
                ka.b(this.f43600d);
                ka.a(this.f43601e);
                return;
            } else if (this.f43597a.f11077d != null && i10 > 0 && i10 <= 2) {
                ka.a(this.f43600d);
                ka.b(this.f43601e);
                return;
            } else {
                ka.b(this.f43600d);
                ka.a(this.f43601e);
                return;
            }
        }
        ka.a(this.f43600d);
        ka.a(this.f43601e);
    }
}
