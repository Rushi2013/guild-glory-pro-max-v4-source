package l;
/* renamed from: l.D  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0418D {

    /* renamed from: b  reason: collision with root package name */
    public static final l.C0418D f4533b = null;

    /* renamed from: a  reason: collision with root package name */
    public final l.C0426L f4534a;

    static {
            l.D r0 = new l.D
            l.L r7 = new l.L
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r0.<init>(r7)
            l.C0418D.f4533b = r0
            return
    }

    public C0418D(l.C0426L r1) {
            r0 = this;
            r0.<init>()
            r0.f4534a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof l.C0418D
            if (r0 == 0) goto L12
            l.D r2 = (l.C0418D) r2
            l.L r2 = r2.f4534a
            l.L r0 = r1.f4534a
            boolean r2 = D1.i.a(r2, r0)
            if (r2 == 0) goto L12
            r2 = 1
            goto L13
        L12:
            r2 = 0
        L13:
            return r2
    }

    public final int hashCode() {
            r1 = this;
            l.L r0 = r1.f4534a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            l.D r0 = l.C0418D.f4533b
            boolean r0 = r3.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = "EnterTransition.None"
            goto L3e
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "EnterTransition: \nFade - "
            r0.<init>(r1)
            l.L r1 = r3.f4534a
            l.F r1 = r1.f4549a
            r2 = 0
            if (r1 == 0) goto L1e
            java.lang.String r1 = r1.toString()
            goto L1f
        L1e:
            r1 = r2
        L1f:
            r0.append(r1)
            java.lang.String r1 = ",\nSlide - "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ",\nShrink - "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r1 = ",\nScale - "
            r0.append(r1)
            r0.append(r2)
            java.lang.String r0 = r0.toString()
        L3e:
            return r0
    }
}
