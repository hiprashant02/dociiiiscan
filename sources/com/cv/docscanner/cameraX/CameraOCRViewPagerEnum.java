package com.cv.docscanner.cameraX;

import com.cv.docscanner.R;
import com.cv.docscanner.cameraX.m;
import com.cv.lufick.common.helper.q3;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
/* loaded from: classes2.dex */
public enum CameraOCRViewPagerEnum implements m.a {
    BACK(R.string.back, CommunityMaterial.Icon.cmd_arrow_left),
    COPY(R.string.copy_text, CommunityMaterial.Icon.cmd_content_copy),
    SHARE(R.string.share, CommunityMaterial.Icon3.cmd_share),
    SHAREALL(R.string.share_all, CommunityMaterial.Icon3.cmd_share_all),
    RETAKE(R.string.retake, CommunityMaterial.Icon.cmd_camera_account);
    
    public hh.a icon;
    public int name;

    CameraOCRViewPagerEnum(int i10, hh.a aVar) {
        this.name = i10;
        this.icon = aVar;
    }

    @Override // com.cv.docscanner.cameraX.m.a
    public hh.a getIcon() {
        return this.icon;
    }

    @Override // com.cv.docscanner.cameraX.m.a
    public int getName() {
        return this.name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return q3.e(getName());
    }
}
