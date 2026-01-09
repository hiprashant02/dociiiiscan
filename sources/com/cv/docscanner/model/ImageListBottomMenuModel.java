package com.cv.docscanner.model;

import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.w4;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class ImageListBottomMenuModel extends com.mikepenz.fastadapter.items.a<ImageListBottomMenuModel, ViewHolder> {
    public sg.b fastAdapter;

    /* renamed from: id  reason: collision with root package name */
    public int f12222id;
    public ImageListMenuEnum imageListMenuEnum;
    public String noteStr;
    public int viewMode;

    /* loaded from: classes2.dex */
    public class ViewHolder extends b.f<ImageListBottomMenuModel> {
        ImageView imageSourceView;
        LinearLayout linearLayout;
        TextView name;
        View premiumIcon;
        RelativeLayout rootView;

        public ViewHolder(View view) {
            super(view);
            this.rootView = (RelativeLayout) view.findViewById(R.id.root_layout);
            this.name = (TextView) view.findViewById(R.id.label);
            this.imageSourceView = (ImageView) view.findViewById(R.id.image);
            this.linearLayout = (LinearLayout) view.findViewById(R.id.contentHolder);
            this.premiumIcon = view.findViewById(R.id.premium_icon);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(ImageListBottomMenuModel imageListBottomMenuModel, List list) {
            bindView2(imageListBottomMenuModel, (List<Object>) list);
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(ImageListBottomMenuModel imageListBottomMenuModel, List<Object> list) {
            try {
                ViewGroup.LayoutParams layoutParams = this.rootView.getLayoutParams();
                if (imageListBottomMenuModel.imageListMenuEnum.largeWidth) {
                    layoutParams.width = q3.c(68);
                } else {
                    layoutParams.width = q3.c(64);
                }
            } catch (Exception e10) {
                Log.e("error", "bindView: error", e10);
            }
            this.name.setText(imageListBottomMenuModel.imageListMenuEnum.getName());
            this.name.setTextColor(com.lufick.globalappsmodule.theme.b.f30222f);
            this.premiumIcon.setVisibility(8);
            ImageListMenuEnum imageListMenuEnum = imageListBottomMenuModel.imageListMenuEnum;
            if (imageListMenuEnum == ImageListMenuEnum.EDIT) {
                this.imageSourceView.setImageDrawable(k2.i(imageListMenuEnum.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
                this.name.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
            } else if (imageListMenuEnum == ImageListMenuEnum.OCR) {
                this.imageSourceView.setImageDrawable(k2.i(imageListMenuEnum.getIcon()));
                if (this.premiumIcon != null && w4.V0()) {
                    this.premiumIcon.setVisibility(8);
                } else {
                    View view = this.premiumIcon;
                    if (view != null) {
                        view.setVisibility(0);
                    }
                }
            } else {
                this.imageSourceView.setImageDrawable(k2.i(imageListMenuEnum.getIcon()));
            }
            ImageListMenuEnum imageListMenuEnum2 = imageListBottomMenuModel.imageListMenuEnum;
            if (imageListMenuEnum2 == ImageListMenuEnum.FAVORITE) {
                if (imageListBottomMenuModel.viewMode == 1) {
                    this.imageSourceView.setImageDrawable(k2.i(imageListMenuEnum2.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
                } else {
                    this.imageSourceView.setImageDrawable(k2.i(imageListMenuEnum2.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
                }
            }
            if (imageListBottomMenuModel.imageListMenuEnum == ImageListMenuEnum.NOTE) {
                if (!TextUtils.isEmpty(ImageListBottomMenuModel.this.noteStr)) {
                    this.imageSourceView.setImageDrawable(k2.i(imageListBottomMenuModel.imageListMenuEnum.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30219c));
                } else {
                    this.imageSourceView.setImageDrawable(k2.i(imageListBottomMenuModel.imageListMenuEnum.getIcon()).k(com.lufick.globalappsmodule.theme.b.f30222f));
                }
            }
        }

        @Override // sg.b.f
        public void unbindView(ImageListBottomMenuModel imageListBottomMenuModel) {
            this.name.setText((CharSequence) null);
        }
    }

    public ImageListBottomMenuModel(int i10, ImageListMenuEnum imageListMenuEnum) {
        this.f12222id = i10;
        this.imageListMenuEnum = imageListMenuEnum;
    }

    public ImageListMenuEnum getImageListMenuEnum() {
        return this.imageListMenuEnum;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.image_list_menu_item;
    }

    @Override // sg.l
    public int getType() {
        return this.f12222id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }

    public ImageListBottomMenuModel(int i10, ImageListMenuEnum imageListMenuEnum, int i11) {
        this(i10, imageListMenuEnum);
        this.viewMode = i11;
    }
}
