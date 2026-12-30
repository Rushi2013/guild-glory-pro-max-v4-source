package androidx.compose.ui.platform;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class AndroidCompositionLocals_androidKt {

    /* renamed from: a  reason: collision with root package name */
    public static final G.C0130z f3578a = null;

    /* renamed from: b  reason: collision with root package name */
    public static final G.T0 f3579b = null;

    /* renamed from: c  reason: collision with root package name */
    public static final G.T0 f3580c = null;

    /* renamed from: d  reason: collision with root package name */
    public static final G.T0 f3581d = null;

    /* renamed from: e  reason: collision with root package name */
    public static final G.T0 f3582e = null;

    /* renamed from: f  reason: collision with root package name */
    public static final G.T0 f3583f = null;

    static {
            r0.S r0 = r0.S.f6688f
            G.W r1 = G.W.f1429i
            G.z r2 = new G.z
            r2.<init>(r1, r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a = r2
            r0.S r0 = r0.S.f6689g
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b = r1
            r0.S r0 = r0.S.f6690h
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3580c = r1
            r0.S r0 = r0.S.f6691i
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3581d = r1
            r0.S r0 = r0.S.f6692j
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3582e = r1
            r0.S r0 = r0.S.f6693k
            G.T0 r1 = new G.T0
            r1.<init>(r0)
            androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f = r1
            return
    }

    public static final void a(r0.C0851w r26, O.o r27, G.C0113p r28, int r29) {
            r0 = r26
            r1 = r27
            r2 = r28
            r3 = r29
            r5 = 1
            r8 = 1396852028(0x5342453c, float:8.343852E11)
            r2.W(r8)
            r8 = r3 & 6
            if (r8 != 0) goto L1e
            boolean r8 = r2.h(r0)
            if (r8 == 0) goto L1b
            r8 = 4
            goto L1c
        L1b:
            r8 = 2
        L1c:
            r8 = r8 | r3
            goto L1f
        L1e:
            r8 = r3
        L1f:
            r9 = r3 & 48
            if (r9 != 0) goto L2f
            boolean r9 = r2.h(r1)
            if (r9 == 0) goto L2c
            r9 = 32
            goto L2e
        L2c:
            r9 = 16
        L2e:
            r8 = r8 | r9
        L2f:
            r8 = r8 & 19
            r9 = 18
            if (r8 != r9) goto L41
            boolean r8 = r28.B()
            if (r8 != 0) goto L3c
            goto L41
        L3c:
            r28.P()
            goto L24f
        L41:
            android.content.Context r8 = r26.getContext()
            java.lang.Object r9 = r28.K()
            G.W r10 = G.C0105l.f1474a
            if (r9 != r10) goto L63
            android.content.res.Configuration r9 = new android.content.res.Configuration
            android.content.res.Resources r11 = r8.getResources()
            android.content.res.Configuration r11 = r11.getConfiguration()
            r9.<init>(r11)
            G.W r11 = G.W.f1429i
            G.j0 r9 = G.C0089d.J(r9, r11)
            r2.e0(r9)
        L63:
            G.c0 r9 = (G.InterfaceC0088c0) r9
            java.lang.Object r11 = r28.K()
            if (r11 != r10) goto L73
            p.n0 r11 = new p.n0
            r11.<init>(r9, r5)
            r2.e0(r11)
        L73:
            kotlin.jvm.functions.Function1 r11 = (kotlin.jvm.functions.Function1) r11
            r0.setConfigurationChangeObserver(r11)
            java.lang.Object r11 = r28.K()
            if (r11 != r10) goto L86
            r0.d0 r11 = new r0.d0
            r11.<init>()
            r2.e0(r11)
        L86:
            r0.d0 r11 = (r0.C0815d0) r11
            r0.l r12 = r26.getViewTreeOwners()
            if (r12 == 0) goto L25f
            java.lang.Object r13 = r28.K()
            k1.g r14 = r12.f6816b
            if (r13 != r10) goto L134
            android.view.ViewParent r13 = r26.getParent()
            java.lang.String r15 = "null cannot be cast to non-null type android.view.View"
            D1.i.c(r13, r15)
            android.view.View r13 = (android.view.View) r13
            r15 = 2131034154(0x7f05002a, float:1.7678818E38)
            java.lang.Object r15 = r13.getTag(r15)
            boolean r5 = r15 instanceof java.lang.String
            r16 = 0
            if (r5 == 0) goto Lb1
            java.lang.String r15 = (java.lang.String) r15
            goto Lb3
        Lb1:
            r15 = r16
        Lb3:
            if (r15 != 0) goto Lbd
            int r5 = r13.getId()
            java.lang.String r15 = java.lang.String.valueOf(r5)
        Lbd:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            r5.<init>()
            java.lang.Class<P.k> r13 = P.k.class
            java.lang.String r13 = r13.getSimpleName()
            r5.append(r13)
            r13 = 58
            r5.append(r13)
            r5.append(r15)
            java.lang.String r5 = r5.toString()
            k1.e r13 = r14.getSavedStateRegistry()
            android.os.Bundle r15 = r13.a(r5)
            if (r15 == 0) goto L10f
            java.util.LinkedHashMap r7 = new java.util.LinkedHashMap
            r7.<init>()
            java.util.Set r16 = r15.keySet()
            java.lang.Iterable r16 = (java.lang.Iterable) r16
            java.util.Iterator r16 = r16.iterator()
        Lf0:
            boolean r17 = r16.hasNext()
            if (r17 == 0) goto L111
            java.lang.Object r17 = r16.next()
            r4 = r17
            java.lang.String r4 = (java.lang.String) r4
            java.util.ArrayList r6 = r15.getParcelableArrayList(r4)
            r19 = r15
            java.lang.String r15 = "null cannot be cast to non-null type java.util.ArrayList<kotlin.Any?>{ kotlin.collections.TypeAliasesKt.ArrayList<kotlin.Any?> }"
            D1.i.c(r6, r15)
            r7.put(r4, r6)
            r15 = r19
            goto Lf0
        L10f:
            r7 = r16
        L111:
            r0.n r4 = r0.C0834n.f6858j
            G.T0 r6 = P.m.f2464a
            P.l r6 = new P.l
            r6.<init>(r7, r4)
            androidx.lifecycle.F r4 = new androidx.lifecycle.F     // Catch: java.lang.IllegalArgumentException -> L125
            r7 = 2
            r4.<init>(r7, r6)     // Catch: java.lang.IllegalArgumentException -> L125
            r13.c(r5, r4)     // Catch: java.lang.IllegalArgumentException -> L125
            r4 = 1
            goto L126
        L125:
            r4 = 0
        L126:
            r0.p0 r7 = new r0.p0
            r0.q0 r15 = new r0.q0
            r15.<init>(r4, r13, r5)
            r7.<init>(r6, r15)
            r2.e0(r7)
            r13 = r7
        L134:
            r0.p0 r13 = (r0.C0839p0) r13
            r1.m r4 = r1.C0871m.f7018a
            boolean r5 = r2.h(r13)
            java.lang.Object r6 = r28.K()
            if (r5 != 0) goto L144
            if (r6 != r10) goto L14e
        L144:
            A.h0 r6 = new A.h0
            r5 = 27
            r6.<init>(r5, r13)
            r2.e0(r6)
        L14e:
            kotlin.jvm.functions.Function1 r6 = (kotlin.jvm.functions.Function1) r6
            G.C0089d.d(r4, r6, r2)
            java.lang.Object r4 = r9.getValue()
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            java.lang.Object r5 = r28.K()
            if (r5 != r10) goto L167
            v0.a r5 = new v0.a
            r5.<init>()
            r2.e0(r5)
        L167:
            v0.a r5 = (v0.C0928a) r5
            java.lang.Object r6 = r28.K()
            if (r6 != r10) goto L17c
            android.content.res.Configuration r6 = new android.content.res.Configuration
            r6.<init>()
            if (r4 == 0) goto L179
            r6.setTo(r4)
        L179:
            r2.e0(r6)
        L17c:
            android.content.res.Configuration r6 = (android.content.res.Configuration) r6
            java.lang.Object r4 = r28.K()
            if (r4 != r10) goto L18c
            r0.T r4 = new r0.T
            r4.<init>(r6, r5)
            r2.e0(r4)
        L18c:
            r0.T r4 = (r0.T) r4
            boolean r6 = r2.h(r8)
            java.lang.Object r7 = r28.K()
            if (r6 != 0) goto L19a
            if (r7 != r10) goto L1a4
        L19a:
            A.y r7 = new A.y
            r6 = 26
            r7.<init>(r8, r6, r4)
            r2.e0(r7)
        L1a4:
            kotlin.jvm.functions.Function1 r7 = (kotlin.jvm.functions.Function1) r7
            G.C0089d.d(r5, r7, r2)
            java.lang.Object r4 = r28.K()
            if (r4 != r10) goto L1b7
            v0.b r4 = new v0.b
            r4.<init>()
            r2.e0(r4)
        L1b7:
            v0.b r4 = (v0.C0929b) r4
            java.lang.Object r6 = r28.K()
            if (r6 != r10) goto L1c7
            r0.U r6 = new r0.U
            r6.<init>(r4)
            r2.e0(r6)
        L1c7:
            r0.U r6 = (r0.U) r6
            boolean r7 = r2.h(r8)
            java.lang.Object r15 = r28.K()
            if (r7 != 0) goto L1d5
            if (r15 != r10) goto L1df
        L1d5:
            A.y r15 = new A.y
            r7 = 27
            r15.<init>(r8, r7, r6)
            r2.e0(r15)
        L1df:
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            G.C0089d.d(r4, r15, r2)
            G.z r6 = r0.AbstractC0833m0.f6845t
            java.lang.Object r7 = r2.k(r6)
            java.lang.Boolean r7 = (java.lang.Boolean) r7
            boolean r7 = r7.booleanValue()
            boolean r10 = r26.getScrollCaptureInProgress$ui_release()
            r7 = r7 | r10
            java.lang.Object r9 = r9.getValue()
            android.content.res.Configuration r9 = (android.content.res.Configuration) r9
            G.z r10 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3578a
            G.q0 r17 = r10.a(r9)
            G.T0 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3579b
            G.q0 r18 = r9.a(r8)
            G.p0 r8 = f1.b.f4166a
            androidx.lifecycle.u r9 = r12.f6815a
            G.q0 r19 = r8.a(r9)
            G.T0 r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3582e
            G.q0 r20 = r8.a(r14)
            G.T0 r8 = P.m.f2464a
            G.q0 r21 = r8.a(r13)
            android.view.View r8 = r26.getView()
            G.T0 r9 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3583f
            G.q0 r22 = r9.a(r8)
            G.T0 r8 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3580c
            G.q0 r23 = r8.a(r5)
            G.T0 r5 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.f3581d
            G.q0 r24 = r5.a(r4)
            java.lang.Boolean r4 = java.lang.Boolean.valueOf(r7)
            G.q0 r25 = r6.a(r4)
            G.q0[] r4 = new G.C0116q0[]{r17, r18, r19, r20, r21, r22, r23, r24, r25}
            D.W r5 = new D.W
            r6 = 4
            r5.<init>(r0, r11, r1, r6)
            r6 = 1471621628(0x57b729fc, float:4.027819E14)
            O.o r5 = O.t.b(r6, r5, r2)
            r6 = 56
            G.C0089d.b(r4, r5, r2, r6)
        L24f:
            G.s0 r2 = r28.t()
            if (r2 == 0) goto L25e
            D.A0 r4 = new D.A0
            r5 = 8
            r4.<init>(r3, r5, r0, r1)
            r2.f1552d = r4
        L25e:
            return
        L25f:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Called when the ViewTreeOwnersAvailability is not yet in Available state"
            r0.<init>(r1)
            throw r0
    }

    public static final void b(java.lang.String r3) {
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "CompositionLocal "
            r1.<init>(r2)
            r1.append(r3)
            java.lang.String r3 = " not present"
            r1.append(r3)
            java.lang.String r3 = r1.toString()
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public static final G.AbstractC0114p0 getLocalLifecycleOwner() {
            G.p0 r0 = f1.b.f4166a
            return r0
    }
}
