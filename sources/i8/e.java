package i8;

import android.net.Uri;
import android.view.View;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import kotlin.jvm.internal.r;
import sg.b;
/* compiled from: GallerySelectedModel.kt */
/* loaded from: classes2.dex */
public final class e extends com.mikepenz.fastadapter.items.a<e, a> {

    /* renamed from: a  reason: collision with root package name */
    private final Uri f45022a;

    /* compiled from: GallerySelectedModel.kt */
    /* loaded from: classes2.dex */
    public final class a extends b.f<e> {

        /* renamed from: b  reason: collision with root package name */
        private ImageView f45023b;

        /* renamed from: c  reason: collision with root package name */
        private RelativeLayout f45024c;

        /* renamed from: d  reason: collision with root package name */
        final /* synthetic */ e f45025d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(e eVar, View itemView) {
            super(itemView);
            r.g(itemView, "itemView");
            this.f45025d = eVar;
            this.f45023b = (ImageView) itemView.findViewById(R.id.selected_image_view);
            this.f45024c = (RelativeLayout) itemView.findViewById(R.id.remove_selected_btn);
            View findViewById = itemView.findViewById(R.id.remove_selected_image);
            r.f(findViewById, "findViewById(...)");
            IconicsImageView iconicsImageView = (IconicsImageView) findViewById;
            iconicsImageView.setIcon(k2.i(CommunityMaterial.Icon3.cmd_minus).k(androidx.core.content.b.getColor(iconicsImageView.getContext(), 17170443)));
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e item, List<? extends Object> payloads) {
            r.g(item, "item");
            r.g(payloads, "payloads");
            com.bumptech.glide.b.u(this.f45023b.getContext()).r(item.f()).c().m(R.drawable.errorimage).I0(this.f45023b);
        }

        public final RelativeLayout d() {
            return this.f45024c;
        }

        @Override // sg.b.f
        /* renamed from: e */
        public void unbindView(e item) {
            r.g(item, "item");
            this.f45023b.setImageDrawable(null);
        }
    }

    public e(Uri selectedUri) {
        r.g(selectedUri, "selectedUri");
        this.f45022a = selectedUri;
    }

    public final Uri f() {
        return this.f45022a;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: g */
    public a getViewHolder(View v10) {
        r.g(v10, "v");
        return new a(this, v10);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.selected_new_image;
    }

    @Override // sg.l
    public int getType() {
        return R.id.selectednewimage;
    }
}
