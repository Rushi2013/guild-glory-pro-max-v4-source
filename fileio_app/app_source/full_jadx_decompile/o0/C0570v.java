package o0;
/* renamed from: o0.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0570v implements o0.InterfaceC0546W {

    /* renamed from: d  reason: collision with root package name */
    public L0.k f5298d;

    /* renamed from: e  reason: collision with root package name */
    public float f5299e;

    /* renamed from: f  reason: collision with root package name */
    public float f5300f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ o0.C0525A f5301g;

    public C0570v(o0.C0525A r1) {
            r0 = this;
            r0.<init>()
            r0.f5301g = r1
            L0.k r1 = L0.k.f1918e
            r0.f5298d = r1
            return
    }

    @Override // o0.InterfaceC0561m
    public final boolean A() {
            r2 = this;
            o0.A r0 = r2.f5301g
            q0.D r0 = r0.f5213d
            q0.K r0 = r0.f6121z
            int r0 = r0.f6181c
            r1 = 4
            if (r0 == r1) goto L11
            r1 = 2
            if (r0 != r1) goto Lf
            goto L11
        Lf:
            r0 = 0
            goto L12
        L11:
            r0 = 1
        L12:
            return r0
    }

    @Override // o0.InterfaceC0531G
    public final o0.InterfaceC0530F V(int r9, int r10, java.util.Map r11, kotlin.jvm.functions.Function1 r12) {
            r8 = this;
            r0 = -16777216(0xffffffffff000000, float:-1.7014118E38)
            r1 = r9 & r0
            if (r1 != 0) goto L17
            r0 = r0 & r10
            if (r0 != 0) goto L17
            o0.u r0 = new o0.u
            o0.A r6 = r8.f5301g
            r1 = r0
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r8
            r7 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7)
            return r0
        L17:
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            java.lang.String r12 = "Size("
            r11.<init>(r12)
            r11.append(r9)
            java.lang.String r9 = " x "
            r11.append(r9)
            r11.append(r10)
            java.lang.String r9 = ") is out of range. Each dimension must be between 0 and 16777215."
            r11.append(r9)
            java.lang.String r9 = r11.toString()
            Y.h.I(r9)
            r9 = 0
            throw r9
    }

    @Override // L0.b
    public final float b() {
            r1 = this;
            float r0 = r1.f5299e
            return r0
    }

    @Override // o0.InterfaceC0561m
    public final L0.k getLayoutDirection() {
            r1 = this;
            L0.k r0 = r1.f5298d
            return r0
    }

    @Override // L0.b
    public final float q() {
            r1 = this;
            float r0 = r1.f5300f
            return r0
    }

    @Override // o0.InterfaceC0546W
    public final java.util.List u(java.lang.Object r11, kotlin.jvm.functions.Function2 r12) {
            r10 = this;
            o0.A r0 = r10.f5301g
            r0.e()
            q0.D r1 = r0.f5213d
            q0.K r2 = r1.f6121z
            int r2 = r2.f6181c
            r3 = 2
            r4 = 0
            r5 = 1
            r6 = 3
            if (r2 == r5) goto L1b
            if (r2 == r6) goto L1b
            if (r2 == r3) goto L1b
            r7 = 4
            if (r2 != r7) goto L19
            goto L1b
        L19:
            r7 = r4
            goto L1c
        L1b:
            r7 = r5
        L1c:
            r8 = 0
            if (r7 == 0) goto Lb5
            java.util.HashMap r7 = r0.f5219j
            java.lang.Object r9 = r7.get(r11)
            if (r9 != 0) goto L59
            java.util.HashMap r9 = r0.f5222m
            java.lang.Object r9 = r9.remove(r11)
            q0.D r9 = (q0.C0743D) r9
            if (r9 == 0) goto L40
            int r3 = r0.f5227r
            if (r3 <= 0) goto L3a
            int r3 = r3 + (-1)
            r0.f5227r = r3
            goto L56
        L3a:
            java.lang.String r11 = "Check failed."
            Y.h.I(r11)
            throw r8
        L40:
            q0.D r8 = r0.j(r11)
            if (r8 != 0) goto L55
            int r8 = r0.f5216g
            q0.D r9 = new q0.D
            r9.<init>(r3, r4, r5)
            r1.f6109n = r5
            r1.x(r8, r9)
            r1.f6109n = r4
            goto L56
        L55:
            r9 = r8
        L56:
            r7.put(r11, r9)
        L59:
            q0.D r9 = (q0.C0743D) r9
            java.util.List r3 = r1.p()
            int r7 = r0.f5216g
            java.lang.Object r3 = s1.l.R(r7, r3)
            if (r3 == r9) goto L9e
            java.util.List r3 = r1.p()
            I.a r3 = (I.a) r3
            I.d r3 = r3.f1747d
            int r3 = r3.j(r9)
            int r7 = r0.f5216g
            if (r3 < r7) goto L81
            if (r7 == r3) goto L9e
            r1.f6109n = r5
            r1.H(r3, r7, r5)
            r1.f6109n = r4
            goto L9e
        L81:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "Key \""
            r12.<init>(r0)
            r12.append(r11)
            java.lang.String r11 = "\" was already used. If you are using LazyColumn/Row please make sure you provide a unique key for each item."
            r12.append(r11)
            java.lang.String r11 = r12.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L9e:
            int r1 = r0.f5216g
            int r1 = r1 + r5
            r0.f5216g = r1
            r0.h(r9, r11, r12)
            if (r2 == r5) goto Lb0
            if (r2 != r6) goto Lab
            goto Lb0
        Lab:
            java.util.List r11 = r9.l()
            goto Lb4
        Lb0:
            java.util.List r11 = r9.m()
        Lb4:
            return r11
        Lb5:
            java.lang.String r11 = "subcompose can only be used inside the measure or layout blocks"
            Y.h.I(r11)
            throw r8
    }
}
