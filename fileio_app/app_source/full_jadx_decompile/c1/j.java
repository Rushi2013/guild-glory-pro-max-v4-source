package c1;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class j implements androidx.lifecycle.InterfaceC0245e {

    /* renamed from: d  reason: collision with root package name */
    public final /* synthetic */ androidx.lifecycle.AbstractC0256p f3920d;

    /* renamed from: e  reason: collision with root package name */
    public final /* synthetic */ androidx.emoji2.text.EmojiCompatInitializer f3921e;

    public j(androidx.emoji2.text.EmojiCompatInitializer r1, androidx.lifecycle.AbstractC0256p r2) {
            r0 = this;
            r0.<init>()
            r0.f3921e = r1
            r0.f3920d = r2
            return
    }

    @Override // androidx.lifecycle.InterfaceC0245e
    public final void a(androidx.lifecycle.InterfaceC0260u r4) {
            r3 = this;
            androidx.emoji2.text.EmojiCompatInitializer r4 = r3.f3921e
            r4.getClass()
            int r4 = android.os.Build.VERSION.SDK_INT
            r0 = 28
            if (r4 < r0) goto L14
            android.os.Looper r4 = android.os.Looper.getMainLooper()
            android.os.Handler r4 = c1.b.a(r4)
            goto L1d
        L14:
            android.os.Handler r4 = new android.os.Handler
            android.os.Looper r0 = android.os.Looper.getMainLooper()
            r4.<init>(r0)
        L1d:
            c1.m r0 = new c1.m
            r0.<init>()
            r1 = 500(0x1f4, double:2.47E-321)
            r4.postDelayed(r0, r1)
            androidx.lifecycle.p r4 = r3.f3920d
            r4.b(r3)
            return
    }
}
