package A0;
/* renamed from: A0.h  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0036h {
    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named A() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.PRO_PHOTO_RGB
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean B(android.view.autofill.AutofillValue r0) {
            boolean r0 = r0.isText()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named C() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACES
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean D(android.view.autofill.AutofillValue r0) {
            boolean r0 = r0.isDate()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Bitmap.Config a() {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.RGBA_F16
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Bitmap b(int r6, int r7, android.graphics.Bitmap.Config r8, boolean r9, android.graphics.ColorSpace r10) {
            r0 = 0
            r1 = r6
            r2 = r7
            r3 = r8
            r4 = r9
            r5 = r10
            android.graphics.Bitmap r6 = android.graphics.Bitmap.createBitmap(r0, r1, r2, r3, r4, r5)
            return r6
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named c() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SRGB
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace d(android.graphics.Bitmap r0) {
            android.graphics.ColorSpace r0 = r0.getColorSpace()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.autofill.AutofillId e(android.view.ViewStructure r0) {
            android.view.autofill.AutofillId r0 = r0.getAutofillId()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.autofill.AutofillId f(r0.C0851w r0) {
            android.view.autofill.AutofillId r0 = r0.getAutofillId()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.autofill.AutofillManager g(java.lang.Object r0) {
            android.view.autofill.AutofillManager r0 = (android.view.autofill.AutofillManager) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ android.view.autofill.AutofillValue h(java.lang.Object r0) {
            android.view.autofill.AutofillValue r0 = (android.view.autofill.AutofillValue) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.CharSequence i(android.view.autofill.AutofillValue r0) {
            java.lang.CharSequence r0 = r0.getTextValue()
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.Class j() {
            java.lang.Class<android.view.autofill.AutofillManager> r0 = android.view.autofill.AutofillManager.class
            return r0
    }

    public static /* bridge */ /* synthetic */ void k(android.text.StaticLayout.Builder r0, int r1) {
            r0.setJustificationMode(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void l(android.view.ViewStructure r0, int r1) {
            r0.setAutofillType(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void m(android.view.ViewStructure r0, android.view.autofill.AutofillId r1, int r2) {
            r0.setAutofillId(r1, r2)
            return
    }

    public static /* bridge */ /* synthetic */ void n(android.view.ViewStructure r0, java.lang.String[] r1) {
            r0.setAutofillHints(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void o(android.view.autofill.AutofillManager r0, android.view.autofill.AutofillManager$AutofillCallback r1) {
            r0.unregisterCallback(r1)
            return
    }

    public static /* bridge */ /* synthetic */ void p(r0.C0851w r1) {
            r0 = 1
            r1.setImportantForAutofill(r0)
            return
    }

    public static /* bridge */ /* synthetic */ boolean q(android.graphics.Canvas r0, float r1, float r2, float r3, float r4) {
            boolean r0 = r0.clipOutRect(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean r(android.graphics.Canvas r0, int r1, int r2, int r3, int r4) {
            boolean r0 = r0.clipOutRect(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean s(android.graphics.Canvas r0, android.graphics.Path r1) {
            boolean r0 = r0.clipOutPath(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean t(android.graphics.Canvas r0, android.graphics.Rect r1) {
            boolean r0 = r0.clipOutRect(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean u(android.graphics.Canvas r0, android.graphics.RectF r1) {
            boolean r0 = r0.clipOutRect(r1)
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean v(android.view.autofill.AutofillValue r0) {
            boolean r0 = r0.isToggle()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.Bitmap.Config w() {
            android.graphics.Bitmap$Config r0 = android.graphics.Bitmap.Config.HARDWARE
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named x() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.NTSC_1953
            return r0
    }

    public static /* bridge */ /* synthetic */ void y(android.view.autofill.AutofillManager r0, android.view.autofill.AutofillManager$AutofillCallback r1) {
            r0.registerCallback(r1)
            return
    }

    public static /* bridge */ /* synthetic */ boolean z(android.view.autofill.AutofillValue r0) {
            boolean r0 = r0.isList()
            return r0
    }
}
