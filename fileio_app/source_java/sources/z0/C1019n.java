package z0;
/* renamed from: z0.n  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C1019n extends D1.j implements kotlin.jvm.functions.Function0 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f8161e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ A0.t f8162f;

    public /* synthetic */ C1019n(A0.t r1, int r2) {
            r0 = this;
            r0.f8161e = r2
            r0.f8162f = r1
            r1 = 0
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function0
    public final java.lang.Object invoke() {
            r8 = this;
            int r0 = r8.f8161e
            switch(r0) {
                case 0: goto L52;
                default: goto L5;
            }
        L5:
            A0.t r0 = r8.f8162f
            java.util.ArrayList r0 = r0.f277a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L11
            r0 = 0
            goto L41
        L11:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            r2 = r1
            z0.p r2 = (z0.p) r2
            H0.d r2 = r2.f8170a
            float r2 = r2.a()
            int r3 = s1.m.G(r0)
            r4 = 1
            if (r4 > r3) goto L40
        L26:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            z0.p r6 = (z0.p) r6
            H0.d r6 = r6.f8170a
            float r6 = r6.a()
            int r7 = java.lang.Float.compare(r2, r6)
            if (r7 >= 0) goto L3b
            r1 = r5
            r2 = r6
        L3b:
            if (r4 == r3) goto L40
            int r4 = r4 + 1
            goto L26
        L40:
            r0 = r1
        L41:
            z0.p r0 = (z0.p) r0
            if (r0 == 0) goto L4c
            H0.d r0 = r0.f8170a
            float r0 = r0.a()
            goto L4d
        L4c:
            r0 = 0
        L4d:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
        L52:
            A0.t r0 = r8.f8162f
            java.util.ArrayList r0 = r0.f277a
            boolean r1 = r0.isEmpty()
            if (r1 == 0) goto L5e
            r0 = 0
            goto L92
        L5e:
            r1 = 0
            java.lang.Object r1 = r0.get(r1)
            r2 = r1
            z0.p r2 = (z0.p) r2
            H0.d r2 = r2.f8170a
            A0.u r2 = r2.f1725i
            float r2 = r2.b()
            int r3 = s1.m.G(r0)
            r4 = 1
            if (r4 > r3) goto L91
        L75:
            java.lang.Object r5 = r0.get(r4)
            r6 = r5
            z0.p r6 = (z0.p) r6
            H0.d r6 = r6.f8170a
            A0.u r6 = r6.f1725i
            float r6 = r6.b()
            int r7 = java.lang.Float.compare(r2, r6)
            if (r7 >= 0) goto L8c
            r1 = r5
            r2 = r6
        L8c:
            if (r4 == r3) goto L91
            int r4 = r4 + 1
            goto L75
        L91:
            r0 = r1
        L92:
            z0.p r0 = (z0.p) r0
            if (r0 == 0) goto L9f
            H0.d r0 = r0.f8170a
            A0.u r0 = r0.f1725i
            float r0 = r0.b()
            goto La0
        L9f:
            r0 = 0
        La0:
            java.lang.Float r0 = java.lang.Float.valueOf(r0)
            return r0
    }
}
