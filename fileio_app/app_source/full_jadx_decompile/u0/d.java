package u0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class d {

    /* renamed from: a  reason: collision with root package name */
    public final java.lang.Object f7334a;

    /* renamed from: b  reason: collision with root package name */
    public final android.view.View f7335b;

    public d(android.view.contentcapture.ContentCaptureSession r1, android.view.View r2) {
            r0 = this;
            r0.<init>()
            r0.f7334a = r1
            r0.f7335b = r2
            return
    }

    public final android.view.autofill.AutofillId a(long r3) {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 29
            if (r0 < r1) goto L20
            java.lang.Object r0 = r2.f7334a
            android.view.contentcapture.ContentCaptureSession r0 = r0.J0.b(r0)
            android.view.View r1 = r2.f7335b
            K.e r1 = Y.f.t(r1)
            java.util.Objects.requireNonNull(r1)
            java.lang.Object r1 = r1.f1792a
            android.view.autofill.AutofillId r1 = Z.v.d(r1)
            android.view.autofill.AutofillId r3 = u0.b.a(r0, r1, r3)
            return r3
        L20:
            r3 = 0
            return r3
    }
}
