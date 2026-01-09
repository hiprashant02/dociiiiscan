package com.cv.docscanner.model;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.bumptech.glide.g;
import com.bumptech.glide.h;
import com.bumptech.glide.load.engine.i;
import com.cv.docscanner.R;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class SfmSeBanner extends com.mikepenz.fastadapter.items.a<SfmSeBanner, ViewHolder> {
    Context context;
    public OtherAppsInfoModel otherAppsInfoModel;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<SfmSeBanner> {
        View adIndicatorLayout;
        ImageView bottomImage;
        ImageView cardBackgroundImage;
        TextView description_app;
        TextView featureTitle1;
        ImageView icon_main;
        ImageView leftImage;
        ImageView rightImage;
        ImageView topImage;

        public ViewHolder(View view) {
            super(view);
            this.featureTitle1 = (TextView) view.findViewById(R.id.feature_name1);
            this.description_app = (TextView) view.findViewById(R.id.description_app1);
            this.rightImage = (ImageView) view.findViewById(R.id.right_image);
            this.leftImage = (ImageView) view.findViewById(R.id.left_image);
            this.topImage = (ImageView) view.findViewById(R.id.top_image);
            this.bottomImage = (ImageView) view.findViewById(R.id.bottom_image);
            this.icon_main = (ImageView) view.findViewById(R.id.icon_app);
            this.cardBackgroundImage = (ImageView) view.findViewById(R.id.card_background_images1);
            this.adIndicatorLayout = view.findViewById(R.id.ad_indicator_layout);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(SfmSeBanner sfmSeBanner, List list) {
            bindView2(sfmSeBanner, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(SfmSeBanner sfmSeBanner) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(SfmSeBanner sfmSeBanner, List<Object> list) {
            View view;
            this.featureTitle1.setText(sfmSeBanner.otherAppsInfoModel.getFeatureTitle());
            this.description_app.setText(sfmSeBanner.otherAppsInfoModel.getFeature_description());
            this.icon_main.setImageResource(sfmSeBanner.otherAppsInfoModel.getAppIcon());
            ImageView imageView = (ImageView) this.itemView.findViewById(R.id.card_background_images1);
            this.cardBackgroundImage = imageView;
            imageView.setImageResource(sfmSeBanner.otherAppsInfoModel.getBackgroundImagePath());
            h u10 = com.bumptech.glide.b.u(SfmSeBanner.this.context);
            g<Drawable> u11 = u10.u("file:///android_asset/app_features/" + sfmSeBanner.otherAppsInfoModel.getFeatureImagePath_right());
            i iVar = i.f9681b;
            u11.g(iVar).h().I0(this.rightImage);
            h u12 = com.bumptech.glide.b.u(SfmSeBanner.this.context);
            u12.u("file:///android_asset/app_features/" + sfmSeBanner.otherAppsInfoModel.getFeatureImagePath_left()).g(iVar).h().I0(this.leftImage);
            h u13 = com.bumptech.glide.b.u(SfmSeBanner.this.context);
            u13.u("file:///android_asset/app_features/" + sfmSeBanner.otherAppsInfoModel.getFeatureImagePath_top()).g(iVar).h().I0(this.topImage);
            h u14 = com.bumptech.glide.b.u(SfmSeBanner.this.context);
            u14.u("file:///android_asset/app_features/" + sfmSeBanner.otherAppsInfoModel.getFeatureImagePath_bottom()).g(iVar).h().I0(this.bottomImage);
            if (!l5.c.b() || (view = this.adIndicatorLayout) == null) {
                return;
            }
            view.setVisibility(8);
        }
    }

    public SfmSeBanner(Context context, OtherAppsInfoModel otherAppsInfoModel) {
        this.context = context;
        this.otherAppsInfoModel = otherAppsInfoModel;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.spread_apps_banner;
    }

    @Override // sg.l
    public int getType() {
        return R.id.facebook_banner_child_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
