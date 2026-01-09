package com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.customview;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.TextSwitcher;
import android.widget.TextView;
import android.widget.ViewSwitcher;
import com.cv.docscanner.R;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.k;
import com.lufick.globalappsmodule.theme.b;
import org.greenrobot.eventbus.ThreadMode;
import to.l;
import u6.u;
import u6.w;
import u6.x;
/* loaded from: classes2.dex */
public class ComponentNamePlate extends c {

    /* renamed from: d  reason: collision with root package name */
    private k f14467d;

    /* renamed from: e  reason: collision with root package name */
    TextSwitcher f14468e;

    /* loaded from: classes2.dex */
    class a implements ViewSwitcher.ViewFactory {

        /* renamed from: a  reason: collision with root package name */
        final /* synthetic */ Context f14469a;

        a(Context context) {
            this.f14469a = context;
        }

        @Override // android.widget.ViewSwitcher.ViewFactory
        public View makeView() {
            TextView textView = new TextView(this.f14469a);
            textView.setTextSize(2, 14.0f);
            textView.setTextColor(b.f30221e);
            return textView;
        }
    }

    public ComponentNamePlate(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c
    public void a(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.a(bVar);
        this.f14467d = (k) bVar.g(k.class);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    @Override // com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.abstractview.c
    public void b(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        super.b(bVar);
        this.f14467d = null;
    }

    public void c() {
        k kVar = this.f14467d;
        if (kVar == null) {
            return;
        }
        setTitle(kVar.e().i());
    }

    protected void d() {
        k kVar = this.f14467d;
        if (kVar == null || kVar.e() == null) {
            return;
        }
        setTitle(this.f14467d.e().i());
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMenuStateEnter(w wVar) {
        c();
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMenuStateLeave(x xVar) {
        d();
    }

    public void setTitle(String str) {
        try {
            this.f14468e.setText(str);
        } catch (Exception unused) {
        }
    }

    public ComponentNamePlate(Context context, AttributeSet attributeSet, int i10) {
        super(context, attributeSet, i10);
        View.inflate(context, R.layout.pes_component_name_plate, this);
        try {
            TextSwitcher textSwitcher = (TextSwitcher) findViewById(R.id.textSwitcher);
            this.f14468e = textSwitcher;
            textSwitcher.setFactory(new a(context));
            Animation loadAnimation = AnimationUtils.loadAnimation(getContext(), 17432576);
            Animation loadAnimation2 = AnimationUtils.loadAnimation(getContext(), 17432577);
            loadAnimation.setDuration(500L);
            loadAnimation2.setDuration(200L);
            this.f14468e.setInAnimation(loadAnimation);
            this.f14468e.setOutAnimation(loadAnimation2);
        } catch (Exception unused) {
        }
    }

    @l(sticky = true, threadMode = ThreadMode.MAIN)
    public void onMenuStateLeave(u uVar) {
        d();
    }
}
