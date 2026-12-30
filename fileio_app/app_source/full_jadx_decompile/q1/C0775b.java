package q1;
/* renamed from: q1.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0775b extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6361h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f6362i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ java.io.File f6363j;

    public C0775b(q1.C0779f r1, java.io.File r2, v1.d r3) {
            r0 = this;
            r0.f6362i = r1
            r0.f6363j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            q1.b r3 = new q1.b
            q1.f r0 = r2.f6362i
            java.io.File r1 = r2.f6363j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r30) {
            r29 = this;
            r0 = r29
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f6361h
            java.io.File r3 = r0.f6363j
            r4 = 1
            q1.f r5 = r0.f6362i
            if (r2 == 0) goto L1d
            if (r2 != r4) goto L15
            Y.d.o0(r30)
            r2 = r30
            goto L31
        L15:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L1d:
            Y.d.o0(r30)
            T1.c r2 = M1.D.f1956b
            q1.a r6 = new q1.a
            r7 = 0
            r6.<init>(r5, r3, r7)
            r0.f6361h = r4
            java.lang.Object r2 = M1.AbstractC0157x.w(r2, r6, r0)
            if (r2 != r1) goto L31
            return r1
        L31:
            java.lang.String r2 = (java.lang.String) r2
            q1.i r6 = r5.h()
            if (r2 != 0) goto L5c
            q1.i r1 = r5.h()
            int r1 = r1.f6411m
            java.lang.String r2 = r3.getAbsolutePath()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Exported "
            r3.<init>(r4)
            r3.append(r1)
            java.lang.String r1 = " accounts to "
            r3.append(r1)
            r3.append(r2)
            java.lang.String r1 = r3.toString()
        L59:
            r27 = r1
            goto L63
        L5c:
            java.lang.String r1 = "Export failed: "
            java.lang.String r1 = r1.concat(r2)
            goto L59
        L63:
            r25 = 0
            r26 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 524287(0x7ffff, float:7.34683E-40)
            q1.i r1 = q1.C0782i.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r5.l(r1)
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            q1.b r1 = (q1.C0775b) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
