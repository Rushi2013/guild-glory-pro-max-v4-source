package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public class f0 implements n.d0 {

    /* renamed from: a  reason: collision with root package name */
    public final android.widget.Magnifier f5033a;

    public f0(android.widget.Magnifier r1) {
            r0 = this;
            r0.<init>()
            r0.f5033a = r1
            return
    }

    @Override // n.d0
    public void a(long r1, long r3, float r5) {
            r0 = this;
            android.widget.Magnifier r3 = r0.f5033a
            float r4 = Y.c.d(r1)
            float r1 = Y.c.e(r1)
            r3.show(r4, r1)
            return
    }

    public final void b() {
            r1 = this;
            android.widget.Magnifier r0 = r1.f5033a
            r0.dismiss()
            return
    }

    public final long c() {
            r2 = this;
            android.widget.Magnifier r0 = r2.f5033a
            int r0 = r0.getWidth()
            android.widget.Magnifier r1 = r2.f5033a
            int r1 = r1.getHeight()
            long r0 = i0.c.c(r0, r1)
            return r0
    }

    public final void d() {
            r1 = this;
            android.widget.Magnifier r0 = r1.f5033a
            r0.update()
            return
    }
}
