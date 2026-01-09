package i8;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.google.android.material.card.MaterialCardView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import java.util.List;
import kotlin.jvm.internal.r;
import sg.b;
/* compiled from: GalleryBucketModel.kt */
/* loaded from: classes2.dex */
public final class c extends com.mikepenz.fastadapter.items.a<c, a> {

    /* renamed from: a  reason: collision with root package name */
    private Uri f44998a;

    /* renamed from: b  reason: collision with root package name */
    private long f44999b;

    /* renamed from: c  reason: collision with root package name */
    private String f45000c;

    /* renamed from: d  reason: collision with root package name */
    private int f45001d;

    /* compiled from: GalleryBucketModel.kt */
    /* loaded from: classes2.dex */
    public final class a extends b.f<c> {

        /* renamed from: b  reason: collision with root package name */
        private ImageView f45002b;

        /* renamed from: c  reason: collision with root package name */
        private ImageView f45003c;

        /* renamed from: d  reason: collision with root package name */
        private MaterialCardView f45004d;

        /* renamed from: e  reason: collision with root package name */
        private ImageView f45005e;

        /* renamed from: f  reason: collision with root package name */
        private TextView f45006f;

        /* renamed from: g  reason: collision with root package name */
        private TextView f45007g;

        /* renamed from: h  reason: collision with root package name */
        private Drawable f45008h;

        /* renamed from: i  reason: collision with root package name */
        private MaterialCardView f45009i;

        /* renamed from: j  reason: collision with root package name */
        final /* synthetic */ c f45010j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(c cVar, View itemView) {
            super(itemView);
            r.g(itemView, "itemView");
            this.f45010j = cVar;
            this.f45002b = (ImageView) itemView.findViewById(R.id.image_bucket);
            this.f45003c = (ImageView) itemView.findViewById(R.id.selected_bucket);
            this.f45004d = (MaterialCardView) itemView.findViewById(R.id.selection_bucket_cv);
            this.f45005e = (ImageView) itemView.findViewById(R.id.unselected_bucket);
            this.f45006f = (TextView) itemView.findViewById(R.id.bucket_name);
            this.f45007g = (TextView) itemView.findViewById(R.id.bucket_items);
            this.f45009i = (MaterialCardView) itemView.findViewById(R.id.image_cardview);
            this.f45008h = new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon2.cmd_image_broken_variant).m(R.color.grey_700).L(64).D(16);
            this.f45003c.setImageDrawable(new dh.c(com.cv.lufick.common.helper.c.d()).v(CommunityMaterial.Icon.cmd_check_circle).k(com.lufick.globalappsmodule.theme.b.f30219c));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(c item, List<? extends Object> payloads) {
            int i10;
            int i11;
            int i12;
            float f10;
            r.g(item, "item");
            r.g(payloads, "payloads");
            this.f45006f.setText(item.h());
            this.f45007g.setText(String.valueOf(item.g()));
            boolean isSelected = item.isSelected();
            int i13 = com.lufick.globalappsmodule.theme.b.f30219c;
            int i14 = com.lufick.globalappsmodule.theme.b.f30221e;
            int i15 = com.lufick.globalappsmodule.theme.b.f30230n;
            ImageView imageView = this.f45003c;
            int i16 = 0;
            if (isSelected) {
                i10 = 0;
            } else {
                i10 = 8;
            }
            imageView.setVisibility(i10);
            ImageView imageView2 = this.f45005e;
            if (isSelected) {
                i16 = 8;
            }
            imageView2.setVisibility(i16);
            MaterialCardView materialCardView = this.f45004d;
            if (isSelected) {
                i11 = i13;
            } else {
                i11 = i14;
            }
            materialCardView.setStrokeColor(i11);
            this.f45004d.setStrokeWidth(isSelected ? 1 : 0);
            TextView textView = this.f45006f;
            if (isSelected) {
                i12 = i13;
            } else {
                i12 = i14;
            }
            textView.setTextColor(i12);
            TextView textView2 = this.f45007g;
            if (isSelected) {
                i14 = i13;
            }
            textView2.setTextColor(i14);
            if (!isSelected) {
                i13 = i15;
            }
            Context context = this.f45009i.getContext();
            if (isSelected) {
                f10 = 2.0f;
            } else {
                f10 = 1.0f;
            }
            int a10 = ih.c.a(context, f10);
            this.f45009i.setStrokeColor(i13);
            this.f45009i.setStrokeWidth(a10);
            com.bumptech.glide.b.u(this.f45002b.getContext()).r(item.i()).c().o(this.f45008h).I0(this.f45002b);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(c item) {
            r.g(item, "item");
            this.f45002b.setImageDrawable(null);
            this.f45006f.setText((CharSequence) null);
        }
    }

    public c(Uri uri, long j10, String str) {
        this.f44998a = uri;
        this.f44999b = j10;
        this.f45000c = str;
    }

    public final long f() {
        return this.f44999b;
    }

    public final int g() {
        return this.f45001d;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.new_buket_list;
    }

    @Override // sg.l
    public int getType() {
        return R.id.new_buket_list_parent;
    }

    public final String h() {
        return this.f45000c;
    }

    public final Uri i() {
        return this.f44998a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: j */
    public a getViewHolder(View v10) {
        r.g(v10, "v");
        return new a(this, v10);
    }

    public final void l(int i10) {
        this.f45001d = i10;
    }

    public final void m(Uri uri) {
        this.f44998a = uri;
    }
}
