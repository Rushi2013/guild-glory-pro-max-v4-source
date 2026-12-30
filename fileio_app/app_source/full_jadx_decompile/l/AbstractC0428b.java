package l;
/* renamed from: l.b  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class AbstractC0428b {

    /* renamed from: a  reason: collision with root package name */
    public static final float[] f4554a = null;

    static {
            r0 = 101(0x65, float:1.42E-43)
            float[] r1 = new float[r0]
            l.AbstractC0428b.f4554a = r1
            float[] r0 = new float[r0]
            r2 = 0
            r3 = 0
            r4 = r3
            r3 = r2
        Lc:
            r5 = 100
            r6 = 1065353216(0x3f800000, float:1.0)
            if (r4 >= r5) goto L92
            float r7 = (float) r4
            float r5 = (float) r5
            float r7 = r7 / r5
            r5 = r6
        L16:
            float r8 = r5 - r2
            r9 = 1073741824(0x40000000, float:2.0)
            float r8 = r8 / r9
            float r8 = r8 + r2
            r10 = 1077936128(0x40400000, float:3.0)
            float r11 = r8 * r10
            float r12 = r6 - r8
            float r11 = r11 * r12
            r13 = 1043542835(0x3e333333, float:0.175)
            float r14 = r12 * r13
            r15 = 1051931444(0x3eb33334, float:0.35000002)
            float r16 = r8 * r15
            float r16 = r16 + r14
            float r16 = r16 * r11
            float r14 = r8 * r8
            float r14 = r14 * r8
            float r16 = r16 + r14
            float r17 = r16 - r7
            float r15 = java.lang.Math.abs(r17)
            double r9 = (double) r15
            r18 = 4532020583610935537(0x3ee4f8b588e368f1, double:1.0E-5)
            int r9 = (r9 > r18 ? 1 : (r9 == r18 ? 0 : -1))
            if (r9 < 0) goto L4e
            int r9 = (r16 > r7 ? 1 : (r16 == r7 ? 0 : -1))
            if (r9 <= 0) goto L4c
            r5 = r8
            goto L16
        L4c:
            r2 = r8
            goto L16
        L4e:
            r5 = 1056964608(0x3f000000, float:0.5)
            float r12 = r12 * r5
            float r12 = r12 + r8
            float r12 = r12 * r11
            float r12 = r12 + r14
            r1[r4] = r12
            r8 = r6
        L57:
            float r9 = r8 - r3
            r10 = 1073741824(0x40000000, float:2.0)
            float r9 = r9 / r10
            float r9 = r9 + r3
            r11 = 1077936128(0x40400000, float:3.0)
            float r12 = r9 * r11
            float r14 = r6 - r9
            float r12 = r12 * r14
            float r15 = r14 * r5
            float r15 = r15 + r9
            float r15 = r15 * r12
            float r16 = r9 * r9
            float r16 = r16 * r9
            float r15 = r15 + r16
            float r17 = r15 - r7
            float r5 = java.lang.Math.abs(r17)
            double r10 = (double) r5
            int r5 = (r10 > r18 ? 1 : (r10 == r18 ? 0 : -1))
            if (r5 < 0) goto L83
            int r5 = (r15 > r7 ? 1 : (r15 == r7 ? 0 : -1))
            if (r5 <= 0) goto L81
            r8 = r9
        L7e:
            r5 = 1056964608(0x3f000000, float:0.5)
            goto L57
        L81:
            r3 = r9
            goto L7e
        L83:
            float r14 = r14 * r13
            r5 = 1051931444(0x3eb33334, float:0.35000002)
            float r9 = r9 * r5
            float r9 = r9 + r14
            float r9 = r9 * r12
            float r9 = r9 + r16
            r0[r4] = r9
            int r4 = r4 + 1
            goto Lc
        L92:
            r0[r5] = r6
            r1[r5] = r6
            return
    }

    public static l.C0427a a(float r5) {
            r0 = 0
            r1 = 1065353216(0x3f800000, float:1.0)
            float r5 = a.AbstractC0220a.t(r5, r0, r1)
            r2 = 100
            float r3 = (float) r2
            float r4 = r3 * r5
            int r4 = (int) r4
            if (r4 >= r2) goto L23
            float r0 = (float) r4
            float r0 = r0 / r3
            int r1 = r4 + 1
            float r2 = (float) r1
            float r2 = r2 / r3
            float[] r3 = l.AbstractC0428b.f4554a
            r4 = r3[r4]
            r1 = r3[r1]
            float r1 = r1 - r4
            float r2 = r2 - r0
            float r1 = r1 / r2
            float r5 = r5 - r0
            float r5 = r5 * r1
            float r5 = r5 + r4
            r0 = r1
            r1 = r5
        L23:
            l.a r5 = new l.a
            r5.<init>(r1, r0)
            return r5
    }
}
