package q1;

import android.content.Context;
import androidx.room.RoomDatabase;
/* compiled from: Room.kt */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public static final s f50848a = new s();

    private s() {
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x001a  */
    /* JADX WARN: Removed duplicated region for block: B:13:0x0020  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final <T extends androidx.room.RoomDatabase> androidx.room.RoomDatabase.a<T> a(android.content.Context r2, java.lang.Class<T> r3, java.lang.String r4) {
        /*
            java.lang.String r0 = "context"
            kotlin.jvm.internal.r.g(r2, r0)
            java.lang.String r0 = "klass"
            kotlin.jvm.internal.r.g(r3, r0)
            r0 = 1
            if (r4 == 0) goto L16
            boolean r1 = kotlin.text.j.c0(r4)
            if (r1 == 0) goto L14
            goto L16
        L14:
            r1 = 0
            goto L17
        L16:
            r1 = r0
        L17:
            r0 = r0 ^ r1
            if (r0 == 0) goto L20
            androidx.room.RoomDatabase$a r0 = new androidx.room.RoomDatabase$a
            r0.<init>(r2, r3, r4)
            return r0
        L20:
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r3 = "Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder"
            java.lang.String r3 = r3.toString()
            r2.<init>(r3)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: q1.s.a(android.content.Context, java.lang.Class, java.lang.String):androidx.room.RoomDatabase$a");
    }

    public static final <T, C> T b(Class<C> klass, String suffix) {
        boolean z10;
        String F;
        String str;
        kotlin.jvm.internal.r.g(klass, "klass");
        kotlin.jvm.internal.r.g(suffix, "suffix");
        Package r12 = klass.getPackage();
        kotlin.jvm.internal.r.d(r12);
        String fullPackage = r12.getName();
        String canonicalName = klass.getCanonicalName();
        kotlin.jvm.internal.r.d(canonicalName);
        kotlin.jvm.internal.r.f(fullPackage, "fullPackage");
        boolean z11 = false;
        if (fullPackage.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            canonicalName = canonicalName.substring(fullPackage.length() + 1);
            kotlin.jvm.internal.r.f(canonicalName, "this as java.lang.String).substring(startIndex)");
        }
        String str2 = canonicalName;
        StringBuilder sb2 = new StringBuilder();
        F = kotlin.text.u.F(str2, '.', '_', false, 4, null);
        sb2.append(F);
        sb2.append(suffix);
        String sb3 = sb2.toString();
        try {
            if (fullPackage.length() == 0) {
                z11 = true;
            }
            if (z11) {
                str = sb3;
            } else {
                str = fullPackage + '.' + sb3;
            }
            Class<?> cls = Class.forName(str, true, klass.getClassLoader());
            kotlin.jvm.internal.r.e(cls, "null cannot be cast to non-null type java.lang.Class<T of androidx.room.Room.getGeneratedImplementation>");
            return (T) cls.newInstance();
        } catch (ClassNotFoundException unused) {
            throw new RuntimeException("Cannot find implementation for " + klass.getCanonicalName() + ". " + sb3 + " does not exist");
        } catch (IllegalAccessException unused2) {
            throw new RuntimeException("Cannot access the constructor " + klass + ".canonicalName");
        } catch (InstantiationException unused3) {
            throw new RuntimeException("Failed to create an instance of " + klass + ".canonicalName");
        }
    }

    public static final <T extends RoomDatabase> RoomDatabase.a<T> c(Context context, Class<T> klass) {
        kotlin.jvm.internal.r.g(context, "context");
        kotlin.jvm.internal.r.g(klass, "klass");
        return new RoomDatabase.a<>(context, klass, null);
    }
}
