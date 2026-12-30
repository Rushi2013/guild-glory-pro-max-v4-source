package r;
/* renamed from: r.g  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0791g implements r.InterfaceC0790f, r.InterfaceC0792h {

    /* renamed from: a  reason: collision with root package name */
    public final float f6499a;

    /* renamed from: b  reason: collision with root package name */
    public final float f6500b;

    public C0791g(float r1) {
            r0 = this;
            r0.<init>()
            r0.f6499a = r1
            r0.f6500b = r1
            return
    }

    @Override // r.InterfaceC0790f, r.InterfaceC0792h
    public final float a() {
            r1 = this;
            float r0 = r1.f6500b
            return r0
    }

    @Override // r.InterfaceC0790f
    public final void b(L0.b r18, int r19, int[] r20, L0.k r21, int[] r22) {
            r17 = this;
            r0 = r19
            r1 = r20
            r2 = r21
            r3 = r22
            r4 = -1
            r5 = 1
            int r6 = r1.length
            if (r6 != 0) goto Le
            return
        Le:
            r6 = r17
            float r7 = r6.f6499a
            r8 = r18
            int r7 = r8.k(r7)
            L0.k r8 = L0.k.f1918e
            r9 = 0
            if (r2 != r8) goto L1f
            r8 = r5
            goto L20
        L1f:
            r8 = r9
        L20:
            r.b r10 = r.AbstractC0794j.f6502a
            if (r8 != 0) goto L4b
            int r8 = r1.length
            r10 = r9
            r11 = r10
            r12 = r11
            r13 = r12
        L29:
            if (r10 >= r8) goto L68
            r12 = r1[r10]
            int r14 = r13 + 1
            int r15 = r0 - r12
            int r11 = java.lang.Math.min(r11, r15)
            r3[r13] = r11
            int r11 = r0 - r11
            int r11 = r11 - r12
            int r11 = java.lang.Math.min(r7, r11)
            r13 = r3[r13]
            int r13 = r13 + r12
            int r12 = r13 + r11
            int r10 = r10 + r5
            r13 = r14
            r16 = r12
            r12 = r11
            r11 = r16
            goto L29
        L4b:
            int r8 = r1.length
            int r8 = r8 - r5
            r11 = r9
            r12 = r11
        L4f:
            if (r4 >= r8) goto L68
            r10 = r1[r8]
            int r12 = r0 - r10
            int r11 = java.lang.Math.min(r11, r12)
            r3[r8] = r11
            int r11 = r0 - r11
            int r11 = r11 - r10
            int r12 = java.lang.Math.min(r7, r11)
            r11 = r3[r8]
            int r11 = r11 + r10
            int r11 = r11 + r12
            int r8 = r8 + r4
            goto L4f
        L68:
            int r11 = r11 - r12
            if (r11 >= r0) goto L8a
            int r0 = r0 - r11
            float r0 = (float) r0
            r1 = 1073741824(0x40000000, float:2.0)
            float r0 = r0 / r1
            L0.k r1 = L0.k.f1917d
            r7 = -1082130432(0xffffffffbf800000, float:-1.0)
            if (r2 != r1) goto L77
            goto L79
        L77:
            float r1 = (float) r4
            float r7 = r7 * r1
        L79:
            float r1 = (float) r5
            float r1 = r1 + r7
            float r1 = r1 * r0
            int r0 = java.lang.Math.round(r1)
            int r1 = r3.length
        L81:
            if (r9 >= r1) goto L8a
            r2 = r3[r9]
            int r2 = r2 + r0
            r3[r9] = r2
            int r9 = r9 + r5
            goto L81
        L8a:
            return
    }

    @Override // r.InterfaceC0792h
    public final void c(int r7, o0.InterfaceC0531G r8, int[] r9, int[] r10) {
            r6 = this;
            L0.k r4 = L0.k.f1917d
            r0 = r6
            r1 = r8
            r2 = r7
            r3 = r9
            r5 = r10
            r0.b(r1, r2, r3, r4, r5)
            return
    }

    public final boolean equals(java.lang.Object r4) {
            r3 = this;
            r0 = 1
            if (r3 != r4) goto L4
            return r0
        L4:
            boolean r1 = r4 instanceof r.C0791g
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            r.g r4 = (r.C0791g) r4
            float r4 = r4.f6499a
            float r1 = r3.f6499a
            boolean r4 = L0.e.a(r1, r4)
            if (r4 != 0) goto L17
            return r2
        L17:
            r.i r4 = r.C0793i.f6501e
            boolean r4 = r4.equals(r4)
            if (r4 != 0) goto L20
            return r2
        L20:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f6499a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            r2 = 1
            int r0 = A.AbstractC0016m.c(r0, r1, r2)
            r.i r1 = r.C0793i.f6501e
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = ""
            r0.append(r1)
            java.lang.String r1 = "Arrangement#spacedAligned("
            r0.append(r1)
            float r1 = r2.f6499a
            java.lang.String r1 = L0.e.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", "
            r0.append(r1)
            r.i r1 = r.C0793i.f6501e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
