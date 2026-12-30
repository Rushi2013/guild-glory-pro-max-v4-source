package L;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class m {

    /* renamed from: a  reason: collision with root package name */
    public final /* synthetic */ int f1888a;

    /* renamed from: b  reason: collision with root package name */
    public int f1889b;

    /* renamed from: c  reason: collision with root package name */
    public java.lang.Object f1890c;

    public m(int r1) {
            r0 = this;
            r0.f1888a = r1
            switch(r1) {
                case 2: goto L13;
                default: goto L5;
            }
        L5:
            r0.<init>()
            r1 = 1
            r0.f1889b = r1
            r1 = 0
            java.util.List r1 = java.util.Collections.singletonList(r1)
            r0.f1890c = r1
            return
        L13:
            r0.<init>()
            return
    }

    public /* synthetic */ m(int r1, int r2, java.lang.Object r3) {
            r0 = this;
            r0.f1888a = r2
            r0.f1890c = r3
            r0.f1889b = r1
            r0.<init>()
            return
    }

    public m(java.util.ArrayList r2) {
            r1 = this;
            r0 = 1
            r1.f1888a = r0
            r1.<init>()
            r0 = 0
            r1.f1889b = r0
            r1.f1890c = r2
            return
    }

    public void a(long r5) {
            r4 = this;
            boolean r0 = r4.b(r5)
            if (r0 != 0) goto L31
            int r0 = r4.f1889b
            java.lang.Object r1 = r4.f1890c
            long[] r1 = (long[]) r1
            int r2 = r1.length
            if (r0 < r2) goto L23
            int r2 = r0 + 1
            int r3 = r1.length
            int r3 = r3 * 2
            int r2 = java.lang.Math.max(r2, r3)
            long[] r1 = java.util.Arrays.copyOf(r1, r2)
            java.lang.String r2 = "copyOf(this, newSize)"
            D1.i.d(r1, r2)
            r4.f1890c = r1
        L23:
            java.lang.Object r1 = r4.f1890c
            long[] r1 = (long[]) r1
            r1[r0] = r5
            int r5 = r4.f1889b
            if (r0 < r5) goto L31
            int r0 = r0 + 1
            r4.f1889b = r0
        L31:
            return
    }

    public boolean b(long r7) {
            r6 = this;
            int r0 = r6.f1889b
            r1 = 0
            r2 = r1
        L4:
            if (r2 >= r0) goto L15
            java.lang.Object r3 = r6.f1890c
            long[] r3 = (long[]) r3
            r4 = r3[r2]
            int r3 = (r4 > r7 ? 1 : (r4 == r7 ? 0 : -1))
            if (r3 != 0) goto L12
            r7 = 1
            return r7
        L12:
            int r2 = r2 + 1
            goto L4
        L15:
            return r1
    }

    public void c(int r6) {
            r5 = this;
            int r0 = r5.f1889b
            if (r6 >= r0) goto L1a
            int r0 = r0 + (-1)
        L6:
            if (r6 >= r0) goto L14
            java.lang.Object r1 = r5.f1890c
            long[] r1 = (long[]) r1
            int r2 = r6 + 1
            r3 = r1[r2]
            r1[r6] = r3
            r6 = r2
            goto L6
        L14:
            int r6 = r5.f1889b
            int r6 = r6 + (-1)
            r5.f1889b = r6
        L1a:
            return
    }

    public java.lang.String toString() {
            r3 = this;
            int r0 = r3.f1888a
            switch(r0) {
                case 3: goto La;
                default: goto L5;
            }
        L5:
            java.lang.String r0 = super.toString()
            return r0
        La:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationResult(endReason="
            r0.<init>(r1)
            int r1 = r3.f1889b
            r2 = 1
            if (r1 == r2) goto L1f
            r2 = 2
            if (r1 == r2) goto L1c
            java.lang.String r1 = "null"
            goto L21
        L1c:
            java.lang.String r1 = "Finished"
            goto L21
        L1f:
            java.lang.String r1 = "BoundReached"
        L21:
            r0.append(r1)
            java.lang.String r1 = ", endState="
            r0.append(r1)
            java.lang.Object r1 = r3.f1890c
            m.j r1 = (m.C0460j) r1
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
