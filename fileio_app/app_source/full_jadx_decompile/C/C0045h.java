package C;
/* renamed from: C.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0045h {

    /* renamed from: a  reason: collision with root package name */
    public final float f368a;

    /* renamed from: b  reason: collision with root package name */
    public final float f369b;

    /* renamed from: c  reason: collision with root package name */
    public final float f370c;

    /* renamed from: d  reason: collision with root package name */
    public final float f371d;

    public C0045h(float r1, float r2, float r3, float r4) {
            r0 = this;
            r0.<init>()
            r0.f368a = r1
            r0.f369b = r2
            r0.f370c = r3
            r0.f371d = r4
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof C.C0045h
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            C.h r5 = (C.C0045h) r5
            float r1 = r5.f368a
            float r3 = r4.f368a
            int r1 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.f369b
            float r3 = r5.f369b
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.f370c
            float r3 = r5.f370c
            int r1 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r1 != 0) goto L2d
            float r1 = r4.f371d
            float r5 = r5.f371d
            int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
            if (r5 != 0) goto L2d
            return r0
        L2d:
            return r2
    }

    public final int hashCode() {
            r3 = this;
            float r0 = r3.f368a
            int r0 = java.lang.Float.hashCode(r0)
            r1 = 31
            int r0 = r0 * r1
            float r2 = r3.f369b
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r2 = r3.f370c
            int r0 = A.AbstractC0016m.a(r2, r0, r1)
            float r1 = r3.f371d
            int r1 = java.lang.Float.hashCode(r1)
            int r1 = r1 + r0
            return r1
    }

    public final java.lang.String toString() {
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "RippleAlpha(draggedAlpha="
            r0.<init>(r1)
            float r1 = r3.f368a
            r0.append(r1)
            java.lang.String r1 = ", focusedAlpha="
            r0.append(r1)
            float r1 = r3.f369b
            r0.append(r1)
            java.lang.String r1 = ", hoveredAlpha="
            r0.append(r1)
            float r1 = r3.f370c
            r0.append(r1)
            java.lang.String r1 = ", pressedAlpha="
            r0.append(r1)
            float r1 = r3.f371d
            r2 = 41
            java.lang.String r0 = A.AbstractC0016m.f(r0, r1, r2)
            return r0
    }
}
