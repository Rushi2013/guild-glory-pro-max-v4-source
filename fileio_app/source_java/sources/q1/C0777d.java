package q1;
/* renamed from: q1.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0777d extends x1.i implements kotlin.jvm.functions.Function2 {

    /* renamed from: h  reason: collision with root package name */
    public int f6366h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ java.util.ArrayList f6367i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ q1.C0779f f6368j;

    public C0777d(java.util.ArrayList r1, q1.C0779f r2, v1.d r3) {
            r0 = this;
            r0.f6367i = r1
            r0.f6368j = r2
            r1 = 2
            r0.<init>(r1, r3)
            return
    }

    @Override // x1.a
    public final v1.d b(java.lang.Object r3, v1.d r4) {
            r2 = this;
            q1.d r3 = new q1.d
            java.util.ArrayList r0 = r2.f6367i
            q1.f r1 = r2.f6368j
            r3.<init>(r0, r1, r4)
            return r3
    }

    @Override // x1.a
    public final java.lang.Object d(java.lang.Object r30) {
            r29 = this;
            r0 = r29
            w1.a r1 = w1.a.f7763d
            int r2 = r0.f6366h
            java.util.ArrayList r3 = r0.f6367i
            r4 = 1
            q1.f r5 = r0.f6368j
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
            q1.c r6 = new q1.c
            r7 = 0
            r6.<init>(r3, r5, r7)
            r0.f6366h = r4
            java.lang.Object r2 = M1.AbstractC0157x.w(r2, r6, r0)
            if (r2 != r1) goto L31
            return r1
        L31:
            r27 = r2
            java.lang.String r27 = (java.lang.String) r27
            if (r27 != 0) goto L9d
            int r1 = r3.size()
            r2 = 40
            int r1 = a.AbstractC0220a.u(r1, r4, r2)
            android.content.SharedPreferences r2 = r5.f6373e
            android.content.SharedPreferences$Editor r2 = r2.edit()
            java.lang.String r4 = "selected_count"
            android.content.SharedPreferences$Editor r2 = r2.putInt(r4, r1)
            r2.apply()
            q1.i r6 = r5.h()
            int r2 = r3.size()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "Imported "
            r3.<init>(r4)
            r3.append(r2)
            java.lang.String r2 = " accounts"
            r3.append(r2)
            java.lang.String r27 = r3.toString()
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
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r28 = 516095(0x7dfff, float:7.23203E-40)
            r20 = r1
            q1.i r1 = q1.C0782i.a(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19, r20, r21, r22, r23, r24, r25, r26, r27, r28)
            r5.l(r1)
            com.guild.glory.updated.dbs3.engine.TargetEngineBridge r1 = r5.f6372d
            r1.requestHonorRefresh()
            r5.k()
            goto Lcd
        L9d:
            q1.i r6 = r5.h()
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
            r5.k()
        Lcd:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r1, java.lang.Object r2) {
            r0 = this;
            M1.w r1 = (M1.InterfaceC0156w) r1
            v1.d r2 = (v1.d) r2
            v1.d r1 = r0.b(r1, r2)
            q1.d r1 = (q1.C0777d) r1
            r1.m r2 = r1.C0871m.f7018a
            java.lang.Object r1 = r1.d(r2)
            return r1
    }
}
