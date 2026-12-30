package k1;
/* renamed from: k1.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0407a implements k1.InterfaceC0410d {

    /* renamed from: a  reason: collision with root package name */
    public final java.util.LinkedHashSet f4498a;

    public C0407a(k1.C0411e r2) {
            r1 = this;
            java.lang.String r0 = "registry"
            D1.i.e(r2, r0)
            r1.<init>()
            java.util.LinkedHashSet r0 = new java.util.LinkedHashSet
            r0.<init>()
            r1.f4498a = r0
            java.lang.String r0 = "androidx.savedstate.Restarter"
            r2.c(r0, r1)
            return
    }

    @Override // k1.InterfaceC0410d
    public final android.os.Bundle a() {
            r3 = this;
            android.os.Bundle r0 = new android.os.Bundle
            r0.<init>()
            java.util.ArrayList r1 = new java.util.ArrayList
            java.util.LinkedHashSet r2 = r3.f4498a
            r1.<init>(r2)
            java.lang.String r2 = "classes_to_restore"
            r0.putStringArrayList(r2, r1)
            return r0
    }
}
