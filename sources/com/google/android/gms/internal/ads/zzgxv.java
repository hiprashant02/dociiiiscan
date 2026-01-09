package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgxp;
import com.google.android.gms.internal.ads.zzgxv;
import java.io.IOException;
import java.io.InputStream;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.nio.ByteBuffer;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgxv<MessageType extends zzgxv<MessageType, BuilderType>, BuilderType extends zzgxp<MessageType, BuilderType>> extends zzgvw<MessageType, BuilderType> {
    private static final int zza = Integer.MIN_VALUE;
    private static final int zzb = Integer.MAX_VALUE;
    private static Map<Class<?>, zzgxv<?, ?>> zzc = new ConcurrentHashMap();
    static final int zzr = Integer.MAX_VALUE;
    static final int zzs = 0;
    private int zzd = -1;
    protected zzham zzt = zzham.zzc();

    protected static zzgxx zzbA() {
        return zzgwd.zzd();
    }

    protected static zzgxx zzbB(zzgxx zzgxxVar) {
        int size = zzgxxVar.size();
        return zzgxxVar.zze(size + size);
    }

    protected static zzgxy zzbC() {
        return zzgxc.zze();
    }

    protected static zzgxy zzbD(zzgxy zzgxyVar) {
        int size = zzgxyVar.size();
        return zzgxyVar.zzg(size + size);
    }

    protected static zzgyc zzbE() {
        return zzgxm.zze();
    }

    protected static zzgyc zzbF(zzgyc zzgycVar) {
        int size = zzgycVar.size();
        return zzgycVar.zzg(size + size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzgyd zzbG() {
        return zzgxw.zzg();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzgyd zzbH(zzgyd zzgydVar) {
        int size = zzgydVar.size();
        return zzgydVar.zzh(size + size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzgyg zzbI() {
        return zzgyv.zzh();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzgyg zzbJ(zzgyg zzgygVar) {
        int size = zzgygVar.size();
        return zzgygVar.zze(size + size);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> zzgyh<E> zzbK() {
        return zzgzr.zzd();
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <E> zzgyh<E> zzbL(zzgyh<E> zzgyhVar) {
        int size = zzgyhVar.size();
        return zzgyhVar.zzf(size + size);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static Object zzbP(Method method, Object obj, Object... objArr) {
        try {
            return method.invoke(obj, objArr);
        } catch (IllegalAccessException e10) {
            throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", e10);
        } catch (InvocationTargetException e11) {
            Throwable cause = e11.getCause();
            if (!(cause instanceof RuntimeException)) {
                if (cause instanceof Error) {
                    throw ((Error) cause);
                }
                throw new RuntimeException("Unexpected exception thrown by generated accessor method.", cause);
            }
            throw ((RuntimeException) cause);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static Object zzbQ(zzgzg zzgzgVar, String str, Object[] objArr) {
        return new zzgzs(zzgzgVar, str, objArr);
    }

    static Method zzbR(Class cls, String str, Class... clsArr) {
        try {
            return cls.getMethod(str, clsArr);
        } catch (NoSuchMethodException e10) {
            String name = cls.getName();
            throw new RuntimeException("Generated message class \"" + name + "\" missing method \"" + str + "\".", e10);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv> void zzbZ(Class<T> cls, T t10) {
        t10.zzbV();
        zzc.put(cls, t10);
    }

    public static <ContainingType extends zzgzg, Type> zzgxt<ContainingType, Type> zzbe(ContainingType containingtype, zzgzg zzgzgVar, zzgya zzgyaVar, int i10, zzhay zzhayVar, boolean z10, Class cls) {
        return new zzgxt<>(containingtype, zzgzr.zzd(), zzgzgVar, new zzgxs(zzgyaVar, i10, zzhayVar, true, z10), cls);
    }

    public static <ContainingType extends zzgzg, Type> zzgxt<ContainingType, Type> zzbf(ContainingType containingtype, Type type, zzgzg zzgzgVar, zzgya zzgyaVar, int i10, zzhay zzhayVar, Class cls) {
        return new zzgxt<>(containingtype, type, zzgzgVar, new zzgxs(zzgyaVar, i10, zzhayVar, false, false), cls);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public static <T extends zzgxv> T zzbh(Class<T> cls) {
        zzgxv<?, ?> zzgxvVar = zzc.get(cls);
        if (zzgxvVar == null) {
            try {
                Class.forName(cls.getName(), true, cls.getClassLoader());
                zzgxvVar = zzc.get(cls);
            } catch (ClassNotFoundException e10) {
                throw new IllegalStateException("Class initialization cannot fail.", e10);
            }
        }
        if (zzgxvVar == null) {
            zzgxvVar = ((zzgxv) zzhas.zzg(cls)).zzbt();
            if (zzgxvVar != null) {
                zzc.put(cls, zzgxvVar);
            } else {
                throw new IllegalStateException();
            }
        }
        return zzgxvVar;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbk(T t10, InputStream inputStream) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        T t11 = (T) zzg(t10, inputStream, zzgxf.zza);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbl(T t10, InputStream inputStream, zzgxf zzgxfVar) {
        T t11 = (T) zzg(t10, inputStream, zzgxfVar);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbm(T t10, zzgwn zzgwnVar) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        T t11 = (T) zzbr(t10, zzgwnVar, zzgxf.zza);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbn(T t10, zzgwt zzgwtVar) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        return (T) zzbs(t10, zzgwtVar, zzgxf.zza);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbo(T t10, InputStream inputStream) {
        zzgwt zzG = zzgwt.zzG(inputStream, 4096);
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        T t11 = (T) zzbz(t10, zzG, zzgxf.zza);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbp(T t10, ByteBuffer byteBuffer) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        return (T) zzbv(t10, byteBuffer, zzgxf.zza);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbq(T t10, byte[] bArr) {
        int length = bArr.length;
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        T t11 = (T) zzi(t10, bArr, 0, length, zzgxf.zza);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbr(T t10, zzgwn zzgwnVar, zzgxf zzgxfVar) {
        T t11 = (T) zzh(t10, zzgwnVar, zzgxfVar);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbs(T t10, zzgwt zzgwtVar, zzgxf zzgxfVar) {
        T t11 = (T) zzbz(t10, zzgwtVar, zzgxfVar);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbu(T t10, InputStream inputStream, zzgxf zzgxfVar) {
        T t11 = (T) zzbz(t10, zzgwt.zzG(inputStream, 4096), zzgxfVar);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbv(T t10, ByteBuffer byteBuffer, zzgxf zzgxfVar) {
        zzgwt zzH;
        int i10 = zzgwt.zze;
        if (byteBuffer.hasArray()) {
            zzH = zzgwt.zzH(byteBuffer.array(), byteBuffer.arrayOffset() + byteBuffer.position(), byteBuffer.remaining(), false);
        } else {
            if (byteBuffer.isDirect()) {
                int i11 = zzgwr.zza;
                if (zzhas.zzB()) {
                    zzH = new zzgwr(byteBuffer, false, null);
                }
            }
            int remaining = byteBuffer.remaining();
            byte[] bArr = new byte[remaining];
            byteBuffer.duplicate().get(bArr);
            zzH = zzgwt.zzH(bArr, 0, remaining, true);
        }
        T t11 = (T) zzbs(t10, zzH, zzgxfVar);
        zzf(t11);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T extends zzgxv<T, ?>> T zzbx(T t10, byte[] bArr, zzgxf zzgxfVar) {
        T t11 = (T) zzi(t10, bArr, 0, bArr.length, zzgxfVar);
        zzf(t11);
        return t11;
    }

    protected static <T extends zzgxv<T, ?>> T zzby(T t10, zzgwt zzgwtVar) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        return (T) zzbz(t10, zzgwtVar, zzgxf.zza);
    }

    static <T extends zzgxv<T, ?>> T zzbz(T t10, zzgwt zzgwtVar, zzgxf zzgxfVar) {
        T t11 = (T) t10.zzbj();
        try {
            zzgzz zzb2 = zzgzq.zza().zzb(t11.getClass());
            zzb2.zzh(t11, zzgwu.zzq(zzgwtVar), zzgxfVar);
            zzb2.zzf(t11);
            return t11;
        } catch (zzgyk e10) {
            if (e10.zzb()) {
                throw new zzgyk(e10);
            }
            throw e10;
        } catch (zzhak e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzgyk) {
                throw ((zzgyk) e12.getCause());
            }
            throw new zzgyk(e12);
        } catch (RuntimeException e13) {
            if (e13.getCause() instanceof zzgyk) {
                throw ((zzgyk) e13.getCause());
            }
            throw e13;
        }
    }

    private int zzc(zzgzz<?> zzgzzVar) {
        if (zzgzzVar == null) {
            return zzgzq.zza().zzb(getClass()).zza(this);
        }
        return zzgzzVar.zza(this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <MessageType extends zzgxr<MessageType, BuilderType>, BuilderType, T> zzgxt<MessageType, T> zzd(zzgxd<MessageType, T> zzgxdVar) {
        return (zzgxt) zzgxdVar;
    }

    private static <T extends zzgxv<T, ?>> T zzf(T t10) {
        if (t10 != null && !t10.zzbw()) {
            throw t10.zzaP().zza();
        }
        return t10;
    }

    private static <T extends zzgxv<T, ?>> T zzg(T t10, InputStream inputStream, zzgxf zzgxfVar) {
        try {
            int read = inputStream.read();
            if (read == -1) {
                return null;
            }
            zzgwt zzG = zzgwt.zzG(new zzgvu(inputStream, zzgwt.zzE(read, inputStream)), 4096);
            T t11 = (T) zzbz(t10, zzG, zzgxfVar);
            zzG.zzy(0);
            return t11;
        } catch (zzgyk e10) {
            if (e10.zzb()) {
                throw new zzgyk(e10);
            }
            throw e10;
        } catch (IOException e11) {
            throw new zzgyk(e11);
        }
    }

    private static <T extends zzgxv<T, ?>> T zzh(T t10, zzgwn zzgwnVar, zzgxf zzgxfVar) {
        zzgwt zzl = zzgwnVar.zzl();
        T t11 = (T) zzbz(t10, zzl, zzgxfVar);
        zzl.zzy(0);
        return t11;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static <T extends zzgxv<T, ?>> T zzi(T t10, byte[] bArr, int i10, int i11, zzgxf zzgxfVar) {
        if (i11 == 0) {
            return t10;
        }
        T t11 = (T) t10.zzbj();
        try {
            zzgzz zzb2 = zzgzq.zza().zzb(t11.getClass());
            zzb2.zzi(t11, bArr, i10, i10 + i11, new zzgwb(zzgxfVar));
            zzb2.zzf(t11);
            return t11;
        } catch (zzgyk e10) {
            if (e10.zzb()) {
                throw new zzgyk(e10);
            }
            throw e10;
        } catch (zzhak e11) {
            throw e11.zza();
        } catch (IOException e12) {
            if (e12.getCause() instanceof zzgyk) {
                throw ((zzgyk) e12.getCause());
            }
            throw new zzgyk(e12);
        } catch (IndexOutOfBoundsException unused) {
            throw new zzgyk("While parsing a protocol message, the input ended unexpectedly in the middle of a field.  This could mean either that the input has been truncated or that an embedded message misreported its own length.");
        }
    }

    private void zzj() {
        if (this.zzt == zzham.zzc()) {
            this.zzt = zzham.zzf();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final <T extends zzgxv<T, ?>> boolean zzk(T t10, boolean z10) {
        Object obj;
        byte byteValue = ((Byte) t10.zzdc(zzgxu.GET_MEMOIZED_IS_INITIALIZED, null, null)).byteValue();
        if (byteValue == 1) {
            return true;
        }
        if (byteValue == 0) {
            return false;
        }
        boolean zzl = zzgzq.zza().zzb(t10.getClass()).zzl(t10);
        if (z10) {
            if (true != zzl) {
                obj = null;
            } else {
                obj = t10;
            }
            t10.zzdc(zzgxu.SET_MEMOIZED_IS_INITIALIZED, obj, null);
        }
        return zzl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }
        return zzgzq.zza().zzb(getClass()).zzk(this, (zzgxv) obj);
    }

    public int hashCode() {
        if (zzcd()) {
            return zzaW();
        }
        if (zzcc()) {
            zzca(zzaW());
        }
        return zzaX();
    }

    public String toString() {
        return zzgzi.zza(this, super.toString());
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgvw
    public int zzaL() {
        return this.zzd & Integer.MAX_VALUE;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgvw
    public int zzaM(zzgzz zzgzzVar) {
        if (zzcd()) {
            int zzc2 = zzc(zzgzzVar);
            if (zzc2 >= 0) {
                return zzc2;
            }
            throw new IllegalStateException("serialized size must be non-negative, was " + zzc2);
        } else if (zzaL() != Integer.MAX_VALUE) {
            return zzaL();
        } else {
            int zzc3 = zzc(zzgzzVar);
            zzaS(zzc3);
            return zzc3;
        }
    }

    @Override // com.google.android.gms.internal.ads.zzgvw
    public zzgzl zzaO() {
        throw new UnsupportedOperationException("Lite does not support the mutable API.");
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    @Override // com.google.android.gms.internal.ads.zzgvw
    public void zzaS(int i10) {
        if (i10 >= 0) {
            this.zzd = i10 | (this.zzd & zza);
            return;
        }
        throw new IllegalStateException("serialized size must be non-negative, was " + i10);
    }

    int zzaW() {
        return zzgzq.zza().zzb(getClass()).zzb(this);
    }

    int zzaX() {
        return this.zzq;
    }

    @Override // com.google.android.gms.internal.ads.zzgzg
    public int zzaY() {
        return zzaM(null);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends zzgxv<MessageType, BuilderType>, BuilderType extends zzgxp<MessageType, BuilderType>> BuilderType zzaZ() {
        return (BuilderType) zzdc(zzgxu.NEW_BUILDER, null, null);
    }

    public final zzgzo<MessageType> zzbN() {
        return (zzgzo) zzdc(zzgxu.GET_PARSER, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public Object zzbO() {
        return zzdc(zzgxu.BUILD_MESSAGE_INFO, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzbS() {
        this.zzq = 0;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzbT() {
        zzaS(Integer.MAX_VALUE);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public void zzbU() {
        zzgzq.zza().zzb(getClass()).zzf(this);
        zzbV();
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public void zzbV() {
        this.zzd &= Integer.MAX_VALUE;
    }

    protected void zzbW(int i10, zzgwn zzgwnVar) {
        zzj();
        zzham zzhamVar = this.zzt;
        zzhamVar.zzg();
        if (i10 != 0) {
            zzhamVar.zzj((i10 << 3) | 2, zzgwnVar);
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    protected final void zzbX(zzham zzhamVar) {
        this.zzt = zzham.zze(this.zzt, zzhamVar);
    }

    protected void zzbY(int i10, int i11) {
        zzj();
        zzham zzhamVar = this.zzt;
        zzhamVar.zzg();
        if (i10 != 0) {
            zzhamVar.zzj(i10 << 3, Long.valueOf(i11));
            return;
        }
        throw new IllegalArgumentException("Zero is not a valid field number.");
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public final <MessageType extends zzgxv<MessageType, BuilderType>, BuilderType extends zzgxp<MessageType, BuilderType>> BuilderType zzba(MessageType messagetype) {
        BuilderType zzaZ = zzaZ();
        zzaZ.zzbj(messagetype);
        return zzaZ;
    }

    @Override // com.google.android.gms.internal.ads.zzgzg
    /* renamed from: zzbb */
    public final BuilderType zzcX() {
        return (BuilderType) zzdc(zzgxu.NEW_BUILDER, null, null);
    }

    /* renamed from: zzbc */
    public final BuilderType zzbM() {
        BuilderType buildertype = (BuilderType) zzdc(zzgxu.NEW_BUILDER, null, null);
        buildertype.zzbj(this);
        return buildertype;
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    /* renamed from: zzbi */
    public final MessageType zzbt() {
        return (MessageType) zzdc(zzgxu.GET_DEFAULT_INSTANCE, null, null);
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public MessageType zzbj() {
        return (MessageType) zzdc(zzgxu.NEW_MUTABLE_INSTANCE, null, null);
    }

    @Override // com.google.android.gms.internal.ads.zzgzh
    public final boolean zzbw() {
        return zzk(this, true);
    }

    @Override // com.google.android.gms.internal.ads.zzgzg
    public void zzcY(zzgxa zzgxaVar) {
        zzgzq.zza().zzb(getClass()).zzj(this, zzgxb.zza(zzgxaVar));
    }

    void zzca(int i10) {
        this.zzq = i10;
    }

    boolean zzcc() {
        if (zzaX() == 0) {
            return true;
        }
        return false;
    }

    /* JADX INFO: Access modifiers changed from: package-private */
    public boolean zzcd() {
        if ((this.zzd & zza) != 0) {
            return true;
        }
        return false;
    }

    protected boolean zzce(int i10, zzgwt zzgwtVar) {
        if ((i10 & 7) == 4) {
            return false;
        }
        zzj();
        return this.zzt.zzm(i10, zzgwtVar);
    }

    protected abstract Object zzdc(zzgxu zzgxuVar, Object obj, Object obj2);
}
