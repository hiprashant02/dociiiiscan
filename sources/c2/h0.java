package c2;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
/* compiled from: ScriptHandlerImpl.java */
/* loaded from: classes.dex */
public class h0 implements b2.c {

    /* renamed from: a  reason: collision with root package name */
    private final ScriptHandlerBoundaryInterface f7831a;

    private h0(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.f7831a = scriptHandlerBoundaryInterface;
    }

    public static h0 a(InvocationHandler invocationHandler) {
        return new h0((ScriptHandlerBoundaryInterface) so.a.a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }
}
