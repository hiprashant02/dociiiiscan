package com.cv.docscanner.model;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.model.OurAppModel;
import com.cv.docscanner.views.guide.m;
import com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager;
import com.cv.lufick.common.enums.OurAppEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import g5.f2;
import g5.x8;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class OurAppModel extends com.mikepenz.fastadapter.items.a<OurAppModel, ViewHolder> {
    private Activity activity;
    private OurAppEnum ourAppEnum;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<OurAppModel> {
        AutoScrollViewPager autoScrollViewPager;
        DotsIndicator dotsIndicator;
        Button installBtn;
        ImageView logo;
        ProgressBar progressBar;
        IconicsImageView shareIcon;
        LinearLayout shareLayout;
        TextView textView;

        public ViewHolder(View view) {
            super(view);
            this.autoScrollViewPager = (AutoScrollViewPager) view.findViewById(R.id.banner_slide);
            this.progressBar = (ProgressBar) view.findViewById(R.id.banner_image_progress);
            this.dotsIndicator = (DotsIndicator) this.itemView.findViewById(R.id.oa_dots_indicator);
            this.logo = (ImageView) view.findViewById(R.id.icon);
            this.textView = (TextView) view.findViewById(R.id.name);
            this.installBtn = (Button) view.findViewById(R.id.install_app_btn);
            this.shareLayout = (LinearLayout) view.findViewById(R.id.share_layout);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.share_icon);
            this.shareIcon = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon3.cmd_share_variant).m(R.color.white));
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static /* synthetic */ void lambda$bindView$0(OurAppModel ourAppModel, View view) {
            m.a(ourAppModel.activity);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(OurAppModel ourAppModel, List list) {
            bindView2(ourAppModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(OurAppModel ourAppModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(final OurAppModel ourAppModel, List<Object> list) {
            this.logo.setImageResource(ourAppModel.ourAppEnum.icon);
            TextView textView = this.textView;
            textView.setText(ourAppModel.ourAppEnum.name + "");
            final s4.c cVar = new s4.c(ourAppModel.activity, ourAppModel.ourAppEnum);
            this.autoScrollViewPager.setAdapter(cVar);
            this.dotsIndicator.f(this.autoScrollViewPager);
            this.autoScrollViewPager.W();
            this.autoScrollViewPager.setOnTouchUpDownListener(new AutoScrollViewPager.b() { // from class: com.cv.docscanner.model.OurAppModel.ViewHolder.1
                @Override // com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager.b
                public void onCancel() {
                }

                @Override // com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager.b
                public void onTouch() {
                }
            });
            x8.a(new f2() { // from class: com.cv.docscanner.model.OurAppModel.ViewHolder.2
                @Override // g5.f2
                public void onDataFetchSuccessfull(BannerModel bannerModel) {
                    ViewHolder.this.progressBar.setVisibility(8);
                    cVar.c(bannerModel);
                    cVar.notifyDataSetChanged();
                }
            }, ourAppModel.activity, ourAppModel.ourAppEnum);
            if (ourAppModel.ourAppEnum == OurAppEnum.DOC_SCANNER_IOS) {
                this.installBtn.setText(q3.e(R.string.open_now));
                this.shareLayout.setVisibility(0);
            } else {
                this.installBtn.setText(q3.e(R.string.install_now));
                this.shareLayout.setVisibility(8);
            }
            this.shareLayout.setOnClickListener(new View.OnClickListener() { // from class: com.cv.docscanner.model.c
                @Override // android.view.View.OnClickListener
                public final void onClick(View view) {
                    OurAppModel.ViewHolder.lambda$bindView$0(OurAppModel.this, view);
                }
            });
        }
    }

    public OurAppModel(Activity activity, OurAppEnum ourAppEnum) {
        this.ourAppEnum = ourAppEnum;
        this.activity = activity;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.our_aap_details;
    }

    @Override // sg.l
    public int getType() {
        return 0;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
