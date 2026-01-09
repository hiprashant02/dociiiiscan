package n9;

import com.davemorrissey.labs.subscaleview.SubsamplingScaleImageView;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: InternCache.java */
/* loaded from: classes2.dex */
public final class e extends ConcurrentHashMap<String, String> {

    /* renamed from: b  reason: collision with root package name */
    public static final e f49201b = new e();

    /* renamed from: a  reason: collision with root package name */
    private final Object f49202a;

    private e() {
        super(SubsamplingScaleImageView.ORIENTATION_180, 0.8f, 4);
        this.f49202a = new Object();
    }

    public String a(String str) {
        String str2 = get(str);
        if (str2 != null) {
            return str2;
        }
        if (size() >= 180) {
            synchronized (this.f49202a) {
                if (size() >= 180) {
                    clear();
                }
            }
        }
        String intern = str.intern();
        put(intern, intern);
        return intern;
    }
}
