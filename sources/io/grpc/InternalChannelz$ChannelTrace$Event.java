package io.grpc;

import com.box.androidsdk.content.models.BoxItem;
import javax.annotation.concurrent.Immutable;
@Immutable
/* loaded from: classes5.dex */
public final class InternalChannelz$ChannelTrace$Event {

    /* renamed from: a  reason: collision with root package name */
    public final String f45204a;

    /* renamed from: b  reason: collision with root package name */
    public final Severity f45205b;

    /* renamed from: c  reason: collision with root package name */
    public final long f45206c;

    /* renamed from: d  reason: collision with root package name */
    public final i0 f45207d;

    /* renamed from: e  reason: collision with root package name */
    public final i0 f45208e;

    /* loaded from: classes5.dex */
    public enum Severity {
        CT_UNKNOWN,
        CT_INFO,
        CT_WARNING,
        CT_ERROR
    }

    /* loaded from: classes5.dex */
    public static final class a {

        /* renamed from: a  reason: collision with root package name */
        private String f45209a;

        /* renamed from: b  reason: collision with root package name */
        private Severity f45210b;

        /* renamed from: c  reason: collision with root package name */
        private Long f45211c;

        /* renamed from: d  reason: collision with root package name */
        private i0 f45212d;

        /* renamed from: e  reason: collision with root package name */
        private i0 f45213e;

        public InternalChannelz$ChannelTrace$Event a() {
            boolean z10;
            com.google.common.base.o.o(this.f45209a, BoxItem.FIELD_DESCRIPTION);
            com.google.common.base.o.o(this.f45210b, "severity");
            com.google.common.base.o.o(this.f45211c, "timestampNanos");
            if (this.f45212d != null && this.f45213e != null) {
                z10 = false;
            } else {
                z10 = true;
            }
            com.google.common.base.o.u(z10, "at least one of channelRef and subchannelRef must be null");
            return new InternalChannelz$ChannelTrace$Event(this.f45209a, this.f45210b, this.f45211c.longValue(), this.f45212d, this.f45213e);
        }

        public a b(String str) {
            this.f45209a = str;
            return this;
        }

        public a c(Severity severity) {
            this.f45210b = severity;
            return this;
        }

        public a d(i0 i0Var) {
            this.f45213e = i0Var;
            return this;
        }

        public a e(long j10) {
            this.f45211c = Long.valueOf(j10);
            return this;
        }
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof InternalChannelz$ChannelTrace$Event)) {
            return false;
        }
        InternalChannelz$ChannelTrace$Event internalChannelz$ChannelTrace$Event = (InternalChannelz$ChannelTrace$Event) obj;
        if (!com.google.common.base.k.a(this.f45204a, internalChannelz$ChannelTrace$Event.f45204a) || !com.google.common.base.k.a(this.f45205b, internalChannelz$ChannelTrace$Event.f45205b) || this.f45206c != internalChannelz$ChannelTrace$Event.f45206c || !com.google.common.base.k.a(this.f45207d, internalChannelz$ChannelTrace$Event.f45207d) || !com.google.common.base.k.a(this.f45208e, internalChannelz$ChannelTrace$Event.f45208e)) {
            return false;
        }
        return true;
    }

    public int hashCode() {
        return com.google.common.base.k.b(this.f45204a, this.f45205b, Long.valueOf(this.f45206c), this.f45207d, this.f45208e);
    }

    public String toString() {
        return com.google.common.base.i.c(this).d(BoxItem.FIELD_DESCRIPTION, this.f45204a).d("severity", this.f45205b).c("timestampNanos", this.f45206c).d("channelRef", this.f45207d).d("subchannelRef", this.f45208e).toString();
    }

    private InternalChannelz$ChannelTrace$Event(String str, Severity severity, long j10, i0 i0Var, i0 i0Var2) {
        this.f45204a = str;
        this.f45205b = (Severity) com.google.common.base.o.o(severity, "severity");
        this.f45206c = j10;
        this.f45207d = i0Var;
        this.f45208e = i0Var2;
    }
}
