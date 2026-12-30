package U;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class b {

    /* renamed from: a  reason: collision with root package name */
    public static final U.b f2952a = null;

    static {
            U.b r0 = new U.b
            r0.<init>()
            U.b.f2952a = r0
            return
    }

    public static void a(U.d r6, android.util.LongSparseArray r7) {
            r0 = 0
        L1:
            int r1 = r7.size()
            if (r0 >= r1) goto L5e
            int r1 = r0 + 1
            long r2 = r7.keyAt(r0)
            java.lang.Object r0 = r7.get(r2)
            android.view.translation.ViewTranslationResponse r0 = A0.n.j(r0)
            if (r0 == 0) goto L5c
            android.view.translation.TranslationResponseValue r0 = A0.n.g(r0)
            if (r0 == 0) goto L5c
            java.lang.CharSequence r0 = A0.n.k(r0)
            if (r0 == 0) goto L5c
            j.r r4 = r6.f()
            int r2 = (int) r2
            java.lang.Object r2 = r4.e(r2)
            r0.R0 r2 = (r0.R0) r2
            if (r2 == 0) goto L5c
            x0.m r2 = r2.f6679a
            if (r2 == 0) goto L5c
            x0.s r3 = x0.h.f7808j
            x0.i r2 = r2.f7834d
            java.util.LinkedHashMap r2 = r2.f7825d
            java.lang.Object r2 = r2.get(r3)
            r3 = 0
            if (r2 != 0) goto L42
            r2 = r3
        L42:
            x0.a r2 = (x0.C0972a) r2
            if (r2 == 0) goto L5c
            r1.c r2 = r2.f7786b
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            if (r2 == 0) goto L5c
            z0.f r4 = new z0.f
            java.lang.String r0 = r0.toString()
            r5 = 6
            r4.<init>(r0, r3, r5)
            java.lang.Object r0 = r2.invoke(r4)
            java.lang.Boolean r0 = (java.lang.Boolean) r0
        L5c:
            r0 = r1
            goto L1
        L5e:
            return
    }

    public final void b(U.d r7, long[] r8, int[] r9, java.util.function.Consumer<android.view.translation.ViewTranslationRequest> r10) {
            r6 = this;
            int r9 = r8.length
            r0 = 0
        L2:
            if (r0 >= r9) goto L58
            r1 = r8[r0]
            j.r r3 = r7.f()
            int r1 = (int) r1
            java.lang.Object r1 = r3.e(r1)
            r0.R0 r1 = (r0.R0) r1
            if (r1 == 0) goto L55
            x0.m r1 = r1.f6679a
            if (r1 == 0) goto L55
            A0.n.l()
            r0.w r2 = r7.f2958d
            android.view.autofill.AutofillId r2 = A0.AbstractC0036h.f(r2)
            int r3 = r1.f7837g
            long r3 = (long) r3
            android.view.translation.ViewTranslationRequest$Builder r2 = A0.n.h(r2, r3)
            x0.s r3 = x0.p.f7879u
            x0.i r1 = r1.f7834d
            java.util.LinkedHashMap r1 = r1.f7825d
            java.lang.Object r1 = r1.get(r3)
            r3 = 0
            if (r1 != 0) goto L35
            r1 = r3
        L35:
            java.util.List r1 = (java.util.List) r1
            if (r1 == 0) goto L55
            java.lang.String r4 = "\n"
            java.lang.String r1 = i0.c.q(r4, r1)
            if (r1 == 0) goto L55
            z0.f r4 = new z0.f
            r5 = 6
            r4.<init>(r1, r3, r5)
            android.view.translation.TranslationRequestValue r1 = A0.n.f(r4)
            A0.n.t(r2, r1)
            android.view.translation.ViewTranslationRequest r1 = A0.n.i(r2)
            r10.accept(r1)
        L55:
            int r0 = r0 + 1
            goto L2
        L58:
            return
    }

    public final void c(U.d r4, android.util.LongSparseArray<android.view.translation.ViewTranslationResponse> r5) {
            r3 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 >= r1) goto L7
            return
        L7:
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            java.lang.Thread r0 = r0.getThread()
            java.lang.Thread r1 = java.lang.Thread.currentThread()
            boolean r0 = D1.i.a(r0, r1)
            if (r0 == 0) goto L1d
            a(r4, r5)
            goto L28
        L1d:
            r0.w r0 = r4.f2958d
            U.a r1 = new U.a
            r2 = 0
            r1.<init>(r4, r2, r5)
            r0.post(r1)
        L28:
            return
    }
}
