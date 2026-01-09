package s4;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.OtherAppsInfoModel;
import java.util.List;
import sg.b;
/* compiled from: BannerAdapter.java */
/* loaded from: classes.dex */
public class a extends com.mikepenz.fastadapter.items.a<a, C0696a> {

    /* renamed from: a  reason: collision with root package name */
    Context f52202a;

    /* renamed from: b  reason: collision with root package name */
    public OtherAppsInfoModel f52203b;

    public a(Context context, OtherAppsInfoModel otherAppsInfoModel) {
        this.f52202a = context;
        this.f52203b = otherAppsInfoModel;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: f */
    public C0696a getViewHolder(View view) {
        return new C0696a(view);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.apps_banner;
    }

    @Override // sg.l
    public int getType() {
        return R.id.facebook_banner_parent_layout;
    }

    /* compiled from: BannerAdapter.java */
    /* renamed from: s4.a$a  reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public class C0696a extends b.f<a> {

        /* renamed from: b  reason: collision with root package name */
        TextView f52204b;

        /* renamed from: c  reason: collision with root package name */
        TextView f52205c;

        /* renamed from: d  reason: collision with root package name */
        ImageView f52206d;

        /* renamed from: e  reason: collision with root package name */
        ImageView f52207e;

        /* renamed from: f  reason: collision with root package name */
        ImageView f52208f;

        public C0696a(View view) {
            super(view);
            this.f52204b = (TextView) view.findViewById(R.id.feature_name);
            this.f52205c = (TextView) view.findViewById(R.id.description_app);
            this.f52206d = (ImageView) view.findViewById(R.id.imageView2);
            this.f52207e = (ImageView) view.findViewById(R.id.main_icon);
            this.f52208f = (ImageView) view.findViewById(R.id.card_background_images);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(a aVar, List<Object> list) {
            this.f52204b.setText(aVar.f52203b.getFeatureTitle());
            this.f52205c.setText(aVar.f52203b.getFeature_description());
            this.f52207e.setImageResource(R.drawable.doc_scanner_new_icon1);
            com.bumptech.glide.h u10 = com.bumptech.glide.b.u(a.this.f52202a);
            u10.u("file:///android_asset/app_features/" + aVar.f52203b.getFeatureImagePath()).g(com.bumptech.glide.load.engine.i.f9681b).h().I0(this.f52206d);
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(a aVar) {
        }
    }
}
