package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class MagnifierElement extends q0.S {

    /* renamed from: a  reason: collision with root package name */
    public final A.h0 f3421a;

    /* renamed from: b  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3422b;

    /* renamed from: c  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3423c;

    /* renamed from: d  reason: collision with root package name */
    public final float f3424d;

    /* renamed from: e  reason: collision with root package name */
    public final boolean f3425e;

    /* renamed from: f  reason: collision with root package name */
    public final long f3426f;

    /* renamed from: g  reason: collision with root package name */
    public final float f3427g;

    /* renamed from: h  reason: collision with root package name */
    public final float f3428h;

    /* renamed from: i  reason: collision with root package name */
    public final boolean f3429i;

    /* renamed from: j  reason: collision with root package name */
    public final n.e0 f3430j;

    public MagnifierElement(A.h0 r1, kotlin.jvm.functions.Function1 r2, kotlin.jvm.functions.Function1 r3, float r4, boolean r5, long r6, float r8, float r9, boolean r10, n.e0 r11) {
            r0 = this;
            r0.<init>()
            r0.f3421a = r1
            r0.f3422b = r2
            r0.f3423c = r3
            r0.f3424d = r4
            r0.f3425e = r5
            r0.f3426f = r6
            r0.f3427g = r8
            r0.f3428h = r9
            r0.f3429i = r10
            r0.f3430j = r11
            return
    }

    public final boolean equals(java.lang.Object r8) {
            r7 = this;
            r0 = 1
            if (r7 != r8) goto L4
            return r0
        L4:
            boolean r1 = r8 instanceof androidx.compose.foundation.MagnifierElement
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.compose.foundation.MagnifierElement r8 = (androidx.compose.foundation.MagnifierElement) r8
            A.h0 r1 = r8.f3421a
            A.h0 r3 = r7.f3421a
            if (r3 == r1) goto L13
            return r2
        L13:
            kotlin.jvm.functions.Function1 r1 = r7.f3422b
            kotlin.jvm.functions.Function1 r3 = r8.f3422b
            if (r1 == r3) goto L1a
            return r2
        L1a:
            float r1 = r7.f3424d
            float r3 = r8.f3424d
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L61
            boolean r1 = r7.f3425e
            boolean r3 = r8.f3425e
            if (r1 == r3) goto L29
            return r2
        L29:
            long r3 = r7.f3426f
            long r5 = r8.f3426f
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L61
            float r1 = r7.f3427g
            float r3 = r8.f3427g
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L3c
            return r2
        L3c:
            float r1 = r7.f3428h
            float r3 = r8.f3428h
            boolean r1 = L0.e.a(r1, r3)
            if (r1 != 0) goto L47
            return r2
        L47:
            boolean r1 = r7.f3429i
            boolean r3 = r8.f3429i
            if (r1 == r3) goto L4e
            return r2
        L4e:
            kotlin.jvm.functions.Function1 r1 = r7.f3423c
            kotlin.jvm.functions.Function1 r3 = r8.f3423c
            if (r1 == r3) goto L55
            return r2
        L55:
            n.e0 r1 = r7.f3430j
            n.e0 r8 = r8.f3430j
            boolean r8 = r1.equals(r8)
            if (r8 != 0) goto L60
            return r2
        L60:
            return r0
        L61:
            return r2
    }

    public final int hashCode() {
            r5 = this;
            A.h0 r0 = r5.f3421a
            int r0 = r0.hashCode()
            r1 = 31
            int r0 = r0 * r1
            r2 = 0
            kotlin.jvm.functions.Function1 r3 = r5.f3422b
            if (r3 == 0) goto L13
            int r3 = r3.hashCode()
            goto L14
        L13:
            r3 = r2
        L14:
            int r0 = r0 + r3
            int r0 = r0 * r1
            float r3 = r5.f3424d
            int r0 = A.AbstractC0016m.a(r3, r0, r1)
            boolean r3 = r5.f3425e
            int r0 = A.AbstractC0016m.c(r0, r1, r3)
            long r3 = r5.f3426f
            int r0 = A.AbstractC0016m.b(r0, r1, r3)
            float r3 = r5.f3427g
            int r0 = A.AbstractC0016m.a(r3, r0, r1)
            float r3 = r5.f3428h
            int r0 = A.AbstractC0016m.a(r3, r0, r1)
            boolean r3 = r5.f3429i
            int r0 = A.AbstractC0016m.c(r0, r1, r3)
            kotlin.jvm.functions.Function1 r3 = r5.f3423c
            if (r3 == 0) goto L42
            int r2 = r3.hashCode()
        L42:
            int r0 = r0 + r2
            int r0 = r0 * r1
            n.e0 r1 = r5.f3430j
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }

    @Override // q0.S
    public final S.p k() {
            r13 = this;
            n.T r12 = new n.T
            n.e0 r11 = r13.f3430j
            A.h0 r1 = r13.f3421a
            float r8 = r13.f3427g
            float r9 = r13.f3428h
            kotlin.jvm.functions.Function1 r2 = r13.f3422b
            kotlin.jvm.functions.Function1 r3 = r13.f3423c
            float r4 = r13.f3424d
            boolean r5 = r13.f3425e
            long r6 = r13.f3426f
            boolean r10 = r13.f3429i
            r0 = r12
            r0.<init>(r1, r2, r3, r4, r5, r6, r8, r9, r10, r11)
            return r12
    }

    @Override // q0.S
    public final void l(S.p r22) {
            r21 = this;
            r0 = r21
            r1 = r22
            n.T r1 = (n.T) r1
            float r2 = r1.f4978t
            long r3 = r1.f4980v
            float r5 = r1.f4981w
            boolean r6 = r1.f4979u
            float r7 = r1.f4982x
            boolean r8 = r1.f4983y
            n.e0 r9 = r1.f4984z
            android.view.View r10 = r1.f4968A
            L0.b r11 = r1.B
            A.h0 r12 = r0.f3421a
            r1.f4975q = r12
            kotlin.jvm.functions.Function1 r12 = r0.f3422b
            r1.f4976r = r12
            float r12 = r0.f3424d
            r1.f4978t = r12
            boolean r13 = r0.f3425e
            r1.f4979u = r13
            long r14 = r0.f3426f
            r1.f4980v = r14
            r22 = r11
            float r11 = r0.f3427g
            r1.f4981w = r11
            r16 = r10
            float r10 = r0.f3428h
            r1.f4982x = r10
            r17 = r9
            boolean r9 = r0.f3429i
            r1.f4983y = r9
            r18 = r8
            kotlin.jvm.functions.Function1 r8 = r0.f3423c
            r1.f4977s = r8
            n.e0 r8 = r0.f3430j
            r1.f4984z = r8
            android.view.View r0 = q0.AbstractC0754f.v(r1)
            r19 = r0
            q0.D r0 = q0.AbstractC0754f.t(r1)
            L0.b r0 = r0.f6115t
            r20 = r0
            n.d0 r0 = r1.f4969C
            if (r0 == 0) goto La9
            x0.s r0 = n.U.f4985a
            boolean r0 = java.lang.Float.isNaN(r12)
            if (r0 == 0) goto L69
            boolean r0 = java.lang.Float.isNaN(r2)
            if (r0 == 0) goto L69
            goto L74
        L69:
            int r0 = (r12 > r2 ? 1 : (r12 == r2 ? 0 : -1))
            if (r0 != 0) goto L6e
            goto L74
        L6e:
            boolean r0 = r8.b()
            if (r0 == 0) goto La6
        L74:
            int r0 = (r14 > r3 ? 1 : (r14 == r3 ? 0 : -1))
            if (r0 != 0) goto La6
            boolean r0 = L0.e.a(r11, r5)
            if (r0 == 0) goto La6
            boolean r0 = L0.e.a(r10, r7)
            if (r0 == 0) goto La6
            if (r13 != r6) goto La6
            r0 = r18
            if (r9 != r0) goto La6
            r0 = r17
            boolean r0 = r8.equals(r0)
            if (r0 == 0) goto La6
            r0 = r16
            r2 = r19
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto La6
            r0 = r22
            r2 = r20
            boolean r0 = D1.i.a(r2, r0)
            if (r0 != 0) goto La9
        La6:
            r1.x0()
        La9:
            r1.y0()
            return
    }
}
