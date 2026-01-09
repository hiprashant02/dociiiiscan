package com.cv.docscanner.model;

import android.app.Activity;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager;
import com.cv.lufick.common.enums.OurAppEnum;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import com.tbuonomo.viewpagerdotsindicator.DotsIndicator;
import g5.x8;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class BBGameModel extends com.mikepenz.fastadapter.items.a<OurAppModel, ViewHolder> {
    private Activity activity;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<BBGameModel> {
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
            this.autoScrollViewPager = (AutoScrollViewPager) view.findViewById(R.id.bb_banner_slide);
            this.progressBar = (ProgressBar) view.findViewById(R.id.bb_banner_image_progress);
            this.dotsIndicator = (DotsIndicator) this.itemView.findViewById(R.id.bb_dots_indicator);
            this.logo = (ImageView) view.findViewById(R.id.bb_icon);
            this.textView = (TextView) view.findViewById(R.id.bb_name);
            this.installBtn = (Button) view.findViewById(R.id.bb_install_app_btn);
            this.shareLayout = (LinearLayout) view.findViewById(R.id.bb_share_layout);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.bb_share_icon);
            this.shareIcon = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon3.cmd_share_variant).m(R.color.white));
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(BBGameModel bBGameModel, List list) {
            bindView2(bBGameModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(BBGameModel bBGameModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(BBGameModel bBGameModel, List<Object> list) {
            ImageView imageView = this.logo;
            OurAppEnum ourAppEnum = OurAppEnum.BB_GAME;
            imageView.setImageResource(ourAppEnum.icon);
            TextView textView = this.textView;
            textView.setText(ourAppEnum.name + "");
            s4.c cVar = new s4.c(bBGameModel.activity, ourAppEnum);
            this.autoScrollViewPager.setAdapter(cVar);
            this.dotsIndicator.f(this.autoScrollViewPager);
            this.autoScrollViewPager.W();
            this.autoScrollViewPager.setOnTouchUpDownListener(new AutoScrollViewPager.b() { // from class: com.cv.docscanner.model.BBGameModel.ViewHolder.1
                @Override // com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager.b
                public void onCancel() {
                }

                @Override // com.cv.lufick.common.ViewTypeModels.AutoScrollViewPager.b
                public void onTouch() {
                }
            });
            this.installBtn.setText(q3.e(R.string.install_now));
            this.shareLayout.setVisibility(8);
            cVar.c(x8.c(bBGameModel.activity));
            cVar.notifyDataSetChanged();
        }
    }

    public BBGameModel(Activity activity, OurAppEnum ourAppEnum) {
        this.activity = activity;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.our_game_details;
    }

    @Override // sg.l
    public int getType() {
        return R.id.bb_game_parent;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
