package androidx.lifecycle;
/* renamed from: androidx.lifecycle.v  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0261v {

    /* renamed from: a  reason: collision with root package name */
    public androidx.lifecycle.EnumC0255o f3674a;

    /* renamed from: b  reason: collision with root package name */
    public androidx.lifecycle.InterfaceC0258s f3675b;

    public final void a(androidx.lifecycle.InterfaceC0260u r4, androidx.lifecycle.EnumC0254n r5) {
            r3 = this;
            androidx.lifecycle.o r0 = r5.a()
            androidx.lifecycle.o r1 = r3.f3674a
            java.lang.String r2 = "state1"
            D1.i.e(r1, r2)
            int r2 = r0.compareTo(r1)
            if (r2 >= 0) goto L12
            r1 = r0
        L12:
            r3.f3674a = r1
            androidx.lifecycle.s r1 = r3.f3675b
            r1.b(r4, r5)
            r3.f3674a = r0
            return
    }
}
