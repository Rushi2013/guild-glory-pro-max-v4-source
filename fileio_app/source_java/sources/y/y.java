package y;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class y {

    /* renamed from: a  reason: collision with root package name */
    public final android.view.View f7977a;

    /* renamed from: b  reason: collision with root package name */
    public final y.s f7978b;

    /* renamed from: c  reason: collision with root package name */
    public D1.j f7979c;

    /* renamed from: d  reason: collision with root package name */
    public D1.j f7980d;

    /* renamed from: e  reason: collision with root package name */
    public w.Q f7981e;

    /* renamed from: f  reason: collision with root package name */
    public A.b0 f7982f;

    /* renamed from: g  reason: collision with root package name */
    public r0.W0 f7983g;

    /* renamed from: h  reason: collision with root package name */
    public F0.y f7984h;

    /* renamed from: i  reason: collision with root package name */
    public F0.m f7985i;

    /* renamed from: j  reason: collision with root package name */
    public final java.util.ArrayList f7986j;

    /* renamed from: k  reason: collision with root package name */
    public final java.lang.Object f7987k;

    /* renamed from: l  reason: collision with root package name */
    public android.graphics.Rect f7988l;

    /* renamed from: m  reason: collision with root package name */
    public final y.v f7989m;

    public y(android.view.View r5, y.C0978c r6, y.s r7) {
            r4 = this;
            r4.<init>()
            r4.f7977a = r5
            r4.f7978b = r7
            y.a r5 = y.C0976a.f7914g
            r4.f7979c = r5
            y.a r5 = y.C0976a.f7915h
            r4.f7980d = r5
            F0.y r5 = new F0.y
            long r0 = z0.C1002F.f8105b
            r2 = 4
            java.lang.String r3 = ""
            r5.<init>(r3, r0, r2)
            r4.f7984h = r5
            F0.m r5 = F0.m.f1261g
            r4.f7985i = r5
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            r4.f7986j = r5
            w.i r5 = new w.i
            r0 = 4
            r5.<init>(r0, r4)
            r1.d r5 = Y.h.y(r5)
            r4.f7987k = r5
            y.v r5 = new y.v
            r5.<init>(r6, r7)
            r4.f7989m = r5
            return
    }

    public final y.inputmethod.InputConnectionC0973A a(android.view.inputmethod.EditorInfo r17) {
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = 1
            F0.y r3 = r0.f7984h
            z0.f r4 = r3.f1289a
            java.lang.String r4 = r4.f8132a
            F0.m r5 = r0.f7985i
            int r6 = r5.f1266e
            boolean r7 = F0.l.a(r6, r2)
            r8 = 4
            r9 = 5
            r10 = 0
            r11 = 7
            r12 = 6
            r13 = 3
            r14 = 2
            boolean r15 = r5.f1262a
            if (r7 == 0) goto L24
            if (r15 == 0) goto L22
        L20:
            r6 = r12
            goto L5b
        L22:
            r6 = r10
            goto L5b
        L24:
            boolean r7 = F0.l.a(r6, r10)
            if (r7 == 0) goto L2c
            r6 = r2
            goto L5b
        L2c:
            boolean r7 = F0.l.a(r6, r14)
            if (r7 == 0) goto L34
            r6 = r14
            goto L5b
        L34:
            boolean r7 = F0.l.a(r6, r12)
            if (r7 == 0) goto L3c
            r6 = r9
            goto L5b
        L3c:
            boolean r7 = F0.l.a(r6, r9)
            if (r7 == 0) goto L44
            r6 = r11
            goto L5b
        L44:
            boolean r7 = F0.l.a(r6, r13)
            if (r7 == 0) goto L4c
            r6 = r13
            goto L5b
        L4c:
            boolean r7 = F0.l.a(r6, r8)
            if (r7 == 0) goto L54
            r6 = r8
            goto L5b
        L54:
            boolean r6 = F0.l.a(r6, r11)
            if (r6 == 0) goto L186
            goto L20
        L5b:
            r1.imeOptions = r6
            y.z r6 = y.z.f7990a
            G0.b r7 = r5.f1267f
            r6.a(r1, r7)
            int r6 = r5.f1265d
            boolean r7 = F0.p.a(r6, r2)
            r10 = 8
            if (r7 == 0) goto L70
        L6e:
            r7 = r2
            goto Lbc
        L70:
            boolean r7 = F0.p.a(r6, r14)
            if (r7 == 0) goto L7e
            int r7 = r1.imeOptions
            r8 = -2147483648(0xffffffff80000000, float:-0.0)
            r7 = r7 | r8
            r1.imeOptions = r7
            goto L6e
        L7e:
            boolean r7 = F0.p.a(r6, r13)
            if (r7 == 0) goto L86
            r7 = r14
            goto Lbc
        L86:
            boolean r7 = F0.p.a(r6, r8)
            if (r7 == 0) goto L8e
            r7 = r13
            goto Lbc
        L8e:
            boolean r7 = F0.p.a(r6, r9)
            if (r7 == 0) goto L97
            r7 = 17
            goto Lbc
        L97:
            boolean r7 = F0.p.a(r6, r12)
            if (r7 == 0) goto La0
            r7 = 33
            goto Lbc
        La0:
            boolean r7 = F0.p.a(r6, r11)
            if (r7 == 0) goto La9
            r7 = 129(0x81, float:1.81E-43)
            goto Lbc
        La9:
            boolean r7 = F0.p.a(r6, r10)
            if (r7 == 0) goto Lb2
            r7 = 18
            goto Lbc
        Lb2:
            r7 = 9
            boolean r7 = F0.p.a(r6, r7)
            if (r7 == 0) goto L17e
            r7 = 8194(0x2002, float:1.1482E-41)
        Lbc:
            r1.inputType = r7
            if (r15 != 0) goto Ld8
            r8 = r7 & 1
            if (r8 != r2) goto Ld8
            r8 = 131072(0x20000, float:1.83671E-40)
            r7 = r7 | r8
            r1.inputType = r7
            int r7 = r5.f1266e
            boolean r7 = F0.l.a(r7, r2)
            if (r7 == 0) goto Ld8
            int r7 = r1.imeOptions
            r8 = 1073741824(0x40000000, float:2.0)
            r7 = r7 | r8
            r1.imeOptions = r7
        Ld8:
            int r7 = r1.inputType
            r7 = r7 & r2
            if (r7 != r2) goto L111
            int r7 = r5.f1263b
            boolean r8 = F0.o.a(r7, r2)
            if (r8 == 0) goto Lec
            int r7 = r1.inputType
            r7 = r7 | 4096(0x1000, float:5.74E-42)
            r1.inputType = r7
            goto L105
        Lec:
            boolean r8 = F0.o.a(r7, r14)
            if (r8 == 0) goto Lf9
            int r7 = r1.inputType
            r7 = r7 | 8192(0x2000, float:1.148E-41)
            r1.inputType = r7
            goto L105
        Lf9:
            boolean r7 = F0.o.a(r7, r13)
            if (r7 == 0) goto L105
            int r7 = r1.inputType
            r7 = r7 | 16384(0x4000, float:2.2959E-41)
            r1.inputType = r7
        L105:
            boolean r5 = r5.f1264c
            if (r5 == 0) goto L111
            int r5 = r1.inputType
            r7 = 32768(0x8000, float:4.5918E-41)
            r5 = r5 | r7
            r1.inputType = r5
        L111:
            int r5 = z0.C1002F.f8106c
            long r7 = r3.f1290b
            r3 = 32
            long r12 = r7 >> r3
            int r3 = (int) r12
            r1.initialSelStart = r3
            r12 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r7 = r7 & r12
            int r3 = (int) r7
            r1.initialSelEnd = r3
            Y.d.k0(r1, r4)
            int r3 = r1.imeOptions
            r4 = 33554432(0x2000000, float:9.403955E-38)
            r3 = r3 | r4
            r1.imeOptions = r3
            boolean r3 = x.AbstractC0971d.f7784a
            if (r3 == 0) goto L148
            boolean r3 = F0.p.a(r6, r11)
            if (r3 != 0) goto L148
            boolean r3 = F0.p.a(r6, r10)
            if (r3 != 0) goto L148
            Y.d.m0(r1, r2)
            y.n r2 = y.n.f7945a
            r2.a(r1)
            goto L14c
        L148:
            r2 = 0
            Y.d.m0(r1, r2)
        L14c:
            y.w r2 = y.x.f7976a
            boolean r2 = c1.i.c()
            if (r2 != 0) goto L155
            goto L15c
        L155:
            c1.i r2 = c1.i.a()
            r2.f(r1)
        L15c:
            F0.y r4 = r0.f7984h
            F0.m r1 = r0.f7985i
            boolean r6 = r1.f1264c
            s.o r5 = new s.o
            r5.<init>(r0)
            w.Q r7 = r0.f7981e
            A.b0 r8 = r0.f7982f
            r0.W0 r9 = r0.f7983g
            y.A r1 = new y.A
            r3 = r1
            r3.<init>(r4, r5, r6, r7, r8, r9)
            java.util.ArrayList r2 = r0.f7986j
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r1)
            r2.add(r3)
            return r1
        L17e:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Invalid Keyboard Type"
            r1.<init>(r2)
            throw r1
        L186:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "invalid ImeAction"
            r1.<init>(r2)
            throw r1
    }
}
