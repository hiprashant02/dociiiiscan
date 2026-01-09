package com.cv.docscanner.model;

import android.content.ContextWrapper;
import android.text.TextUtils;
import android.text.format.Formatter;
import android.view.View;
import android.widget.RadioButton;
import android.widget.TextView;
import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.NewCameraXActivity;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.x3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.io.File;
import java.util.List;
import sg.b;
/* loaded from: classes2.dex */
public class OtherLanguageModel extends com.mikepenz.fastadapter.items.a<OtherLanguageModel, ViewHolder> {
    public boolean downloadedMode;
    public String identifier;
    public boolean isDeleteEnable = false;
    public String oName;
    public String tName;

    /* loaded from: classes2.dex */
    public static class ViewHolder extends b.f<OtherLanguageModel> {
        public IconicsImageView deleteIcon;
        public IconicsImageView downloadIcon;
        public RadioButton radioButton;
        public TextView tName;
        public TextView tsize;
        public View view;

        public ViewHolder(View view) {
            super(view);
            this.view = view;
            this.tName = (TextView) view.findViewById(R.id.t_name);
            this.tsize = (TextView) view.findViewById(R.id.t_size);
            this.radioButton = (RadioButton) view.findViewById(R.id.radioButton);
            IconicsImageView iconicsImageView = (IconicsImageView) view.findViewById(R.id.download_icon);
            this.downloadIcon = iconicsImageView;
            iconicsImageView.setIcon(k2.q(CommunityMaterial.Icon.cmd_download));
            IconicsImageView iconicsImageView2 = (IconicsImageView) view.findViewById(R.id.delete_icon);
            this.deleteIcon = iconicsImageView2;
            iconicsImageView2.setIcon(k2.q(CommunityMaterial.Icon.cmd_delete));
        }

        private String getLanguageSize(OtherLanguageModel otherLanguageModel) {
            try {
                File file = new File(x3.i(com.cv.lufick.common.helper.c.d()), "tessdata");
                File file2 = new File(file + File.separator + otherLanguageModel.identifier);
                if (file2.exists()) {
                    return Formatter.formatFileSize(com.cv.lufick.common.helper.c.d(), file2.length());
                }
                return null;
            } catch (Exception unused) {
                return null;
            }
        }

        @Override // sg.b.f
        public /* bridge */ /* synthetic */ void bindView(OtherLanguageModel otherLanguageModel, List list) {
            bindView2(otherLanguageModel, (List<Object>) list);
        }

        @Override // sg.b.f
        public void unbindView(OtherLanguageModel otherLanguageModel) {
        }

        /* renamed from: bindView  reason: avoid collision after fix types in other method */
        public void bindView2(OtherLanguageModel otherLanguageModel, List<Object> list) {
            try {
                if (((ContextWrapper) this.tName.getContext()).getBaseContext() instanceof NewCameraXActivity) {
                    this.tName.setTextColor(q3.b(R.color.white));
                    this.tsize.setTextColor(q3.b(R.color.white));
                } else if (this.tName.getContext() instanceof NewCameraXActivity) {
                    this.tName.setTextColor(q3.b(R.color.white));
                    this.tsize.setTextColor(q3.b(R.color.white));
                }
            } catch (Exception e10) {
                o6.a.h(e10);
            }
            TextView textView = this.tName;
            textView.setText(otherLanguageModel.tName + "(" + otherLanguageModel.oName + ")");
            if (otherLanguageModel.downloadedMode) {
                this.radioButton.setVisibility(0);
                this.downloadIcon.setVisibility(8);
                String languageSize = getLanguageSize(otherLanguageModel);
                if (!TextUtils.isEmpty(languageSize)) {
                    this.tsize.setVisibility(0);
                    TextView textView2 = this.tsize;
                    textView2.setText("Size: " + languageSize);
                } else {
                    this.tsize.setVisibility(8);
                }
                com.cv.lufick.common.helper.c.d().f().i("CURRENT_OCR_LANGUAGE");
                this.radioButton.setClickable(false);
                if (otherLanguageModel.isSelected()) {
                    this.radioButton.setChecked(true);
                } else {
                    this.radioButton.setChecked(false);
                }
            } else {
                this.radioButton.setVisibility(8);
                this.downloadIcon.setVisibility(0);
                this.tsize.setVisibility(8);
            }
            if (otherLanguageModel.isDeleteEnable) {
                this.deleteIcon.setVisibility(0);
            } else {
                this.deleteIcon.setVisibility(8);
            }
        }
    }

    public OtherLanguageModel(String str, String str2, String str3, boolean z10) {
        this.oName = str2;
        this.tName = str3;
        this.downloadedMode = z10;
        this.identifier = str;
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.single_language_item;
    }

    @Override // sg.l
    public int getType() {
        return R.id.single_language_id;
    }

    @Override // com.mikepenz.fastadapter.items.a
    public ViewHolder getViewHolder(View view) {
        return new ViewHolder(view);
    }
}
