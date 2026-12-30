package Z0;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public final class a extends android.text.style.ClickableSpan {

    /* renamed from: a  reason: collision with root package name */
    public final int f3296a;

    /* renamed from: b  reason: collision with root package name */
    public final Z0.e f3297b;

    /* renamed from: c  reason: collision with root package name */
    public final int f3298c;

    public a(int r1, Z0.e r2, int r3) {
            r0 = this;
            r0.<init>()
            r0.f3296a = r1
            r0.f3297b = r2
            r0.f3298c = r3
            return
    }

    @Override // android.text.style.ClickableSpan
    public final void onClick(android.view.View r3) {
            r2 = this;
            android.os.Bundle r3 = new android.os.Bundle
            r3.<init>()
            java.lang.String r0 = "ACCESSIBILITY_CLICKABLE_SPAN_ID"
            int r1 = r2.f3296a
            r3.putInt(r0, r1)
            Z0.e r0 = r2.f3297b
            android.view.accessibility.AccessibilityNodeInfo r0 = r0.f3310a
            int r1 = r2.f3298c
            r0.performAction(r1, r3)
            return
    }
}
