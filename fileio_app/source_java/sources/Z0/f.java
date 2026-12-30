package Z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class f extends android.view.accessibility.AccessibilityNodeProvider {

    /* renamed from: a  reason: collision with root package name */
    public final y.s f3313a;

    public f(y.s r1) {
            r0 = this;
            r0.<init>()
            r0.f3313a = r1
            return
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final android.view.accessibility.AccessibilityNodeInfo createAccessibilityNodeInfo(int r2) {
            r1 = this;
            y.s r0 = r1.f3313a
            Z0.e r2 = r0.r(r2)
            if (r2 != 0) goto La
            r2 = 0
            return r2
        La:
            android.view.accessibility.AccessibilityNodeInfo r2 = r2.f3310a
            return r2
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final java.util.List findAccessibilityNodeInfosByText(java.lang.String r1, int r2) {
            r0 = this;
            y.s r1 = r0.f3313a
            r1.getClass()
            r1 = 0
            return r1
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final android.view.accessibility.AccessibilityNodeInfo findFocus(int r2) {
            r1 = this;
            y.s r2 = r1.f3313a
            java.lang.Object r0 = r2.f7950f
            r0.I r0 = (r0.I) r0
            int r0 = r0.f6625n
            Z0.e r2 = r2.r(r0)
            if (r2 != 0) goto L10
            r2 = 0
            return r2
        L10:
            android.view.accessibility.AccessibilityNodeInfo r2 = r2.f3310a
            return r2
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final boolean performAction(int r19, int r20, android.os.Bundle r21) {
            r18 = this;
            r0 = r19
            r1 = r20
            r2 = r18
            r3 = r21
            y.s r4 = r2.f3313a
            java.lang.Object r4 = r4.f7950f
            r0.I r4 = (r0.I) r4
            j.r r5 = r4.l()
            java.lang.Object r5 = r5.e(r0)
            r0.R0 r5 = (r0.R0) r5
            r6 = 0
            if (r5 == 0) goto L1f
            x0.m r5 = r5.f6679a
            if (r5 != 0) goto L22
        L1f:
            r9 = r6
            goto L7ba
        L22:
            r7 = 65536(0x10000, float:9.1835E-41)
            r15 = 1
            r9 = 0
            r10 = 64
            r11 = -2147483648(0xffffffff80000000, float:-0.0)
            r0.w r12 = r4.f6615d
            if (r1 == r10) goto L7d0
            r10 = 128(0x80, float:1.8E-43)
            if (r1 == r10) goto L7bc
            x0.i r7 = r5.f7834d
            r11 = 2
            r13 = 512(0x200, float:7.17E-43)
            r14 = 256(0x100, float:3.59E-43)
            int r10 = r5.f7837g
            java.util.LinkedHashMap r8 = r7.f7825d
            if (r1 == r14) goto L642
            if (r1 == r13) goto L642
            r7 = 16384(0x4000, float:2.2959E-41)
            if (r1 == r7) goto L621
            r7 = 131072(0x20000, float:1.83671E-40)
            if (r1 == r7) goto L5f4
            boolean r7 = r0.Q.a(r5)
            if (r7 != 0) goto L51
            goto L7f9
        L51:
            if (r1 == r15) goto L5d3
            if (r1 == r11) goto L5b1
            r7 = 0
            switch(r1) {
                case 16: goto L582;
                case 32: goto L561;
                case 4096: goto L35a;
                case 8192: goto L35a;
                case 32768: goto L33a;
                case 65536: goto L31a;
                case 262144: goto L2fa;
                case 524288: goto L2da;
                case 1048576: goto L2ba;
                case 2097152: goto L287;
                case 16908342: goto L16c;
                case 16908349: goto L138;
                case 16908372: goto L118;
                default: goto L59;
            }
        L59:
            switch(r1) {
                case 16908344: goto L35a;
                case 16908345: goto L35a;
                case 16908346: goto L35a;
                case 16908347: goto L35a;
                default: goto L5c;
            }
        L5c:
            switch(r1) {
                case 16908358: goto Lf8;
                case 16908359: goto Ld8;
                case 16908360: goto Lb8;
                case 16908361: goto L98;
                default: goto L5f;
            }
        L5f:
            j.I r3 = r4.f6630s
            java.lang.Object r0 = r3.b(r0)
            j.I r0 = (j.I) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.b(r1)
            java.lang.CharSequence r0 = (java.lang.CharSequence) r0
            if (r0 != 0) goto L73
            goto L7f9
        L73:
            x0.s r0 = x0.h.f7820v
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L7c
            goto L7d
        L7c:
            r9 = r0
        L7d:
            java.util.List r9 = (java.util.List) r9
            if (r9 != 0) goto L83
            goto L7f9
        L83:
            int r0 = r9.size()
            if (r0 > 0) goto L8b
            goto L7f9
        L8b:
            java.lang.Object r0 = r9.get(r6)
            r0.getClass()
            java.lang.ClassCastException r0 = new java.lang.ClassCastException
            r0.<init>()
            throw r0
        L98:
            x0.s r0 = x0.h.f7824z
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto La1
            goto La2
        La1:
            r9 = r0
        La2:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        Lb8:
            x0.s r0 = x0.h.f7822x
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto Lc1
            goto Lc2
        Lc1:
            r9 = r0
        Lc2:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        Ld8:
            x0.s r0 = x0.h.f7823y
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto Le1
            goto Le2
        Le1:
            r9 = r0
        Le2:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        Lf8:
            x0.s r0 = x0.h.f7821w
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L101
            goto L102
        L101:
            r9 = r0
        L102:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L118:
            x0.s r0 = x0.h.f7812n
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L121
            goto L122
        L121:
            r9 = r0
        L122:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L138:
            if (r3 == 0) goto L7f9
            java.lang.String r0 = "android.view.accessibility.action.ARGUMENT_PROGRESS_VALUE"
            boolean r1 = r3.containsKey(r0)
            if (r1 != 0) goto L144
            goto L7f9
        L144:
            x0.s r1 = x0.h.f7805g
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L14d
            goto L14e
        L14d:
            r9 = r1
        L14e:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r1 = r9.f7786b
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L7f9
            float r0 = r3.getFloat(r0)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r1.invoke(r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L16c:
            x0.m r0 = r5.j()
            if (r0 == 0) goto L182
            x0.i r1 = r0.f7834d
            x0.s r3 = x0.h.f7802d
            java.util.LinkedHashMap r1 = r1.f7825d
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L17f
            r1 = r9
        L17f:
            x0.a r1 = (x0.C0972a) r1
            goto L183
        L182:
            r1 = r9
        L183:
            if (r0 == 0) goto L19e
            if (r1 == 0) goto L188
            goto L19e
        L188:
            x0.m r0 = r0.j()
            if (r0 == 0) goto L182
            x0.i r1 = r0.f7834d
            x0.s r3 = x0.h.f7802d
            java.util.LinkedHashMap r1 = r1.f7825d
            java.lang.Object r1 = r1.get(r3)
            if (r1 != 0) goto L19b
            r1 = r9
        L19b:
            x0.a r1 = (x0.C0972a) r1
            goto L183
        L19e:
            if (r0 != 0) goto L1a2
            goto L7f9
        L1a2:
            q0.D r3 = r0.f7833c
            G.t r4 = r3.f6120y
            java.lang.Object r4 = r4.f1558c
            q0.t r4 = (q0.C0767t) r4
            Y.e r4 = o0.AbstractC0542S.d(r4)
            G.t r3 = r3.f6120y
            java.lang.Object r3 = r3.f1558c
            q0.t r3 = (q0.C0767t) r3
            o0.p r3 = r3.x()
            r10 = 0
            if (r3 == 0) goto L1c3
            q0.Z r3 = (q0.Z) r3
            long r12 = r3.M(r10)
            goto L1c4
        L1c3:
            r12 = r10
        L1c4:
            Y.e r3 = r4.h(r12)
            q0.Z r4 = r5.c()
            if (r4 == 0) goto L1df
            S.p r8 = r4.I0()
            boolean r8 = r8.f2873p
            if (r8 == 0) goto L1d7
            goto L1d8
        L1d7:
            r4 = r9
        L1d8:
            if (r4 == 0) goto L1df
            long r12 = r4.M(r10)
            goto L1e0
        L1df:
            r12 = r10
        L1e0:
            q0.Z r4 = r5.c()
            if (r4 == 0) goto L1e8
            long r10 = r4.f5241f
        L1e8:
            long r10 = i0.c.I(r10)
            Y.e r4 = Y.f.d(r12, r10)
            x0.s r8 = x0.p.f7873o
            x0.i r0 = r0.f7834d
            java.util.LinkedHashMap r0 = r0.f7825d
            java.lang.Object r8 = r0.get(r8)
            if (r8 != 0) goto L1fd
            r8 = r9
        L1fd:
            x0.g r8 = (x0.g) r8
            x0.s r10 = x0.p.f7874p
            java.lang.Object r0 = r0.get(r10)
            if (r0 != 0) goto L208
            goto L209
        L208:
            r9 = r0
        L209:
            x0.g r9 = (x0.g) r9
            float r0 = r4.f3097a
            float r10 = r3.f3097a
            float r0 = r0 - r10
            float r10 = r4.f3099c
            float r11 = r3.f3099c
            float r10 = r10 - r11
            float r11 = java.lang.Math.signum(r0)
            float r12 = java.lang.Math.signum(r10)
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 != 0) goto L230
            float r11 = java.lang.Math.abs(r0)
            float r12 = java.lang.Math.abs(r10)
            int r11 = (r11 > r12 ? 1 : (r11 == r12 ? 0 : -1))
            if (r11 >= 0) goto L22e
            goto L231
        L22e:
            r0 = r10
            goto L231
        L230:
            r0 = r7
        L231:
            if (r8 == 0) goto L238
            boolean r8 = r8.f7797c
            if (r8 != r15) goto L238
            float r0 = -r0
        L238:
            boolean r5 = r0.Q.b(r5)
            if (r5 == 0) goto L23f
            float r0 = -r0
        L23f:
            float r5 = r4.f3098b
            float r8 = r3.f3098b
            float r5 = r5 - r8
            float r4 = r4.f3100d
            float r3 = r3.f3100d
            float r4 = r4 - r3
            float r3 = java.lang.Math.signum(r5)
            float r8 = java.lang.Math.signum(r4)
            int r3 = (r3 > r8 ? 1 : (r3 == r8 ? 0 : -1))
            if (r3 != 0) goto L264
            float r3 = java.lang.Math.abs(r5)
            float r7 = java.lang.Math.abs(r4)
            int r3 = (r3 > r7 ? 1 : (r3 == r7 ? 0 : -1))
            if (r3 >= 0) goto L263
            r7 = r5
            goto L264
        L263:
            r7 = r4
        L264:
            if (r9 == 0) goto L26b
            boolean r3 = r9.f7797c
            if (r3 != r15) goto L26b
            float r7 = -r7
        L26b:
            if (r1 == 0) goto L7f9
            r1.c r1 = r1.f7786b
            kotlin.jvm.functions.Function2 r1 = (kotlin.jvm.functions.Function2) r1
            if (r1 == 0) goto L7f9
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Float r3 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r1.invoke(r0, r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L287:
            if (r3 == 0) goto L290
            java.lang.String r0 = "ACTION_ARGUMENT_SET_TEXT_CHARSEQUENCE"
            java.lang.String r0 = r3.getString(r0)
            goto L291
        L290:
            r0 = r9
        L291:
            x0.s r1 = x0.h.f7807i
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L29a
            r1 = r9
        L29a:
            x0.a r1 = (x0.C0972a) r1
            if (r1 == 0) goto L7f9
            r1.c r1 = r1.f7786b
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            if (r1 == 0) goto L7f9
            z0.f r3 = new z0.f
            if (r0 != 0) goto L2aa
            java.lang.String r0 = ""
        L2aa:
            r4 = 6
            r3.<init>(r0, r9, r4)
            java.lang.Object r0 = r1.invoke(r3)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L2ba:
            x0.s r0 = x0.h.f7818t
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L2c3
            goto L2c4
        L2c3:
            r9 = r0
        L2c4:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L2da:
            x0.s r0 = x0.h.f7817s
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L2e3
            goto L2e4
        L2e3:
            r9 = r0
        L2e4:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L2fa:
            x0.s r0 = x0.h.f7816r
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L303
            goto L304
        L303:
            r9 = r0
        L304:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L31a:
            x0.s r0 = x0.h.f7814p
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L323
            goto L324
        L323:
            r9 = r0
        L324:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L33a:
            x0.s r0 = x0.h.f7815q
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L343
            goto L344
        L343:
            r9 = r0
        L344:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L7f9
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L7f9
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L35a:
            r0 = 4096(0x1000, float:5.74E-42)
            if (r1 != r0) goto L360
            r0 = r15
            goto L361
        L360:
            r0 = r6
        L361:
            r3 = 8192(0x2000, float:1.148E-41)
            if (r1 != r3) goto L367
            r3 = r15
            goto L368
        L367:
            r3 = r6
        L368:
            r4 = 16908345(0x1020039, float:2.387739E-38)
            if (r1 != r4) goto L36f
            r4 = r15
            goto L370
        L36f:
            r4 = r6
        L370:
            r10 = 16908347(0x102003b, float:2.3877394E-38)
            if (r1 != r10) goto L377
            r10 = r15
            goto L378
        L377:
            r10 = r6
        L378:
            r11 = 16908344(0x1020038, float:2.3877386E-38)
            if (r1 != r11) goto L37f
            r11 = r15
            goto L380
        L37f:
            r11 = r6
        L380:
            r12 = 16908346(0x102003a, float:2.3877392E-38)
            if (r1 != r12) goto L387
            r1 = r15
            goto L388
        L387:
            r1 = r6
        L388:
            if (r4 != 0) goto L393
            if (r10 != 0) goto L393
            if (r0 != 0) goto L393
            if (r3 == 0) goto L391
            goto L393
        L391:
            r12 = r6
            goto L394
        L393:
            r12 = r15
        L394:
            if (r11 != 0) goto L39f
            if (r1 != 0) goto L39f
            if (r0 != 0) goto L39f
            if (r3 == 0) goto L39d
            goto L39f
        L39d:
            r1 = r6
            goto L3a0
        L39f:
            r1 = r15
        L3a0:
            if (r0 != 0) goto L3a4
            if (r3 == 0) goto L3f6
        L3a4:
            x0.s r0 = x0.p.f7861c
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L3ad
            r0 = r9
        L3ad:
            x0.e r0 = (x0.e) r0
            x0.s r13 = x0.h.f7805g
            java.lang.Object r13 = r8.get(r13)
            if (r13 != 0) goto L3b8
            r13 = r9
        L3b8:
            x0.a r13 = (x0.C0972a) r13
            if (r0 == 0) goto L3f6
            if (r13 == 0) goto L3f6
            I1.a r1 = r0.f7792a
            float r4 = r1.f1769b
            float r1 = r1.f1768a
            int r5 = (r4 > r1 ? 1 : (r4 == r1 ? 0 : -1))
            if (r5 >= 0) goto L3ca
            r5 = r1
            goto L3cb
        L3ca:
            r5 = r4
        L3cb:
            float r1 = a.AbstractC0220a.r(r1, r4)
            int r0 = r0.f7793b
            if (r0 <= 0) goto L3d8
            float r5 = r5 - r1
            int r0 = r0 + r15
        L3d5:
            float r0 = (float) r0
            float r5 = r5 / r0
            goto L3dc
        L3d8:
            float r5 = r5 - r1
            r0 = 20
            goto L3d5
        L3dc:
            if (r3 == 0) goto L3df
            float r5 = -r5
        L3df:
            r1.c r0 = r13.f7786b
            kotlin.jvm.functions.Function1 r0 = (kotlin.jvm.functions.Function1) r0
            if (r0 == 0) goto L7f9
            float r7 = r7 + r5
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r0.invoke(r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L3f6:
            q0.D r0 = r5.f7833c
            G.t r0 = r0.f6120y
            java.lang.Object r0 = r0.f1558c
            q0.t r0 = (q0.C0767t) r0
            Y.e r0 = o0.AbstractC0542S.d(r0)
            float r13 = r0.c()
            float r0 = r0.b()
            long r13 = Y.d.E(r13, r0)
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            x0.s r15 = x0.h.f7798A
            java.lang.Object r15 = r8.get(r15)
            if (r15 != 0) goto L41c
            r15 = r9
        L41c:
            x0.a r15 = (x0.C0972a) r15
            if (r15 == 0) goto L439
            r1.c r15 = r15.f7786b
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            if (r15 == 0) goto L439
            java.lang.Object r15 = r15.invoke(r0)
            java.lang.Boolean r15 = (java.lang.Boolean) r15
            boolean r15 = r15.booleanValue()
            if (r15 == 0) goto L439
            java.lang.Object r0 = r0.get(r6)
            java.lang.Float r0 = (java.lang.Float) r0
            goto L43a
        L439:
            r0 = r9
        L43a:
            x0.s r15 = x0.h.f7802d
            java.lang.Object r15 = r8.get(r15)
            if (r15 != 0) goto L443
            r15 = r9
        L443:
            x0.a r15 = (x0.C0972a) r15
            if (r15 != 0) goto L449
            goto L7f9
        L449:
            x0.s r6 = x0.p.f7873o
            java.lang.Object r6 = r8.get(r6)
            if (r6 != 0) goto L452
            r6 = r9
        L452:
            x0.g r6 = (x0.g) r6
            r1.c r15 = r15.f7786b
            if (r6 == 0) goto L4da
            if (r12 == 0) goto L4da
            if (r0 == 0) goto L461
            float r12 = r0.floatValue()
            goto L465
        L461:
            float r12 = Y.i.d(r13)
        L465:
            if (r4 != 0) goto L469
            if (r3 == 0) goto L46a
        L469:
            float r12 = -r12
        L46a:
            boolean r9 = r6.f7797c
            if (r9 == 0) goto L46f
            float r12 = -r12
        L46f:
            boolean r5 = r0.Q.b(r5)
            if (r5 == 0) goto L47a
            if (r4 != 0) goto L479
            if (r10 == 0) goto L47a
        L479:
            float r12 = -r12
        L47a:
            boolean r4 = r0.I.t(r6, r12)
            if (r4 == 0) goto L4da
            x0.s r0 = x0.h.f7822x
            boolean r1 = r8.containsKey(r0)
            if (r1 != 0) goto L4a9
            x0.s r1 = x0.h.f7824z
            boolean r1 = r8.containsKey(r1)
            if (r1 == 0) goto L491
            goto L4a9
        L491:
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            if (r15 == 0) goto L55e
            java.lang.Float r0 = java.lang.Float.valueOf(r12)
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Object r0 = r15.invoke(r0, r1)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L4a9:
            int r1 = (r12 > r7 ? 1 : (r12 == r7 ? 0 : -1))
            if (r1 <= 0) goto L4bb
            x0.s r0 = x0.h.f7824z
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L4b7
            r9 = 0
            goto L4b8
        L4b7:
            r9 = r0
        L4b8:
            x0.a r9 = (x0.C0972a) r9
            goto L4c6
        L4bb:
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L4c3
            r9 = 0
            goto L4c4
        L4c3:
            r9 = r0
        L4c4:
            x0.a r9 = (x0.C0972a) r9
        L4c6:
            if (r9 == 0) goto L55e
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L55e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L4da:
            x0.s r4 = x0.p.f7874p
            java.lang.Object r4 = r8.get(r4)
            if (r4 != 0) goto L4e3
            r4 = 0
        L4e3:
            x0.g r4 = (x0.g) r4
            if (r4 == 0) goto L55e
            if (r1 == 0) goto L55e
            if (r0 == 0) goto L4f0
            float r0 = r0.floatValue()
            goto L4f4
        L4f0:
            float r0 = Y.i.b(r13)
        L4f4:
            if (r11 != 0) goto L4f8
            if (r3 == 0) goto L4f9
        L4f8:
            float r0 = -r0
        L4f9:
            boolean r1 = r4.f7797c
            if (r1 == 0) goto L4fe
            float r0 = -r0
        L4fe:
            boolean r1 = r0.I.t(r4, r0)
            if (r1 == 0) goto L55e
            x0.s r1 = x0.h.f7821w
            boolean r3 = r8.containsKey(r1)
            if (r3 != 0) goto L52d
            x0.s r3 = x0.h.f7823y
            boolean r3 = r8.containsKey(r3)
            if (r3 == 0) goto L515
            goto L52d
        L515:
            kotlin.jvm.functions.Function2 r15 = (kotlin.jvm.functions.Function2) r15
            if (r15 == 0) goto L55e
            java.lang.Float r1 = java.lang.Float.valueOf(r7)
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            java.lang.Object r0 = r15.invoke(r1, r0)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L52d:
            int r0 = (r0 > r7 ? 1 : (r0 == r7 ? 0 : -1))
            if (r0 <= 0) goto L53f
            x0.s r0 = x0.h.f7823y
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L53b
            r9 = 0
            goto L53c
        L53b:
            r9 = r0
        L53c:
            x0.a r9 = (x0.C0972a) r9
            goto L54a
        L53f:
            java.lang.Object r0 = r8.get(r1)
            if (r0 != 0) goto L547
            r9 = 0
            goto L548
        L547:
            r9 = r0
        L548:
            x0.a r9 = (x0.C0972a) r9
        L54a:
            if (r9 == 0) goto L55e
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L55e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L55e:
            r6 = 0
            goto L7f9
        L561:
            x0.s r0 = x0.h.f7801c
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L56b
            r9 = 0
            goto L56c
        L56b:
            r9 = r0
        L56c:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L55e
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L55e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L582:
            x0.s r1 = x0.h.f7800b
            java.lang.Object r1 = r8.get(r1)
            if (r1 != 0) goto L58b
            r1 = 0
        L58b:
            x0.a r1 = (x0.C0972a) r1
            if (r1 == 0) goto L5a1
            r1.c r1 = r1.f7786b
            kotlin.jvm.functions.Function0 r1 = (kotlin.jvm.functions.Function0) r1
            if (r1 == 0) goto L5a1
            java.lang.Object r1 = r1.invoke()
            java.lang.Boolean r1 = (java.lang.Boolean) r1
            r17 = r1
            r1 = 12
            r3 = 0
            goto L5a6
        L5a1:
            r1 = 12
            r3 = 0
            r17 = 0
        L5a6:
            r0.I.A(r4, r0, r15, r3, r1)
            if (r17 == 0) goto L55e
            boolean r6 = r17.booleanValue()
            goto L7f9
        L5b1:
            x0.s r0 = x0.p.f7869k
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L5bb
            r9 = 0
            goto L5bc
        L5bb:
            r9 = r0
        L5bc:
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            boolean r0 = D1.i.a(r9, r0)
            if (r0 == 0) goto L55e
            X.h r0 = r12.getFocusOwner()
            androidx.compose.ui.focus.b r0 = (androidx.compose.ui.focus.b) r0
            r1 = 0
            r3 = 8
            r0.a(r3, r1, r15)
        L5d0:
            r6 = r15
            goto L7f9
        L5d3:
            x0.s r0 = x0.h.f7819u
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L5dd
            r9 = 0
            goto L5de
        L5dd:
            r9 = r0
        L5de:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L55e
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L55e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L5f4:
            if (r3 == 0) goto L600
            java.lang.String r0 = "ACTION_ARGUMENT_SELECTION_START_INT"
            r1 = -1
            int r16 = r3.getInt(r0, r1)
            r0 = r16
            goto L602
        L600:
            r1 = -1
            r0 = r1
        L602:
            if (r3 == 0) goto L60c
            java.lang.String r6 = "ACTION_ARGUMENT_SELECTION_END_INT"
            int r1 = r3.getInt(r6, r1)
        L60a:
            r3 = 0
            goto L60e
        L60c:
            r1 = -1
            goto L60a
        L60e:
            boolean r0 = r4.G(r5, r0, r1, r3)
            if (r0 == 0) goto L61e
            int r1 = r4.w(r10)
            r5 = 12
            r6 = 0
            r0.I.A(r4, r1, r3, r6, r5)
        L61e:
            r6 = r0
            goto L7f9
        L621:
            x0.s r0 = x0.h.f7813o
            java.lang.Object r0 = r8.get(r0)
            if (r0 != 0) goto L62b
            r9 = 0
            goto L62c
        L62b:
            r9 = r0
        L62c:
            x0.a r9 = (x0.C0972a) r9
            if (r9 == 0) goto L55e
            r1.c r0 = r9.f7786b
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            if (r0 == 0) goto L55e
            java.lang.Object r0 = r0.invoke()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r6 = r0.booleanValue()
            goto L7f9
        L642:
            if (r3 == 0) goto L7b9
            java.lang.String r0 = "ACTION_ARGUMENT_MOVEMENT_GRANULARITY_INT"
            int r0 = r3.getInt(r0)
            java.lang.String r6 = "ACTION_ARGUMENT_EXTEND_SELECTION_BOOLEAN"
            boolean r3 = r3.getBoolean(r6)
            if (r1 != r14) goto L654
            r1 = r15
            goto L655
        L654:
            r1 = 0
        L655:
            java.lang.Integer r6 = r4.f6633v
            if (r6 != 0) goto L65b
        L659:
            r6 = -1
            goto L662
        L65b:
            int r6 = r6.intValue()
            if (r10 == r6) goto L66a
            goto L659
        L662:
            r4.f6632u = r6
            java.lang.Integer r6 = java.lang.Integer.valueOf(r10)
            r4.f6633v = r6
        L66a:
            java.lang.String r6 = r0.I.p(r5)
            if (r6 == 0) goto L7b9
            int r9 = r6.length()
            if (r9 != 0) goto L678
            goto L7b9
        L678:
            java.lang.String r9 = r0.I.p(r5)
            if (r9 == 0) goto L694
            int r10 = r9.length()
            if (r10 != 0) goto L685
            goto L694
        L685:
            if (r0 == r15) goto L723
            if (r0 == r11) goto L6f8
            r10 = 4
            if (r0 == r10) goto L6ae
            r11 = 8
            if (r0 == r11) goto L697
            r11 = 16
            if (r0 == r11) goto L6ae
        L694:
            r9 = 0
            goto L74f
        L697:
            r0.e r7 = r0.C0816e.f6786c
            if (r7 != 0) goto L6a2
            r0.e r7 = new r0.e
            r7.<init>()
            r0.C0816e.f6786c = r7
        L6a2:
            r0.e r7 = r0.C0816e.f6786c
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.ParagraphTextSegmentIterator"
            D1.i.c(r7, r10)
            r7.f6758a = r9
        L6ab:
            r9 = r7
            goto L74f
        L6ae:
            x0.s r11 = x0.h.f7799a
            boolean r11 = r8.containsKey(r11)
            if (r11 != 0) goto L6b7
            goto L694
        L6b7:
            z0.D r7 = r0.Q.g(r7)
            if (r7 != 0) goto L6be
            goto L694
        L6be:
            if (r0 != r10) goto L6da
            r0.c r10 = r0.C0812c.f6775g
            if (r10 != 0) goto L6cc
            r0.c r10 = new r0.c
            r11 = 2
            r10.<init>(r11)
            r0.C0812c.f6775g = r10
        L6cc:
            r0.c r10 = r0.C0812c.f6775g
            java.lang.String r11 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.LineTextSegmentIterator"
            D1.i.c(r10, r11)
            r10.f6758a = r9
            r10.f6777d = r7
        L6d7:
            r9 = r10
            goto L74f
        L6da:
            r0.d r10 = r0.C0814d.f6781e
            if (r10 != 0) goto L6ea
            r0.d r10 = new r0.d
            r10.<init>()
            android.graphics.Rect r11 = new android.graphics.Rect
            r11.<init>()
            r0.C0814d.f6781e = r10
        L6ea:
            r0.d r10 = r0.C0814d.f6781e
            java.lang.String r11 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.PageTextSegmentIterator"
            D1.i.c(r10, r11)
            r10.f6758a = r9
            r10.f6782c = r7
            r10.f6783d = r5
            goto L6d7
        L6f8:
            android.content.Context r7 = r12.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            r0.c r10 = r0.C0812c.f6774f
            if (r10 != 0) goto L718
            r0.c r10 = new r0.c
            r11 = 1
            r10.<init>(r11)
            java.text.BreakIterator r7 = java.text.BreakIterator.getWordInstance(r7)
            r10.f6777d = r7
            r0.C0812c.f6774f = r10
        L718:
            r0.c r7 = r0.C0812c.f6774f
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.WordTextSegmentIterator"
            D1.i.c(r7, r10)
            r7.f(r9)
            goto L6ab
        L723:
            android.content.Context r7 = r12.getContext()
            android.content.res.Resources r7 = r7.getResources()
            android.content.res.Configuration r7 = r7.getConfiguration()
            java.util.Locale r7 = r7.locale
            r0.c r10 = r0.C0812c.f6773e
            if (r10 != 0) goto L743
            r0.c r10 = new r0.c
            r11 = 0
            r10.<init>(r11)
            java.text.BreakIterator r7 = java.text.BreakIterator.getCharacterInstance(r7)
            r10.f6777d = r7
            r0.C0812c.f6773e = r10
        L743:
            r0.c r7 = r0.C0812c.f6773e
            java.lang.String r10 = "null cannot be cast to non-null type androidx.compose.ui.platform.AccessibilityIterators.CharacterTextSegmentIterator"
            D1.i.c(r7, r10)
            r7.f(r9)
            goto L6ab
        L74f:
            if (r9 != 0) goto L753
            goto L55e
        L753:
            int r7 = r4.j(r5)
            r10 = -1
            if (r7 != r10) goto L763
            if (r1 == 0) goto L75e
            r6 = 0
            goto L762
        L75e:
            int r6 = r6.length()
        L762:
            r7 = r6
        L763:
            if (r1 == 0) goto L76a
            int[] r6 = r9.a(r7)
            goto L76e
        L76a:
            int[] r6 = r9.d(r7)
        L76e:
            if (r6 != 0) goto L772
            goto L55e
        L772:
            r9 = 0
            r11 = r6[r9]
            r12 = r6[r15]
            if (r3 == 0) goto L79b
            x0.s r3 = x0.p.f7859a
            boolean r3 = r8.containsKey(r3)
            if (r3 != 0) goto L79b
            x0.s r3 = x0.p.f7882x
            boolean r3 = r8.containsKey(r3)
            if (r3 == 0) goto L79b
            int r3 = r4.k(r5)
            r6 = -1
            if (r3 != r6) goto L795
            if (r1 == 0) goto L794
            r3 = r11
            goto L795
        L794:
            r3 = r12
        L795:
            if (r1 == 0) goto L799
            r6 = r12
            goto L7a1
        L799:
            r6 = r11
            goto L7a1
        L79b:
            if (r1 == 0) goto L79f
            r3 = r12
            goto L7a0
        L79f:
            r3 = r11
        L7a0:
            r6 = r3
        L7a1:
            if (r1 == 0) goto L7a5
            r9 = r14
            goto L7a6
        L7a5:
            r9 = r13
        L7a6:
            r0.D r1 = new r0.D
            long r13 = android.os.SystemClock.uptimeMillis()
            r7 = r1
            r8 = r5
            r10 = r0
            r7.<init>(r8, r9, r10, r11, r12, r13)
            r4.f6637z = r1
            r4.G(r5, r3, r6, r15)
            goto L5d0
        L7b9:
            r9 = 0
        L7ba:
            r6 = r9
            goto L7f9
        L7bc:
            r9 = r6
            int r1 = r4.f6625n
            if (r1 != r0) goto L7ba
            r4.f6625n = r11
            r1 = 0
            r4.f6626o = r1
            r12.invalidate()
            r3 = 12
            r0.I.A(r4, r0, r7, r1, r3)
            goto L5d0
        L7d0:
            r9 = r6
            android.view.accessibility.AccessibilityManager r1 = r4.f6618g
            boolean r3 = r1.isEnabled()
            if (r3 == 0) goto L7ba
            boolean r1 = r1.isTouchExplorationEnabled()
            if (r1 == 0) goto L7ba
            int r1 = r4.f6625n
            if (r1 != r0) goto L7e4
            goto L7ba
        L7e4:
            r3 = 12
            r5 = 0
            if (r1 == r11) goto L7ec
            r0.I.A(r4, r1, r7, r5, r3)
        L7ec:
            r4.f6625n = r0
            r12.invalidate()
            r1 = 32768(0x8000, float:4.5918E-41)
            r0.I.A(r4, r0, r1, r5, r3)
            goto L5d0
        L7f9:
            return r6
    }
}
