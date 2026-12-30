package l;
/* renamed from: l.E  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0419E {

    /* renamed from: b  reason: collision with root package name */
    public static final l.C0419E f4535b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final l.C0419E f4536c = null;

    /* renamed from: a  reason: collision with root package name */
    public final l.C0426L f4537a;

    static {
            l.E r0 = new l.E
            l.L r7 = new l.L
            r4 = 0
            r5 = 0
            r2 = 0
            r3 = 0
            r6 = 63
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r0.<init>(r7)
            l.C0419E.f4535b = r0
            l.E r0 = new l.E
            l.L r7 = new l.L
            r4 = 1
            r6 = 47
            r1 = r7
            r1.<init>(r2, r3, r4, r5, r6)
            r0.<init>(r7)
            l.C0419E.f4536c = r0
            return
    }

    public C0419E(l.C0426L r1) {
            r0 = this;
            r0.<init>()
            r0.f4537a = r1
            return
    }

    public final boolean equals(java.lang.Object r2) {
            r1 = this;
            boolean r0 = r2 instanceof l.C0419E
            if (r0 == 0) goto L12
            l.E r2 = (l.C0419E) r2
            l.L r2 = r2.f4537a
            l.L r0 = r1.f4537a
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
            l.L r0 = r1.f4537a
            int r0 = r0.hashCode()
            return r0
    }

    public final java.lang.String toString() {
            r4 = this;
            l.E r0 = l.C0419E.f4535b
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto Lb
            java.lang.String r0 = "ExitTransition.None"
            goto L53
        Lb:
            l.E r0 = l.C0419E.f4536c
            boolean r0 = r4.equals(r0)
            if (r0 == 0) goto L16
            java.lang.String r0 = "ExitTransition.KeepUntilTransitionsFinished"
            goto L53
        L16:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ExitTransition: \nFade - "
            r0.<init>(r1)
            l.L r1 = r4.f4537a
            l.F r2 = r1.f4549a
            r3 = 0
            if (r2 == 0) goto L29
            java.lang.String r2 = r2.toString()
            goto L2a
        L29:
            r2 = r3
        L2a:
            r0.append(r2)
            java.lang.String r2 = ",\nSlide - "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ",\nShrink - "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ",\nScale - "
            r0.append(r2)
            r0.append(r3)
            java.lang.String r2 = ",\nKeepUntilTransitionsFinished - "
            r0.append(r2)
            boolean r1 = r1.f4550b
            r0.append(r1)
            java.lang.String r0 = r0.toString()
        L53:
            return r0
    }
}
