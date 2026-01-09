package com.cv.docscanner.cameraX;

import android.util.Log;
import android.view.View;
import com.cv.docscanner.R;
import com.cv.lufick.common.helper.q3;
import com.cv.lufick.common.helper.u4;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import com.mikepenz.iconics.view.IconicsImageView;
import java.util.List;
import sg.b;
/* compiled from: CameraXHeaderModel.java */
/* loaded from: classes2.dex */
public class e0 extends com.mikepenz.fastadapter.items.a<e0, a> {

    /* renamed from: a  reason: collision with root package name */
    public hh.a f11582a;

    /* renamed from: b  reason: collision with root package name */
    public CameraXHeaderMenuEnum f11583b;

    public e0(hh.a aVar, CameraXHeaderMenuEnum cameraXHeaderMenuEnum) {
        this.f11582a = aVar;
        this.f11583b = cameraXHeaderMenuEnum;
    }

    public static CommunityMaterial.Icon2 f() {
        try {
            u4 f10 = com.cv.lufick.common.helper.c.d().f();
            String str = l0.f11647a;
            CameraFlashModeEnum cameraFlashModeEnum = CameraFlashModeEnum.AUTO;
            CameraFlashModeEnum g10 = g(f10.j(str, cameraFlashModeEnum.name()));
            if (g10 == CameraFlashModeEnum.ON) {
                return CommunityMaterial.Icon2.cmd_flash;
            }
            if (g10 == CameraFlashModeEnum.OFF) {
                return CommunityMaterial.Icon2.cmd_flash_off;
            }
            if (g10 == cameraFlashModeEnum) {
                return CommunityMaterial.Icon2.cmd_flash_auto;
            }
            if (g10 == CameraFlashModeEnum.FLASHLIGHT) {
                return CommunityMaterial.Icon2.cmd_flashlight;
            }
            return CommunityMaterial.Icon2.cmd_flash;
        } catch (Exception e10) {
            Log.e(e0.class.getSimpleName(), "Error:", e10);
            return CommunityMaterial.Icon2.cmd_flash;
        }
    }

    public static CameraFlashModeEnum g(String str) {
        return CameraFlashModeEnum.valueOf(str);
    }

    @Override // sg.l
    public int getLayoutRes() {
        return R.layout.camerax_header_menu_custom_layout;
    }

    @Override // sg.l
    public int getType() {
        return R.id.parent_layout;
    }

    @Override // com.mikepenz.fastadapter.items.a
    /* renamed from: h */
    public a getViewHolder(View view) {
        return new a(view);
    }

    /* compiled from: CameraXHeaderModel.java */
    /* loaded from: classes2.dex */
    public static class a extends b.f<e0> {

        /* renamed from: b  reason: collision with root package name */
        IconicsImageView f11584b;

        public a(View view) {
            super(view);
            this.f11584b = (IconicsImageView) view.findViewById(R.id.imageview);
        }

        @Override // sg.b.f
        /* renamed from: c */
        public void bindView(e0 e0Var, List<Object> list) {
            if (e0Var.f11583b == CameraXHeaderMenuEnum.FLASHLIGHT) {
                this.f11584b.setImageDrawable(new dh.c(this.f11584b.getContext(), e0.f()).k(q3.b(R.color.white)));
                return;
            }
            this.f11584b.setImageDrawable(new dh.c(this.f11584b.getContext(), e0Var.f11582a).k(q3.b(R.color.white)));
        }

        @Override // sg.b.f
        /* renamed from: d */
        public void unbindView(e0 e0Var) {
        }
    }
}
