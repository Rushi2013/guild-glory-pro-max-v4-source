package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class L extends Y0.K {
    public L(Y0.S r1, android.view.WindowInsets r2) {
            r0 = this;
            r0.<init>(r1, r2)
            return
    }

    @Override // Y0.O
    public Y0.S a() {
            r2 = this;
            android.view.WindowInsets r0 = r2.f3136c
            android.view.WindowInsets r0 = A0.z.e(r0)
            r1 = 0
            Y0.S r0 = Y0.S.b(r1, r0)
            return r0
    }

    @Override // Y0.O
    public Y0.C0180c e() {
            r2 = this;
            android.view.WindowInsets r0 = r2.f3136c
            android.view.DisplayCutout r0 = A0.z.d(r0)
            if (r0 != 0) goto La
            r0 = 0
            goto L10
        La:
            Y0.c r1 = new Y0.c
            r1.<init>(r0)
            r0 = r1
        L10:
            return r0
    }

    @Override // Y0.J, Y0.O
    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof Y0.L
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            Y0.L r5 = (Y0.L) r5
            android.view.WindowInsets r1 = r5.f3136c
            android.view.WindowInsets r3 = r4.f3136c
            boolean r1 = java.util.Objects.equals(r3, r1)
            if (r1 == 0) goto L21
            T0.a r1 = r4.f3140g
            T0.a r5 = r5.f3140g
            boolean r5 = java.util.Objects.equals(r1, r5)
            if (r5 == 0) goto L21
            goto L22
        L21:
            r0 = r2
        L22:
            return r0
    }

    @Override // Y0.O
    public int hashCode() {
            r1 = this;
            android.view.WindowInsets r0 = r1.f3136c
            int r0 = r0.hashCode()
            return r0
    }
}
