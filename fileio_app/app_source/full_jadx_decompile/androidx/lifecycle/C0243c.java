package androidx.lifecycle;
/* renamed from: androidx.lifecycle.c  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0243c {

    /* renamed from: a  reason: collision with root package name */
    public final int f3657a;

    /* renamed from: b  reason: collision with root package name */
    public final java.lang.reflect.Method f3658b;

    public C0243c(int r1, java.lang.reflect.Method r2) {
            r0 = this;
            r0.<init>()
            r0.f3657a = r1
            r0.f3658b = r2
            r1 = 1
            r2.setAccessible(r1)
            return
    }

    public final boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.lifecycle.C0243c
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            androidx.lifecycle.c r5 = (androidx.lifecycle.C0243c) r5
            int r1 = r5.f3657a
            int r3 = r4.f3657a
            if (r3 != r1) goto L25
            java.lang.reflect.Method r1 = r4.f3658b
            java.lang.String r1 = r1.getName()
            java.lang.reflect.Method r5 = r5.f3658b
            java.lang.String r5 = r5.getName()
            boolean r5 = r1.equals(r5)
            if (r5 == 0) goto L25
            goto L26
        L25:
            r0 = r2
        L26:
            return r0
    }

    public final int hashCode() {
            r2 = this;
            int r0 = r2.f3657a
            int r0 = r0 * 31
            java.lang.reflect.Method r1 = r2.f3658b
            java.lang.String r1 = r1.getName()
            int r1 = r1.hashCode()
            int r1 = r1 + r0
            return r1
    }
}
