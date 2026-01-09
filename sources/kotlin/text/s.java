package kotlin.text;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: StringNumberConversionsJVM.kt */
/* loaded from: classes5.dex */
public class s extends r {
    public static Double n(String str) {
        kotlin.jvm.internal.r.g(str, "<this>");
        try {
            if (!i.f48103b.b(str)) {
                return null;
            }
            return Double.valueOf(Double.parseDouble(str));
        } catch (NumberFormatException unused) {
            return null;
        }
    }
}
