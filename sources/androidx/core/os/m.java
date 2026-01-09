package androidx.core.os;

import android.os.LocaleList;
import java.util.Locale;
/* compiled from: LocaleListPlatformWrapper.java */
/* loaded from: classes.dex */
final class m implements l {

    /* renamed from: a  reason: collision with root package name */
    private final LocaleList f4689a;

    /* JADX INFO: Access modifiers changed from: package-private */
    public m(Object obj) {
        this.f4689a = (LocaleList) obj;
    }

    @Override // androidx.core.os.l
    public String a() {
        return this.f4689a.toLanguageTags();
    }

    @Override // androidx.core.os.l
    public Object b() {
        return this.f4689a;
    }

    public boolean equals(Object obj) {
        return this.f4689a.equals(((l) obj).b());
    }

    @Override // androidx.core.os.l
    public Locale get(int i10) {
        return this.f4689a.get(i10);
    }

    public int hashCode() {
        return this.f4689a.hashCode();
    }

    @Override // androidx.core.os.l
    public boolean isEmpty() {
        return this.f4689a.isEmpty();
    }

    @Override // androidx.core.os.l
    public int size() {
        return this.f4689a.size();
    }

    public String toString() {
        return this.f4689a.toString();
    }
}
