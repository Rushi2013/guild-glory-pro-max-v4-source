package Z;
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class v {
    public static /* synthetic */ android.app.NotificationChannel a() {
            android.app.NotificationChannel r0 = new android.app.NotificationChannel
            java.lang.String r1 = "develop_by_suresh_engine"
            java.lang.String r2 = "Glory Bot"
            r3 = 2
            r0.<init>(r1, r2, r3)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named b() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_XYZ
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction c() {
            android.view.accessibility.AccessibilityNodeInfo$AccessibilityAction r0 = android.view.accessibility.AccessibilityNodeInfo.AccessibilityAction.ACTION_MOVE_WINDOW
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.autofill.AutofillId d(java.lang.Object r0) {
            android.view.autofill.AutofillId r0 = (android.view.autofill.AutofillId) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.function.DoubleUnaryOperator e(android.graphics.ColorSpace.Rgb r0) {
            java.util.function.DoubleUnaryOperator r0 = r0.getEotf()
            return r0
    }

    public static /* synthetic */ void f() {
            android.graphics.ColorSpace$Rgb$TransferParameters r0 = new android.graphics.ColorSpace$Rgb$TransferParameters
            return
    }

    public static /* bridge */ /* synthetic */ void g(android.app.NotificationChannel r1) {
            java.lang.String r0 = "Keeps the bot alive while the app is backgrounded"
            r1.setDescription(r0)
            return
    }

    public static /* bridge */ /* synthetic */ void h(android.app.NotificationManager r0, android.app.NotificationChannel r1) {
            r0.createNotificationChannel(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void i(android.view.View r0, int r1) {
            r0.setFocusable(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void j(android.view.View r0, boolean r1) {
            r0.setDefaultFocusHighlightEnabled(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void k(android.view.ViewParent r0, r0.C0851w r1, r0.C0851w r2) {
            r0.onDescendantInvalidated(r1, r2)
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.view.accessibility.AccessibilityNodeInfo r0, java.util.ArrayList r1) {
            r0.setAvailableExtraData(r1)
            return
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named m() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DCI_P3
            return r0
    }

    public static /* bridge */ /* synthetic */ java.util.function.DoubleUnaryOperator n(android.graphics.ColorSpace.Rgb r0) {
            java.util.function.DoubleUnaryOperator r0 = r0.getOetf()
            return r0
    }

    public static /* synthetic */ void o() {
            android.graphics.ColorSpace$Rgb r0 = new android.graphics.ColorSpace$Rgb
            return
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named p() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.DISPLAY_P3
            return r0
    }

    public static /* synthetic */ void q() {
            android.app.NotificationChannel r0 = new android.app.NotificationChannel
            return
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named r() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.EXTENDED_SRGB
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named s() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_EXTENDED_SRGB
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named t() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.LINEAR_SRGB
            return r0
    }
}
