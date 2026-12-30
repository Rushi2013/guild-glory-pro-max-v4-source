package V;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends android.view.View.DragShadowBuilder {

    /* renamed from: a  reason: collision with root package name */
    public final L0.c f2998a;

    /* renamed from: b  reason: collision with root package name */
    public final long f2999b;

    /* renamed from: c  reason: collision with root package name */
    public final kotlin.jvm.functions.Function1 f3000c;

    public a(L0.c r1, long r2, kotlin.jvm.functions.Function1 r4) {
            r0 = this;
            r0.<init>()
            r0.f2998a = r1
            r0.f2999b = r2
            r0.f3000c = r4
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onDrawShadow(android.graphics.Canvas r11) {
            r10 = this;
            b0.b r0 = new b0.b
            r0.<init>()
            L0.k r1 = L0.k.f1917d
            android.graphics.Canvas r2 = Z.AbstractC0203d.f3260a
            Z.c r2 = new Z.c
            r2.<init>()
            r2.f3257a = r11
            b0.a r11 = r0.f3753d
            L0.b r3 = r11.f3749a
            L0.k r4 = r11.f3750b
            Z.p r5 = r11.f3751c
            long r6 = r11.f3752d
            L0.c r8 = r10.f2998a
            r11.f3749a = r8
            r11.f3750b = r1
            r11.f3751c = r2
            long r8 = r10.f2999b
            r11.f3752d = r8
            r2.h()
            kotlin.jvm.functions.Function1 r1 = r10.f3000c
            r1.invoke(r0)
            r2.b()
            r11.f3749a = r3
            r11.f3750b = r4
            r11.f3751c = r5
            r11.f3752d = r6
            return
    }

    @Override // android.view.View.DragShadowBuilder
    public final void onProvideShadowMetrics(android.graphics.Point r6, android.graphics.Point r7) {
            r5 = this;
            long r0 = r5.f2999b
            float r2 = Y.i.d(r0)
            L0.c r3 = r5.f2998a
            float r4 = r3.b()
            float r2 = r2 / r4
            int r2 = r3.k(r2)
            float r0 = Y.i.b(r0)
            float r1 = r3.b()
            float r0 = r0 / r1
            int r0 = r3.k(r0)
            r6.set(r2, r0)
            int r0 = r6.x
            int r0 = r0 / 2
            int r6 = r6.y
            int r6 = r6 / 2
            r7.set(r0, r6)
            return
    }
}
