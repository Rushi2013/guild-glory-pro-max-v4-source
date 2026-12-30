package D1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class o extends D1.c implements J1.d {

    /* renamed from: j  reason: collision with root package name */
    public final boolean f938j;

    public o(java.lang.Object r9, java.lang.Class r10, java.lang.String r11, java.lang.String r12, int r13) {
            r8 = this;
            r0 = 1
            r13 = r13 & r0
            r1 = 0
            if (r13 != r0) goto L7
            r7 = r0
            goto L8
        L7:
            r7 = r1
        L8:
            r2 = r8
            r3 = r9
            r4 = r10
            r5 = r11
            r6 = r12
            r2.<init>(r3, r4, r5, r6, r7)
            r8.f938j = r1
            return
    }

    @Override // D1.c
    public final J1.a a() {
            r1 = this;
            boolean r0 = r1.f938j
            if (r0 == 0) goto L6
            r0 = r1
            goto La
        L6:
            J1.a r0 = super.a()
        La:
            return r0
    }

    @Override // D1.c
    public final /* bridge */ /* synthetic */ J1.a d() {
            r1 = this;
            J1.d r0 = r1.e()
            return r0
    }

    public final J1.d e() {
            r2 = this;
            boolean r0 = r2.f938j
            if (r0 != 0) goto L13
            J1.a r0 = r2.a()
            if (r0 == r2) goto Ld
            J1.d r0 = (J1.d) r0
            return r0
        Ld:
            C1.a r0 = new C1.a
            r0.<init>()
            throw r0
        L13:
            java.lang.UnsupportedOperationException r0 = new java.lang.UnsupportedOperationException
            java.lang.String r1 = "Kotlin reflection is not yet supported for synthetic Java properties. Please follow/upvote https://youtrack.jetbrains.com/issue/KT-55980"
            r0.<init>(r1)
            throw r0
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r5 != r4) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof D1.o
            r2 = 0
            if (r1 == 0) goto L3a
            D1.o r5 = (D1.o) r5
            D1.d r1 = r4.c()
            D1.d r3 = r5.c()
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L38
            java.lang.String r1 = r4.f926g
            java.lang.String r3 = r5.f926g
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L38
            java.lang.String r1 = r4.f927h
            java.lang.String r3 = r5.f927h
            boolean r1 = r1.equals(r3)
            if (r1 == 0) goto L38
            java.lang.Object r1 = r4.f924e
            java.lang.Object r5 = r5.f924e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 == 0) goto L38
            goto L39
        L38:
            r0 = r2
        L39:
            return r0
        L3a:
            boolean r0 = r5 instanceof J1.d
            if (r0 == 0) goto L47
            J1.a r0 = r4.a()
            boolean r5 = r5.equals(r0)
            return r5
        L47:
            return r2
    }

    public final int hashCode() {
            r2 = this;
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
            r2 = this;
            J1.a r0 = r2.a()
            if (r0 == r2) goto Lb
            java.lang.String r0 = r0.toString()
            return r0
        Lb:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "property "
            r0.<init>(r1)
            java.lang.String r1 = r2.f926g
            r0.append(r1)
            java.lang.String r1 = " (Kotlin reflection is not available)"
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
