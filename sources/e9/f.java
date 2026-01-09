package e9;

import java.util.Arrays;
/* compiled from: Team.java */
/* loaded from: classes2.dex */
public class f {

    /* renamed from: a  reason: collision with root package name */
    protected final String f41953a;

    /* renamed from: b  reason: collision with root package name */
    protected final String f41954b;

    public f(String str, String str2) {
        if (str != null) {
            this.f41953a = str;
            if (str2 != null) {
                this.f41954b = str2;
                return;
            }
            throw new IllegalArgumentException("Required value for 'name' is null");
        }
        throw new IllegalArgumentException("Required value for 'id' is null");
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f41953a, this.f41954b});
    }
}
