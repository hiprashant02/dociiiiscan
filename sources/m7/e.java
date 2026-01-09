package m7;

import android.view.View;
import android.view.ViewGroup;
/* compiled from: CorpRotateComponent.java */
/* loaded from: classes2.dex */
public class e extends n7.a {

    /* renamed from: i  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n f48751i;

    /* renamed from: j  reason: collision with root package name */
    private com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e f48752j;

    public e(int i10, dh.c cVar) {
        super(i10, cVar, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.componentview.cmpview.m.class);
    }

    /* JADX WARN: Code restructure failed: missing block: B:11:0x001f, code lost:
        r2 = 180;
     */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0021, code lost:
        if (r7 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:13:0x0023, code lost:
        r2 = 270;
     */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0025, code lost:
        r2 = 90;
     */
    /* JADX WARN: Code restructure failed: missing block: B:15:0x0027, code lost:
        if (r7 != false) goto L8;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x002a, code lost:
        if (r7 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:24:0x0036, code lost:
        if (r7 == false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0039, code lost:
        if (r7 != false) goto L14;
     */
    /* JADX WARN: Code restructure failed: missing block: B:28:0x003c, code lost:
        if (r7 != false) goto L9;
     */
    /* JADX WARN: Code restructure failed: missing block: B:30:0x003f, code lost:
        if (r7 != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001c, code lost:
        if (r7 != false) goto L9;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void N(boolean r7) {
        /*
            r6 = this;
            int r0 = r6.Q()
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e r1 = r6.f48752j
            boolean r1 = r1.D()
            r2 = 0
            r3 = 270(0x10e, float:3.78E-43)
            r4 = 180(0xb4, float:2.52E-43)
            r5 = 90
            if (r1 == 0) goto L2d
            if (r0 == 0) goto L2a
            if (r0 == r5) goto L27
            if (r0 == r4) goto L21
            if (r0 == r3) goto L1c
            goto L42
        L1c:
            if (r7 == 0) goto L1f
            goto L42
        L1f:
            r2 = r4
            goto L42
        L21:
            if (r7 == 0) goto L25
        L23:
            r2 = r3
            goto L42
        L25:
            r2 = r5
            goto L42
        L27:
            if (r7 == 0) goto L42
            goto L1f
        L2a:
            if (r7 == 0) goto L23
            goto L25
        L2d:
            if (r0 == 0) goto L3f
            if (r0 == r5) goto L3c
            if (r0 == r4) goto L39
            if (r0 == r3) goto L36
            goto L42
        L36:
            if (r7 == 0) goto L42
            goto L1f
        L39:
            if (r7 == 0) goto L23
            goto L25
        L3c:
            if (r7 == 0) goto L1f
            goto L42
        L3f:
            if (r7 == 0) goto L25
            goto L23
        L42:
            com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e r7 = r6.f48752j
            r7.L(r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: m7.e.N(boolean):void");
    }

    public void O() {
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = this.f48752j;
        eVar.J(!eVar.D());
    }

    public float P() {
        return this.f48752j.p();
    }

    public int Q() {
        return this.f48752j.z();
    }

    public boolean R() {
        return this.f48752j.D();
    }

    public void S(float f10) {
        this.f48752j.K(f10);
    }

    @Override // n7.a
    public View m(ViewGroup viewGroup, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.b bVar) {
        View m10 = super.m(viewGroup, bVar);
        this.f48752j = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e) B().e(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class);
        this.f48751i = (com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n) B().g(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.n.class);
        return m10;
    }

    @Override // n7.a
    public void n(boolean z10) {
        super.n(z10);
        com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar = this.f48752j;
        if (eVar != null) {
            eVar.callPreviewDirty();
        }
    }

    @Override // n7.a
    protected int p() {
        return 1;
    }

    @Override // n7.a
    protected Class<? extends com.cv.lufick.editor.docscannereditor.ext.internal.cmp.stateshandler.d>[] z() {
        return new Class[]{com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e.class};
    }
}
