package androidx.compose.foundation;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class a {
    public static S.q a(S.q r8, Z.C r9) {
            E0.a r5 = Z.J.f3203a
            androidx.compose.foundation.BackgroundElement r7 = new androidx.compose.foundation.BackgroundElement
            r1 = 0
            r6 = 1
            r4 = 1065353216(0x3f800000, float:1.0)
            r0 = r7
            r3 = r9
            r0.<init>(r1, r3, r4, r5, r6)
            S.q r8 = r8.i(r7)
            return r8
    }

    public static final S.q b(S.q r8, long r9, Z.O r11) {
            androidx.compose.foundation.BackgroundElement r7 = new androidx.compose.foundation.BackgroundElement
            r3 = 0
            r4 = 1065353216(0x3f800000, float:1.0)
            r6 = 2
            r0 = r7
            r1 = r9
            r5 = r11
            r0.<init>(r1, r3, r4, r5, r6)
            S.q r8 = r8.i(r7)
            return r8
    }

    public static /* synthetic */ S.q c(long r1, S.q r3) {
            E0.a r0 = Z.J.f3203a
            S.q r1 = b(r3, r1, r0)
            return r1
    }

    public static final S.q d(S.q r14, q.C0735i r15, n.J r16, boolean r17, java.lang.String r18, x0.f r19, kotlin.jvm.functions.Function0 r20) {
            r1 = r16
            boolean r0 = r1 instanceof n.O
            if (r0 == 0) goto L1a
            r3 = r1
            n.O r3 = (n.O) r3
            androidx.compose.foundation.ClickableElement r0 = new androidx.compose.foundation.ClickableElement
            r1 = r0
            r2 = r15
            r4 = r17
            r5 = r18
            r6 = r19
            r7 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7)
        L18:
            r1 = r14
            goto L61
        L1a:
            if (r1 != 0) goto L2d
            androidx.compose.foundation.ClickableElement r0 = new androidx.compose.foundation.ClickableElement
            r6 = 0
            r4 = r0
            r5 = r15
            r7 = r17
            r8 = r18
            r9 = r19
            r10 = r20
            r4.<init>(r5, r6, r7, r8, r9, r10)
            goto L18
        L2d:
            if (r15 == 0) goto L48
            S.q r0 = androidx.compose.foundation.d.a(r15, r16)
            androidx.compose.foundation.ClickableElement r1 = new androidx.compose.foundation.ClickableElement
            r9 = 0
            r7 = r1
            r8 = r15
            r10 = r17
            r11 = r18
            r12 = r19
            r13 = r20
            r7.<init>(r8, r9, r10, r11, r12, r13)
            S.q r0 = r0.i(r1)
            goto L18
        L48:
            S.n r6 = S.n.f2860a
            androidx.compose.foundation.b r7 = new androidx.compose.foundation.b
            r0 = r7
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r20
            r0.<init>(r1, r2, r3, r4, r5)
            r0.n r0 = r0.C0834n.f6859k
            S.q r0 = S.a.b(r6, r0, r7)
            goto L18
        L61:
            S.q r0 = r14.i(r0)
            return r0
    }

    public static S.q e(S.q r2, boolean r3, java.lang.String r4, kotlin.jvm.functions.Function0 r5, int r6) {
            r0 = r6 & 1
            if (r0 == 0) goto L5
            r3 = 1
        L5:
            r6 = r6 & 2
            r0 = 0
            if (r6 == 0) goto Lb
            r4 = r0
        Lb:
            r0.n r6 = r0.C0834n.f6859k
            n.q r1 = new n.q
            r1.<init>(r3, r4, r0, r5)
            S.q r2 = S.a.b(r2, r6, r1)
            return r2
    }
}
