package rd;

import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.internal.mlkit_common.zzaa;
import com.google.android.gms.internal.mlkit_common.zzz;
import com.google.mlkit.common.sdkinternal.ModelType;
import com.google.mlkit.common.sdkinternal.model.BaseModel;
import java.util.EnumMap;
import java.util.Map;
/* compiled from: com.google.mlkit:common@@18.8.0 */
/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: e  reason: collision with root package name */
    private static final Map f51858e = new EnumMap(BaseModel.class);

    /* renamed from: f  reason: collision with root package name */
    public static final Map f51859f = new EnumMap(BaseModel.class);

    /* renamed from: a  reason: collision with root package name */
    private final String f51860a;

    /* renamed from: b  reason: collision with root package name */
    private final BaseModel f51861b;

    /* renamed from: c  reason: collision with root package name */
    private final ModelType f51862c;

    /* renamed from: d  reason: collision with root package name */
    private String f51863d;

    @KeepForSdk
    public String a() {
        return this.f51863d;
    }

    @KeepForSdk
    public String b() {
        String str = this.f51860a;
        if (str != null) {
            return str;
        }
        return (String) f51859f.get(this.f51861b);
    }

    @KeepForSdk
    public ModelType c() {
        return this.f51862c;
    }

    @KeepForSdk
    public String d() {
        String str = this.f51860a;
        if (str != null) {
            return str;
        }
        return "COM.GOOGLE.BASE_".concat(String.valueOf((String) f51859f.get(this.f51861b)));
    }

    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Objects.equal(this.f51860a, bVar.f51860a) && Objects.equal(this.f51861b, bVar.f51861b) && Objects.equal(this.f51862c, bVar.f51862c)) {
            return true;
        }
        return false;
    }

    public int hashCode() {
        return Objects.hashCode(this.f51860a, this.f51861b, this.f51862c);
    }

    public String toString() {
        zzz zzb = zzaa.zzb("RemoteModel");
        zzb.zza("modelName", this.f51860a);
        zzb.zza("baseModel", this.f51861b);
        zzb.zza("modelType", this.f51862c);
        return zzb.toString();
    }
}
