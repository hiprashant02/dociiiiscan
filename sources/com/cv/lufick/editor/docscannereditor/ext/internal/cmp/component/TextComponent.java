package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component;

import android.graphics.Paint;
import android.view.View;
import android.view.ViewGroup;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.common.model.r;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.cmpmodel.inter.StickerConfigInterface;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.m0;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.m;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.enm.ImageBlendModesEnum;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import dh.c;
import m7.q;
import org.opencv.android.LoaderCallbackInterface;
import t7.j;
/* loaded from: classes2.dex */
public class TextComponent extends StickerComponent {

    /* renamed from: l  reason: collision with root package name */
    public boolean f14133l;

    /* loaded from: classes2.dex */
    public enum COLOR_TYPE {
        FOREGROUND,
        BACKGROUND
    }

    public TextComponent(int i10, c cVar) {
        super(i10, cVar, m0.class);
    }

    public TextDrawModel A0() {
        j D0 = D0();
        if (D0 != null) {
            StickerConfigInterface u02 = D0.u0();
            if (u02 instanceof TextDrawModel) {
                return (TextDrawModel) u02;
            }
            return null;
        }
        return null;
    }

    public j D0() {
        m.e z10 = f0().z();
        if (z10 instanceof j) {
            return (j) z10;
        }
        return null;
    }

    public TextDrawModel E0() {
        return (TextDrawModel) ((j) f0().z()).u0();
    }

    public boolean F0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.isItalic();
        }
        return false;
    }

    public float H0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.getLetterSpace();
        }
        return 0.0f;
    }

    public float J0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.getShadow();
        }
        return 0.0f;
    }

    public boolean K0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.isUnderline();
        }
        return false;
    }

    public void L0() {
        g0().A(TextComponent.class);
    }

    public void M0() {
        g0().A(q.class);
    }

    public void N0(Paint.Align align) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setAlign(align);
            d0().R0(A0);
            F();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent
    public void O(TextDrawModel textDrawModel) {
        String text = textDrawModel.getText();
        if (text != null && text.trim().length() > 0) {
            super.O(textDrawModel);
        }
    }

    public void O0(ImageBlendModesEnum imageBlendModesEnum) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setBlendMode(imageBlendModesEnum);
            d0().R0(A0);
            F();
        }
    }

    public void P0(boolean z10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setBold(z10);
            d0().R0(A0);
            F();
        }
    }

    public void Q0(int i10, int i11) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setColor(i10);
            A0.setBackgroundColor(i11);
            d0().R0(A0);
        }
    }

    public void S0(r rVar) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setFont(rVar);
            d0().R0(A0);
            F();
        }
    }

    public void U0(i7.m mVar) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setImageTextureModel(mVar);
            d0().R0(A0);
            F();
        }
    }

    public void V0(boolean z10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setItalic(z10);
            d0().R0(A0);
            F();
        }
    }

    public void W0(float f10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setLetterSpace(f10);
            d0().R0(A0);
            F();
        }
    }

    public void Y0(float f10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setShadow(f10);
            d0().R0(A0);
            F();
        }
    }

    public void c1(String str) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setText(str);
            d0().R0(A0);
        }
    }

    public void d1(boolean z10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setUnderline(z10);
            d0().R0(A0);
            F();
        }
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent
    protected k g0() {
        return (k) B().g(k.class);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent
    public int h0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.getOpacity();
        }
        return LoaderCallbackInterface.INIT_FAILED;
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    public View m(ViewGroup viewGroup, b bVar) {
        return super.m(viewGroup, bVar);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    public void n(boolean z10) {
        TextDrawModel A0 = A0();
        if (!z10 && A0 != null) {
            A0.saveToDefaultValue();
        }
        super.n(z10);
    }

    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent
    public void v0(int i10) {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            A0.setOpacity(i10);
            d0().R0(A0);
            F();
        }
    }

    public boolean z0() {
        TextDrawModel A0 = A0();
        if (A0 != null) {
            return A0.isBold();
        }
        return false;
    }

    public TextComponent(int i10, c cVar, boolean z10) {
        super(i10, cVar, m0.class);
        this.f14133l = z10;
    }

    public TextComponent(int i10, Class<? extends n7.b> cls) {
        super(i10, k2.i(CommunityMaterial.Icon2.cmd_format_text), cls);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.StickerComponent, n7.a
    public void M() {
    }
}
