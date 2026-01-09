package com.cv.lufick.advancepdfpreview.helper;

import com.cv.docscanner.R;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import y5.n;
/* loaded from: classes2.dex */
public enum PageAdjustmentEnum implements n.a {
    SHARE(R.string.share, CommunityMaterial.Icon3.cmd_share_variant),
    ADD_PAGE(R.string.add_page, CommunityMaterial.Icon2.cmd_file_plus),
    DELETE(R.string.delete, CommunityMaterial.Icon.cmd_delete),
    SAVE(R.string.done_button, CommunityMaterial.Icon.cmd_check);
    
    public hh.a icon;
    public int name;

    PageAdjustmentEnum(int i10, hh.a aVar) {
        this.name = i10;
        this.icon = aVar;
    }

    @Override // y5.n.a
    public hh.a getIcon() {
        return this.icon;
    }

    @Override // y5.n.a
    public int getName() {
        return this.name;
    }

    @Override // java.lang.Enum
    public String toString() {
        return com.cv.lufick.common.helper.q3.e(getName());
    }
}
