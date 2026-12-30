package E0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class a implements Z.O, j1.InterfaceC0388d {

    /* renamed from: e  reason: collision with root package name */
    public static E0.a f977e;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ int f978d;

    public a() {
            r2 = this;
            r0 = 1
            r2.f978d = r0
            r2.<init>()
            D0.b r0 = new D0.b
            r0.<init>()
            D0.c r0 = new D0.c
            r0.<init>()
            int[] r1 = D0.a.f907a
            r0.f916a = r1
            java.lang.Object[] r1 = D0.a.f908b
            r0.f917b = r1
            r1 = 0
            r0.f918c = r1
            return
    }

    public /* synthetic */ a(int r1) {
            r0 = this;
            r0.f978d = r1
            r0.<init>()
            return
    }

    public static final float[] a() {
            float[] r0 = m.C0467q.f4871s
            if (r0 == 0) goto L5
            goto Lb
        L5:
            r0 = 91
            float[] r0 = new float[r0]
            m.C0467q.f4871s = r0
        Lb:
            return r0
    }

    public static final float d(float r7, float[] r8, float[] r9) {
            float r0 = java.lang.Math.abs(r7)
            float r1 = java.lang.Math.signum(r7)
            int r2 = java.util.Arrays.binarySearch(r8, r0)
            if (r2 < 0) goto L12
            r7 = r9[r2]
            float r1 = r1 * r7
            goto L5f
        L12:
            int r2 = r2 + 1
            int r2 = -r2
            int r3 = r2 + (-1)
            int r4 = r8.length
            int r4 = r4 + (-1)
            r5 = 0
            if (r3 < r4) goto L30
            int r0 = r8.length
            int r0 = r0 + (-1)
            r0 = r8[r0]
            int r8 = r8.length
            int r8 = r8 + (-1)
            r8 = r9[r8]
            int r9 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r9 != 0) goto L2c
            goto L60
        L2c:
            float r8 = r8 / r0
            float r5 = r8 * r7
            goto L60
        L30:
            r7 = -1
            if (r3 != r7) goto L3c
            r7 = 0
            r8 = r8[r7]
            r7 = r9[r7]
            r9 = r8
            r8 = r5
            r3 = r8
            goto L48
        L3c:
            r7 = r8[r3]
            r8 = r8[r2]
            r3 = r9[r3]
            r9 = r9[r2]
            r6 = r8
            r8 = r7
            r7 = r9
            r9 = r6
        L48:
            int r2 = (r8 > r9 ? 1 : (r8 == r9 ? 0 : -1))
            if (r2 != 0) goto L4e
            r0 = r5
            goto L51
        L4e:
            float r0 = r0 - r8
            float r9 = r9 - r8
            float r0 = r0 / r9
        L51:
            r8 = 1065353216(0x3f800000, float:1.0)
            float r8 = java.lang.Math.min(r8, r0)
            float r8 = java.lang.Math.max(r5, r8)
            float r7 = r7 - r3
            float r7 = r7 * r8
            float r7 = r7 + r3
            float r1 = r1 * r7
        L5f:
            r5 = r1
        L60:
            return r5
    }

    public static android.graphics.Typeface f(java.lang.String r2, E0.l r3, int r4) {
            r0 = 0
            boolean r1 = E0.j.a(r4, r0)
            if (r1 == 0) goto L1a
            E0.l r1 = E0.l.f990f
            boolean r1 = D1.i.a(r3, r1)
            if (r1 == 0) goto L1a
            if (r2 == 0) goto L17
            int r1 = r2.length()
            if (r1 != 0) goto L1a
        L17:
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            return r2
        L1a:
            if (r2 != 0) goto L1f
            android.graphics.Typeface r2 = android.graphics.Typeface.DEFAULT
            goto L23
        L1f:
            android.graphics.Typeface r2 = android.graphics.Typeface.create(r2, r0)
        L23:
            int r3 = r3.f996d
            r0 = 1
            boolean r4 = E0.j.a(r4, r0)
            android.graphics.Typeface r2 = A0.z.b(r2, r3, r4)
            return r2
    }

    public static android.graphics.Typeface g(java.lang.String r1, E0.l r2, int r3) {
            r0 = 0
            boolean r0 = E0.j.a(r3, r0)
            if (r0 == 0) goto L1a
            E0.l r0 = E0.l.f990f
            boolean r0 = D1.i.a(r2, r0)
            if (r0 == 0) goto L1a
            if (r1 == 0) goto L17
            int r0 = r1.length()
            if (r0 != 0) goto L1a
        L17:
            android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT
            return r1
        L1a:
            int r2 = i0.c.t(r2, r3)
            if (r1 == 0) goto L2c
            int r3 = r1.length()
            if (r3 != 0) goto L27
            goto L2c
        L27:
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r1, r2)
            goto L30
        L2c:
            android.graphics.Typeface r1 = android.graphics.Typeface.defaultFromStyle(r2)
        L30:
            return r1
    }

    private final void k() {
            r0 = this;
            return
    }

    private final void l(int r1, java.io.Serializable r2) {
            r0 = this;
            return
    }

    @Override // Z.O
    public Z.H b(long r3, L0.k r5, L0.b r6) {
            r2 = this;
            Z.F r5 = new Z.F
            r0 = 0
            Y.e r3 = Y.f.d(r0, r3)
            r5.<init>(r3)
            return r5
    }

    @Override // j1.InterfaceC0388d
    public void c(int r4, java.io.Serializable r5) {
            r3 = this;
            int r0 = r3.f978d
            switch(r0) {
                case 20: goto L3d;
                default: goto L5;
            }
        L5:
            switch(r4) {
                case 1: goto L26;
                case 2: goto L23;
                case 3: goto L20;
                case 4: goto L1d;
                case 5: goto L1a;
                case 6: goto L17;
                case 7: goto L14;
                case 8: goto L11;
                case 9: goto L8;
                case 10: goto Le;
                case 11: goto Lb;
                default: goto L8;
            }
        L8:
            java.lang.String r0 = ""
            goto L28
        Lb:
            java.lang.String r0 = "RESULT_DELETE_SKIP_FILE_SUCCESS"
            goto L28
        Le:
            java.lang.String r0 = "RESULT_INSTALL_SKIP_FILE_SUCCESS"
            goto L28
        L11:
            java.lang.String r0 = "RESULT_PARSE_EXCEPTION"
            goto L28
        L14:
            java.lang.String r0 = "RESULT_IO_EXCEPTION"
            goto L28
        L17:
            java.lang.String r0 = "RESULT_BASELINE_PROFILE_NOT_FOUND"
            goto L28
        L1a:
            java.lang.String r0 = "RESULT_DESIRED_FORMAT_UNSUPPORTED"
            goto L28
        L1d:
            java.lang.String r0 = "RESULT_NOT_WRITABLE"
            goto L28
        L20:
            java.lang.String r0 = "RESULT_UNSUPPORTED_ART_VERSION"
            goto L28
        L23:
            java.lang.String r0 = "RESULT_ALREADY_INSTALLED"
            goto L28
        L26:
            java.lang.String r0 = "RESULT_INSTALL_SUCCESS"
        L28:
            r1 = 6
            java.lang.String r2 = "ProfileInstaller"
            if (r4 == r1) goto L38
            r1 = 7
            if (r4 == r1) goto L38
            r1 = 8
            if (r4 == r1) goto L38
            android.util.Log.d(r2, r0)
            goto L3d
        L38:
            java.lang.Throwable r5 = (java.lang.Throwable) r5
            android.util.Log.e(r2, r0, r5)
        L3d:
            return
    }

    @Override // j1.InterfaceC0388d
    public void e() {
            r2 = this;
            int r0 = r2.f978d
            switch(r0) {
                case 20: goto Lc;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = "ProfileInstaller"
            java.lang.String r1 = "DIAGNOSTIC_PROFILE_IS_COMPRESSED"
            android.util.Log.d(r0, r1)
        Lc:
            return
    }

    public android.graphics.Typeface h(E0.n r5, E0.l r6, int r7) {
            r4 = this;
            int r0 = r4.f978d
            switch(r0) {
                case 2: goto L74;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = r5.f998d
            int r1 = r6.f996d
            int r1 = r1 / 100
            r2 = 2
            if (r1 < 0) goto L17
            if (r1 >= r2) goto L17
            java.lang.String r1 = "-thin"
            java.lang.String r0 = r0.concat(r1)
            goto L44
        L17:
            r3 = 4
            if (r2 > r1) goto L23
            if (r1 >= r3) goto L23
            java.lang.String r1 = "-light"
            java.lang.String r0 = r0.concat(r1)
            goto L44
        L23:
            if (r1 != r3) goto L26
            goto L44
        L26:
            r2 = 5
            if (r1 != r2) goto L30
            java.lang.String r1 = "-medium"
            java.lang.String r0 = r0.concat(r1)
            goto L44
        L30:
            r2 = 6
            r3 = 8
            if (r2 > r1) goto L38
            if (r1 >= r3) goto L38
            goto L44
        L38:
            if (r3 > r1) goto L44
            r2 = 11
            if (r1 >= r2) goto L44
            java.lang.String r1 = "-black"
            java.lang.String r0 = r0.concat(r1)
        L44:
            int r1 = r0.length()
            r2 = 0
            if (r1 != 0) goto L4c
            goto L6b
        L4c:
            android.graphics.Typeface r0 = g(r0, r6, r7)
            android.graphics.Typeface r1 = android.graphics.Typeface.DEFAULT
            int r3 = i0.c.t(r6, r7)
            android.graphics.Typeface r1 = android.graphics.Typeface.create(r1, r3)
            boolean r1 = D1.i.a(r0, r1)
            if (r1 != 0) goto L6b
            android.graphics.Typeface r1 = g(r2, r6, r7)
            boolean r1 = D1.i.a(r0, r1)
            if (r1 != 0) goto L6b
            r2 = r0
        L6b:
            if (r2 != 0) goto L73
            java.lang.String r5 = r5.f998d
            android.graphics.Typeface r2 = g(r5, r6, r7)
        L73:
            return r2
        L74:
            java.lang.String r5 = r5.f998d
            android.graphics.Typeface r5 = f(r5, r6, r7)
            return r5
    }

    public android.content.pm.Signature[] i(android.content.pm.PackageManager r2, java.lang.String r3) {
            r1 = this;
            r0 = 64
            android.content.pm.PackageInfo r2 = r2.getPackageInfo(r3, r0)
            android.content.pm.Signature[] r2 = r2.signatures
            return r2
    }

    public boolean j(java.lang.CharSequence r1) {
            r0 = this;
            r1 = 0
            return r1
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.f978d
            switch(r0) {
                case 8: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.String r0 = "RectangleShape"
            return r0
    }
}
