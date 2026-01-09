package pg;

import java.util.Objects;
/* compiled from: Option.java */
/* loaded from: classes4.dex */
public class c {

    /* renamed from: a  reason: collision with root package name */
    private final String f50271a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f50272b;

    /* JADX INFO: Access modifiers changed from: protected */
    public c(String str, Object obj) {
        Objects.requireNonNull(str, "name should not be null");
        if (!str.isEmpty()) {
            this.f50271a = str;
            this.f50272b = obj;
            return;
        }
        throw new IllegalArgumentException("name should not empty");
    }

    public String a() {
        return this.f50271a;
    }

    public Object b() {
        return this.f50272b;
    }
}
