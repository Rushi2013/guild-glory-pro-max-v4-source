package s;
/* renamed from: s.j  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0882j {

    /* renamed from: a  reason: collision with root package name */
    public final s.C0880h f7064a;

    /* renamed from: b  reason: collision with root package name */
    public final t.u f7065b;

    /* renamed from: c  reason: collision with root package name */
    public final long f7066c;

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ t.u f7067d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ int f7068e;

    /* renamed from: f  reason: collision with root package name */
    public final /* synthetic */ int f7069f;

    /* renamed from: g  reason: collision with root package name */
    public final /* synthetic */ S.c f7070g;

    /* renamed from: h  reason: collision with root package name */
    public final /* synthetic */ S.h f7071h;

    /* renamed from: i  reason: collision with root package name */
    public final /* synthetic */ boolean f7072i;

    /* renamed from: j  reason: collision with root package name */
    public final /* synthetic */ int f7073j;

    /* renamed from: k  reason: collision with root package name */
    public final /* synthetic */ int f7074k;

    /* renamed from: l  reason: collision with root package name */
    public final /* synthetic */ long f7075l;

    /* renamed from: m  reason: collision with root package name */
    public final /* synthetic */ s.u f7076m;

    public C0882j(long r1, s.C0880h r3, t.u r4, int r5, int r6, S.c r7, S.h r8, boolean r9, int r10, int r11, long r12, s.u r14) {
            r0 = this;
            r0.<init>()
            r0.f7067d = r4
            r0.f7068e = r5
            r0.f7069f = r6
            r0.f7070g = r7
            r0.f7071h = r8
            r0.f7072i = r9
            r0.f7073j = r10
            r0.f7074k = r11
            r0.f7075l = r12
            r0.f7076m = r14
            r0.f7064a = r3
            r0.f7065b = r4
            int r1 = L0.a.h(r1)
            r2 = 2147483647(0x7fffffff, float:NaN)
            r3 = 5
            long r1 = F1.a.b(r1, r2, r3)
            r0.f7066c = r1
            return
    }

    public final s.C0885m a(long r20, int r22) {
            r19 = this;
            r0 = r19
            r2 = r22
            s.h r1 = r0.f7064a
            java.lang.Object r13 = r1.d(r2)
            r1.b(r2)
            t.u r1 = r0.f7065b
            java.util.HashMap r3 = r1.f7278g
            java.lang.Integer r4 = java.lang.Integer.valueOf(r22)
            java.lang.Object r4 = r3.get(r4)
            java.util.List r4 = (java.util.List) r4
            r5 = 0
            if (r4 == 0) goto L22
            r14 = r20
            r3 = r4
            goto L60
        L22:
            s.h r4 = r1.f7277f
            java.lang.Object r6 = r4.d(r2)
            r4.b(r2)
            r4 = 0
            t.r r7 = r1.f7275d
            kotlin.jvm.functions.Function2 r4 = r7.a(r6, r2, r4)
            o0.W r1 = r1.f7276e
            java.util.List r1 = r1.u(r6, r4)
            int r4 = r1.size()
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>(r4)
            r7 = r5
        L42:
            if (r7 >= r4) goto L56
            java.lang.Object r8 = r1.get(r7)
            o0.D r8 = (o0.InterfaceC0528D) r8
            r14 = r20
            o0.M r8 = r8.a(r14)
            r6.add(r8)
            int r7 = r7 + 1
            goto L42
        L56:
            r14 = r20
            java.lang.Integer r1 = java.lang.Integer.valueOf(r22)
            r3.put(r1, r6)
            r3 = r6
        L60:
            int r1 = r0.f7068e
            int r1 = r1 + (-1)
            if (r2 != r1) goto L68
            r10 = r5
            goto L6b
        L68:
            int r1 = r0.f7069f
            r10 = r1
        L6b:
            s.m r18 = new s.m
            t.u r1 = r0.f7067d
            o0.W r1 = r1.f7276e
            L0.k r6 = r1.getLayoutDirection()
            s.u r1 = r0.f7076m
            androidx.compose.foundation.lazy.layout.a r1 = r1.f7142m
            boolean r7 = r0.f7072i
            int r8 = r0.f7073j
            S.c r4 = r0.f7070g
            S.h r5 = r0.f7071h
            int r9 = r0.f7074k
            long r11 = r0.f7075l
            r16 = 0
            r14 = r16
            r15 = r1
            r1 = r18
            r2 = r22
            r16 = r20
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r13, r14, r15, r16)
            return r18
    }
}
