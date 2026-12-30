package b;
/* renamed from: b.a  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class C0262a {

    /* renamed from: a  reason: collision with root package name */
    public static final b.C0262a f3711a = null;

    static {
            b.a r0 = new b.a
            r0.<init>()
            b.C0262a.f3711a = r0
            return
    }

    public final android.window.BackEvent a(float r2, float r3, float r4, int r5) {
            r1 = this;
            android.window.BackEvent r0 = new android.window.BackEvent
            r0.<init>(r2, r3, r4, r5)
            return r0
    }

    public final float b(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r2, r0)
            float r2 = r2.getProgress()
            return r2
    }

    public final int c(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r2, r0)
            int r2 = r2.getSwipeEdge()
            return r2
    }

    public final float d(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r2, r0)
            float r2 = r2.getTouchX()
            return r2
    }

    public final float e(android.window.BackEvent r2) {
            r1 = this;
            java.lang.String r0 = "backEvent"
            D1.i.e(r2, r0)
            float r2 = r2.getTouchY()
            return r2
    }
}
