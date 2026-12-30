package androidx.lifecycle;
/* renamed from: androidx.lifecycle.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0247g implements androidx.lifecycle.InterfaceC0258s {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f3663d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Object f3664e;

    /* renamed from: f  reason: collision with root package name */
    public final java.lang.Object f3665f;

    public C0247g(androidx.lifecycle.InterfaceC0245e r2, androidx.lifecycle.InterfaceC0258s r3) {
            r1 = this;
            r0 = 0
            r1.f3663d = r0
            java.lang.String r0 = "defaultLifecycleObserver"
            D1.i.e(r2, r0)
            r1.<init>()
            r1.f3664e = r2
            r1.f3665f = r3
            return
    }

    public C0247g(androidx.lifecycle.AbstractC0256p r2, k1.C0411e r3) {
            r1 = this;
            r0 = 1
            r1.f3663d = r0
            r1.<init>()
            r1.f3664e = r2
            r1.f3665f = r3
            return
    }

    public C0247g(androidx.lifecycle.InterfaceC0259t r3) {
            r2 = this;
            r0 = 2
            r2.f3663d = r0
            r2.<init>()
            r2.f3664e = r3
            androidx.lifecycle.d r0 = androidx.lifecycle.C0244d.f3659c
            java.lang.Class r3 = r3.getClass()
            java.util.HashMap r1 = r0.f3660a
            java.lang.Object r1 = r1.get(r3)
            androidx.lifecycle.b r1 = (androidx.lifecycle.C0242b) r1
            if (r1 == 0) goto L19
            goto L1e
        L19:
            r1 = 0
            androidx.lifecycle.b r1 = r0.a(r3, r1)
        L1e:
            r2.f3665f = r1
            return
    }

    @Override // androidx.lifecycle.InterfaceC0258s
    public final void b(androidx.lifecycle.InterfaceC0260u r4, androidx.lifecycle.EnumC0254n r5) {
            r3 = this;
            int r0 = r3.f3663d
            switch(r0) {
                case 0: goto L37;
                case 1: goto L24;
                default: goto L5;
            }
        L5:
            java.lang.Object r0 = r3.f3665f
            androidx.lifecycle.b r0 = (androidx.lifecycle.C0242b) r0
            java.util.HashMap r0 = r0.f3655a
            java.lang.Object r1 = r0.get(r5)
            java.util.List r1 = (java.util.List) r1
            java.lang.Object r2 = r3.f3664e
            androidx.lifecycle.t r2 = (androidx.lifecycle.InterfaceC0259t) r2
            androidx.lifecycle.C0242b.a(r1, r4, r5, r2)
            androidx.lifecycle.n r1 = androidx.lifecycle.EnumC0254n.ON_ANY
            java.lang.Object r0 = r0.get(r1)
            java.util.List r0 = (java.util.List) r0
            androidx.lifecycle.C0242b.a(r0, r4, r5, r2)
            return
        L24:
            androidx.lifecycle.n r4 = androidx.lifecycle.EnumC0254n.ON_START
            if (r5 != r4) goto L36
            java.lang.Object r4 = r3.f3664e
            androidx.lifecycle.p r4 = (androidx.lifecycle.AbstractC0256p) r4
            r4.b(r3)
            java.lang.Object r4 = r3.f3665f
            k1.e r4 = (k1.C0411e) r4
            r4.d()
        L36:
            return
        L37:
            int[] r0 = androidx.lifecycle.AbstractC0246f.f3662a
            int r1 = r5.ordinal()
            r0 = r0[r1]
            java.lang.Object r1 = r3.f3664e
            androidx.lifecycle.e r1 = (androidx.lifecycle.InterfaceC0245e) r1
            switch(r0) {
                case 1: goto L63;
                case 2: goto L5f;
                case 3: goto L5b;
                case 4: goto L57;
                case 5: goto L53;
                case 6: goto L4f;
                case 7: goto L47;
                default: goto L46;
            }
        L46:
            goto L66
        L47:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "ON_ANY must not been send by anybody"
            r4.<init>(r5)
            throw r4
        L4f:
            r1.getClass()
            goto L66
        L53:
            r1.c(r4)
            goto L66
        L57:
            r1.getClass()
            goto L66
        L5b:
            r1.a(r4)
            goto L66
        L5f:
            r1.d(r4)
            goto L66
        L63:
            r1.getClass()
        L66:
            java.lang.Object r0 = r3.f3665f
            androidx.lifecycle.s r0 = (androidx.lifecycle.InterfaceC0258s) r0
            if (r0 == 0) goto L6f
            r0.b(r4, r5)
        L6f:
            return
    }
}
