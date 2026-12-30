package Y0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract class D {

    /* renamed from: a  reason: collision with root package name */
    public float f3119a;

    /* renamed from: b  reason: collision with root package name */
    public final android.view.animation.Interpolator f3120b;

    /* renamed from: c  reason: collision with root package name */
    public final long f3121c;

    public D(android.view.animation.Interpolator r1, long r2) {
            r0 = this;
            r0.<init>()
            r0.f3120b = r1
            r0.f3121c = r2
            return
    }

    public long a() {
            r2 = this;
            long r0 = r2.f3121c
            return r0
    }

    public float b() {
            r2 = this;
            android.view.animation.Interpolator r0 = r2.f3120b
            if (r0 == 0) goto Lb
            float r1 = r2.f3119a
            float r0 = r0.getInterpolation(r1)
            return r0
        Lb:
            float r0 = r2.f3119a
            return r0
    }

    public void c(float r1) {
            r0 = this;
            r0.f3119a = r1
            return
    }
}
