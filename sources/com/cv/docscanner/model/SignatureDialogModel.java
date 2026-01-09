package com.cv.docscanner.model;

import android.view.View;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.SignatureEditOptionEnum;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class SignatureDialogModel extends com.mikepenz.fastadapter.items.a<SignatureDialogModel, ViewHolder> {
    hh.a iIcon;
    public SignatureEditOptionEnum signatureEditOptionEnum;

    /* JADX INFO: Access modifiers changed from: protected */
    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<SignatureDialogModel> {
        IconicsImageView icon;
        TextView optionTxt;

        public ViewHolder(View view) {
            super(view);
            this.icon = (IconicsImageView) view.findViewById(R.id.option_icon);
            this.optionTxt = (TextView) view.findViewById(R.id.option_txt);
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(SignatureDialogModel signatureDialogModel, List list) {
            bindView2(signatureDialogModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(SignatureDialogModel signatureDialogModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(SignatureDialogModel signatureDialogModel, List<Object> list) {
            this.icon.setIcon(new dh.c(this.icon.getContext(), signatureDialogModel.iIcon).k(com.lufick.globalappsmodule.theme.b.f30222f));
            this.optionTxt.setText(signatureDialogModel.signatureEditOptionEnum.getName());
        }
    }

    public SignatureDialogModel(SignatureEditOptionEnum signatureEditOptionEnum) {
        this.signatureEditOptionEnum = signatureEditOptionEnum;
        this.iIcon = signatureEditOptionEnum.getIcon();
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.signature_dialog_view;
    }

    @Override // sg.l
    public int getType() {
        return R.id.dialog_parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
