package z7;

import android.renderscript.RenderScript;
/* compiled from: EditorRenderScript.java */
/* loaded from: classes2.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private static RenderScript f55825a;

    public static RenderScript a() {
        if (f55825a == null) {
            RenderScript create = RenderScript.create(com.cv.lufick.common.helper.c.d());
            f55825a = create;
            create.setPriority(RenderScript.Priority.LOW);
        }
        return f55825a;
    }
}
