package com.cv.docscanner.model;

import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.k2;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class BreadCrumbModal extends com.mikepenz.fastadapter.items.a<BreadCrumbModal, Viewholder> {
    public long bucketId;
    public String bucketName;
    public boolean currentOpenBucket = false;

    /* loaded from: classes2.dex */
    public static class Viewholder extends b.f<BreadCrumbModal> {
        TextView colorPickerTextview;
        IconicsImageView iconView;
        TextView titleTxt;

        public Viewholder(View view) {
            super(view);
            this.titleTxt = (TextView) view.findViewById(R.id.title_txt);
            this.colorPickerTextview = (TextView) view.findViewById(R.id.color_picker_textview);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.icon_view);
            this.iconView = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_chevron_right).k(com.lufick.globalappsmodule.theme.b.f30222f));
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(BreadCrumbModal breadCrumbModal, List list) {
            bindView2(breadCrumbModal, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(BreadCrumbModal breadCrumbModal) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(BreadCrumbModal breadCrumbModal, List<Object> list) {
            if (!TextUtils.isEmpty(breadCrumbModal.bucketName)) {
                this.titleTxt.setText(breadCrumbModal.bucketName);
            }
            try {
                if (breadCrumbModal.currentOpenBucket) {
                    this.iconView.setVisibility(8);
                    this.titleTxt.setTextColor(com.lufick.globalappsmodule.theme.b.f30219c);
                    return;
                }
                this.iconView.setVisibility(0);
                this.titleTxt.setTextColor(this.colorPickerTextview.getTextColors());
            } catch (Exception e10) {
                o6.a.h(e10);
            }
        }
    }

    public BreadCrumbModal(long j10, String str) {
        this.bucketId = j10;
        this.bucketName = str;
    }

    @Override // com.mikepenz.fastadapter.items.a, sg.j
    public long getIdentifier() {
        return this.bucketId;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.inflate_breadcrumb_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public Viewholder getViewHolder(View view) {
        return new Viewholder(view);
    }
}
