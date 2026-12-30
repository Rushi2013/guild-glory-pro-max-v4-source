package M1;
/* renamed from: M1.l  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0146l {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f2013a;

    /* renamed from: b  reason: collision with root package name */
    public final M1.F f2014b;

    /* renamed from: c  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f2015c;

    /* renamed from: d  reason: collision with root package name */
    public final java.lang.Object f2016d;

    /* renamed from: e  reason: collision with root package name */
    public final java.lang.Throwable f2017e;

    public C0146l(java.lang.Object r1, M1.F r2, kotlin.jvm.functions.Function1 r3, java.lang.Object r4, java.lang.Throwable r5) {
            r0 = this;
            r0.<init>()
            r0.f2013a = r1
            r0.f2014b = r2
            r0.f2015c = r3
            r0.f2016d = r4
            r0.f2017e = r5
            return
    }

    public /* synthetic */ C0146l(java.lang.Object r9, M1.F r10, kotlin.jvm.functions.Function1 r11, java.util.concurrent.CancellationException r12, int r13) {
            r8 = this;
            r0 = r13 & 2
            r1 = 0
            if (r0 == 0) goto L7
            r4 = r1
            goto L8
        L7:
            r4 = r10
        L8:
            r10 = r13 & 4
            if (r10 == 0) goto Le
            r5 = r1
            goto Lf
        Le:
            r5 = r11
        Lf:
            r10 = r13 & 16
            if (r10 == 0) goto L15
            r7 = r1
            goto L16
        L15:
            r7 = r12
        L16:
            r6 = 0
            r2 = r8
            r3 = r9
            r2.<init>(r3, r4, r5, r6, r7)
            return
    }

    public static M1.C0146l a(M1.C0146l r6, M1.F r7, java.util.concurrent.CancellationException r8, int r9) {
            java.lang.Object r1 = r6.f2013a
            r0 = r9 & 2
            if (r0 == 0) goto L8
            M1.F r7 = r6.f2014b
        L8:
            r2 = r7
            kotlin.jvm.functions.Function1 r3 = r6.f2015c
            java.lang.Object r4 = r6.f2016d
            r7 = r9 & 16
            if (r7 == 0) goto L13
            java.lang.Throwable r8 = r6.f2017e
        L13:
            r5 = r8
            r6.getClass()
            M1.l r6 = new M1.l
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return r6
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof M1.C0146l
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            M1.l r5 = (M1.C0146l) r5
            java.lang.Object r1 = r5.f2013a
            java.lang.Object r3 = r4.f2013a
            boolean r1 = D1.i.a(r3, r1)
            if (r1 != 0) goto L17
            return r2
        L17:
            M1.F r1 = r4.f2014b
            M1.F r3 = r5.f2014b
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            kotlin.jvm.functions.Function1 r1 = r4.f2015c
            kotlin.jvm.functions.Function1 r3 = r5.f2015c
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            java.lang.Object r1 = r4.f2016d
            java.lang.Object r3 = r5.f2016d
            boolean r1 = D1.i.a(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            java.lang.Throwable r1 = r4.f2017e
            java.lang.Throwable r5 = r5.f2017e
            boolean r5 = D1.i.a(r1, r5)
            if (r5 != 0) goto L43
            return r2
        L43:
            return r0
    }

    public final int hashCode() {
            r3 = this;
            r0 = 0
            java.lang.Object r1 = r3.f2013a
            if (r1 != 0) goto L7
            r1 = r0
            goto Lb
        L7:
            int r1 = r1.hashCode()
        Lb:
            int r1 = r1 * 31
            M1.F r2 = r3.f2014b
            if (r2 != 0) goto L13
            r2 = r0
            goto L17
        L13:
            int r2 = r2.hashCode()
        L17:
            int r1 = r1 + r2
            int r1 = r1 * 31
            kotlin.jvm.functions.Function1 r2 = r3.f2015c
            if (r2 != 0) goto L20
            r2 = r0
            goto L24
        L20:
            int r2 = r2.hashCode()
        L24:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Object r2 = r3.f2016d
            if (r2 != 0) goto L2d
            r2 = r0
            goto L31
        L2d:
            int r2 = r2.hashCode()
        L31:
            int r1 = r1 + r2
            int r1 = r1 * 31
            java.lang.Throwable r2 = r3.f2017e
            if (r2 != 0) goto L39
            goto L3d
        L39:
            int r0 = r2.hashCode()
        L3d:
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "CompletedContinuation(result="
            r0.<init>(r1)
            java.lang.Object r1 = r2.f2013a
            r0.append(r1)
            java.lang.String r1 = ", cancelHandler="
            r0.append(r1)
            M1.F r1 = r2.f2014b
            r0.append(r1)
            java.lang.String r1 = ", onCancellation="
            r0.append(r1)
            kotlin.jvm.functions.Function1 r1 = r2.f2015c
            r0.append(r1)
            java.lang.String r1 = ", idempotentResume="
            r0.append(r1)
            java.lang.Object r1 = r2.f2016d
            r0.append(r1)
            java.lang.String r1 = ", cancelCause="
            r0.append(r1)
            java.lang.Throwable r1 = r2.f2017e
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
