package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview;

import android.animation.Animator;
import android.animation.AnimatorSet;
import android.content.Context;
import android.view.View;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.component.TextComponent;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.model.TextDrawModel;
/* compiled from: TextComponentView.java */
/* loaded from: classes2.dex */
public class m0 extends n7.b<TextComponent> {

    /* renamed from: l  reason: collision with root package name */
    private static final int f14401l = 2131559034;

    /* renamed from: j  reason: collision with root package name */
    private TextComponent f14402j;

    /* renamed from: k  reason: collision with root package name */
    private boolean f14403k = false;

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // n7.b
    /* renamed from: F */
    public void v(Context context, View view, TextComponent textComponent) {
        super.v(context, view, textComponent);
        this.f14402j = textComponent;
        TextDrawModel textDrawModel = new TextDrawModel(textComponent.f14133l);
        textDrawModel.readPreviousState();
        this.f14402j.O(textDrawModel);
    }

    @Override // n7.b
    protected Animator m(View view) {
        return new AnimatorSet();
    }

    @Override // n7.b
    protected Animator n(View view) {
        return new AnimatorSet();
    }

    @Override // n7.b
    protected int r() {
        return f14401l;
    }

    @Override // n7.b
    protected void x() {
    }
}
