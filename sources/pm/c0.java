package pm;

import java.io.InputStream;
/* loaded from: classes5.dex */
public class c0 {

    /* renamed from: a  reason: collision with root package name */
    private final Object f50448a;

    public c0(mn.e eVar) {
        this.f50448a = eVar;
    }

    public InputStream a(InputStream inputStream) {
        Object obj = this.f50448a;
        if (obj instanceof mn.e) {
            return ((mn.e) obj).a(inputStream);
        }
        return new qo.b(inputStream, ((mn.f) this.f50448a).getOutputStream());
    }
}
