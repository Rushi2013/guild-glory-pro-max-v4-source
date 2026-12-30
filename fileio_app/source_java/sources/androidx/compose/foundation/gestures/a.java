package androidx.compose.foundation.gestures;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {

    /* renamed from: a  reason: collision with root package name */
    public static final p.X f3455a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final p.W f3456b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final p.Y f3457c = null;

    static {
            p.X r0 = new p.X
            r0.<init>()
            androidx.compose.foundation.gestures.a.f3455a = r0
            p.W r0 = new p.W
            r0.<init>()
            androidx.compose.foundation.gestures.a.f3456b = r0
            p.Y r0 = new p.Y
            r0.<init>()
            androidx.compose.foundation.gestures.a.f3457c = r0
            return
    }

    public static final java.lang.Object a(p.C0673u0 r11, long r12, x1.c r14) {
            boolean r0 = r14 instanceof p.Z
            if (r0 == 0) goto L13
            r0 = r14
            p.Z r0 = (p.Z) r0
            int r1 = r0.f5728j
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f5728j = r1
            goto L18
        L13:
            p.Z r0 = new p.Z
            r0.<init>(r14)
        L18:
            java.lang.Object r14 = r0.f5727i
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f5728j
            r3 = 1
            if (r2 == 0) goto L35
            if (r2 != r3) goto L2d
            D1.q r11 = r0.f5726h
            p.u0 r12 = r0.f5725g
            Y.d.o0(r14)
            r14 = r11
            r11 = r12
            goto L56
        L2d:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r12 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r12)
            throw r11
        L35:
            Y.d.o0(r14)
            D1.q r14 = new D1.q
            r14.<init>()
            n.V r2 = n.V.f4986d
            p.a0 r10 = new p.a0
            r9 = 0
            r4 = r10
            r5 = r11
            r6 = r12
            r8 = r14
            r4.<init>(r5, r6, r8, r9)
            r0.f5725g = r11
            r0.f5726h = r14
            r0.f5728j = r3
            java.lang.Object r12 = r11.e(r2, r10, r0)
            if (r12 != r1) goto L56
            goto L61
        L56:
            float r12 = r14.f940d
            long r11 = r11.g(r12)
            Y.c r1 = new Y.c
            r1.<init>(r11)
        L61:
            return r1
    }

    public static final S.q b(S.q r10, p.InterfaceC0658m0 r11, p.EnumC0631N r12, n.c0 r13, boolean r14, boolean r15, p.C0657m r16, q.C0735i r17, p.InterfaceC0639d r18) {
            androidx.compose.foundation.gestures.ScrollableElement r9 = new androidx.compose.foundation.gestures.ScrollableElement
            r0 = r9
            r1 = r13
            r2 = r18
            r3 = r16
            r4 = r12
            r5 = r11
            r6 = r17
            r7 = r14
            r8 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            r0 = r10
            S.q r0 = r10.i(r9)
            return r0
    }
}
