package mg;

import java.util.UUID;
/* compiled from: TelemetryOptions.java */
/* loaded from: classes4.dex */
public class g {

    /* renamed from: a  reason: collision with root package name */
    private int f48879a = 0;

    /* renamed from: b  reason: collision with root package name */
    private String f48880b;

    public String a() {
        if (this.f48880b == null) {
            this.f48880b = UUID.randomUUID().toString();
        }
        return this.f48880b;
    }

    public int b() {
        return this.f48879a;
    }

    public void c(int i10) {
        this.f48879a = i10 | this.f48879a;
    }
}
