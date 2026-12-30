package k0;
/* renamed from: k0.e  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0397e {

    /* renamed from: a  reason: collision with root package name */
    public long f4427a;

    /* renamed from: b  reason: collision with root package name */
    public final android.util.SparseLongArray f4428b;

    /* renamed from: c  reason: collision with root package name */
    public final android.util.SparseBooleanArray f4429c;

    /* renamed from: d  reason: collision with root package name */
    public final java.util.ArrayList f4430d;

    /* renamed from: e  reason: collision with root package name */
    public int f4431e;

    /* renamed from: f  reason: collision with root package name */
    public int f4432f;

    public C0397e() {
            r1 = this;
            r1.<init>()
            android.util.SparseLongArray r0 = new android.util.SparseLongArray
            r0.<init>()
            r1.f4428b = r0
            android.util.SparseBooleanArray r0 = new android.util.SparseBooleanArray
            r0.<init>()
            r1.f4429c = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r1.f4430d = r0
            r0 = -1
            r1.f4431e = r0
            r1.f4432f = r0
            return
    }

    public final y.s a(android.view.MotionEvent r46, r0.C0851w r47) {
            r45 = this;
            r0 = r45
            r1 = r46
            r2 = r47
            int r3 = r46.getActionMasked()
            android.util.SparseLongArray r4 = r0.f4428b
            android.util.SparseBooleanArray r5 = r0.f4429c
            r6 = 3
            if (r3 == r6) goto L24d
            r7 = 4
            if (r3 == r7) goto L24d
            int r8 = r46.getPointerCount()
            r9 = 1
            r10 = 0
            if (r8 == r9) goto L1d
            goto L37
        L1d:
            int r8 = r1.getToolType(r10)
            int r11 = r46.getSource()
            int r12 = r0.f4431e
            if (r8 != r12) goto L2d
            int r12 = r0.f4432f
            if (r11 == r12) goto L37
        L2d:
            r0.f4431e = r8
            r0.f4432f = r11
            r5.clear()
            r4.clear()
        L37:
            int r8 = r46.getActionMasked()
            r11 = 1
            r13 = 9
            if (r8 == 0) goto L5b
            r14 = 5
            if (r8 == r14) goto L5b
            if (r8 == r13) goto L47
            goto L7d
        L47:
            int r8 = r1.getPointerId(r10)
            int r14 = r4.indexOfKey(r8)
            if (r14 >= 0) goto L7d
            long r14 = r0.f4427a
            long r9 = r14 + r11
            r0.f4427a = r9
            r4.put(r8, r14)
            goto L7d
        L5b:
            int r8 = r46.getActionIndex()
            int r9 = r1.getPointerId(r8)
            int r10 = r4.indexOfKey(r9)
            if (r10 >= 0) goto L7d
            long r14 = r0.f4427a
            long r6 = r14 + r11
            r0.f4427a = r6
            r4.put(r9, r14)
            int r6 = r1.getToolType(r8)
            r7 = 3
            if (r6 != r7) goto L7d
            r6 = 1
            r5.put(r9, r6)
        L7d:
            r6 = 10
            if (r3 == r13) goto L89
            r7 = 7
            if (r3 == r7) goto L89
            if (r3 != r6) goto L87
            goto L89
        L87:
            r7 = 0
            goto L8a
        L89:
            r7 = 1
        L8a:
            r8 = 8
            if (r3 != r8) goto L90
            r9 = 1
            goto L91
        L90:
            r9 = 0
        L91:
            if (r7 == 0) goto La0
            int r14 = r46.getActionIndex()
            int r14 = r1.getPointerId(r14)
            r15 = 1
            r5.put(r14, r15)
            goto La1
        La0:
            r15 = 1
        La1:
            r10 = 6
            if (r3 == r15) goto Lad
            if (r3 == r10) goto La8
            r3 = -1
            goto Lae
        La8:
            int r3 = r46.getActionIndex()
            goto Lae
        Lad:
            r3 = 0
        Lae:
            java.util.ArrayList r15 = r0.f4430d
            r15.clear()
            int r14 = r46.getPointerCount()
            r10 = 0
        Lb8:
            if (r10 >= r14) goto L1f0
            if (r7 != 0) goto Lc9
            if (r10 == r3) goto Lc9
            if (r9 == 0) goto Lc6
            int r17 = r46.getButtonState()
            if (r17 == 0) goto Lc9
        Lc6:
            r27 = 1
            goto Lcb
        Lc9:
            r27 = 0
        Lcb:
            int r13 = r1.getPointerId(r10)
            int r6 = r4.indexOfKey(r13)
            if (r6 < 0) goto Le0
            long r18 = r4.valueAt(r6)
            r37 = r7
            r36 = r9
            r19 = r18
            goto Lef
        Le0:
            r36 = r9
            long r8 = r0.f4427a
            r37 = r7
            long r6 = r8 + r11
            r0.f4427a = r6
            r4.put(r13, r8)
            r19 = r8
        Lef:
            float r28 = r1.getPressure(r10)
            float r6 = r1.getX(r10)
            float r7 = r1.getY(r10)
            long r6 = Y.d.z(r6, r7)
            r8 = 0
            r9 = 3
            long r34 = Y.c.a(r6, r8, r9)
            if (r10 != 0) goto L11c
            float r6 = r46.getRawX()
            float r7 = r46.getRawY()
            long r6 = Y.d.z(r6, r7)
            long r21 = r2.F(r6)
        L117:
            r23 = r6
            r25 = r21
            goto L135
        L11c:
            int r13 = android.os.Build.VERSION.SDK_INT
            r9 = 29
            if (r13 < r9) goto L12d
            k0.f r6 = k0.C0398f.f4433a
            long r6 = r6.a(r1, r10)
            long r21 = r2.F(r6)
            goto L117
        L12d:
            long r21 = r2.s(r6)
            r25 = r6
            r23 = r21
        L135:
            int r6 = r1.getToolType(r10)
            if (r6 == 0) goto L15b
            r7 = 1
            if (r6 == r7) goto L156
            r7 = 2
            if (r6 == r7) goto L151
            r9 = 3
            if (r6 == r9) goto L14d
            r13 = 4
            if (r6 == r13) goto L14a
        L147:
            r29 = 0
            goto L15e
        L14a:
            r29 = r13
            goto L15e
        L14d:
            r13 = 4
            r29 = r7
            goto L15e
        L151:
            r9 = 3
            r13 = 4
            r29 = r9
            goto L15e
        L156:
            r9 = 3
            r13 = 4
            r29 = 1
            goto L15e
        L15b:
            r9 = 3
            r13 = 4
            goto L147
        L15e:
            java.util.ArrayList r6 = new java.util.ArrayList
            int r7 = r46.getHistorySize()
            r6.<init>(r7)
            int r7 = r46.getHistorySize()
            r9 = 0
        L16c:
            if (r9 >= r7) goto L1a7
            float r11 = r1.getHistoricalX(r10, r9)
            float r12 = r1.getHistoricalY(r10, r9)
            boolean r16 = java.lang.Float.isInfinite(r11)
            if (r16 != 0) goto L1a2
            boolean r16 = java.lang.Float.isNaN(r11)
            if (r16 != 0) goto L1a2
            boolean r16 = java.lang.Float.isInfinite(r12)
            if (r16 != 0) goto L1a2
            boolean r16 = java.lang.Float.isNaN(r12)
            if (r16 != 0) goto L1a2
            long r43 = Y.d.z(r11, r12)
            k0.d r11 = new k0.d
            long r39 = r1.getHistoricalEventTime(r9)
            r38 = r11
            r41 = r43
            r38.<init>(r39, r41, r43)
            r6.add(r11)
        L1a2:
            int r9 = r9 + 1
            r11 = 1
            goto L16c
        L1a7:
            int r7 = r46.getActionMasked()
            r9 = 8
            if (r7 != r9) goto L1c4
            r7 = 10
            float r11 = r1.getAxisValue(r7)
            r12 = 9
            float r7 = r1.getAxisValue(r12)
            float r7 = -r7
            float r7 = r7 + r8
            long r7 = Y.d.z(r11, r7)
        L1c1:
            r32 = r7
            goto L1c9
        L1c4:
            r12 = 9
            r7 = 0
            goto L1c1
        L1c9:
            int r7 = r1.getPointerId(r10)
            r8 = 0
            boolean r30 = r5.get(r7, r8)
            k0.u r7 = new k0.u
            r18 = r7
            long r21 = r46.getEventTime()
            r31 = r6
            r18.<init>(r19, r21, r23, r25, r27, r28, r29, r30, r31, r32, r34)
            r15.add(r7)
            int r10 = r10 + 1
            r8 = r9
            r13 = r12
            r9 = r36
            r7 = r37
            r6 = 10
            r11 = 1
            goto Lb8
        L1f0:
            int r2 = r46.getActionMasked()
            r3 = 1
            if (r2 == r3) goto L1fc
            r3 = 6
            if (r2 == r3) goto L1fc
            r8 = 0
            goto L211
        L1fc:
            int r2 = r46.getActionIndex()
            int r2 = r1.getPointerId(r2)
            r8 = 0
            boolean r3 = r5.get(r2, r8)
            if (r3 != 0) goto L211
            r4.delete(r2)
            r5.delete(r2)
        L211:
            int r2 = r4.size()
            int r3 = r46.getPointerCount()
            if (r2 <= r3) goto L242
            int r2 = r4.size()
            r3 = 1
            int r2 = r2 - r3
            r3 = -1
        L222:
            if (r3 >= r2) goto L242
            int r6 = r4.keyAt(r2)
            int r7 = r46.getPointerCount()
            r9 = r8
        L22d:
            if (r9 >= r7) goto L239
            int r10 = r1.getPointerId(r9)
            if (r10 != r6) goto L236
            goto L23f
        L236:
            int r9 = r9 + 1
            goto L22d
        L239:
            r4.removeAt(r2)
            r5.delete(r6)
        L23f:
            int r2 = r2 + (-1)
            goto L222
        L242:
            y.s r2 = new y.s
            r46.getEventTime()
            r3 = 11
            r2.<init>(r15, r3, r1)
            return r2
        L24d:
            r4.clear()
            r5.clear()
            r1 = 0
            return r1
    }
}
