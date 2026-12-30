package F0;
/* renamed from: F0.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0082g implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1251a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1252b;

    public C0082g(int r3, int r4) {
            r2 = this;
            r2.<init>()
            r2.f1251a = r3
            r2.f1252b = r4
            if (r3 < 0) goto Lc
            if (r4 < 0) goto Lc
            return
        Lc:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Expected lengthBeforeCursor and lengthAfterCursor to be non-negative, were "
            r0.<init>(r1)
            r0.append(r3)
            java.lang.String r3 = " and "
            r0.append(r3)
            r0.append(r4)
            java.lang.String r3 = " respectively."
            r0.append(r3)
            java.lang.String r3 = r0.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    @Override // F0.i
    public final void a(F0.j r4) {
            r3 = this;
            int r0 = r4.f1257c
            int r1 = r3.f1252b
            int r2 = r0 + r1
            r0 = r0 ^ r2
            r1 = r1 ^ r2
            r0 = r0 & r1
            B0.f r1 = r4.f1255a
            if (r0 >= 0) goto L11
            int r2 = r1.b()
        L11:
            int r0 = r4.f1257c
            int r1 = r1.b()
            int r1 = java.lang.Math.min(r2, r1)
            r4.a(r0, r1)
            int r0 = r4.f1256b
            int r1 = r3.f1251a
            int r2 = r0 - r1
            r1 = r1 ^ r0
            r0 = r0 ^ r2
            r0 = r0 & r1
            r1 = 0
            if (r0 >= 0) goto L2b
            r2 = r1
        L2b:
            int r0 = java.lang.Math.max(r1, r2)
            int r1 = r4.f1256b
            r4.a(r0, r1)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.C0082g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.g r5 = (F0.C0082g) r5
            int r1 = r5.f1251a
            int r3 = r4.f1251a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1252b
            int r5 = r5.f1252b
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1251a
            int r0 = r0 * 31
            int r1 = r2.f1252b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeleteSurroundingTextCommand(lengthBeforeCursor="
            r0.<init>(r1)
            int r1 = r3.f1251a
            r0.append(r1)
            java.lang.String r1 = ", lengthAfterCursor="
            r0.append(r1)
            int r1 = r3.f1252b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
