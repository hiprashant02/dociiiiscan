package com.cv.lufick.common.helper;

import com.cv.docscanner.R;
import com.cv.lufick.common.model.c0;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* loaded from: classes2.dex */
public enum ScaleTypeOptions implements c0.a {
    SCALE_TYPE_DEFAULT(R.string.pdf_default, CommunityMaterial.Icon.cmd_aspect_ratio),
    SCALE_TYPE_FULL_PAGE_CROP(R.string.full_page_crop, CommunityMaterial.Icon2.cmd_fullscreen),
    SCALE_TYPE_STRETCH(R.string.stretch, CommunityMaterial.Icon.cmd_arrow_expand_all),
    SCALE_TYPE_SMALL_SIZE(R.string.half_size, CommunityMaterial.Icon.cmd_card_account_details_outline, 9.0f),
    SCALE_TYPE_AUTO_FIT(R.string.auto_fit, CommunityMaterial.Icon.cmd_arrow_expand_horizontal);
    
    public hh.a icon;
    public int name;
    public float progressValue;

    ScaleTypeOptions(int i10, hh.a aVar, float f10) {
        this.name = i10;
        this.icon = aVar;
        this.progressValue = f10;
    }

    @Override // com.cv.lufick.common.model.c0.a
    public hh.a getIcon() {
        return this.icon;
    }

    @Override // com.cv.lufick.common.model.c0.a
    public int getName() {
        return this.name;
    }

    public float getProgressValue() {
        return this.progressValue;
    }

    public void setProgressValue(float f10) {
        this.progressValue = f10;
    }

    ScaleTypeOptions(int i10, hh.a aVar) {
        this.name = i10;
        this.icon = aVar;
    }
}
