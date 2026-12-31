package androidx.compose.ui.graphics;
/* compiled from: ImageBitmap.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\b\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u0005J\u000f\u0010\u000f\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u0088\u0001\u0002¨\u0006\u0014"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmapConfig;", "", "value", "", "constructor-impl", "(I)I", "getValue", "()I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImageBitmapConfig {
    private static final int Alpha8 = 0;
    private static final int Argb8888 = 0;
    public static final androidx.compose.ui.graphics.ImageBitmapConfig.Companion Companion = null;
    private static final int F16 = 0;
    private static final int Gpu = 0;
    private static final int Rgb565 = 0;
    private final int value;

    /* compiled from: ImageBitmap.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0010"}, d2 = {"Landroidx/compose/ui/graphics/ImageBitmapConfig$Companion;", "", "()V", "Alpha8", "Landroidx/compose/ui/graphics/ImageBitmapConfig;", "getAlpha8-_sVssgQ", "()I", "I", "Argb8888", "getArgb8888-_sVssgQ", "F16", "getF16-_sVssgQ", "Gpu", "getGpu-_sVssgQ", "Rgb565", "getRgb565-_sVssgQ", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getAlpha8-_sVssgQ  reason: not valid java name */
        public final int m4060getAlpha8_sVssgQ() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.access$getAlpha8$cp()
                return r0
        }

        /* renamed from: getArgb8888-_sVssgQ  reason: not valid java name */
        public final int m4061getArgb8888_sVssgQ() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.access$getArgb8888$cp()
                return r0
        }

        /* renamed from: getF16-_sVssgQ  reason: not valid java name */
        public final int m4062getF16_sVssgQ() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.access$getF16$cp()
                return r0
        }

        /* renamed from: getGpu-_sVssgQ  reason: not valid java name */
        public final int m4063getGpu_sVssgQ() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.access$getGpu$cp()
                return r0
        }

        /* renamed from: getRgb565-_sVssgQ  reason: not valid java name */
        public final int m4064getRgb565_sVssgQ() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.access$getRgb565$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.ImageBitmapConfig$Companion r0 = new androidx.compose.ui.graphics.ImageBitmapConfig$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.ImageBitmapConfig.Companion = r0
            r0 = 0
            int r0 = m4054constructorimpl(r0)
            androidx.compose.ui.graphics.ImageBitmapConfig.Argb8888 = r0
            r0 = 1
            int r0 = m4054constructorimpl(r0)
            androidx.compose.ui.graphics.ImageBitmapConfig.Alpha8 = r0
            r0 = 2
            int r0 = m4054constructorimpl(r0)
            androidx.compose.ui.graphics.ImageBitmapConfig.Rgb565 = r0
            r0 = 3
            int r0 = m4054constructorimpl(r0)
            androidx.compose.ui.graphics.ImageBitmapConfig.F16 = r0
            r0 = 4
            int r0 = m4054constructorimpl(r0)
            androidx.compose.ui.graphics.ImageBitmapConfig.Gpu = r0
            return
    }

    private /* synthetic */ ImageBitmapConfig(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getAlpha8$cp() {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Alpha8
            return r0
    }

    public static final /* synthetic */ int access$getArgb8888$cp() {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Argb8888
            return r0
    }

    public static final /* synthetic */ int access$getF16$cp() {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.F16
            return r0
    }

    public static final /* synthetic */ int access$getGpu$cp() {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Gpu
            return r0
    }

    public static final /* synthetic */ int access$getRgb565$cp() {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Rgb565
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.ImageBitmapConfig m4053boximpl(int r1) {
            androidx.compose.ui.graphics.ImageBitmapConfig r0 = new androidx.compose.ui.graphics.ImageBitmapConfig
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m4054constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m4055equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.ImageBitmapConfig
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.ImageBitmapConfig r3 = (androidx.compose.ui.graphics.ImageBitmapConfig) r3
            int r3 = r3.m4059unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m4056equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m4057hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m4058toStringimpl(int r1) {
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Argb8888
            boolean r0 = m4056equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb
            java.lang.String r1 = "Argb8888"
            goto L39
        Lb:
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Alpha8
            boolean r0 = m4056equalsimpl0(r1, r0)
            if (r0 == 0) goto L16
            java.lang.String r1 = "Alpha8"
            goto L39
        L16:
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Rgb565
            boolean r0 = m4056equalsimpl0(r1, r0)
            if (r0 == 0) goto L21
            java.lang.String r1 = "Rgb565"
            goto L39
        L21:
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.F16
            boolean r0 = m4056equalsimpl0(r1, r0)
            if (r0 == 0) goto L2c
            java.lang.String r1 = "F16"
            goto L39
        L2c:
            int r0 = androidx.compose.ui.graphics.ImageBitmapConfig.Gpu
            boolean r1 = m4056equalsimpl0(r1, r0)
            if (r1 == 0) goto L37
            java.lang.String r1 = "Gpu"
            goto L39
        L37:
            java.lang.String r1 = "Unknown"
        L39:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m4055equalsimpl(r0, r2)
            return r2
    }

    public final int getValue() {
            r1 = this;
            int r0 = r1.value
            return r0
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m4057hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m4058toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m4059unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
