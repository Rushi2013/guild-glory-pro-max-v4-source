package j;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public long[] f4331a;

    /* renamed from: b  reason: collision with root package name */
    public java.lang.Object[] f4332b;

    /* renamed from: c  reason: collision with root package name */
    public long[] f4333c;

    /* renamed from: d  reason: collision with root package name */
    public int f4334d;

    public y(int r10) {
            r9 = this;
            r9.<init>()
            long[] r0 = j.F.f4243a
            r9.f4331a = r0
            java.lang.Object[] r0 = k.AbstractC0389a.f4402c
            r9.f4332b = r0
            long[] r0 = j.l.f4273a
            r9.f4333c = r0
            if (r10 < 0) goto L13
            r0 = 1
            goto L14
        L13:
            r0 = 0
        L14:
            if (r0 == 0) goto L5a
            int r10 = j.F.f(r10)
            if (r10 <= 0) goto L26
            int r10 = j.F.e(r10)
            r0 = 7
            int r10 = java.lang.Math.max(r0, r10)
            goto L27
        L26:
            r10 = 0
        L27:
            r9.f4334d = r10
            if (r10 != 0) goto L2e
            long[] r0 = j.F.f4243a
            goto L39
        L2e:
            int r0 = r10 + 15
            r0 = r0 & (-8)
            int r0 = r0 >> 3
            long[] r0 = new long[r0]
            s1.k.y0(r0)
        L39:
            r9.f4331a = r0
            int r1 = r10 >> 3
            r2 = r10 & 7
            int r2 = r2 << 3
            r3 = r0[r1]
            r5 = 255(0xff, double:1.26E-321)
            long r5 = r5 << r2
            long r7 = ~r5
            long r2 = r3 & r7
            long r2 = r2 | r5
            r0[r1] = r2
            int r0 = r9.f4334d
            j.F.c(r0)
            java.lang.Object[] r0 = new java.lang.Object[r10]
            r9.f4332b = r0
            long[] r10 = new long[r10]
            r9.f4333c = r10
            return
        L5a:
            java.lang.String r10 = "Capacity must be a positive value."
            k.AbstractC0389a.c(r10)
            r10 = 0
            throw r10
    }

    public final boolean equals(java.lang.Object r29) {
            r28 = this;
            r0 = r28
            r1 = r29
            r2 = 1
            if (r1 != r0) goto L8
            return r2
        L8:
            boolean r3 = r1 instanceof j.y
            r4 = 0
            if (r3 != 0) goto Le
            return r4
        Le:
            j.y r1 = (j.y) r1
            r1.getClass()
            java.lang.Object[] r3 = r0.f4332b
            long[] r5 = r0.f4333c
            long[] r6 = r0.f4331a
            int r7 = r6.length
            int r7 = r7 + (-2)
            if (r7 < 0) goto L12e
            r8 = r4
        L1f:
            r9 = r6[r8]
            long r11 = ~r9
            r13 = 7
            long r11 = r11 << r13
            long r11 = r11 & r9
            r13 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r11 = r11 & r13
            int r11 = (r11 > r13 ? 1 : (r11 == r13 ? 0 : -1))
            if (r11 == 0) goto L130
            int r11 = r8 - r7
            int r11 = ~r11
            int r11 = r11 >>> 31
            r12 = 8
            int r11 = 8 - r11
            r13 = r4
        L39:
            if (r13 >= r11) goto L124
            r14 = 255(0xff, double:1.26E-321)
            long r14 = r14 & r9
            r16 = 128(0x80, double:6.3E-322)
            int r14 = (r14 > r16 ? 1 : (r14 == r16 ? 0 : -1))
            if (r14 >= 0) goto L10e
            int r14 = r8 << 3
            int r14 = r14 + r13
            r15 = r3[r14]
            r16 = r5[r14]
            if (r15 == 0) goto L55
            r1.getClass()
            int r18 = r15.hashCode()
            goto L57
        L55:
            r18 = 0
        L57:
            r19 = -862048943(0xffffffffcc9e2d51, float:-8.293031E7)
            int r18 = r18 * r19
            int r19 = r18 << 16
            r18 = r18 ^ r19
            r14 = r18 & 127(0x7f, float:1.78E-43)
            int r2 = r1.f4334d
            int r18 = r18 >>> 7
            r18 = r18 & r2
            r20 = r18
            r18 = 0
        L6c:
            long[] r12 = r1.f4331a
            int r21 = r20 >> 3
            r22 = r20 & 7
            int r4 = r22 << 3
            r23 = r12[r21]
            long r23 = r23 >>> r4
            int r21 = r21 + 1
            r21 = r12[r21]
            int r12 = 64 - r4
            long r21 = r21 << r12
            r12 = r3
            long r3 = (long) r4
            long r3 = -r3
            r25 = 63
            long r3 = r3 >> r25
            long r3 = r21 & r3
            long r3 = r23 | r3
            r21 = r5
            r22 = r6
            long r5 = (long) r14
            r23 = 72340172838076673(0x101010101010101, double:7.748604185489348E-304)
            long r5 = r5 * r23
            long r5 = r5 ^ r3
            long r23 = r5 - r23
            long r5 = ~r5
            long r5 = r23 & r5
            r23 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r5 = r5 & r23
        La4:
            r25 = 0
            int r27 = (r5 > r25 ? 1 : (r5 == r25 ? 0 : -1))
            if (r27 == 0) goto Lc8
            int r25 = java.lang.Long.numberOfTrailingZeros(r5)
            int r25 = r25 >> 3
            int r25 = r20 + r25
            r25 = r25 & r2
            java.lang.Object[] r0 = r1.f4332b
            r0 = r0[r25]
            boolean r0 = D1.i.a(r0, r15)
            if (r0 == 0) goto Lbf
            goto Ld4
        Lbf:
            r25 = 1
            long r25 = r5 - r25
            long r5 = r5 & r25
            r0 = r28
            goto La4
        Lc8:
            long r5 = ~r3
            r0 = 6
            long r5 = r5 << r0
            long r3 = r3 & r5
            long r3 = r3 & r23
            int r0 = (r3 > r25 ? 1 : (r3 == r25 ? 0 : -1))
            if (r0 == 0) goto Lfd
            r25 = -1
        Ld4:
            if (r25 < 0) goto Le4
            long[] r0 = r1.f4333c
            r2 = r0[r25]
            int r0 = (r16 > r2 ? 1 : (r16 == r2 ? 0 : -1))
            if (r0 == 0) goto Le0
            r0 = 0
            return r0
        Le0:
            r0 = 0
        Le1:
            r2 = 8
            goto L115
        Le4:
            java.util.NoSuchElementException r0 = new java.util.NoSuchElementException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "There is no key "
            r1.<init>(r2)
            r1.append(r15)
            java.lang.String r2 = " in the map"
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r0.<init>(r1)
            throw r0
        Lfd:
            r0 = 0
            int r18 = r18 + 8
            int r20 = r20 + r18
            r20 = r20 & r2
            r4 = r0
            r3 = r12
            r5 = r21
            r6 = r22
            r0 = r28
            goto L6c
        L10e:
            r12 = r3
            r0 = r4
            r21 = r5
            r22 = r6
            goto Le1
        L115:
            long r9 = r9 >> r2
            int r13 = r13 + 1
            r4 = r0
            r3 = r12
            r5 = r21
            r6 = r22
            r0 = r28
            r12 = r2
            r2 = 1
            goto L39
        L124:
            r0 = r4
            r21 = r5
            r22 = r6
            r2 = r12
            r12 = r3
            if (r11 != r2) goto L12e
            goto L136
        L12e:
            r0 = 1
            goto L145
        L130:
            r12 = r3
            r0 = r4
            r21 = r5
            r22 = r6
        L136:
            if (r8 == r7) goto L12e
            int r8 = r8 + 1
            r4 = r0
            r3 = r12
            r5 = r21
            r6 = r22
            r2 = 1
            r0 = r28
            goto L1f
        L145:
            return r0
    }

    public final int hashCode() {
            r17 = this;
            r0 = r17
            java.lang.Object[] r1 = r0.f4332b
            long[] r2 = r0.f4333c
            long[] r3 = r0.f4331a
            int r4 = r3.length
            int r4 = r4 + (-2)
            r5 = 0
            if (r4 < 0) goto L56
            r6 = r5
            r7 = r6
        L10:
            r8 = r3[r6]
            long r10 = ~r8
            r12 = 7
            long r10 = r10 << r12
            long r10 = r10 & r8
            r12 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r10 = r10 & r12
            int r10 = (r10 > r12 ? 1 : (r10 == r12 ? 0 : -1))
            if (r10 == 0) goto L50
            int r10 = r6 - r4
            int r10 = ~r10
            int r10 = r10 >>> 31
            r11 = 8
            int r10 = 8 - r10
            r12 = r5
        L2a:
            if (r12 >= r10) goto L4e
            r13 = 255(0xff, double:1.26E-321)
            long r13 = r13 & r8
            r15 = 128(0x80, double:6.3E-322)
            int r13 = (r13 > r15 ? 1 : (r13 == r15 ? 0 : -1))
            if (r13 >= 0) goto L4a
            int r13 = r6 << 3
            int r13 = r13 + r12
            r14 = r1[r13]
            r15 = r2[r13]
            if (r14 == 0) goto L43
            int r13 = r14.hashCode()
            goto L44
        L43:
            r13 = r5
        L44:
            int r14 = java.lang.Long.hashCode(r15)
            r13 = r13 ^ r14
            int r7 = r7 + r13
        L4a:
            long r8 = r8 >> r11
            int r12 = r12 + 1
            goto L2a
        L4e:
            if (r10 != r11) goto L57
        L50:
            if (r6 == r4) goto L55
            int r6 = r6 + 1
            goto L10
        L55:
            r5 = r7
        L56:
            r7 = r5
        L57:
            return r7
    }

    public final java.lang.String toString() {
            r1 = this;
            java.lang.String r0 = "{}"
            return r0
    }
}
