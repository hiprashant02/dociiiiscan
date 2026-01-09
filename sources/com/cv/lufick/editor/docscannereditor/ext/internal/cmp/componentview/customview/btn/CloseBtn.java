package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview.btn;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.cv.lufick.common.helper.k2;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import com.lufick.globalappsmodule.theme.b;
import com.mikepenz.community_material_typeface_library.CommunityMaterial;
import m7.m;
/* loaded from: classes2.dex */
public class CloseBtn extends AppCompatImageView implements View.OnClickListener {

    /* renamed from: a  reason: collision with root package name */
    private k f14516a;

    public CloseBtn(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        c();
    }

    private void c() {
        setImageDrawable(k2.o(CommunityMaterial.Icon.cmd_close, 24).k(b.f30222f));
        setOnClickListener(this);
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.f14516a = (k) com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b.b(getContext()).g(k.class);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        k kVar = this.f14516a;
        if (kVar != null) {
            if (kVar.e() instanceof m) {
                this.f14516a.l();
            } else {
                this.f14516a.j();
            }
        }
    }

    @Override // android.widget.ImageView, android.view.View
    protected void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        this.f14516a = null;
    }
}
