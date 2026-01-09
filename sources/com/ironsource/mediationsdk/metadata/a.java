package com.ironsource.mediationsdk.metadata;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
/* loaded from: classes4.dex */
public class a {

    /* renamed from: a  reason: collision with root package name */
    public static final String f25786a = "do_not_sell";

    /* renamed from: b  reason: collision with root package name */
    public static final String f25787b = "is_child_directed";

    /* renamed from: c  reason: collision with root package name */
    public static final String f25788c = "is_deviceid_optout";

    /* renamed from: d  reason: collision with root package name */
    public static final String f25789d = "google_family_self_certified_sdks";

    /* renamed from: e  reason: collision with root package name */
    public static final String f25790e = "iiqf";

    /* renamed from: f  reason: collision with root package name */
    public static final String f25791f = "is_test_suite";

    /* renamed from: g  reason: collision with root package name */
    public static final String f25792g = "true";

    /* renamed from: h  reason: collision with root package name */
    protected static final String f25793h = "false";

    /* renamed from: i  reason: collision with root package name */
    public static final String f25794i = "google_water_mark";

    /* renamed from: j  reason: collision with root package name */
    public static final String f25795j = "enable";

    /* renamed from: k  reason: collision with root package name */
    static final Set<String> f25796k;

    /* renamed from: l  reason: collision with root package name */
    static final Set<String> f25797l;

    /* renamed from: m  reason: collision with root package name */
    static final Set<String> f25798m;

    /* renamed from: n  reason: collision with root package name */
    public static final int f25799n = 2048;

    static {
        HashSet hashSet = new HashSet(Arrays.asList(f25787b, f25788c, f25791f, f25789d, f25790e));
        f25796k = hashSet;
        f25797l = new HashSet(Arrays.asList(f25788c, f25789d, f25791f, f25790e));
        HashSet hashSet2 = new HashSet(hashSet);
        f25798m = hashSet2;
        hashSet2.add(f25786a);
    }
}
