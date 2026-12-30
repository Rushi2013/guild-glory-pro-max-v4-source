package f0;
/* renamed from: f0.d  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0325d {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.String f4062a;

    /* renamed from: b  reason: collision with root package name */
    public final float f4063b;

    /* renamed from: c  reason: collision with root package name */
    public final float f4064c;

    /* renamed from: d  reason: collision with root package name */
    public final float f4065d;

    /* renamed from: e  reason: collision with root package name */
    public final float f4066e;

    /* renamed from: f  reason: collision with root package name */
    public final long f4067f;

    /* renamed from: g  reason: collision with root package name */
    public final int f4068g;

    /* renamed from: h  reason: collision with root package name */
    public final boolean f4069h;

    /* renamed from: i  reason: collision with root package name */
    public final java.util.ArrayList f4070i;

    /* renamed from: j  reason: collision with root package name */
    public final f0.C0324c f4071j;

    /* renamed from: k  reason: collision with root package name */
    public boolean f4072k;

    public C0325d(java.lang.String r6) {
            r5 = this;
            long r0 = Z.C0218t.f3288g
            r5.<init>()
            r5.f4062a = r6
            r6 = 1103101952(0x41c00000, float:24.0)
            r5.f4063b = r6
            r5.f4064c = r6
            r5.f4065d = r6
            r5.f4066e = r6
            r5.f4067f = r0
            r6 = 5
            r5.f4068g = r6
            r6 = 0
            r5.f4069h = r6
            java.util.ArrayList r6 = new java.util.ArrayList
            r6.<init>()
            r5.f4070i = r6
            f0.c r0 = new f0.c
            int r1 = f0.AbstractC0346y.f4164a
            s1.t r1 = s1.t.f7169d
            java.util.ArrayList r2 = new java.util.ArrayList
            r2.<init>()
            r0.<init>()
            java.lang.String r3 = ""
            r0.f4052a = r3
            r3 = 0
            r0.f4053b = r3
            r0.f4054c = r3
            r0.f4055d = r3
            r4 = 1065353216(0x3f800000, float:1.0)
            r0.f4056e = r4
            r0.f4057f = r4
            r0.f4058g = r3
            r0.f4059h = r3
            r0.f4060i = r1
            r0.f4061j = r2
            r5.f4071j = r0
            r6.add(r0)
            return
    }

    public static void a(f0.C0325d r18, java.util.ArrayList r19, Z.Q r20) {
            r0 = r18
            boolean r1 = r0.f4072k
            if (r1 != 0) goto L3d
            java.util.ArrayList r0 = r0.f4070i
            int r1 = r0.size()
            int r1 = r1 + (-1)
            java.lang.Object r0 = r0.get(r1)
            f0.c r0 = (f0.C0324c) r0
            java.util.List r0 = r0.f4061j
            f0.B r15 = new f0.B
            java.lang.String r2 = ""
            r4 = 0
            r6 = 1065353216(0x3f800000, float:1.0)
            r7 = 0
            r8 = 1065353216(0x3f800000, float:1.0)
            r9 = 1065353216(0x3f800000, float:1.0)
            r10 = 0
            r11 = 2
            r12 = 1065353216(0x3f800000, float:1.0)
            r13 = 0
            r14 = 1065353216(0x3f800000, float:1.0)
            r16 = 0
            r1 = r15
            r3 = r19
            r5 = r20
            r17 = r15
            r15 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1 = r17
            r0.add(r1)
            return
        L3d:
            java.lang.String r0 = "ImageVector.Builder is single use, create a new instance to create a new ImageVector"
            Y.h.I(r0)
            r0 = 0
            throw r0
    }

    public final f0.C0326e b() {
            r17 = this;
            r0 = r17
            boolean r1 = r0.f4072k
            java.lang.String r3 = "ImageVector.Builder is single use, create a new instance to create a new ImageVector"
            if (r1 != 0) goto L8c
        L8:
            java.util.ArrayList r1 = r0.f4070i
            int r4 = r1.size()
            r5 = 1
            if (r4 <= r5) goto L52
            boolean r4 = r0.f4072k
            if (r4 != 0) goto L4d
            int r4 = r1.size()
            int r4 = r4 - r5
            java.lang.Object r4 = r1.remove(r4)
            f0.c r4 = (f0.C0324c) r4
            int r6 = r1.size()
            int r6 = r6 - r5
            java.lang.Object r1 = r1.get(r6)
            f0.c r1 = (f0.C0324c) r1
            java.util.List r1 = r1.f4061j
            f0.x r15 = new f0.x
            java.lang.String r6 = r4.f4052a
            float r7 = r4.f4053b
            float r8 = r4.f4054c
            float r9 = r4.f4055d
            float r10 = r4.f4056e
            float r11 = r4.f4057f
            float r12 = r4.f4058g
            float r13 = r4.f4059h
            java.util.List r14 = r4.f4060i
            java.util.List r4 = r4.f4061j
            r5 = r15
            r2 = r15
            r15 = r4
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r13, r14, r15)
            r1.add(r2)
            goto L8
        L4d:
            Y.h.I(r3)
            r1 = 0
            throw r1
        L52:
            f0.e r1 = new f0.e
            f0.c r2 = r0.f4071j
            f0.x r3 = new f0.x
            java.lang.String r7 = r2.f4052a
            float r8 = r2.f4053b
            float r9 = r2.f4054c
            float r10 = r2.f4055d
            float r11 = r2.f4056e
            float r12 = r2.f4057f
            float r13 = r2.f4058g
            float r14 = r2.f4059h
            java.util.List r15 = r2.f4060i
            java.util.List r2 = r2.f4061j
            r6 = r3
            r16 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            int r15 = r0.f4068g
            boolean r2 = r0.f4069h
            java.lang.String r7 = r0.f4062a
            float r8 = r0.f4063b
            float r9 = r0.f4064c
            float r10 = r0.f4065d
            float r11 = r0.f4066e
            long r13 = r0.f4067f
            r6 = r1
            r12 = r3
            r16 = r2
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r15, r16)
            r0.f4072k = r5
            return r1
        L8c:
            Y.h.I(r3)
            r1 = 0
            throw r1
    }
}
