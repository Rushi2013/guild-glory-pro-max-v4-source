package v;
/* renamed from: v.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0926d implements Z.O {

    /* renamed from: d  reason: collision with root package name */
    public final v.InterfaceC0923a f7340d;

    /* renamed from: e  reason: collision with root package name */
    public final v.InterfaceC0923a f7341e;

    /* renamed from: f  reason: collision with root package name */
    public final v.InterfaceC0923a f7342f;

    /* renamed from: g  reason: collision with root package name */
    public final v.InterfaceC0923a f7343g;

    public C0926d(v.InterfaceC0923a r1, v.InterfaceC0923a r2, v.InterfaceC0923a r3, v.InterfaceC0923a r4) {
            r0 = this;
            r0.<init>()
            r0.f7340d = r1
            r0.f7341e = r2
            r0.f7342f = r3
            r0.f7343g = r4
            return
    }

    public static v.C0926d a(v.C0926d r1, v.C0924b r2, v.C0924b r3, v.C0924b r4, int r5) {
            r0 = r5 & 1
            if (r0 == 0) goto L6
            v.a r2 = r1.f7340d
        L6:
            v.a r0 = r1.f7341e
            r5 = r5 & 4
            if (r5 == 0) goto Le
            v.a r3 = r1.f7342f
        Le:
            r1.getClass()
            v.d r1 = new v.d
            r1.<init>(r2, r0, r3, r4)
            return r1
    }

    @Override // Z.O
    public final Z.H b(long r24, L0.k r26, L0.b r27) {
            r23 = this;
            r0 = r23
            r1 = r24
            r3 = r26
            r4 = r27
            v.a r5 = r0.f7340d
            float r5 = r5.a(r1, r4)
            v.a r6 = r0.f7341e
            float r6 = r6.a(r1, r4)
            v.a r7 = r0.f7342f
            float r7 = r7.a(r1, r4)
            v.a r8 = r0.f7343g
            float r4 = r8.a(r1, r4)
            float r8 = Y.i.c(r24)
            float r9 = r5 + r4
            int r10 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r10 <= 0) goto L2e
            float r9 = r8 / r9
            float r5 = r5 * r9
            float r4 = r4 * r9
        L2e:
            float r9 = r6 + r7
            int r10 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            if (r10 <= 0) goto L37
            float r8 = r8 / r9
            float r6 = r6 * r8
            float r7 = r7 * r8
        L37:
            r8 = 0
            int r9 = (r5 > r8 ? 1 : (r5 == r8 ? 0 : -1))
            if (r9 < 0) goto L98
            int r9 = (r6 > r8 ? 1 : (r6 == r8 ? 0 : -1))
            if (r9 < 0) goto L98
            int r9 = (r7 > r8 ? 1 : (r7 == r8 ? 0 : -1))
            if (r9 < 0) goto L98
            int r9 = (r4 > r8 ? 1 : (r4 == r8 ? 0 : -1))
            if (r9 < 0) goto L98
            float r9 = r5 + r6
            float r9 = r9 + r7
            float r9 = r9 + r4
            int r8 = (r9 > r8 ? 1 : (r9 == r8 ? 0 : -1))
            r9 = 0
            if (r8 != 0) goto L5c
            Z.F r3 = new Z.F
            Y.e r1 = Y.f.d(r9, r1)
            r3.<init>(r1)
            goto L97
        L5c:
            Z.G r8 = new Z.G
            Y.e r1 = Y.f.d(r9, r1)
            L0.k r2 = L0.k.f1917d
            if (r3 != r2) goto L68
            r9 = r5
            goto L69
        L68:
            r9 = r6
        L69:
            long r15 = a.AbstractC0220a.a(r9, r9)
            if (r3 != r2) goto L70
            r5 = r6
        L70:
            long r17 = a.AbstractC0220a.a(r5, r5)
            if (r3 != r2) goto L78
            r5 = r7
            goto L79
        L78:
            r5 = r4
        L79:
            long r19 = a.AbstractC0220a.a(r5, r5)
            if (r3 != r2) goto L80
            goto L81
        L80:
            r4 = r7
        L81:
            long r21 = a.AbstractC0220a.a(r4, r4)
            Y.g r2 = new Y.g
            float r13 = r1.f3099c
            float r14 = r1.f3100d
            float r11 = r1.f3097a
            float r12 = r1.f3098b
            r10 = r2
            r10.<init>(r11, r12, r13, r14, r15, r17, r19, r21)
            r8.<init>(r2)
            r3 = r8
        L97:
            return r3
        L98:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Corner size in Px can't be negative(topStart = "
            r1.<init>(r2)
            r1.append(r5)
            java.lang.String r2 = ", topEnd = "
            r1.append(r2)
            r1.append(r6)
            java.lang.String r2 = ", bottomEnd = "
            r1.append(r2)
            r1.append(r7)
            java.lang.String r2 = ", bottomStart = "
            r1.append(r2)
            r1.append(r4)
            java.lang.String r2 = ")!"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            java.lang.IllegalArgumentException r2 = new java.lang.IllegalArgumentException
            java.lang.String r1 = r1.toString()
            r2.<init>(r1)
            throw r2
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof v.C0926d
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            v.d r5 = (v.C0926d) r5
            v.a r1 = r5.f7340d
            v.a r3 = r4.f7340d
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            v.a r1 = r5.f7341e
            v.a r3 = r4.f7341e
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L22
            return r2
        L22:
            v.a r1 = r5.f7342f
            v.a r3 = r4.f7342f
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            v.a r5 = r5.f7343g
            v.a r1 = r4.f7343g
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L38
            return r2
        L38:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            v.a r0 = r2.f7340d
            int r0 = r0.hashCode()
            int r0 = r0 * 31
            v.a r1 = r2.f7341e
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            int r1 = r1 * 31
            v.a r0 = r2.f7342f
            int r0 = r0.hashCode()
            int r0 = r0 + r1
            int r0 = r0 * 31
            v.a r1 = r2.f7343g
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RoundedCornerShape(topStart = "
            r0.<init>(r1)
            v.a r1 = r2.f7340d
            r0.append(r1)
            java.lang.String r1 = ", topEnd = "
            r0.append(r1)
            v.a r1 = r2.f7341e
            r0.append(r1)
            java.lang.String r1 = ", bottomEnd = "
            r0.append(r1)
            v.a r1 = r2.f7342f
            r0.append(r1)
            java.lang.String r1 = ", bottomStart = "
            r0.append(r1)
            v.a r1 = r2.f7343g
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
