package s7;

import android.graphics.Rect;
import com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.l;
/* compiled from: ExportHelper.java */
/* loaded from: classes2.dex */
public class b {
    public Rect a(l lVar, com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar) {
        Rect b10 = b(lVar);
        g7.c l10 = eVar.l(g7.c.I(), c(eVar, b10), b10);
        Rect A = l10.A();
        l10.N();
        return A;
    }

    public Rect b(l lVar) {
        return new Rect(0, 0, lVar.i(), lVar.h());
    }

    public g7.b c(com.cv.lufick.editor.docscannereditor.ext.internal.cmp.states.e eVar, Rect rect) {
        g7.b bVar = new g7.b();
        bVar.postRotate(eVar.B(), rect.centerX(), rect.centerY());
        if (eVar.D()) {
            bVar.postScale(-1.0f, 1.0f, rect.centerX(), rect.centerY());
        }
        return bVar;
    }
}
