package n;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class I extends android.widget.EdgeEffect {

    /* renamed from: a  reason: collision with root package name */
    public final float f4953a;

    /* renamed from: b  reason: collision with root package name */
    public float f4954b;

    public I(android.content.Context r2) {
            r1 = this;
            r1.<init>(r2)
            L0.d r2 = i0.c.a(r2)
            r0 = 1
            float r0 = (float) r0
            float r2 = r2.f1904d
            float r2 = r2 * r0
            r1.f4953a = r2
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onAbsorb(int r2) {
            r1 = this;
            r0 = 0
            r1.f4954b = r0
            super.onAbsorb(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r2) {
            r1 = this;
            r0 = 0
            r1.f4954b = r0
            super.onPull(r2)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onPull(float r2, float r3) {
            r1 = this;
            r0 = 0
            r1.f4954b = r0
            super.onPull(r2, r3)
            return
    }

    @Override // android.widget.EdgeEffect
    public final void onRelease() {
            r1 = this;
            r0 = 0
            r1.f4954b = r0
            super.onRelease()
            return
    }
}
