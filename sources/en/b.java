package en;

import java.security.Permission;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;
import zm.c;
/* loaded from: classes5.dex */
class b implements zm.b {

    /* renamed from: e  reason: collision with root package name */
    private static Permission f42301e = new c("BC", "threadLocalEcImplicitlyCa");

    /* renamed from: f  reason: collision with root package name */
    private static Permission f42302f = new c("BC", "ecImplicitlyCa");

    /* renamed from: g  reason: collision with root package name */
    private static Permission f42303g = new c("BC", "threadLocalDhDefaultParams");

    /* renamed from: h  reason: collision with root package name */
    private static Permission f42304h = new c("BC", "DhDefaultParams");

    /* renamed from: i  reason: collision with root package name */
    private static Permission f42305i = new c("BC", "acceptableEcCurves");

    /* renamed from: j  reason: collision with root package name */
    private static Permission f42306j = new c("BC", "additionalEcParameters");

    /* renamed from: a  reason: collision with root package name */
    private ThreadLocal f42307a = new ThreadLocal();

    /* renamed from: b  reason: collision with root package name */
    private ThreadLocal f42308b = new ThreadLocal();

    /* renamed from: c  reason: collision with root package name */
    private volatile Set f42309c = new HashSet();

    /* renamed from: d  reason: collision with root package name */
    private volatile Map f42310d = new HashMap();
}
