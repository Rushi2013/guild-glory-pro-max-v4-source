package r0;
/* renamed from: r0.e0  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0817e0 implements r0.W0 {

    /* renamed from: a  reason: collision with root package name */
    public final android.view.ViewConfiguration f6787a;

    public C0817e0(android.view.ViewConfiguration r1) {
            r0 = this;
            r0.<init>()
            r0.f6787a = r1
            return
    }

    @Override // r0.W0
    public final float a() {
            r1 = this;
            android.view.ViewConfiguration r0 = r1.f6787a
            int r0 = r0.getScaledTouchSlop()
            float r0 = (float) r0
            return r0
    }

    @Override // r0.W0
    public final float b() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            r0.f0 r0 = r0.C0819f0.f6788a
            android.view.ViewConfiguration r1 = r2.f6787a
            float r0 = r0.b(r1)
            goto L11
        Lf:
            r0 = 1073741824(0x40000000, float:2.0)
        L11:
            return r0
    }

    @Override // r0.W0
    public final float c() {
            r2 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 34
            if (r0 < r1) goto Lf
            r0.f0 r0 = r0.C0819f0.f6788a
            android.view.ViewConfiguration r1 = r2.f6787a
            float r0 = r0.a(r1)
            goto L11
        Lf:
            r0 = 1098907648(0x41800000, float:16.0)
        L11:
            return r0
    }

    @Override // r0.W0
    public final float d() {
            r1 = this;
            android.view.ViewConfiguration r0 = r1.f6787a
            int r0 = r0.getScaledMaximumFlingVelocity()
            float r0 = (float) r0
            return r0
    }

    @Override // r0.W0
    public final long e() {
            r2 = this;
            int r0 = android.view.ViewConfiguration.getDoubleTapTimeout()
            long r0 = (long) r0
            return r0
    }

    @Override // r0.W0
    public final long f() {
            r2 = this;
            int r0 = android.view.ViewConfiguration.getLongPressTimeout()
            long r0 = (long) r0
            return r0
    }
}
