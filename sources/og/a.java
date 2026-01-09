package og;

import com.microsoft.graph.models.DriveItemUploadableProperties;
import md.c;
/* compiled from: DriveItemCreateUploadSessionParameterSet.java */
/* loaded from: classes4.dex */
public class a {
    @md.a
    @c(alternate = {"Item"}, value = "item")

    /* renamed from: a  reason: collision with root package name */
    public DriveItemUploadableProperties f49545a;

    /* compiled from: DriveItemCreateUploadSessionParameterSet.java */
    /* renamed from: og.a$a  reason: collision with other inner class name */
    /* loaded from: classes4.dex */
    public static final class C0653a {

        /* renamed from: a  reason: collision with root package name */
        protected DriveItemUploadableProperties f49546a;

        protected C0653a() {
        }

        public a a() {
            return new a(this);
        }

        public C0653a b(DriveItemUploadableProperties driveItemUploadableProperties) {
            this.f49546a = driveItemUploadableProperties;
            return this;
        }
    }

    protected a(C0653a c0653a) {
        this.f49545a = c0653a.f49546a;
    }

    public static C0653a a() {
        return new C0653a();
    }
}
