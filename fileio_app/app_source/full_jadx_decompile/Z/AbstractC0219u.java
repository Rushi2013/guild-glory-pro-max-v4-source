package Z;
/* renamed from: Z.u  reason: case insensitive filesystem */
/* loaded from: /home/user/fileio_app/apk_extracted/classes.dex */
public abstract /* synthetic */ class AbstractC0219u {
    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named A() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT709
            return r0
    }

    public static /* bridge */ /* synthetic */ double B(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.e
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named C() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.CIE_LAB
            return r0
    }

    public static /* bridge */ /* synthetic */ double D(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.f
            return r0
    }

    public static /* bridge */ /* synthetic */ double a(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.g
            return r0
    }

    public static /* bridge */ /* synthetic */ float b(android.graphics.ColorSpace r1) {
            r0 = 0
            float r1 = r1.getMinValue(r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ int c(android.graphics.ColorSpace.Named r0) {
            int r0 = r0.ordinal()
            return r0
    }

    public static /* bridge */ /* synthetic */ int d(android.graphics.ColorSpace.Rgb r0) {
            int r0 = r0.getId()
            return r0
    }

    public static /* bridge */ /* synthetic */ int e(android.graphics.ColorSpace r0) {
            int r0 = r0.getId()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named f() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.SMPTE_C
            return r0
    }

    public static /* synthetic */ android.graphics.ColorSpace.Rgb.TransferParameters g(double r16, double r18, double r20, double r22, double r24, double r26, double r28) {
            android.graphics.ColorSpace$Rgb$TransferParameters r15 = new android.graphics.ColorSpace$Rgb$TransferParameters
            r0 = r15
            r1 = r16
            r3 = r18
            r5 = r20
            r7 = r22
            r9 = r24
            r11 = r26
            r13 = r28
            r0.<init>(r1, r3, r5, r7, r9, r11, r13)
            return r15
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Rgb.TransferParameters h(android.graphics.ColorSpace.Rgb r0) {
            android.graphics.ColorSpace$Rgb$TransferParameters r0 = r0.getTransferParameters()
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Rgb i(java.lang.Object r0) {
            android.graphics.ColorSpace$Rgb r0 = (android.graphics.ColorSpace.Rgb) r0
            return r0
    }

    public static /* synthetic */ android.graphics.ColorSpace.Rgb j(java.lang.String r9, float[] r10, float[] r11, Z.w r12, Z.w r13, float r14, float r15) {
            android.graphics.ColorSpace$Rgb r8 = new android.graphics.ColorSpace$Rgb
            r0 = r8
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r5 = r13
            r6 = r14
            r7 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return r8
    }

    public static /* synthetic */ android.graphics.ColorSpace.Rgb k(java.lang.String r1, float[] r2, float[] r3, android.graphics.ColorSpace.Rgb.TransferParameters r4) {
            android.graphics.ColorSpace$Rgb r0 = new android.graphics.ColorSpace$Rgb
            r0.<init>(r1, r2, r3, r4)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace l(android.graphics.ColorSpace.Named r0) {
            android.graphics.ColorSpace r0 = android.graphics.ColorSpace.get(r0)
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace m(java.lang.Object r0) {
            android.graphics.ColorSpace r0 = (android.graphics.ColorSpace) r0
            return r0
    }

    public static /* bridge */ /* synthetic */ java.lang.String n(android.graphics.ColorSpace.Rgb r0) {
            java.lang.String r0 = r0.getName()
            return r0
    }

    public static /* bridge */ /* synthetic */ boolean o(java.lang.Object r0) {
            boolean r0 = r0 instanceof android.graphics.ColorSpace.Rgb
            return r0
    }

    public static /* bridge */ /* synthetic */ float[] p(android.graphics.ColorSpace.Rgb r0) {
            float[] r0 = r0.getWhitePoint()
            return r0
    }

    public static /* bridge */ /* synthetic */ double q(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.a
            return r0
    }

    public static /* bridge */ /* synthetic */ float r(android.graphics.ColorSpace r1) {
            r0 = 0
            float r1 = r1.getMaxValue(r0)
            return r1
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named s() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ACESCG
            return r0
    }

    public static /* bridge */ /* synthetic */ float[] t(android.graphics.ColorSpace.Rgb r0) {
            float[] r0 = r0.getPrimaries()
            return r0
    }

    public static /* bridge */ /* synthetic */ double u(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.b
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named v() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.ADOBE_RGB
            return r0
    }

    public static /* bridge */ /* synthetic */ float[] w(android.graphics.ColorSpace.Rgb r0) {
            float[] r0 = r0.getTransform()
            return r0
    }

    public static /* bridge */ /* synthetic */ double x(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.c
            return r0
    }

    public static /* bridge */ /* synthetic */ android.graphics.ColorSpace.Named y() {
            android.graphics.ColorSpace$Named r0 = android.graphics.ColorSpace.Named.BT2020
            return r0
    }

    public static /* bridge */ /* synthetic */ double z(android.graphics.ColorSpace.Rgb.TransferParameters r2) {
            double r0 = r2.d
            return r0
    }
}
