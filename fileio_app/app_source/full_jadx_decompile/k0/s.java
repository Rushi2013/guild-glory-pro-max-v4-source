package k0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class s {

    /* renamed from: a  reason: collision with root package name */
    public final long f4459a;

    /* renamed from: b  reason: collision with root package name */
    public final long f4460b;

    /* renamed from: c  reason: collision with root package name */
    public final long f4461c;

    /* renamed from: d  reason: collision with root package name */
    public final boolean f4462d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4463e;

    /* renamed from: f  reason: collision with root package name */
    public final long f4464f;

    /* renamed from: g  reason: collision with root package name */
    public final long f4465g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f4466h;

    /* renamed from: i  reason: collision with root package name */
    public final int f4467i;

    /* renamed from: j  reason: collision with root package name */
    public final long f4468j;

    /* renamed from: k  reason: collision with root package name */
    public final java.util.ArrayList f4469k;

    /* renamed from: l  reason: collision with root package name */
    public final long f4470l;

    /* renamed from: m  reason: collision with root package name */
    public k0.C0395c f4471m;

    public s(long r19, long r21, long r23, boolean r25, float r26, long r27, long r29, boolean r31, int r32, java.util.ArrayList r33, long r34, long r36) {
            r18 = this;
            r15 = r18
            r14 = 0
            r0 = r18
            r1 = r19
            r3 = r21
            r5 = r23
            r7 = r25
            r8 = r26
            r9 = r27
            r11 = r29
            r13 = r31
            r15 = r32
            r16 = r34
            r0.<init>(r1, r3, r5, r7, r8, r9, r11, r13, r14, r15, r16)
            r1 = r33
            r0.f4469k = r1
            r1 = r36
            r0.f4470l = r1
            return
    }

    public s(long r5, long r7, long r9, boolean r11, float r12, long r13, long r15, boolean r17, boolean r18, int r19, long r20) {
            r4 = this;
            r0 = r4
            r1 = r18
            r4.<init>()
            r2 = r5
            r0.f4459a = r2
            r2 = r7
            r0.f4460b = r2
            r2 = r9
            r0.f4461c = r2
            r2 = r11
            r0.f4462d = r2
            r2 = r12
            r0.f4463e = r2
            r2 = r13
            r0.f4464f = r2
            r2 = r15
            r0.f4465g = r2
            r2 = r17
            r0.f4466h = r2
            r2 = r19
            r0.f4467i = r2
            r2 = r20
            r0.f4468j = r2
            r2 = 0
            r0.f4470l = r2
            k0.c r2 = new k0.c
            r2.<init>()
            r2.f4422a = r1
            r2.f4423b = r1
            r0.f4471m = r2
            return
    }

    public final void a() {
            r2 = this;
            k0.c r0 = r2.f4471m
            r1 = 1
            r0.f4423b = r1
            r0.f4422a = r1
            return
    }

    public final boolean b() {
            r2 = this;
            k0.c r0 = r2.f4471m
            boolean r1 = r0.f4423b
            if (r1 != 0) goto Ld
            boolean r0 = r0.f4422a
            if (r0 == 0) goto Lb
            goto Ld
        Lb:
            r0 = 0
            goto Le
        Ld:
            r0 = 1
        Le:
            return r0
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "PointerInputChange(id="
            r0.<init>(r1)
            long r1 = r3.f4459a
            java.lang.String r1 = k0.r.b(r1)
            r0.append(r1)
            java.lang.String r1 = ", uptimeMillis="
            r0.append(r1)
            long r1 = r3.f4460b
            r0.append(r1)
            java.lang.String r1 = ", position="
            r0.append(r1)
            long r1 = r3.f4461c
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", pressed="
            r0.append(r1)
            boolean r1 = r3.f4462d
            r0.append(r1)
            java.lang.String r1 = ", pressure="
            r0.append(r1)
            float r1 = r3.f4463e
            r0.append(r1)
            java.lang.String r1 = ", previousUptimeMillis="
            r0.append(r1)
            long r1 = r3.f4464f
            r0.append(r1)
            java.lang.String r1 = ", previousPosition="
            r0.append(r1)
            long r1 = r3.f4465g
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            java.lang.String r1 = ", previousPressed="
            r0.append(r1)
            boolean r1 = r3.f4466h
            r0.append(r1)
            java.lang.String r1 = ", isConsumed="
            r0.append(r1)
            boolean r1 = r3.b()
            r0.append(r1)
            java.lang.String r1 = ", type="
            r0.append(r1)
            r1 = 1
            int r2 = r3.f4467i
            if (r2 == r1) goto L89
            r1 = 2
            if (r2 == r1) goto L86
            r1 = 3
            if (r2 == r1) goto L83
            r1 = 4
            if (r2 == r1) goto L80
            java.lang.String r1 = "Unknown"
            goto L8b
        L80:
            java.lang.String r1 = "Eraser"
            goto L8b
        L83:
            java.lang.String r1 = "Stylus"
            goto L8b
        L86:
            java.lang.String r1 = "Mouse"
            goto L8b
        L89:
            java.lang.String r1 = "Touch"
        L8b:
            r0.append(r1)
            java.lang.String r1 = ", historical="
            r0.append(r1)
            java.util.ArrayList r1 = r3.f4469k
            if (r1 != 0) goto L99
            s1.t r1 = s1.t.f7169d
        L99:
            r0.append(r1)
            java.lang.String r1 = ",scrollDelta="
            r0.append(r1)
            long r1 = r3.f4468j
            java.lang.String r1 = Y.c.j(r1)
            r0.append(r1)
            r1 = 41
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
