package M1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class G implements M1.P {

    /* renamed from: d  reason: collision with root package name */
    public final boolean f1959d;

    public G(boolean r1) {
            r0 = this;
            r0.<init>()
            r0.f1959d = r1
            return
    }

    @Override // M1.P
    public final boolean b() {
            r1 = this;
            boolean r0 = r1.f1959d
            return r0
    }

    @Override // M1.P
    public final M1.f0 d() {
            r1 = this;
            r0 = 0
            return r0
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Empty{"
            r0.<init>(r1)
            boolean r1 = r2.f1959d
            if (r1 == 0) goto Le
            java.lang.String r1 = "Active"
            goto L10
        Le:
            java.lang.String r1 = "New"
        L10:
            r0.append(r1)
            r1 = 125(0x7d, float:1.75E-43)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
