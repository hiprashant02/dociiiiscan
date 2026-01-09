package i8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.imagepicker.NewGalleryActivity;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.r;
import sg.b;
/* compiled from: GalleryImageModel.kt */
/* loaded from: classes2.dex */
public final class d extends com.mikepenz.fastadapter.items.a<d, a> {

    /* renamed from: a  reason: collision with root package name */
    private NewGalleryActivity f45011a;

    /* renamed from: b  reason: collision with root package name */
    private Uri f45012b;

    /* renamed from: c  reason: collision with root package name */
    private long f45013c;

    /* compiled from: GalleryImageModel.kt */
    /* loaded from: classes2.dex */
    public final class a extends b.f<d> {

        /* renamed from: b  reason: collision with root package name */
        private Drawable f45014b;

        /* renamed from: c  reason: collision with root package name */
        private ImageView f45015c;

        /* renamed from: d  reason: collision with root package name */
        private View f45016d;

        /* renamed from: e  reason: collision with root package name */
        private MaterialCardView f45017e;

        /* renamed from: f  reason: collision with root package name */
        private RelativeLayout f45018f;

        /* renamed from: g  reason: collision with root package name */
        private TextView f45019g;

        /* renamed from: h  reason: collision with root package name */
        private ImageView f45020h;

        /* renamed from: i  reason: collision with root package name */
        final /* synthetic */ d f45021i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(d dVar, View itemView) {
            super(itemView);
            r.g(itemView, "itemView");
            this.f45021i = dVar;
            View findViewById = itemView.findViewById(R.id.open_img);
            r.f(findViewById, "findViewById(...)");
            IconicsImageView iconicsImageView = (IconicsImageView) findViewById;
            this.f45015c = (ImageView) itemView.findViewById(R.id.image);
            this.f45016d = itemView.findViewById(R.id.image_selected);
            this.f45017e = (MaterialCardView) itemView.findViewById(R.id.card_view);
            this.f45018f = (RelativeLayout) itemView.findViewById(R.id.image_expend_button);
            this.f45020h = (ImageView) itemView.findViewById(R.id.unselect_img);
            this.f45019g = (TextView) itemView.findViewById(R.id.select_img);
            this.f45014b = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_broken_variant).m(R.color.grey_700).L(64).D(16);
            iconicsImageView.setIcon(k2.i(CommunityMaterial.Icon.cmd_arrow_expand).k(androidx.core.content.b.getColor(iconicsImageView.getContext(), 17170443)));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(d item, List<? extends Object> payloads) {
            boolean z10;
            int i10;
            int i11;
            int i12;
            float f10;
            int i13;
            r.g(item, "item");
            r.g(payloads, "payloads");
            com.bumptech.glide.b.u(this.itemView.getContext()).r(item.h()).o(this.f45014b).I0(this.f45015c);
            List<e> I0 = item.f().x0().I0();
            r.f(I0, "getAdapterItems(...)");
            Iterator<e> it2 = I0.iterator();
            int i14 = 0;
            int i15 = 0;
            while (true) {
                if (it2.hasNext()) {
                    if (r.b(it2.next().f(), item.h())) {
                        break;
                    }
                    i15++;
                } else {
                    i15 = -1;
                    break;
                }
            }
            if (i15 >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            TextView textView = this.f45019g;
            if (z10) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            textView.setVisibility(i10);
            ImageView imageView = this.f45020h;
            if (z10) {
                i11 = 8;
            } else {
                i11 = 0;
            }
            imageView.setVisibility(i11);
            View view = this.f45016d;
            if (!z10) {
                i14 = 8;
            }
            view.setVisibility(i14);
            MaterialCardView materialCardView = this.f45017e;
            if (z10) {
                i12 = com.lufick.globalappsmodule.theme.b.f30219c;
            } else {
                i12 = com.lufick.globalappsmodule.theme.b.f30230n;
            }
            materialCardView.setStrokeColor(i12);
            MaterialCardView materialCardView2 = this.f45017e;
            Context context = materialCardView2.getContext();
            if (z10) {
                f10 = 2.0f;
            } else {
                f10 = 1.0f;
            }
            materialCardView2.setStrokeWidth(ih.c.a(context, f10));
            if (z10) {
                int i16 = i15 + 1;
                this.f45019g.setText(String.valueOf(i16));
                if (String.valueOf(i16).length() > 2) {
                    i13 = R.drawable.rectangle_sold;
                } else {
                    i13 = R.drawable.circle_sold;
                }
                this.f45019g.setBackgroundResource(i13);
            }
        }

        public final RelativeLayout d() {
            return this.f45018f;
        }

        public final ImageView e() {
            return this.f45015c;
        }

        @Override // sg.b.f
        /* renamed from: f */
        public void unbindView(d item) {
            r.g(item, "item");
            this.f45015c.setImageDrawable(null);
        }
    }

    public d(NewGalleryActivity activity, Uri imageUri) {
        r.g(activity, "activity");
        r.g(imageUri, "imageUri");
        this.f45011a = activity;
        this.f45012b = imageUri;
    }

    public final NewGalleryActivity f() {
        return this.f45011a;
    }

    public final long g() {
        return this.f45013c;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.image_new_list;
    }

    @Override // sg.l
    public int getType() {
        return R.id.image_new_list;
    }

    public final Uri h() {
        return this.f45012b;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: i */
    public a getViewHolder(View v10) {
        r.g(v10, "v");
        return new a(this, v10);
    }

    public final void j(long j10) {
        this.f45013c = j10;
    }
}
