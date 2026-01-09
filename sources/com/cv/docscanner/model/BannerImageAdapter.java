package com.cv.docscanner.model;

import android.view.View;
import android.widget.ImageView;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class BannerImageAdapter extends com.mikepenz.fastadapter.items.a<BannerImageAdapter, ViewHolder> {
    public AdsBannerDataModel adsBannerDataModel;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<BannerImageAdapter> {
        ImageView adsImageView;

        public ViewHolder(View view) {
            super(view);
            this.adsImageView = (ImageView) view.findViewById(R.id.ads_image);
        }

        @Override // sg.b.f
        public void unbindView(BannerImageAdapter bannerImageAdapter) {
        }

        @Override // sg.b.f
        public void bindView(BannerImageAdapter bannerImageAdapter, List list) {
            try {
                com.bumptech.glide.b.u(this.adsImageView.getContext()).c().Q0(bannerImageAdapter.adsBannerDataModel.getImagePath()).q(DecodeFormat.PREFER_ARGB_8888).m(R.drawable.image_not_found).g(i.f9680a).W0(new com.bumptech.glide.load.resource.bitmap.i().e()).I0(this.adsImageView);
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public BannerImageAdapter(AdsBannerDataModel adsBannerDataModel) {
        this.adsBannerDataModel = adsBannerDataModel;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.banner_image_adapter_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.ads_image_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
