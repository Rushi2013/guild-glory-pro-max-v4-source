package androidx.compose.ui.graphics.colorspace;
/* compiled from: ColorModel.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00172\u00020\u0001:\u0001\u0017B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u000bJ\u000f\u0010\u0013\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016R\u001a\u0010\u0006\u001a\u00020\u00078GX\u0087\u0004¢\u0006\f\u0012\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel;", "", "packedValue", "", "constructor-impl", "(J)J", "componentCount", "", "getComponentCount$annotations", "()V", "getComponentCount-impl", "(J)I", "equals", "", "other", "equals-impl", "(JLjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(J)Ljava/lang/String;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ColorModel {
    private static final long Cmyk = 0;
    public static final androidx.compose.ui.graphics.colorspace.ColorModel.Companion Companion = null;
    private static final long Lab = 0;
    private static final long Rgb = 0;
    private static final long Xyz = 0;
    private final long packedValue;

    /* compiled from: ColorModel.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000e"}, d2 = {"Landroidx/compose/ui/graphics/colorspace/ColorModel$Companion;", "", "()V", "Cmyk", "Landroidx/compose/ui/graphics/colorspace/ColorModel;", "getCmyk-xdoWZVw", "()J", "J", "Lab", "getLab-xdoWZVw", "Rgb", "getRgb-xdoWZVw", "Xyz", "getXyz-xdoWZVw", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public /* synthetic */ Companion(kotlin.jvm.internal.DefaultConstructorMarker r1) {
                r0 = this;
                r0.<init>()
                return
        }

        /* renamed from: getCmyk-xdoWZVw  reason: not valid java name */
        public final long m4252getCmykxdoWZVw() {
                r2 = this;
                long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.access$getCmyk$cp()
                return r0
        }

        /* renamed from: getLab-xdoWZVw  reason: not valid java name */
        public final long m4253getLabxdoWZVw() {
                r2 = this;
                long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.access$getLab$cp()
                return r0
        }

        /* renamed from: getRgb-xdoWZVw  reason: not valid java name */
        public final long m4254getRgbxdoWZVw() {
                r2 = this;
                long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.access$getRgb$cp()
                return r0
        }

        /* renamed from: getXyz-xdoWZVw  reason: not valid java name */
        public final long m4255getXyzxdoWZVw() {
                r2 = this;
                long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.access$getXyz$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.colorspace.ColorModel$Companion r0 = new androidx.compose.ui.graphics.colorspace.ColorModel$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.colorspace.ColorModel.Companion = r0
            r0 = 3
            long r0 = (long) r0
            r2 = 32
            long r3 = r0 << r2
            r5 = 0
            long r5 = (long) r5
            r7 = 4294967295(0xffffffff, double:2.1219957905E-314)
            long r5 = r5 & r7
            long r5 = r5 | r3
            long r5 = m4245constructorimpl(r5)
            androidx.compose.ui.graphics.colorspace.ColorModel.Rgb = r5
            r5 = 1
            long r5 = (long) r5
            long r5 = r5 & r7
            long r5 = r5 | r3
            long r5 = m4245constructorimpl(r5)
            androidx.compose.ui.graphics.colorspace.ColorModel.Xyz = r5
            r5 = 2
            long r5 = (long) r5
            long r5 = r5 & r7
            long r3 = r3 | r5
            long r3 = m4245constructorimpl(r3)
            androidx.compose.ui.graphics.colorspace.ColorModel.Lab = r3
            r3 = 4
            long r3 = (long) r3
            long r2 = r3 << r2
            long r0 = r0 & r7
            long r0 = r0 | r2
            long r0 = m4245constructorimpl(r0)
            androidx.compose.ui.graphics.colorspace.ColorModel.Cmyk = r0
            return
    }

    private /* synthetic */ ColorModel(long r1) {
            r0 = this;
            r0.<init>()
            r0.packedValue = r1
            return
    }

    public static final /* synthetic */ long access$getCmyk$cp() {
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Cmyk
            return r0
    }

    public static final /* synthetic */ long access$getLab$cp() {
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Lab
            return r0
    }

    public static final /* synthetic */ long access$getRgb$cp() {
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Rgb
            return r0
    }

    public static final /* synthetic */ long access$getXyz$cp() {
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Xyz
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.colorspace.ColorModel m4244boximpl(long r1) {
            androidx.compose.ui.graphics.colorspace.ColorModel r0 = new androidx.compose.ui.graphics.colorspace.ColorModel
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static long m4245constructorimpl(long r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4246equalsimpl(long r4, java.lang.Object r6) {
            boolean r0 = r6 instanceof androidx.compose.ui.graphics.colorspace.ColorModel
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.colorspace.ColorModel r6 = (androidx.compose.ui.graphics.colorspace.ColorModel) r6
            long r2 = r6.m4251unboximpl()
            int r4 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r4 == 0) goto L11
            return r1
        L11:
            r4 = 1
            return r4
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4247equalsimpl0(long r0, long r2) {
            int r0 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r0 != 0) goto L6
            r0 = 1
            goto L7
        L6:
            r0 = 0
        L7:
            return r0
    }

    public static /* synthetic */ void getComponentCount$annotations() {
            return
    }

    /* renamed from: getComponentCount-impl  reason: not valid java name */
    public static final int m4248getComponentCountimpl(long r1) {
            r0 = 32
            long r1 = r1 >> r0
            int r1 = (int) r1
            return r1
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4249hashCodeimpl(long r0) {
            int r0 = java.lang.Long.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4250toStringimpl(long r2) {
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Rgb
            boolean r0 = m4247equalsimpl0(r2, r0)
            if (r0 == 0) goto Lb
            java.lang.String r2 = "Rgb"
            goto L2e
        Lb:
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Xyz
            boolean r0 = m4247equalsimpl0(r2, r0)
            if (r0 == 0) goto L16
            java.lang.String r2 = "Xyz"
            goto L2e
        L16:
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Lab
            boolean r0 = m4247equalsimpl0(r2, r0)
            if (r0 == 0) goto L21
            java.lang.String r2 = "Lab"
            goto L2e
        L21:
            long r0 = androidx.compose.ui.graphics.colorspace.ColorModel.Cmyk
            boolean r2 = m4247equalsimpl0(r2, r0)
            if (r2 == 0) goto L2c
            java.lang.String r2 = "Cmyk"
            goto L2e
        L2c:
            java.lang.String r2 = "Unknown"
        L2e:
            return r2
    }

    public boolean equals(java.lang.Object r3) {
            r2 = this;
            long r0 = r2.packedValue
            boolean r3 = m4246equalsimpl(r0, r3)
            return r3
    }

    public int hashCode() {
            r2 = this;
            long r0 = r2.packedValue
            int r0 = m4249hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            long r0 = r2.packedValue
            java.lang.String r0 = m4250toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ long m4251unboximpl() {
            r2 = this;
            long r0 = r2.packedValue
            return r0
    }
}
