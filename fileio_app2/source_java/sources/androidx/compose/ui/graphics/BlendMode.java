package androidx.compose.ui.graphics;
/* compiled from: BlendMode.kt */
@kotlin.Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0087@\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0011\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\f\u0010\u0005J\u000f\u0010\r\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u00020\u0003¨\u0006\u0012"}, d2 = {"Landroidx/compose/ui/graphics/BlendMode;", "", "value", "", "constructor-impl", "(I)I", "equals", "", "other", "equals-impl", "(ILjava/lang/Object;)Z", "hashCode", "hashCode-impl", "toString", "", "toString-impl", "(I)Ljava/lang/String;", "Companion", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
@kotlin.jvm.JvmInline
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class BlendMode {
    private static final int Clear = 0;
    private static final int Color = 0;
    private static final int ColorBurn = 0;
    private static final int ColorDodge = 0;
    public static final androidx.compose.ui.graphics.BlendMode.Companion Companion = null;
    private static final int Darken = 0;
    private static final int Difference = 0;
    private static final int Dst = 0;
    private static final int DstAtop = 0;
    private static final int DstIn = 0;
    private static final int DstOut = 0;
    private static final int DstOver = 0;
    private static final int Exclusion = 0;
    private static final int Hardlight = 0;
    private static final int Hue = 0;
    private static final int Lighten = 0;
    private static final int Luminosity = 0;
    private static final int Modulate = 0;
    private static final int Multiply = 0;
    private static final int Overlay = 0;
    private static final int Plus = 0;
    private static final int Saturation = 0;
    private static final int Screen = 0;
    private static final int Softlight = 0;
    private static final int Src = 0;
    private static final int SrcAtop = 0;
    private static final int SrcIn = 0;
    private static final int SrcOut = 0;
    private static final int SrcOver = 0;
    private static final int Xor = 0;
    private final int value;

    /* compiled from: BlendMode.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b<\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0019\u0010\b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\t\u0010\u0006R\u0019\u0010\n\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000b\u0010\u0006R\u0019\u0010\f\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006R\u0019\u0010\u000e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u000f\u0010\u0006R\u0019\u0010\u0010\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0011\u0010\u0006R\u0019\u0010\u0012\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0013\u0010\u0006R\u0019\u0010\u0014\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0015\u0010\u0006R\u0019\u0010\u0016\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0017\u0010\u0006R\u0019\u0010\u0018\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0019\u0010\u0006R\u0019\u0010\u001a\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001b\u0010\u0006R\u0019\u0010\u001c\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001d\u0010\u0006R\u0019\u0010\u001e\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u001f\u0010\u0006R\u0019\u0010 \u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b!\u0010\u0006R\u0019\u0010\"\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b#\u0010\u0006R\u0019\u0010$\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b%\u0010\u0006R\u0019\u0010&\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b'\u0010\u0006R\u0019\u0010(\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b)\u0010\u0006R\u0019\u0010*\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b+\u0010\u0006R\u0019\u0010,\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b-\u0010\u0006R\u0019\u0010.\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b/\u0010\u0006R\u0019\u00100\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b1\u0010\u0006R\u0019\u00102\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b3\u0010\u0006R\u0019\u00104\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b5\u0010\u0006R\u0019\u00106\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b7\u0010\u0006R\u0019\u00108\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b9\u0010\u0006R\u0019\u0010:\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b;\u0010\u0006R\u0019\u0010<\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b=\u0010\u0006R\u0019\u0010>\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b?\u0010\u0006\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006@"}, d2 = {"Landroidx/compose/ui/graphics/BlendMode$Companion;", "", "()V", "Clear", "Landroidx/compose/ui/graphics/BlendMode;", "getClear-0nO6VwU", "()I", "I", "Color", "getColor-0nO6VwU", "ColorBurn", "getColorBurn-0nO6VwU", "ColorDodge", "getColorDodge-0nO6VwU", "Darken", "getDarken-0nO6VwU", "Difference", "getDifference-0nO6VwU", "Dst", "getDst-0nO6VwU", "DstAtop", "getDstAtop-0nO6VwU", "DstIn", "getDstIn-0nO6VwU", "DstOut", "getDstOut-0nO6VwU", "DstOver", "getDstOver-0nO6VwU", "Exclusion", "getExclusion-0nO6VwU", "Hardlight", "getHardlight-0nO6VwU", "Hue", "getHue-0nO6VwU", "Lighten", "getLighten-0nO6VwU", "Luminosity", "getLuminosity-0nO6VwU", "Modulate", "getModulate-0nO6VwU", "Multiply", "getMultiply-0nO6VwU", "Overlay", "getOverlay-0nO6VwU", "Plus", "getPlus-0nO6VwU", "Saturation", "getSaturation-0nO6VwU", "Screen", "getScreen-0nO6VwU", "Softlight", "getSoftlight-0nO6VwU", "Src", "getSrc-0nO6VwU", "SrcAtop", "getSrcAtop-0nO6VwU", "SrcIn", "getSrcIn-0nO6VwU", "SrcOut", "getSrcOut-0nO6VwU", "SrcOver", "getSrcOver-0nO6VwU", "Xor", "getXor-0nO6VwU", "ui-graphics_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        /* renamed from: getClear-0nO6VwU  reason: not valid java name */
        public final int m3755getClear0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getClear$cp()
                return r0
        }

        /* renamed from: getColor-0nO6VwU  reason: not valid java name */
        public final int m3756getColor0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getColor$cp()
                return r0
        }

        /* renamed from: getColorBurn-0nO6VwU  reason: not valid java name */
        public final int m3757getColorBurn0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getColorBurn$cp()
                return r0
        }

        /* renamed from: getColorDodge-0nO6VwU  reason: not valid java name */
        public final int m3758getColorDodge0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getColorDodge$cp()
                return r0
        }

        /* renamed from: getDarken-0nO6VwU  reason: not valid java name */
        public final int m3759getDarken0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDarken$cp()
                return r0
        }

        /* renamed from: getDifference-0nO6VwU  reason: not valid java name */
        public final int m3760getDifference0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDifference$cp()
                return r0
        }

        /* renamed from: getDst-0nO6VwU  reason: not valid java name */
        public final int m3761getDst0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDst$cp()
                return r0
        }

        /* renamed from: getDstAtop-0nO6VwU  reason: not valid java name */
        public final int m3762getDstAtop0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDstAtop$cp()
                return r0
        }

        /* renamed from: getDstIn-0nO6VwU  reason: not valid java name */
        public final int m3763getDstIn0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDstIn$cp()
                return r0
        }

        /* renamed from: getDstOut-0nO6VwU  reason: not valid java name */
        public final int m3764getDstOut0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDstOut$cp()
                return r0
        }

        /* renamed from: getDstOver-0nO6VwU  reason: not valid java name */
        public final int m3765getDstOver0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getDstOver$cp()
                return r0
        }

        /* renamed from: getExclusion-0nO6VwU  reason: not valid java name */
        public final int m3766getExclusion0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getExclusion$cp()
                return r0
        }

        /* renamed from: getHardlight-0nO6VwU  reason: not valid java name */
        public final int m3767getHardlight0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getHardlight$cp()
                return r0
        }

        /* renamed from: getHue-0nO6VwU  reason: not valid java name */
        public final int m3768getHue0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getHue$cp()
                return r0
        }

        /* renamed from: getLighten-0nO6VwU  reason: not valid java name */
        public final int m3769getLighten0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getLighten$cp()
                return r0
        }

        /* renamed from: getLuminosity-0nO6VwU  reason: not valid java name */
        public final int m3770getLuminosity0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getLuminosity$cp()
                return r0
        }

        /* renamed from: getModulate-0nO6VwU  reason: not valid java name */
        public final int m3771getModulate0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getModulate$cp()
                return r0
        }

        /* renamed from: getMultiply-0nO6VwU  reason: not valid java name */
        public final int m3772getMultiply0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getMultiply$cp()
                return r0
        }

        /* renamed from: getOverlay-0nO6VwU  reason: not valid java name */
        public final int m3773getOverlay0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getOverlay$cp()
                return r0
        }

        /* renamed from: getPlus-0nO6VwU  reason: not valid java name */
        public final int m3774getPlus0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getPlus$cp()
                return r0
        }

        /* renamed from: getSaturation-0nO6VwU  reason: not valid java name */
        public final int m3775getSaturation0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSaturation$cp()
                return r0
        }

        /* renamed from: getScreen-0nO6VwU  reason: not valid java name */
        public final int m3776getScreen0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getScreen$cp()
                return r0
        }

        /* renamed from: getSoftlight-0nO6VwU  reason: not valid java name */
        public final int m3777getSoftlight0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSoftlight$cp()
                return r0
        }

        /* renamed from: getSrc-0nO6VwU  reason: not valid java name */
        public final int m3778getSrc0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSrc$cp()
                return r0
        }

        /* renamed from: getSrcAtop-0nO6VwU  reason: not valid java name */
        public final int m3779getSrcAtop0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSrcAtop$cp()
                return r0
        }

        /* renamed from: getSrcIn-0nO6VwU  reason: not valid java name */
        public final int m3780getSrcIn0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSrcIn$cp()
                return r0
        }

        /* renamed from: getSrcOut-0nO6VwU  reason: not valid java name */
        public final int m3781getSrcOut0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSrcOut$cp()
                return r0
        }

        /* renamed from: getSrcOver-0nO6VwU  reason: not valid java name */
        public final int m3782getSrcOver0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getSrcOver$cp()
                return r0
        }

        /* renamed from: getXor-0nO6VwU  reason: not valid java name */
        public final int m3783getXor0nO6VwU() {
                r1 = this;
                int r0 = androidx.compose.ui.graphics.BlendMode.access$getXor$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.graphics.BlendMode$Companion r0 = new androidx.compose.ui.graphics.BlendMode$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.graphics.BlendMode.Companion = r0
            r0 = 0
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Clear = r0
            r0 = 1
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Src = r0
            r0 = 2
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Dst = r0
            r0 = 3
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.SrcOver = r0
            r0 = 4
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.DstOver = r0
            r0 = 5
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.SrcIn = r0
            r0 = 6
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.DstIn = r0
            r0 = 7
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.SrcOut = r0
            r0 = 8
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.DstOut = r0
            r0 = 9
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.SrcAtop = r0
            r0 = 10
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.DstAtop = r0
            r0 = 11
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Xor = r0
            r0 = 12
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Plus = r0
            r0 = 13
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Modulate = r0
            r0 = 14
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Screen = r0
            r0 = 15
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Overlay = r0
            r0 = 16
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Darken = r0
            r0 = 17
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Lighten = r0
            r0 = 18
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.ColorDodge = r0
            r0 = 19
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.ColorBurn = r0
            r0 = 20
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Hardlight = r0
            r0 = 21
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Softlight = r0
            r0 = 22
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Difference = r0
            r0 = 23
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Exclusion = r0
            r0 = 24
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Multiply = r0
            r0 = 25
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Hue = r0
            r0 = 26
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Saturation = r0
            r0 = 27
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Color = r0
            r0 = 28
            int r0 = m3749constructorimpl(r0)
            androidx.compose.ui.graphics.BlendMode.Luminosity = r0
            return
    }

    private /* synthetic */ BlendMode(int r1) {
            r0 = this;
            r0.<init>()
            r0.value = r1
            return
    }

    public static final /* synthetic */ int access$getClear$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Clear
            return r0
    }

    public static final /* synthetic */ int access$getColor$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Color
            return r0
    }

    public static final /* synthetic */ int access$getColorBurn$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.ColorBurn
            return r0
    }

    public static final /* synthetic */ int access$getColorDodge$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.ColorDodge
            return r0
    }

    public static final /* synthetic */ int access$getDarken$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Darken
            return r0
    }

    public static final /* synthetic */ int access$getDifference$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Difference
            return r0
    }

    public static final /* synthetic */ int access$getDst$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Dst
            return r0
    }

    public static final /* synthetic */ int access$getDstAtop$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.DstAtop
            return r0
    }

    public static final /* synthetic */ int access$getDstIn$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.DstIn
            return r0
    }

    public static final /* synthetic */ int access$getDstOut$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.DstOut
            return r0
    }

    public static final /* synthetic */ int access$getDstOver$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.DstOver
            return r0
    }

    public static final /* synthetic */ int access$getExclusion$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Exclusion
            return r0
    }

    public static final /* synthetic */ int access$getHardlight$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Hardlight
            return r0
    }

    public static final /* synthetic */ int access$getHue$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Hue
            return r0
    }

    public static final /* synthetic */ int access$getLighten$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Lighten
            return r0
    }

    public static final /* synthetic */ int access$getLuminosity$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Luminosity
            return r0
    }

    public static final /* synthetic */ int access$getModulate$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Modulate
            return r0
    }

    public static final /* synthetic */ int access$getMultiply$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Multiply
            return r0
    }

    public static final /* synthetic */ int access$getOverlay$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Overlay
            return r0
    }

    public static final /* synthetic */ int access$getPlus$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Plus
            return r0
    }

    public static final /* synthetic */ int access$getSaturation$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Saturation
            return r0
    }

    public static final /* synthetic */ int access$getScreen$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Screen
            return r0
    }

    public static final /* synthetic */ int access$getSoftlight$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Softlight
            return r0
    }

    public static final /* synthetic */ int access$getSrc$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Src
            return r0
    }

    public static final /* synthetic */ int access$getSrcAtop$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcAtop
            return r0
    }

    public static final /* synthetic */ int access$getSrcIn$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcIn
            return r0
    }

    public static final /* synthetic */ int access$getSrcOut$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcOut
            return r0
    }

    public static final /* synthetic */ int access$getSrcOver$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcOver
            return r0
    }

    public static final /* synthetic */ int access$getXor$cp() {
            int r0 = androidx.compose.ui.graphics.BlendMode.Xor
            return r0
    }

    /* renamed from: box-impl  reason: not valid java name */
    public static final /* synthetic */ androidx.compose.ui.graphics.BlendMode m3748boximpl(int r1) {
            androidx.compose.ui.graphics.BlendMode r0 = new androidx.compose.ui.graphics.BlendMode
            r0.<init>(r1)
            return r0
    }

    /* renamed from: constructor-impl  reason: not valid java name */
    public static int m3749constructorimpl(int r0) {
            return r0
    }

    /* renamed from: equals-impl  reason: not valid java name */
    public static boolean m3750equalsimpl(int r2, java.lang.Object r3) {
            boolean r0 = r3 instanceof androidx.compose.ui.graphics.BlendMode
            r1 = 0
            if (r0 != 0) goto L6
            return r1
        L6:
            androidx.compose.ui.graphics.BlendMode r3 = (androidx.compose.ui.graphics.BlendMode) r3
            int r3 = r3.m3754unboximpl()
            if (r2 == r3) goto Lf
            return r1
        Lf:
            r2 = 1
            return r2
    }

    /* renamed from: equals-impl0  reason: not valid java name */
    public static final boolean m3751equalsimpl0(int r0, int r1) {
            if (r0 != r1) goto L4
            r0 = 1
            goto L5
        L4:
            r0 = 0
        L5:
            return r0
    }

    /* renamed from: hashCode-impl  reason: not valid java name */
    public static int m3752hashCodeimpl(int r0) {
            int r0 = java.lang.Integer.hashCode(r0)
            return r0
    }

    /* renamed from: toString-impl  reason: not valid java name */
    public static java.lang.String m3753toStringimpl(int r1) {
            int r0 = androidx.compose.ui.graphics.BlendMode.Clear
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lc
            java.lang.String r1 = "Clear"
            goto L155
        Lc:
            int r0 = androidx.compose.ui.graphics.BlendMode.Src
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L18
            java.lang.String r1 = "Src"
            goto L155
        L18:
            int r0 = androidx.compose.ui.graphics.BlendMode.Dst
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L24
            java.lang.String r1 = "Dst"
            goto L155
        L24:
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcOver
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L30
            java.lang.String r1 = "SrcOver"
            goto L155
        L30:
            int r0 = androidx.compose.ui.graphics.BlendMode.DstOver
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L3c
            java.lang.String r1 = "DstOver"
            goto L155
        L3c:
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcIn
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L48
            java.lang.String r1 = "SrcIn"
            goto L155
        L48:
            int r0 = androidx.compose.ui.graphics.BlendMode.DstIn
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L54
            java.lang.String r1 = "DstIn"
            goto L155
        L54:
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcOut
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L60
            java.lang.String r1 = "SrcOut"
            goto L155
        L60:
            int r0 = androidx.compose.ui.graphics.BlendMode.DstOut
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L6c
            java.lang.String r1 = "DstOut"
            goto L155
        L6c:
            int r0 = androidx.compose.ui.graphics.BlendMode.SrcAtop
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L78
            java.lang.String r1 = "SrcAtop"
            goto L155
        L78:
            int r0 = androidx.compose.ui.graphics.BlendMode.DstAtop
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L84
            java.lang.String r1 = "DstAtop"
            goto L155
        L84:
            int r0 = androidx.compose.ui.graphics.BlendMode.Xor
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L90
            java.lang.String r1 = "Xor"
            goto L155
        L90:
            int r0 = androidx.compose.ui.graphics.BlendMode.Plus
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L9c
            java.lang.String r1 = "Plus"
            goto L155
        L9c:
            int r0 = androidx.compose.ui.graphics.BlendMode.Modulate
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto La8
            java.lang.String r1 = "Modulate"
            goto L155
        La8:
            int r0 = androidx.compose.ui.graphics.BlendMode.Screen
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lb4
            java.lang.String r1 = "Screen"
            goto L155
        Lb4:
            int r0 = androidx.compose.ui.graphics.BlendMode.Overlay
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lc0
            java.lang.String r1 = "Overlay"
            goto L155
        Lc0:
            int r0 = androidx.compose.ui.graphics.BlendMode.Darken
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lcc
            java.lang.String r1 = "Darken"
            goto L155
        Lcc:
            int r0 = androidx.compose.ui.graphics.BlendMode.Lighten
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Ld8
            java.lang.String r1 = "Lighten"
            goto L155
        Ld8:
            int r0 = androidx.compose.ui.graphics.BlendMode.ColorDodge
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Le4
            java.lang.String r1 = "ColorDodge"
            goto L155
        Le4:
            int r0 = androidx.compose.ui.graphics.BlendMode.ColorBurn
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lf0
            java.lang.String r1 = "ColorBurn"
            goto L155
        Lf0:
            int r0 = androidx.compose.ui.graphics.BlendMode.Hardlight
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto Lfb
            java.lang.String r1 = "HardLight"
            goto L155
        Lfb:
            int r0 = androidx.compose.ui.graphics.BlendMode.Softlight
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L106
            java.lang.String r1 = "Softlight"
            goto L155
        L106:
            int r0 = androidx.compose.ui.graphics.BlendMode.Difference
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L111
            java.lang.String r1 = "Difference"
            goto L155
        L111:
            int r0 = androidx.compose.ui.graphics.BlendMode.Exclusion
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L11c
            java.lang.String r1 = "Exclusion"
            goto L155
        L11c:
            int r0 = androidx.compose.ui.graphics.BlendMode.Multiply
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L127
            java.lang.String r1 = "Multiply"
            goto L155
        L127:
            int r0 = androidx.compose.ui.graphics.BlendMode.Hue
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L132
            java.lang.String r1 = "Hue"
            goto L155
        L132:
            int r0 = androidx.compose.ui.graphics.BlendMode.Saturation
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L13d
            java.lang.String r1 = "Saturation"
            goto L155
        L13d:
            int r0 = androidx.compose.ui.graphics.BlendMode.Color
            boolean r0 = m3751equalsimpl0(r1, r0)
            if (r0 == 0) goto L148
            java.lang.String r1 = "Color"
            goto L155
        L148:
            int r0 = androidx.compose.ui.graphics.BlendMode.Luminosity
            boolean r1 = m3751equalsimpl0(r1, r0)
            if (r1 == 0) goto L153
            java.lang.String r1 = "Luminosity"
            goto L155
        L153:
            java.lang.String r1 = "Unknown"
        L155:
            return r1
    }

    public boolean equals(java.lang.Object r2) {
            r1 = this;
            int r0 = r1.value
            boolean r2 = m3750equalsimpl(r0, r2)
            return r2
    }

    public int hashCode() {
            r1 = this;
            int r0 = r1.value
            int r0 = m3752hashCodeimpl(r0)
            return r0
    }

    public java.lang.String toString() {
            r1 = this;
            int r0 = r1.value
            java.lang.String r0 = m3753toStringimpl(r0)
            return r0
    }

    /* renamed from: unbox-impl  reason: not valid java name */
    public final /* synthetic */ int m3754unboximpl() {
            r1 = this;
            int r0 = r1.value
            return r0
    }
}
