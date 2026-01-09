package com.google.firebase.messaging;

import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.internal.Objects;
import java.util.regex.Pattern;
/* JADX INFO: Access modifiers changed from: package-private */
/* compiled from: TopicOperation.java */
/* loaded from: classes2.dex */
public final class x0 {

    /* renamed from: d  reason: collision with root package name */
    private static final Pattern f19655d = Pattern.compile("[a-zA-Z0-9-_.~%]{1,900}");

    /* renamed from: a  reason: collision with root package name */
    private final String f19656a;

    /* renamed from: b  reason: collision with root package name */
    private final String f19657b;

    /* renamed from: c  reason: collision with root package name */
    private final String f19658c;

    private x0(String str, String str2) {
        this.f19656a = d(str2, str);
        this.f19657b = str;
        this.f19658c = str + "!" + str2;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static x0 a(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        String[] split = str.split("!", -1);
        if (split.length != 2) {
            return null;
        }
        return new x0(split[0], split[1]);
    }

    private static String d(String str, String str2) {
        if (str != null && str.startsWith("/topics/")) {
            Log.w("FirebaseMessaging", String.format("Format /topics/topic-name is deprecated. Only 'topic-name' should be used in %s.", str2));
            str = str.substring(8);
        }
        if (str != null && f19655d.matcher(str).matches()) {
            return str;
        }
        throw new IllegalArgumentException(String.format("Invalid topic name: %s does not match the allowed format %s.", str, "[a-zA-Z0-9-_.~%]{1,900}"));
    }

    public static x0 f(String str) {
        return new x0("S", str);
    }

    public String b() {
        return this.f19657b;
    }

    public String c() {
        return this.f19656a;
    }

    public String e() {
        return this.f19658c;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof x0)) {
            return false;
        }
        x0 x0Var = (x0) obj;
        if (!this.f19656a.equals(x0Var.f19656a) || !this.f19657b.equals(x0Var.f19657b)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return Objects.hashCode(this.f19657b, this.f19656a);
    }
}
