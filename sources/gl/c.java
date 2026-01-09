package gl;

import kotlin.KotlinNothingValueException;
import kotlinx.serialization.SerializationException;
/* compiled from: AbstractPolymorphicSerializer.kt */
/* loaded from: classes5.dex */
public final class c {
    public static final Void a(String str, pk.c<?> baseClass) {
        String str2;
        kotlin.jvm.internal.r.g(baseClass, "baseClass");
        String str3 = "in the scope of '" + baseClass.e() + '\'';
        if (str == null) {
            str2 = "Class discriminator was missing and no default polymorphic serializers were registered " + str3;
        } else {
            str2 = "Class '" + str + "' is not registered for polymorphic serialization " + str3 + ".\nMark the base class as 'sealed' or register the serializer explicitly.";
        }
        throw new SerializationException(str2);
    }

    public static final Void b(pk.c<?> subClass, pk.c<?> baseClass) {
        kotlin.jvm.internal.r.g(subClass, "subClass");
        kotlin.jvm.internal.r.g(baseClass, "baseClass");
        String e10 = subClass.e();
        if (e10 == null) {
            e10 = String.valueOf(subClass);
        }
        a(e10, baseClass);
        throw new KotlinNothingValueException();
    }
}
