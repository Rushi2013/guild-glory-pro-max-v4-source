package X;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class p {

    /* renamed from: b  reason: collision with root package name */
    public static final X.p f3073b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final X.p f3074c = null;

    /* renamed from: a  reason: collision with root package name */
    public final I.d f3075a;

    static {
            X.p r0 = new X.p
            r0.<init>()
            X.p.f3073b = r0
            X.p r0 = new X.p
            r0.<init>()
            X.p.f3074c = r0
            return
    }

    public p() {
            r2 = this;
            r2.<init>()
            I.d r0 = new I.d
            r1 = 16
            X.q[] r1 = new X.q[r1]
            r0.<init>(r1)
            r2.f3075a = r0
            return
    }

    public final boolean a(kotlin.jvm.functions.Function1 r15) {
            r14 = this;
            X.p r0 = X.p.f3073b
            java.lang.String r1 = "\n    Please check whether the focusRequester is FocusRequester.Cancel or FocusRequester.Default\n    before invoking any functions on the focusRequester.\n"
            if (r14 == r0) goto Le8
            X.p r0 = X.p.f3074c
            if (r14 == r0) goto Le2
            I.d r0 = r14.f3075a
            boolean r1 = r0.l()
            if (r1 == 0) goto Lda
            int r1 = r0.f1755f
            r2 = 0
            if (r1 <= 0) goto Ld9
            java.lang.Object[] r0 = r0.f1753d
            r3 = r2
            r4 = r3
        L1b:
            r5 = r0[r3]
            X.q r5 = (X.q) r5
            S.p r5 = (S.p) r5
            S.p r5 = r5.f2861d
            boolean r6 = r5.f2873p
            if (r6 == 0) goto Ld1
            I.d r6 = new I.d
            r7 = 16
            S.p[] r8 = new S.p[r7]
            r6.<init>(r8)
            S.p r8 = r5.f2866i
            if (r8 != 0) goto L38
            q0.AbstractC0754f.b(r6, r5)
            goto L3b
        L38:
            r6.b(r8)
        L3b:
            boolean r5 = r6.l()
            if (r5 == 0) goto Lcb
            int r5 = r6.f1755f
            r8 = 1
            int r5 = r5 - r8
            java.lang.Object r5 = r6.n(r5)
            S.p r5 = (S.p) r5
            int r9 = r5.f2864g
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 != 0) goto L55
            q0.AbstractC0754f.b(r6, r5)
            goto L3b
        L55:
            if (r5 == 0) goto L3b
            int r9 = r5.f2863f
            r9 = r9 & 1024(0x400, float:1.435E-42)
            if (r9 == 0) goto Lc8
            r9 = 0
            r10 = r9
        L5f:
            if (r5 == 0) goto L3b
            boolean r11 = r5 instanceof X.t
            if (r11 == 0) goto L83
            X.t r5 = (X.t) r5
            X.l r11 = r5.w0()
            boolean r11 = r11.f3061a
            if (r11 == 0) goto L7a
            java.lang.Object r5 = r15.invoke(r5)
            java.lang.Boolean r5 = (java.lang.Boolean) r5
            boolean r5 = r5.booleanValue()
            goto L7f
        L7a:
            r11 = 7
            boolean r5 = X.d.i(r5, r11, r15)
        L7f:
            if (r5 == 0) goto Lc3
            r4 = r8
            goto Lcb
        L83:
            int r11 = r5.f2863f
            r11 = r11 & 1024(0x400, float:1.435E-42)
            if (r11 == 0) goto L8b
            r11 = r8
            goto L8c
        L8b:
            r11 = r2
        L8c:
            if (r11 == 0) goto Lc3
            boolean r11 = r5 instanceof q0.AbstractC0761m
            if (r11 == 0) goto Lc3
            r11 = r5
            q0.m r11 = (q0.AbstractC0761m) r11
            S.p r11 = r11.f6326r
            r12 = r2
        L98:
            if (r11 == 0) goto Lc0
            int r13 = r11.f2863f
            r13 = r13 & 1024(0x400, float:1.435E-42)
            if (r13 == 0) goto La2
            r13 = r8
            goto La3
        La2:
            r13 = r2
        La3:
            if (r13 == 0) goto Lbd
            int r12 = r12 + 1
            if (r12 != r8) goto Lab
            r5 = r11
            goto Lbd
        Lab:
            if (r10 != 0) goto Lb4
            I.d r10 = new I.d
            S.p[] r13 = new S.p[r7]
            r10.<init>(r13)
        Lb4:
            if (r5 == 0) goto Lba
            r10.b(r5)
            r5 = r9
        Lba:
            r10.b(r11)
        Lbd:
            S.p r11 = r11.f2866i
            goto L98
        Lc0:
            if (r12 != r8) goto Lc3
            goto L5f
        Lc3:
            S.p r5 = q0.AbstractC0754f.f(r10)
            goto L5f
        Lc8:
            S.p r5 = r5.f2866i
            goto L55
        Lcb:
            int r3 = r3 + 1
            if (r3 < r1) goto L1b
            r2 = r4
            goto Ld9
        Ld1:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "visitChildren called on an unattached node"
            r15.<init>(r0)
            throw r15
        Ld9:
            return r2
        Lda:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            java.lang.String r0 = "\n   FocusRequester is not initialized. Here are some possible fixes:\n\n   1. Remember the FocusRequester: val focusRequester = remember { FocusRequester() }\n   2. Did you forget to add a Modifier.focusRequester() ?\n   3. Are you attempting to request focus during composition? Focus requests should be made in\n   response to some event. Eg Modifier.clickable { focusRequester.requestFocus() }\n"
            r15.<init>(r0)
            throw r15
        Le2:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r1)
            throw r15
        Le8:
            java.lang.IllegalStateException r15 = new java.lang.IllegalStateException
            r15.<init>(r1)
            throw r15
    }
}
