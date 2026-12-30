package F0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class h implements F0.i {

    /* renamed from: a  reason: collision with root package name */
    public final int f1253a;

    /* renamed from: b  reason: collision with root package name */
    public final int f1254b;

    public h(int r3, int r4) {
            r2 = this;
            r2.<init>()
            r2.f1253a = r3
            r2.f1254b = r4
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
    public final void a(F0.j r8) {
            r7 = this;
            r0 = 0
            r1 = r0
            r2 = r1
        L3:
            int r3 = r7.f1253a
            if (r1 >= r3) goto L2f
            int r3 = r2 + 1
            int r4 = r8.f1256b
            if (r4 <= r3) goto L2e
            int r4 = r4 - r3
            int r4 = r4 + (-1)
            char r4 = r8.b(r4)
            int r5 = r8.f1256b
            int r5 = r5 - r3
            char r5 = r8.b(r5)
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L2a
            boolean r4 = java.lang.Character.isLowSurrogate(r5)
            if (r4 == 0) goto L2a
            int r2 = r2 + 2
            goto L2b
        L2a:
            r2 = r3
        L2b:
            int r1 = r1 + 1
            goto L3
        L2e:
            r2 = r4
        L2f:
            r1 = r0
        L30:
            int r3 = r7.f1254b
            if (r0 >= r3) goto L6c
            int r3 = r1 + 1
            int r4 = r8.f1257c
            int r4 = r4 + r3
            B0.f r5 = r8.f1255a
            int r6 = r5.b()
            if (r4 >= r6) goto L64
            int r4 = r8.f1257c
            int r4 = r4 + r3
            int r4 = r4 + (-1)
            char r4 = r8.b(r4)
            int r5 = r8.f1257c
            int r5 = r5 + r3
            char r5 = r8.b(r5)
            boolean r4 = java.lang.Character.isHighSurrogate(r4)
            if (r4 == 0) goto L60
            boolean r4 = java.lang.Character.isLowSurrogate(r5)
            if (r4 == 0) goto L60
            int r1 = r1 + 2
            goto L61
        L60:
            r1 = r3
        L61:
            int r0 = r0 + 1
            goto L30
        L64:
            int r0 = r5.b()
            int r1 = r8.f1257c
            int r1 = r0 - r1
        L6c:
            int r0 = r8.f1257c
            int r1 = r1 + r0
            r8.a(r0, r1)
            int r0 = r8.f1256b
            int r1 = r0 - r2
            r8.a(r1, r0)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof F0.h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            F0.h r5 = (F0.h) r5
            int r1 = r5.f1253a
            int r3 = r4.f1253a
            if (r3 == r1) goto L13
            return r2
        L13:
            int r1 = r4.f1254b
            int r5 = r5.f1254b
            if (r1 == r5) goto L1a
            return r2
        L1a:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f1253a
            int r0 = r0 * 31
            int r1 = r2.f1254b
            int r0 = r0 + r1
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "DeleteSurroundingTextInCodePointsCommand(lengthBeforeCursor="
            r0.<init>(r1)
            int r1 = r3.f1253a
            r0.append(r1)
            java.lang.String r1 = ", lengthAfterCursor="
            r0.append(r1)
            int r1 = r3.f1254b
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.g(r0, r1, r2)
            return r0
    }
}
