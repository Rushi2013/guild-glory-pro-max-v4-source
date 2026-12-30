package m;
/* renamed from: m.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0460j implements G.S0 {

    /* renamed from: d  reason: collision with root package name */
    public final y.s f4838d;

    /* renamed from: e  reason: collision with root package name */
    public final G.C0102j0 f4839e;

    /* renamed from: f  reason: collision with root package name */
    public m.AbstractC0465o f4840f;

    /* renamed from: g  reason: collision with root package name */
    public long f4841g;

    /* renamed from: h  reason: collision with root package name */
    public long f4842h;

    /* renamed from: i  reason: collision with root package name */
    public boolean f4843i;

    public /* synthetic */ C0460j(y.s r10, java.lang.Object r11, m.AbstractC0465o r12, int r13) {
            r9 = this;
            r13 = r13 & 4
            if (r13 == 0) goto L5
            r12 = 0
        L5:
            r3 = r12
            r8 = 0
            r4 = -9223372036854775808
            r6 = -9223372036854775808
            r0 = r9
            r1 = r10
            r2 = r11
            r0.<init>(r1, r2, r3, r4, r6, r8)
            return
    }

    public C0460j(y.s r2, java.lang.Object r3, m.AbstractC0465o r4, long r5, long r7, boolean r9) {
            r1 = this;
            r1.<init>()
            r1.f4838d = r2
            G.W r0 = G.W.f1429i
            G.j0 r0 = G.C0089d.J(r3, r0)
            r1.f4839e = r0
            if (r4 == 0) goto L14
            m.o r2 = m.AbstractC0455e.f(r4)
            goto L21
        L14:
            java.lang.Object r2 = r2.f7949e
            kotlin.jvm.functions.Function1 r2 = (kotlin.jvm.functions.Function1) r2
            java.lang.Object r2 = r2.invoke(r3)
            m.o r2 = (m.AbstractC0465o) r2
            r2.d()
        L21:
            r1.f4840f = r2
            r1.f4841g = r5
            r1.f4842h = r7
            r1.f4843i = r9
            return
    }

    @Override // G.S0
    public final java.lang.Object getValue() {
            r1 = this;
            G.j0 r0 = r1.f4839e
            java.lang.Object r0 = r0.getValue()
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "AnimationState(value="
            r0.<init>(r1)
            G.j0 r1 = r3.f4839e
            java.lang.Object r1 = r1.getValue()
            r0.append(r1)
            java.lang.String r1 = ", velocity="
            r0.append(r1)
            y.s r1 = r3.f4838d
            java.lang.Object r1 = r1.f7950f
            kotlin.jvm.functions.Function1 r1 = (kotlin.jvm.functions.Function1) r1
            m.o r2 = r3.f4840f
            java.lang.Object r1 = r1.invoke(r2)
            r0.append(r1)
            java.lang.String r1 = ", isRunning="
            r0.append(r1)
            boolean r1 = r3.f4843i
            r0.append(r1)
            java.lang.String r1 = ", lastFrameTimeNanos="
            r0.append(r1)
            long r1 = r3.f4841g
            r0.append(r1)
            java.lang.String r1 = ", finishedTimeNanos="
            r0.append(r1)
            long r1 = r3.f4842h
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
