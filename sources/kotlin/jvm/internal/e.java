package kotlin.jvm.internal;

import java.io.Serializable;
import java.lang.annotation.Annotation;
import java.util.List;
import java.util.Map;
import kotlin.reflect.KVisibility;
/* compiled from: CallableReference.java */
/* loaded from: classes5.dex */
public abstract class e implements pk.b, Serializable {
    public static final Object NO_RECEIVER = a.f48045a;
    private final boolean isTopLevel;
    private final String name;
    private final Class owner;
    protected final Object receiver;
    private transient pk.b reflected;
    private final String signature;

    /* compiled from: CallableReference.java */
    /* loaded from: classes5.dex */
    private static class a implements Serializable {

        /* renamed from: a  reason: collision with root package name */
        private static final a f48045a = new a();

        private a() {
        }
    }

    public e() {
        this(NO_RECEIVER);
    }

    @Override // pk.b
    public Object call(Object... objArr) {
        return getReflected().call(objArr);
    }

    @Override // pk.b
    public Object callBy(Map map) {
        return getReflected().callBy(map);
    }

    public pk.b compute() {
        pk.b bVar = this.reflected;
        if (bVar == null) {
            pk.b computeReflected = computeReflected();
            this.reflected = computeReflected;
            return computeReflected;
        }
        return bVar;
    }

    protected abstract pk.b computeReflected();

    @Override // pk.a
    public List<Annotation> getAnnotations() {
        return getReflected().getAnnotations();
    }

    public Object getBoundReceiver() {
        return this.receiver;
    }

    public String getName() {
        return this.name;
    }

    public pk.e getOwner() {
        Class cls = this.owner;
        if (cls == null) {
            return null;
        }
        if (this.isTopLevel) {
            return g0.c(cls);
        }
        return g0.b(cls);
    }

    @Override // pk.b
    public List<Object> getParameters() {
        return getReflected().getParameters();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public pk.b getReflected() {
        pk.b compute = compute();
        if (compute != this) {
            return compute;
        }
        throw new ik.b();
    }

    @Override // pk.b
    public pk.k getReturnType() {
        return getReflected().getReturnType();
    }

    public String getSignature() {
        return this.signature;
    }

    @Override // pk.b
    public List<Object> getTypeParameters() {
        return getReflected().getTypeParameters();
    }

    @Override // pk.b
    public KVisibility getVisibility() {
        return getReflected().getVisibility();
    }

    @Override // pk.b
    public boolean isAbstract() {
        return getReflected().isAbstract();
    }

    @Override // pk.b
    public boolean isFinal() {
        return getReflected().isFinal();
    }

    @Override // pk.b
    public boolean isOpen() {
        return getReflected().isOpen();
    }

    @Override // pk.b
    public boolean isSuspend() {
        return getReflected().isSuspend();
    }

    protected e(Object obj) {
        this(obj, null, null, null, false);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public e(Object obj, Class cls, String str, String str2, boolean z10) {
        this.receiver = obj;
        this.owner = cls;
        this.name = str;
        this.signature = str2;
        this.isTopLevel = z10;
    }
}
