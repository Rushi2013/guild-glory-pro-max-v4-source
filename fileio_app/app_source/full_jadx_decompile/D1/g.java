package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class g extends D1.c implements kotlin.jvm.internal.FunctionBase, J1.a, r1.InterfaceC0861c {

    /* renamed from: j  reason: collision with root package name */
    public final int f933j;

    /* renamed from: k  reason: collision with root package name */
    public final int f934k;

    public g(int r9, int r10, java.lang.Class r11, java.lang.Object r12, java.lang.String r13, java.lang.String r14) {
            r8 = this;
            r0 = 1
            r10 = r10 & r0
            r1 = 0
            if (r10 != r0) goto L7
            r7 = r0
            goto L8
        L7:
            r7 = r1
        L8:
            r2 = r8
            r3 = r12
            r4 = r11
            r5 = r13
            r6 = r14
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f933j = r9
            r8.f934k = r1
            return
    }

    public g(int r8, java.lang.Class r9, java.lang.String r10, java.lang.String r11, int r12) {
            r7 = this;
            D1.b r4 = D1.b.f922d
            r0 = r7
            r1 = r8
            r2 = r12
            r3 = r9
            r5 = r10
            r6 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @Override // D1.c
    public final J1.a b() {
            r1 = this;
            D1.v r0 = D1.u.f944a
            r0.getClass()
            return r1
    }

    @Override // D1.c
    public final J1.a d() {
            r1 = this;
            J1.a r0 = r1.a()
            if (r0 == r1) goto L9
            D1.g r0 = (D1.g) r0
            return r0
        L9:
            C1.a r0 = new C1.a
            r0.<init>()
            throw r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D1.g
            r2 = 0
            if (r1 == 0) goto L46
            D1.g r5 = (D1.g) r5
            java.lang.String r1 = r5.f926g
            java.lang.String r3 = r4.f926g
            boolean r1 = r3.equals(r1)
            if (r1 == 0) goto L44
            java.lang.String r1 = r4.f927h
            java.lang.String r3 = r5.f927h
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L44
            int r1 = r4.f934k
            int r3 = r5.f934k
            if (r1 != r3) goto L44
            int r1 = r4.f933j
            int r3 = r5.f933j
            if (r1 != r3) goto L44
            java.lang.Object r1 = r4.f924e
            java.lang.Object r3 = r5.f924e
            boolean r1 = D1.i.a(r1, r3)
            if (r1 == 0) goto L44
            D1.d r1 = r4.c()
            D1.d r5 = r5.c()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L44
            goto L45
        L44:
            r0 = r2
        L45:
            return r0
        L46:
            boolean r0 = r5 instanceof D1.g
            if (r0 == 0) goto L53
            J1.a r0 = r4.a()
            boolean r5 = r5.equals(r0)
            return r5
        L53:
            return r2
    }

    @Override // kotlin.jvm.internal.FunctionBase
    public final int getArity() {
            r1 = this;
            int r0 = r1.f933j
            return r0
    }

    public final int hashCode() {
            r2 = this;
            r2.c()
            D1.d r0 = r2.c()
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            java.lang.String r1 = r2.f926g
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            java.lang.String r0 = r2.f927h
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            J1.a r0 = r3.a()
            if (r0 == r3) goto Lb
            java.lang.String r0 = r0.toString()
            return r0
        Lb:
            java.lang.String r0 = r3.f926g
            java.lang.String r1 = "<init>"
            boolean r1 = r1.equals(r0)
            if (r1 == 0) goto L18
            java.lang.String r0 = "constructor (Kotlin reflection is not available)"
            goto L2b
        L18:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "function "
            r1.<init>(r2)
            r1.append(r0)
            java.lang.String r0 = " (Kotlin reflection is not available)"
            r1.append(r0)
            java.lang.String r0 = r1.toString()
        L2b:
            return r0
    }
}
