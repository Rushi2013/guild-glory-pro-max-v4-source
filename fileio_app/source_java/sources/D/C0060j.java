package D;
/* renamed from: D.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0060j extends D1.j implements kotlin.jvm.functions.Function2 {

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f719e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f720f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f721g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ Z.O f722h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ long f723i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ float f724j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ long f725k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ long f726l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ long f727m;

    /* renamed from: n  reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.functions.Function2 f728n;

    /* renamed from: o  reason: collision with root package name */
    public final /* synthetic */ O.o f729o;

    public C0060j(kotlin.jvm.functions.Function2 r1, kotlin.jvm.functions.Function2 r2, kotlin.jvm.functions.Function2 r3, Z.O r4, long r5, float r7, long r8, long r10, long r12, kotlin.jvm.functions.Function2 r14, O.o r15) {
            r0 = this;
            r0.f719e = r1
            r0.f720f = r2
            r0.f721g = r3
            r0.f722h = r4
            r0.f723i = r5
            r0.f724j = r7
            r0.f725k = r8
            r0.f726l = r10
            r0.f727m = r12
            r0.f728n = r14
            r0.f729o = r15
            r1 = 2
            r0.<init>(r1)
            return
    }

    @Override // kotlin.jvm.functions.Function2
    public final java.lang.Object invoke(java.lang.Object r22, java.lang.Object r23) {
            r21 = this;
            r0 = r21
            r12 = r22
            G.p r12 = (G.C0113p) r12
            r1 = r23
            java.lang.Number r1 = (java.lang.Number) r1
            int r1 = r1.intValue()
            r1 = r1 & 3
            r2 = 2
            if (r1 != r2) goto L1e
            boolean r1 = r12.B()
            if (r1 != 0) goto L1a
            goto L1e
        L1a:
            r12.P()
            goto L5b
        L1e:
            D.i r1 = new D.i
            O.o r2 = r0.f729o
            kotlin.jvm.functions.Function2 r3 = r0.f728n
            r4 = 1
            r1.<init>(r3, r2, r4)
            r2 = 1163543932(0x455a457c, float:3492.3428)
            O.o r1 = O.t.b(r2, r1, r12)
            int r2 = F.b.f1045a
            r2 = 26
            long r10 = D.E.c(r2, r12)
            long r14 = r0.f726l
            r20 = 0
            r2 = 0
            kotlin.jvm.functions.Function2 r3 = r0.f719e
            kotlin.jvm.functions.Function2 r4 = r0.f720f
            kotlin.jvm.functions.Function2 r5 = r0.f721g
            Z.O r6 = r0.f722h
            long r7 = r0.f723i
            float r9 = r0.f724j
            r23 = r3
            long r2 = r0.f725k
            r18 = r12
            r12 = r2
            long r2 = r0.f727m
            r16 = r2
            r19 = 6
            r3 = r23
            r2 = 0
            D.AbstractC0064n.a(r1, r2, r3, r4, r5, r6, r7, r9, r10, r12, r14, r16, r18, r19, r20)
        L5b:
            r1.m r1 = r1.C0871m.f7018a
            return r1
    }
}
