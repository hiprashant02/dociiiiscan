package t5;

import android.graphics.Color;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.R;
import com.cv.docscanner.trash.TrashActivity;
import com.cv.lufick.common.db.CVDatabaseHandler;
import com.cv.lufick.common.helper.w4;
import com.cv.lufick.common.helper.y0;
import com.cv.lufick.common.model.e;
import com.cv.lufick.common.model.p;
import com.cv.lufick.common.model.q;
import com.cv.lufick.qrgenratorpro.my_qr_db.MyQRData;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.community_material_typeface_library.CustomCDSFont;
import dh.c;
import h6.k;
import java.io.File;
import java.util.List;
import sg.b;
/* compiled from: TrashModel.java */
/* loaded from: classes2.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0708a> {

    /* renamed from: a  reason: collision with root package name */
    com.cv.lufick.common.misc.a f52830a;

    /* renamed from: b  reason: collision with root package name */
    TrashActivity f52831b;

    public a(com.cv.lufick.common.misc.a aVar, TrashActivity trashActivity) {
        this.f52830a = aVar;
        this.f52831b = trashActivity;
    }

    public com.cv.lufick.common.misc.a f() {
        return this.f52830a;
    }

    public String g() {
        com.cv.lufick.common.misc.a aVar = this.f52830a;
        if (aVar != null) {
            if (aVar instanceof e) {
                return ((e) aVar).n();
            }
            if (aVar instanceof q) {
                return ((q) aVar).D();
            }
            if (aVar instanceof p) {
                return ((p) aVar).U();
            }
            if (aVar instanceof MyQRData) {
                return ((MyQRData) aVar).getQrContent();
            }
            return null;
        }
        return null;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.trash_item_folder;
    }

    @Override // sg.l
    public int getType() {
        return R.id.folder_trash_id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public C0708a getViewHolder(View view) {
        return new C0708a(view);
    }

    /* compiled from: TrashModel.java */
    /* renamed from: t5.a$a  reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static class C0708a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f52832b;

        /* renamed from: c  reason: collision with root package name */
        public ImageView f52833c;

        /* renamed from: d  reason: collision with root package name */
        public TextView f52834d;

        /* renamed from: e  reason: collision with root package name */
        public TextView f52835e;

        /* renamed from: f  reason: collision with root package name */
        public TextView f52836f;

        /* renamed from: g  reason: collision with root package name */
        public TextView f52837g;

        /* renamed from: h  reason: collision with root package name */
        public LinearLayout f52838h;

        /* renamed from: i  reason: collision with root package name */
        public LinearLayout f52839i;

        public C0708a(View view) {
            super(view);
            this.f52832b = (ImageView) view.findViewById(R.id.trash_picture_icon_folder);
            this.f52833c = (ImageView) view.findViewById(R.id.trash_picture_icon_file);
            this.f52834d = (TextView) view.findViewById(R.id.trash_firstline);
            this.f52836f = (TextView) view.findViewById(R.id.trash_date);
            this.f52837g = (TextView) view.findViewById(R.id.trash_secondLine);
            this.f52835e = (TextView) view.findViewById(R.id.trash_header);
            this.f52838h = (LinearLayout) view.findViewById(R.id.trash_delete);
            this.f52839i = (LinearLayout) view.findViewById(R.id.trash_restore);
        }

        private void d(ImageView imageView, String str) {
            int i10;
            if (str != null && !TextUtils.equals(str, "null")) {
                try {
                    i10 = Integer.parseInt(str);
                } catch (Exception e10) {
                    o6.a.h(e10);
                    i10 = com.lufick.globalappsmodule.theme.b.f30218b;
                }
            } else {
                i10 = com.lufick.globalappsmodule.theme.b.f30218b;
            }
            imageView.setVisibility(0);
            imageView.setImageDrawable(new c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_folder).k(i10).u(imageView).J(2.0f, 1.0f, 1.0f, Color.argb(110, 0, 0, 0)).D(14).L(62));
        }

        private void e(String str, ImageView imageView) {
            imageView.setVisibility(0);
            com.bumptech.glide.b.u(imageView.getContext()).u(str).c().I0(imageView);
        }

        private void f(String str, ImageView imageView, hh.a aVar) {
            c L = new c(com.cv.lufick.common.helper.c.d()).v(aVar).k(com.lufick.globalappsmodule.theme.b.f()).D(8).L(24);
            imageView.setVisibility(0);
            if (!TextUtils.isEmpty(str) && new File(str).exists()) {
                com.bumptech.glide.b.u(this.f52834d.getContext()).u(str).m0(w4.C0(str)).g(i.f9683d).e0(L).c().I0(imageView);
            } else {
                imageView.setImageDrawable(L);
            }
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            String str;
            String str2;
            int i10;
            String str3;
            String str4;
            this.f52832b.setVisibility(8);
            this.f52833c.setVisibility(8);
            this.f52835e.setVisibility(8);
            String str5 = "";
            if (aVar.f() instanceof e) {
                e eVar = (e) aVar.f();
                str = eVar.n();
                if (TextUtils.isEmpty(eVar.m())) {
                    str2 = "";
                } else {
                    str2 = String.valueOf(eVar.m());
                }
                i10 = CVDatabaseHandler.c2().U1(new n6.c(eVar.i(), -1)) + CVDatabaseHandler.c2().C1(new n6.a(eVar.i(), 0));
                this.f52837g.setVisibility(0);
                d(this.f52832b, eVar.h());
            } else if (aVar.f() instanceof q) {
                this.f52837g.setVisibility(0);
                q qVar = (q) aVar.f();
                str = qVar.o();
                if (TextUtils.isEmpty(qVar.H())) {
                    str4 = "";
                } else {
                    str4 = String.valueOf(qVar.H());
                }
                if (y0.f(qVar)) {
                    int l10 = qVar.l();
                    if (l10 <= 0) {
                        this.f52837g.setVisibility(8);
                    }
                    File h10 = qVar.h(com.cv.lufick.common.helper.c.d());
                    if (h10 != null && h10.exists() && y0.g(qVar)) {
                        f(h10.getPath(), this.f52832b, CustomCDSFont.Icon.cds_document_file_pdf1);
                    } else {
                        c D = k.c(qVar, true).L(24).D(8);
                        this.f52832b.setVisibility(0);
                        this.f52832b.setImageDrawable(D);
                    }
                    i10 = l10;
                } else {
                    com.cv.lufick.common.db.a aVar2 = new com.cv.lufick.common.db.a(qVar.A(), Boolean.FALSE);
                    i10 = CVDatabaseHandler.c2().w1(aVar2);
                    if (qVar.G() == null) {
                        qVar.k0(k.e(aVar2, false).b());
                    }
                    if (qVar.G() != null && !qVar.G().isEmpty()) {
                        f(qVar.G().get(0), this.f52832b, CommunityMaterial.Icon2.cmd_file_document);
                    } else {
                        f(null, this.f52832b, CommunityMaterial.Icon2.cmd_file_document);
                    }
                }
                str2 = str4;
            } else {
                if (aVar.f() instanceof p) {
                    p pVar = (p) aVar.f();
                    String n10 = pVar.n(String.valueOf((getAdapterPosition() + 1) - aVar.f52831b.f12303h));
                    if (TextUtils.isEmpty(pVar.W())) {
                        str3 = "";
                    } else {
                        str3 = pVar.W();
                    }
                    this.f52837g.setVisibility(8);
                    f(pVar.Q().getPath(), this.f52833c, CommunityMaterial.Icon2.cmd_image);
                    str = n10;
                    str2 = str3;
                } else if (!(aVar.f() instanceof MyQRData)) {
                    str = "";
                    str2 = str;
                } else {
                    this.f52835e.setVisibility(0);
                    MyQRData myQRData = (MyQRData) aVar.f();
                    str = myQRData.getQrContent();
                    if (!TextUtils.isEmpty(myQRData.getQrTrashedDate())) {
                        str5 = myQRData.getQrTrashedDate();
                    }
                    String qrTypeTitle = myQRData.getQrTypeTitle();
                    this.f52837g.setVisibility(8);
                    e(myQRData.getQrImagePath(), this.f52833c);
                    str2 = str5;
                    str5 = qrTypeTitle;
                }
                i10 = 0;
            }
            this.f52835e.setText(str5);
            this.f52834d.setText(str);
            this.f52836f.setText(w4.N(str2, false));
            this.f52837g.setText(String.valueOf(i10));
        }

        @Override // sg.b.f
        /* renamed from: g */
        public void unbindView(a aVar) {
        }
    }
}
