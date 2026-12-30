package T;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a implements T.b {

    /* renamed from: a  reason: collision with root package name */
    public final r0.C0851w f2881a;

    /* renamed from: b  reason: collision with root package name */
    public final T.f f2882b;

    /* renamed from: c  reason: collision with root package name */
    public final android.view.autofill.AutofillManager f2883c;

    public a(r0.C0851w r2, T.f r3) {
            r1 = this;
            r1.<init>()
            r1.f2881a = r2
            r1.f2882b = r3
            android.content.Context r3 = r2.getContext()
            java.lang.Class r0 = A0.AbstractC0036h.j()
            java.lang.Object r3 = r3.getSystemService(r0)
            android.view.autofill.AutofillManager r3 = A0.AbstractC0036h.g(r3)
            if (r3 == 0) goto L1f
            r1.f2883c = r3
            A0.AbstractC0036h.p(r2)
            return
        L1f:
            java.lang.IllegalStateException r2 = new java.lang.IllegalStateException
            java.lang.String r3 = "Autofill service could not be located."
            r2.<init>(r3)
            throw r2
    }
}
