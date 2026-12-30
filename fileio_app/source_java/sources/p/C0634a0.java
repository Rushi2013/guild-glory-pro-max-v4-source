package p;
/* renamed from: p.a0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0634a0 extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f5730h;

    /* renamed from: i  reason: collision with root package name */
    public /* synthetic */ java.lang.Object f5731i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ p.C0673u0 f5732j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ long f5733k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ D1.q f5734l;

    public C0634a0(p.C0673u0 r1, long r2, D1.q r4, v1.d r5) {
            r0 = this;
            r0.f5732j = r1
            r0.f5733k = r2
            r0.f5734l = r4
            r1 = 2
            r0.<init>(r1, r5)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r8, v1.d r9) {
            r7 = this;
            p.a0 r6 = new p.a0
            long r2 = r7.f5733k
            D1.q r4 = r7.f5734l
            p.u0 r1 = r7.f5732j
            r0 = r6
            r5 = r9
            r0.<init>(r1, r2, r4, r5)
            r6.f5731i = r8
            return r6
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r16) {
            r15 = this;
            r6 = r15
            w1.a r7 = w1.a.f7763d
            int r0 = r6.f5730h
            r1.m r8 = r1.C0871m.f7018a
            r1 = 1
            if (r0 == 0) goto L19
            if (r0 != r1) goto L11
            Y.d.o0(r16)
            goto L7c
        L11:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r1)
            throw r0
        L19:
            Y.d.o0(r16)
            java.lang.Object r0 = r6.f5731i
            p.r0 r0 = (p.C0667r0) r0
            p.u0 r2 = r6.f5732j
            long r3 = r6.f5733k
            float r3 = r2.f(r3)
            D.W r4 = new D.W
            D1.q r5 = r6.f5734l
            r9 = 3
            r4.<init>(r5, r2, r0, r9)
            r6.f5730h = r1
            r0 = 0
            r1 = 0
            r2 = 7
            m.Q r10 = m.AbstractC0455e.k(r0, r1, r2)
            y.s r1 = m.n0.f4862a
            java.lang.Float r2 = new java.lang.Float
            r2.<init>(r0)
            java.lang.Float r13 = new java.lang.Float
            r13.<init>(r3)
            java.lang.Float r3 = new java.lang.Float
            r3.<init>(r0)
            float r0 = r3.floatValue()
            m.k r3 = new m.k
            r3.<init>(r0)
            m.Y r5 = new m.Y
            r9 = r5
            r11 = r1
            r12 = r2
            r14 = r3
            r9.<init>(r10, r11, r12, r13, r14)
            m.j r0 = new m.j
            r9 = 56
            r0.<init>(r1, r2, r3, r9)
            A.h0 r9 = new A.h0
            r9.<init>(r4)
            r2 = -9223372036854775808
            r1 = r5
            r4 = r9
            r5 = r15
            java.lang.Object r0 = m.AbstractC0455e.b(r0, r1, r2, r4, r5)
            if (r0 != r7) goto L74
            goto L75
        L74:
            r0 = r8
        L75:
            if (r0 != r7) goto L78
            goto L79
        L78:
            r0 = r8
        L79:
            if (r0 != r7) goto L7c
            return r7
        L7c:
            return r8
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            p.r0 r1 = (p.C0667r0) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            p.a0 r1 = (p.C0634a0) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
