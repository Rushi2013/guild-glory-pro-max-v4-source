package p0;
/* renamed from: p0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0686d {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0851w f5909a;

    /* renamed from: b  reason: collision with root package name */
    public final I.d f5910b;

    /* renamed from: c  reason: collision with root package name */
    public final I.d f5911c;

    /* renamed from: d  reason: collision with root package name */
    public final I.d f5912d;

    /* renamed from: e  reason: collision with root package name */
    public final I.d f5913e;

    /* renamed from: f  reason: collision with root package name */
    public boolean f5914f;

    public C0686d(r0.C0851w r3) {
            r2 = this;
            r2.<init>()
            r2.f5909a = r3
            I.d r3 = new I.d
            r0 = 16
            q0.c[] r1 = new q0.C0751c[r0]
            r3.<init>(r1)
            r2.f5910b = r3
            I.d r3 = new I.d
            p0.h[] r1 = new p0.C0690h[r0]
            r3.<init>(r1)
            r2.f5911c = r3
            I.d r3 = new I.d
            q0.D[] r1 = new q0.C0743D[r0]
            r3.<init>(r1)
            r2.f5912d = r3
            I.d r3 = new I.d
            p0.h[] r0 = new p0.C0690h[r0]
            r3.<init>(r0)
            r2.f5913e = r3
            return
    }

    public static void b(S.p r10, p0.C0690h r11, java.util.HashSet r12) {
            S.p r10 = r10.f2861d
            boolean r0 = r10.f2873p
            r1 = 0
            if (r0 == 0) goto Lab
            I.d r0 = new I.d
            r2 = 16
            S.p[] r3 = new S.p[r2]
            r0.<init>(r3)
            S.p r3 = r10.f2866i
            if (r3 != 0) goto L18
            q0.AbstractC0754f.b(r0, r10)
            goto L1b
        L18:
            r0.b(r3)
        L1b:
            boolean r10 = r0.l()
            if (r10 == 0) goto Laa
            int r10 = r0.f1755f
            r3 = 1
            int r10 = r10 - r3
            java.lang.Object r10 = r0.n(r10)
            S.p r10 = (S.p) r10
            int r4 = r10.f2864g
            r4 = r4 & 32
            if (r4 == 0) goto La5
            r4 = r10
        L32:
            if (r4 == 0) goto La5
            int r5 = r4.f2863f
            r5 = r5 & 32
            if (r5 == 0) goto La2
            r6 = r1
            r5 = r4
        L3c:
            if (r5 == 0) goto La2
            boolean r7 = r5 instanceof p0.InterfaceC0687e
            if (r7 == 0) goto L67
            p0.e r5 = (p0.InterfaceC0687e) r5
            boolean r7 = r5 instanceof q0.C0751c
            if (r7 == 0) goto L5c
            r7 = r5
            q0.c r7 = (q0.C0751c) r7
            S.o r8 = r7.f6279q
            boolean r8 = r8 instanceof p0.InterfaceC0685c
            if (r8 == 0) goto L5c
            java.util.HashSet r7 = r7.f6281s
            boolean r7 = r7.contains(r11)
            if (r7 == 0) goto L5c
            r12.add(r5)
        L5c:
            Y.d r5 = r5.l()
            boolean r5 = r5.N(r11)
            if (r5 == 0) goto L9d
            goto L1b
        L67:
            int r7 = r5.f2863f
            r7 = r7 & 32
            if (r7 == 0) goto L9d
            boolean r7 = r5 instanceof q0.AbstractC0761m
            if (r7 == 0) goto L9d
            r7 = r5
            q0.m r7 = (q0.AbstractC0761m) r7
            S.p r7 = r7.f6326r
            r8 = 0
        L77:
            if (r7 == 0) goto L9a
            int r9 = r7.f2863f
            r9 = r9 & 32
            if (r9 == 0) goto L97
            int r8 = r8 + 1
            if (r8 != r3) goto L85
            r5 = r7
            goto L97
        L85:
            if (r6 != 0) goto L8e
            I.d r6 = new I.d
            S.p[] r9 = new S.p[r2]
            r6.<init>(r9)
        L8e:
            if (r5 == 0) goto L94
            r6.b(r5)
            r5 = r1
        L94:
            r6.b(r7)
        L97:
            S.p r7 = r7.f2866i
            goto L77
        L9a:
            if (r8 != r3) goto L9d
            goto L3c
        L9d:
            S.p r5 = q0.AbstractC0754f.f(r6)
            goto L3c
        La2:
            S.p r4 = r4.f2866i
            goto L32
        La5:
            q0.AbstractC0754f.b(r0, r10)
            goto L1b
        Laa:
            return
        Lab:
            java.lang.String r10 = "visitSubtreeIf called on an unattached node"
            Y.h.I(r10)
            throw r1
    }

    public final void a() {
            r3 = this;
            boolean r0 = r3.f5914f
            if (r0 != 0) goto L1b
            r0 = 1
            r3.f5914f = r0
            A.K r0 = new A.K
            r1 = 21
            r0.<init>(r1, r3)
            r0.w r1 = r3.f5909a
            I.d r1 = r1.s0
            boolean r2 = r1.h(r0)
            if (r2 != 0) goto L1b
            r1.b(r0)
        L1b:
            return
    }
}
