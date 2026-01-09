package com.cv.lufick.imagepicker;

import android.os.Bundle;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.activity.b;
import com.cv.lufick.common.helper.k2;
import com.davemorrissey.labs.subscaleview.ImageSource;
import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
/* loaded from: classes2.dex */
public class PickerFullImageActivity extends b {

    /* renamed from: a  reason: collision with root package name */
    SubsamplingScaleImageView f15012a;

    /* renamed from: b  reason: collision with root package name */
    IconicsImageView f15013b;

    /* renamed from: c  reason: collision with root package name */
    String f15014c;

    /* loaded from: classes2.dex */
    class a implements View.OnClickListener {
        a() {
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) {
            PickerFullImageActivity.this.finish();
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.common.activity.b, com.lufick.globalappsmodule.theme.a, androidx.fragment.app.j, androidx.activity.ComponentActivity, androidx.core.app.h, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.activity_full_imagee);
        this.f15014c = getIntent().getStringExtra("image_uri");
        SubsamplingScaleImageView subsamplingScaleImageView = (SubsamplingScaleImageView) findViewById(R.id.myImage);
        this.f15012a = subsamplingScaleImageView;
        subsamplingScaleImageView.setOrientation(-1);
        IconicsImageView iconicsImageView = (IconicsImageView) findViewById(R.id.exit_img_preview);
        this.f15013b = iconicsImageView;
        iconicsImageView.setIcon(k2.i(CommunityMaterial.Icon.cmd_close).k(com.lufick.globalappsmodule.theme.b.f30222f));
        this.f15013b.setOnClickListener(new a());
        this.f15012a.setImage(ImageSource.uri(this.f15014c));
    }

    @Override // com.lufick.globalappsmodule.theme.a
    public void setThemeStyles() {
        super.setThemeStyles();
        if (com.lufick.globalappsmodule.theme.b.g(com.lufick.globalappsmodule.theme.b.f30229m)) {
            setTheme(R.style.StatusBarDarkWithBGColorStyle);
        } else {
            setTheme(R.style.StatusBarLightWithBGColorStyle);
        }
    }
}
