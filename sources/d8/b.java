package d8;

import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import sg.b;
/* compiled from: SignatureImagesModel.java */
/* loaded from: classes2.dex */
public class b extends com.mikepenz.fastadapter.items.a<b, a> {

    /* renamed from: a  reason: collision with root package name */
    String f41399a;

    /* renamed from: b  reason: collision with root package name */
    boolean f41400b = false;

    public String f() {
        return this.f41399a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View view) {
        return new a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.signature_images;
    }

    @Override // sg.l
    public int getType() {
        return R.id.signsture_image_layout;
    }

    public void h(boolean z10) {
        this.f41400b = z10;
    }

    public void i(String str) {
        this.f41399a = str;
    }

    /* compiled from: SignatureImagesModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<b> {

        /* renamed from: b  reason: collision with root package name */
        public ImageView f41401b;

        /* renamed from: c  reason: collision with root package name */
        public ImageView f41402c;

        /* renamed from: d  reason: collision with root package name */
        public ImageView f41403d;

        /* renamed from: e  reason: collision with root package name */
        MaterialCardView f41404e;

        /* renamed from: f  reason: collision with root package name */
        View f41405f;

        /* renamed from: g  reason: collision with root package name */
        FrameLayout f41406g;

        public a(View view) {
            super(view);
            this.f41401b = (ImageView) view.findViewById(R.id.signature_image);
            this.f41404e = (MaterialCardView) view.findViewById(R.id.signature__image_cardview);
            this.f41402c = (ImageView) view.findViewById(R.id.signatue_menu);
            this.f41405f = view.findViewById(R.id.pro_signature);
            this.f41403d = (ImageView) view.findViewById(R.id.sign_selected);
            this.f41406g = (FrameLayout) view.findViewById(R.id.overlay);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(b bVar, List<Object> list) {
            com.bumptech.glide.b.u(this.f41401b.getContext()).u(bVar.f41399a).m0(w4.C0(bVar.f41399a)).I0(this.f41401b);
            this.f41402c.setImageDrawable(new dh.c(this.f41401b.getContext(), CommunityMaterial.Icon.cmd_dots_vertical).k(com.lufick.globalappsmodule.theme.b.f30218b));
            this.f41403d.setImageDrawable(new dh.c(this.f41403d.getContext(), CommunityMaterial.Icon.cmd_check_circle).k(com.lufick.globalappsmodule.theme.b.f30219c));
            if (bVar.f41400b) {
                this.f41402c.setVisibility(8);
            }
            if (bVar.isSelected()) {
                this.f41406g.setVisibility(0);
                this.f41404e.setStrokeColor(com.lufick.globalappsmodule.theme.b.f30219c);
                this.f41403d.setVisibility(0);
            } else {
                this.f41406g.setVisibility(8);
                this.f41404e.setStrokeColor(q3.b(R.color.md_grey_500));
                this.f41403d.setVisibility(8);
            }
            if (w4.s(bVar.f41399a, "pr_sticker")) {
                if (w4.V0()) {
                    this.f41405f.setVisibility(8);
                    return;
                } else {
                    this.f41405f.setVisibility(0);
                    return;
                }
            }
            this.f41405f.setVisibility(8);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(b bVar) {
        }
    }
}
