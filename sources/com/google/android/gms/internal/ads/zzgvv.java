package com.google.android.gms.internal.ads;

import com.google.android.gms.internal.ads.zzgvv;
import com.google.android.gms.internal.ads.zzgvw;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.RandomAccess;
/* compiled from: com.google.android.gms:play-services-ads-api@@24.2.0 */
/* loaded from: classes3.dex */
public abstract class zzgvv<MessageType extends zzgvw<MessageType, BuilderType>, BuilderType extends zzgvv<MessageType, BuilderType>> implements zzgzf {
    private String zza(String str) {
        String name = getClass().getName();
        return "Reading " + name + " from a " + str + " threw an IOException (should never happen).";
    }

    private static <T> void zzb(Iterable<T> iterable, List<? super T> list) {
        if (iterable instanceof Collection) {
            int size = ((Collection) iterable).size();
            if (list instanceof ArrayList) {
                ((ArrayList) list).ensureCapacity(list.size() + size);
            } else if (list instanceof zzgzr) {
                ((zzgzr) list).zze(list.size() + size);
            }
        }
        int size2 = list.size();
        if ((iterable instanceof List) && (iterable instanceof RandomAccess)) {
            List list2 = (List) iterable;
            int size3 = list2.size();
            for (int i10 = 0; i10 < size3; i10++) {
                Object obj = (Object) list2.get(i10);
                if (obj == 0) {
                    zzc(list, size2);
                }
                list.add(obj);
            }
            return;
        }
        for (Object obj2 : iterable) {
            if (obj2 == null) {
                zzc(list, size2);
            }
            list.add(obj2);
        }
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static zzhak zzbb(zzgzg zzgzgVar) {
        return new zzhak(zzgzgVar);
    }

    @Deprecated
    protected static <T> void zzbc(Iterable<T> iterable, Collection<? super T> collection) {
        zzbd(iterable, (List) collection);
    }

    /* JADX INFO: Access modifiers changed from: protected */
    public static <T> void zzbd(Iterable<T> iterable, List<? super T> list) {
        byte[] bArr = zzgyi.zzb;
        iterable.getClass();
        if (iterable instanceof zzgys) {
            List zza = ((zzgys) iterable).zza();
            zzgys zzgysVar = (zzgys) list;
            int size = list.size();
            for (Object obj : zza) {
                if (obj == null) {
                    String str = "Element at index " + (zzgysVar.size() - size) + " is null.";
                    int size2 = zzgysVar.size();
                    while (true) {
                        size2--;
                        if (size2 < size) {
                            break;
                        }
                        zzgysVar.remove(size2);
                    }
                    throw new NullPointerException(str);
                } else if (obj instanceof zzgwn) {
                    zzgwn zzgwnVar = (zzgwn) obj;
                    zzgysVar.zzb();
                } else if (obj instanceof byte[]) {
                    byte[] bArr2 = (byte[]) obj;
                    zzgwn.zzv(bArr2, 0, bArr2.length);
                    zzgysVar.zzb();
                } else {
                    zzgysVar.add((String) obj);
                }
            }
        } else if (iterable instanceof zzgzp) {
            list.addAll((Collection) iterable);
        } else {
            zzb(iterable, list);
        }
    }

    private static void zzc(List<?> list, int i10) {
        String str = "Element at index " + (list.size() - i10) + " is null.";
        int size = list.size();
        while (true) {
            size--;
            if (size >= i10) {
                list.remove(size);
            } else {
                throw new NullPointerException(str);
            }
        }
    }

    @Override // 
    /* renamed from: zzaC */
    public abstract BuilderType zzaP();

    protected abstract BuilderType zzaD(MessageType messagetype);

    public BuilderType zzaE(zzgwn zzgwnVar) {
        try {
            zzgwt zzl = zzgwnVar.zzl();
            zzaR(zzl);
            zzl.zzy(0);
            return this;
        } catch (zzgyk e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(zza("ByteString"), e11);
        }
    }

    /* renamed from: zzaF */
    public BuilderType zzaR(zzgwt zzgwtVar) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        return zzaW(zzgwtVar, zzgxf.zza);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: zzaG */
    public BuilderType zzaS(zzgzg zzgzgVar) {
        if (zzbt().getClass().isInstance(zzgzgVar)) {
            return (BuilderType) zzaD((zzgvw) zzgzgVar);
        }
        throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
    }

    public BuilderType zzaH(InputStream inputStream) {
        zzgwt zzG = zzgwt.zzG(inputStream, 4096);
        zzaR(zzG);
        zzG.zzy(0);
        return this;
    }

    /* renamed from: zzaI */
    public BuilderType zzaU(byte[] bArr) {
        return zzaZ(bArr, 0, bArr.length);
    }

    public BuilderType zzaJ(zzgwn zzgwnVar, zzgxf zzgxfVar) {
        try {
            zzgwt zzl = zzgwnVar.zzl();
            zzaW(zzl, zzgxfVar);
            zzl.zzy(0);
            return this;
        } catch (zzgyk e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(zza("ByteString"), e11);
        }
    }

    @Override // 
    /* renamed from: zzaK */
    public abstract BuilderType zzaW(zzgwt zzgwtVar, zzgxf zzgxfVar);

    public BuilderType zzaL(InputStream inputStream, zzgxf zzgxfVar) {
        zzgwt zzG = zzgwt.zzG(inputStream, 4096);
        zzaW(zzG, zzgxfVar);
        zzG.zzy(0);
        return this;
    }

    /* renamed from: zzaM */
    public BuilderType zzaY(byte[] bArr, zzgxf zzgxfVar) {
        return zzba(bArr, 0, bArr.length, zzgxfVar);
    }

    @Override // 
    /* renamed from: zzaN */
    public BuilderType zzaZ(byte[] bArr, int i10, int i11) {
        try {
            zzgwt zzH = zzgwt.zzH(bArr, i10, i11, false);
            zzaR(zzH);
            zzH.zzy(0);
            return this;
        } catch (zzgyk e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(zza("byte array"), e11);
        }
    }

    @Override // 
    /* renamed from: zzaO */
    public BuilderType zzba(byte[] bArr, int i10, int i11, zzgxf zzgxfVar) {
        try {
            zzgwt zzH = zzgwt.zzH(bArr, i10, i11, false);
            zzaW(zzH, zzgxfVar);
            zzH.zzy(0);
            return this;
        } catch (zzgyk e10) {
            throw e10;
        } catch (IOException e11) {
            throw new RuntimeException(zza("byte array"), e11);
        }
    }

    public /* bridge */ /* synthetic */ zzgzf zzaQ(zzgwn zzgwnVar) {
        zzaE(zzgwnVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzgzf zzaT(InputStream inputStream) {
        zzaH(inputStream);
        return this;
    }

    public /* bridge */ /* synthetic */ zzgzf zzaV(zzgwn zzgwnVar, zzgxf zzgxfVar) {
        zzaJ(zzgwnVar, zzgxfVar);
        return this;
    }

    public /* bridge */ /* synthetic */ zzgzf zzaX(InputStream inputStream, zzgxf zzgxfVar) {
        zzaL(inputStream, zzgxfVar);
        return this;
    }

    public boolean zzbe(InputStream inputStream) {
        int i10 = zzgxf.zzb;
        int i11 = zzgzq.zza;
        return zzbf(inputStream, zzgxf.zza);
    }

    public boolean zzbf(InputStream inputStream, zzgxf zzgxfVar) {
        int read = inputStream.read();
        if (read == -1) {
            return false;
        }
        zzaL(new zzgvu(inputStream, zzgwt.zzE(read, inputStream)), zzgxfVar);
        return true;
    }
}
