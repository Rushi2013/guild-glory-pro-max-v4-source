package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j {

    /* renamed from: a  reason: collision with root package name */
    public final B0.f f1255a;

    /* renamed from: b  reason: collision with root package name */
    public int f1256b;

    /* renamed from: c  reason: collision with root package name */
    public int f1257c;

    /* renamed from: d  reason: collision with root package name */
    public int f1258d;

    /* renamed from: e  reason: collision with root package name */
    public int f1259e;

    public j(z0.C1011f r3, long r4) {
            r2 = this;
            r2.<init>()
            B0.f r0 = new B0.f
            java.lang.String r1 = r3.f8132a
            r0.<init>()
            r0.f299d = r1
            r1 = -1
            r0.f297b = r1
            r0.f298c = r1
            r2.f1255a = r0
            int r0 = z0.C1002F.e(r4)
            r2.f1256b = r0
            int r0 = z0.C1002F.d(r4)
            r2.f1257c = r0
            r2.f1258d = r1
            r2.f1259e = r1
            int r0 = z0.C1002F.e(r4)
            int r4 = z0.C1002F.d(r4)
            java.lang.String r5 = ") offset is outside of text region "
            java.lang.String r3 = r3.f8132a
            if (r0 < 0) goto L67
            int r1 = r3.length()
            if (r0 > r1) goto L67
            if (r4 < 0) goto L50
            int r1 = r3.length()
            if (r4 > r1) goto L50
            if (r0 > r4) goto L42
            return
        L42:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "Do not set reversed range: "
            java.lang.String r1 = " > "
            java.lang.String r4 = A.AbstractC0016m.e(r5, r0, r1, r4)
            r3.<init>(r4)
            throw r3
        L50:
            java.lang.IndexOutOfBoundsException r0 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "end ("
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r1, r4, r5)
            int r3 = r3.length()
            r4.append(r3)
            java.lang.String r3 = r4.toString()
            r0.<init>(r3)
            throw r0
        L67:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r1 = "start ("
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r1, r0, r5)
            int r3 = r3.length()
            r5.append(r3)
            java.lang.String r3 = r5.toString()
            r4.<init>(r3)
            throw r4
    }

    public final void a(int r5, int r6) {
            r4 = this;
            long r0 = Y.f.e(r5, r6)
            B0.f r2 = r4.f1255a
            java.lang.String r3 = ""
            r2.g(r3, r5, r6)
            int r5 = r4.f1256b
            int r6 = r4.f1257c
            long r5 = Y.f.e(r5, r6)
            long r5 = F1.a.j0(r5, r0)
            int r2 = z0.C1002F.e(r5)
            r4.h(r2)
            int r5 = z0.C1002F.d(r5)
            r4.g(r5)
            int r5 = r4.f1258d
            r6 = -1
            if (r5 == r6) goto L4b
            int r2 = r4.f1259e
            long r2 = Y.f.e(r5, r2)
            long r0 = F1.a.j0(r2, r0)
            boolean r5 = z0.C1002F.b(r0)
            if (r5 == 0) goto L3f
            r4.f1258d = r6
            r4.f1259e = r6
            goto L4b
        L3f:
            int r5 = z0.C1002F.e(r0)
            r4.f1258d = r5
            int r5 = z0.C1002F.d(r0)
            r4.f1259e = r5
        L4b:
            return
    }

    public final char b(int r6) {
            r5 = this;
            B0.f r0 = r5.f1255a
            java.lang.Object r1 = r0.f300e
            A.p r1 = (A.C0019p) r1
            if (r1 != 0) goto L11
            java.lang.CharSequence r0 = r0.f299d
            java.lang.String r0 = (java.lang.String) r0
            char r6 = r0.charAt(r6)
            goto L4f
        L11:
            int r2 = r0.f297b
            if (r6 >= r2) goto L1e
            java.lang.CharSequence r0 = r0.f299d
            java.lang.String r0 = (java.lang.String) r0
            char r6 = r0.charAt(r6)
            goto L4f
        L1e:
            int r2 = r1.f176b
            int r3 = r1.b()
            int r2 = r2 - r3
            int r3 = r0.f297b
            int r4 = r2 + r3
            if (r6 >= r4) goto L42
            int r6 = r6 - r3
            int r0 = r1.f177c
            if (r6 >= r0) goto L37
            java.lang.Object r0 = r1.f179e
            char[] r0 = (char[]) r0
            char r6 = r0[r6]
            goto L4f
        L37:
            java.lang.Object r2 = r1.f179e
            char[] r2 = (char[]) r2
            int r6 = r6 - r0
            int r0 = r1.f178d
            int r6 = r6 + r0
            char r6 = r2[r6]
            goto L4f
        L42:
            java.lang.CharSequence r1 = r0.f299d
            java.lang.String r1 = (java.lang.String) r1
            int r0 = r0.f298c
            int r2 = r2 - r0
            int r2 = r2 + r3
            int r6 = r6 - r2
            char r6 = r1.charAt(r6)
        L4f:
            return r6
    }

    public final z0.C1002F c() {
            r3 = this;
            int r0 = r3.f1258d
            r1 = -1
            if (r0 == r1) goto L11
            int r1 = r3.f1259e
            long r0 = Y.f.e(r0, r1)
            z0.F r2 = new z0.F
            r2.<init>(r0)
            goto L12
        L11:
            r2 = 0
        L12:
            return r2
    }

    public final void d(java.lang.String r4, int r5, int r6) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            B0.f r1 = r3.f1255a
            if (r5 < 0) goto L54
            int r2 = r1.b()
            if (r5 > r2) goto L54
            if (r6 < 0) goto L3d
            int r2 = r1.b()
            if (r6 > r2) goto L3d
            if (r5 > r6) goto L2f
            r1.g(r4, r5, r6)
            int r6 = r4.length()
            int r6 = r6 + r5
            r3.h(r6)
            int r4 = r4.length()
            int r4 = r4 + r5
            r3.g(r4)
            r4 = -1
            r3.f1258d = r4
            r3.f1259e = r4
            return
        L2f:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "Do not set reversed range: "
            java.lang.String r1 = " > "
            java.lang.String r5 = A.AbstractC0016m.e(r0, r5, r1, r6)
            r4.<init>(r5)
            throw r4
        L3d:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r5 = "end ("
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r5, r6, r0)
            int r6 = r1.b()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L54:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r6 = "start ("
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r6, r5, r0)
            int r6 = r1.b()
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public final void e(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            B0.f r1 = r3.f1255a
            if (r4 < 0) goto L40
            int r2 = r1.b()
            if (r4 > r2) goto L40
            if (r5 < 0) goto L29
            int r2 = r1.b()
            if (r5 > r2) goto L29
            if (r4 >= r5) goto L1b
            r3.f1258d = r4
            r3.f1259e = r5
            return
        L1b:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Do not set reversed or empty range: "
            java.lang.String r2 = " > "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r5)
            r0.<init>(r4)
            throw r0
        L29:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "end ("
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r2, r5, r0)
            int r0 = r1.b()
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L40:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "start ("
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r2, r4, r0)
            int r0 = r1.b()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final void f(int r4, int r5) {
            r3 = this;
            java.lang.String r0 = ") offset is outside of text region "
            B0.f r1 = r3.f1255a
            if (r4 < 0) goto L42
            int r2 = r1.b()
            if (r4 > r2) goto L42
            if (r5 < 0) goto L2b
            int r2 = r1.b()
            if (r5 > r2) goto L2b
            if (r4 > r5) goto L1d
            r3.h(r4)
            r3.g(r5)
            return
        L1d:
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r1 = "Do not set reversed range: "
            java.lang.String r2 = " > "
            java.lang.String r4 = A.AbstractC0016m.e(r1, r4, r2, r5)
            r0.<init>(r4)
            throw r0
        L2b:
            java.lang.IndexOutOfBoundsException r4 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "end ("
            java.lang.StringBuilder r5 = A.AbstractC0016m.h(r2, r5, r0)
            int r0 = r1.b()
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
        L42:
            java.lang.IndexOutOfBoundsException r5 = new java.lang.IndexOutOfBoundsException
            java.lang.String r2 = "start ("
            java.lang.StringBuilder r4 = A.AbstractC0016m.h(r2, r4, r0)
            int r0 = r1.b()
            r4.append(r0)
            java.lang.String r4 = r4.toString()
            r5.<init>(r4)
            throw r5
    }

    public final void g(int r2) {
            r1 = this;
            if (r2 < 0) goto L5
            r1.f1257c = r2
            return
        L5:
            java.lang.String r0 = "Cannot set selectionEnd to a negative value: "
            java.lang.String r2 = A.AbstractC0016m.d(r0, r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    public final void h(int r2) {
            r1 = this;
            if (r2 < 0) goto L5
            r1.f1256b = r2
            return
        L5:
            java.lang.String r0 = "Cannot set selectionStart to a negative value: "
            java.lang.String r2 = A.AbstractC0016m.d(r0, r2)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r2 = r2.toString()
            r0.<init>(r2)
            throw r0
    }

    public final java.lang.String toString() {
            r1 = this;
            B0.f r0 = r1.f1255a
            java.lang.String r0 = r0.toString()
            return r0
    }
}
