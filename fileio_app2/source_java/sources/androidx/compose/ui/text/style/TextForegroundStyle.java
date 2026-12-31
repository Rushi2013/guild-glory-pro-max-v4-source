package androidx.compose.ui.text.style;
/* compiled from: TextForegroundStyle.kt */
@kotlin.Metadata(d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\b`\u0018\u0000 \u00122\u00020\u0001:\u0002\u0012\u0013J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u0000H\u0016J\u0016\u0010\u0010\u001a\u00020\u00002\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00000\u0011H\u0016R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u000bX¦\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\f\u0010\rø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006\u0014À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle;", "", "alpha", "", "getAlpha", "()F", "brush", "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "merge", "other", "takeOrElse", "Lkotlin/Function0;", "Companion", "Unspecified", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public interface TextForegroundStyle {
    public static final androidx.compose.ui.text.style.TextForegroundStyle.Companion Companion = null;

    /* compiled from: TextForegroundStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0018\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u0003\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\nø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\r"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Companion;", "", "()V", "from", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "brush", "Landroidx/compose/ui/graphics/Brush;", "alpha", "", "color", "Landroidx/compose/ui/graphics/Color;", "from-8_81llA", "(J)Landroidx/compose/ui/text/style/TextForegroundStyle;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Companion {
        static final /* synthetic */ androidx.compose.ui.text.style.TextForegroundStyle.Companion $$INSTANCE = null;

        static {
                androidx.compose.ui.text.style.TextForegroundStyle$Companion r0 = new androidx.compose.ui.text.style.TextForegroundStyle$Companion
                r0.<init>()
                androidx.compose.ui.text.style.TextForegroundStyle.Companion.$$INSTANCE = r0
                return
        }

        private Companion() {
                r0 = this;
                r0.<init>()
                return
        }

        public final androidx.compose.ui.text.style.TextForegroundStyle from(androidx.compose.ui.graphics.Brush r3, float r4) {
                r2 = this;
                if (r3 != 0) goto L7
                androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r3 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE
                androidx.compose.ui.text.style.TextForegroundStyle r3 = (androidx.compose.ui.text.style.TextForegroundStyle) r3
                goto L28
            L7:
                boolean r0 = r3 instanceof androidx.compose.ui.graphics.SolidColor
                if (r0 == 0) goto L1a
                androidx.compose.ui.graphics.SolidColor r3 = (androidx.compose.ui.graphics.SolidColor) r3
                long r0 = r3.m4175getValue0d7_KjU()
                long r3 = androidx.compose.ui.text.style.TextDrawStyleKt.m6208modulateDxMtmZc(r0, r4)
                androidx.compose.ui.text.style.TextForegroundStyle r3 = r2.m6209from8_81llA(r3)
                goto L28
            L1a:
                boolean r0 = r3 instanceof androidx.compose.ui.graphics.ShaderBrush
                if (r0 == 0) goto L29
                androidx.compose.ui.text.style.BrushStyle r0 = new androidx.compose.ui.text.style.BrushStyle
                androidx.compose.ui.graphics.ShaderBrush r3 = (androidx.compose.ui.graphics.ShaderBrush) r3
                r0.<init>(r3, r4)
                r3 = r0
                androidx.compose.ui.text.style.TextForegroundStyle r3 = (androidx.compose.ui.text.style.TextForegroundStyle) r3
            L28:
                return r3
            L29:
                kotlin.NoWhenBranchMatchedException r3 = new kotlin.NoWhenBranchMatchedException
                r3.<init>()
                throw r3
        }

        /* renamed from: from-8_81llA  reason: not valid java name */
        public final androidx.compose.ui.text.style.TextForegroundStyle m6209from8_81llA(long r3) {
                r2 = this;
                r0 = 16
                int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
                if (r0 == 0) goto Lf
                androidx.compose.ui.text.style.ColorStyle r0 = new androidx.compose.ui.text.style.ColorStyle
                r1 = 0
                r0.<init>(r3, r1)
                androidx.compose.ui.text.style.TextForegroundStyle r0 = (androidx.compose.ui.text.style.TextForegroundStyle) r0
                goto L14
            Lf:
                androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r3 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE
                r0 = r3
                androidx.compose.ui.text.style.TextForegroundStyle r0 = (androidx.compose.ui.text.style.TextForegroundStyle) r0
            L14:
                return r0
        }
    }

    /* compiled from: TextForegroundStyle.kt */
    @kotlin.Metadata(d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u00048VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\b8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\f8VX\u0096\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u000f"}, d2 = {"Landroidx/compose/ui/text/style/TextForegroundStyle$Unspecified;", "Landroidx/compose/ui/text/style/TextForegroundStyle;", "()V", "alpha", "", "getAlpha", "()F", "brush", "Landroidx/compose/ui/graphics/Brush;", "getBrush", "()Landroidx/compose/ui/graphics/Brush;", "color", "Landroidx/compose/ui/graphics/Color;", "getColor-0d7_KjU", "()J", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Unspecified implements androidx.compose.ui.text.style.TextForegroundStyle {
        public static final int $stable = 0;
        public static final androidx.compose.ui.text.style.TextForegroundStyle.Unspecified INSTANCE = null;

        static {
                androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r0 = new androidx.compose.ui.text.style.TextForegroundStyle$Unspecified
                r0.<init>()
                androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE = r0
                return
        }

        private Unspecified() {
                r0 = this;
                r0.<init>()
                return
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public float getAlpha() {
                r1 = this;
                r0 = 2143289344(0x7fc00000, float:NaN)
                return r0
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        public androidx.compose.ui.graphics.Brush getBrush() {
                r1 = this;
                r0 = 0
                return r0
        }

        @Override // androidx.compose.ui.text.style.TextForegroundStyle
        /* renamed from: getColor-0d7_KjU */
        public long mo6086getColor0d7_KjU() {
                r2 = this;
                androidx.compose.ui.graphics.Color$Companion r0 = androidx.compose.ui.graphics.Color.Companion
                long r0 = r0.m3876getUnspecified0d7_KjU()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.style.TextForegroundStyle$Companion r0 = androidx.compose.ui.text.style.TextForegroundStyle.Companion.$$INSTANCE
            androidx.compose.ui.text.style.TextForegroundStyle.Companion = r0
            return
    }

    float getAlpha();

    androidx.compose.ui.graphics.Brush getBrush();

    /* renamed from: getColor-0d7_KjU */
    long mo6086getColor0d7_KjU();

    default androidx.compose.ui.text.style.TextForegroundStyle merge(androidx.compose.ui.text.style.TextForegroundStyle r4) {
            r3 = this;
            boolean r0 = r4 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r0 == 0) goto L27
            boolean r1 = r3 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r1 == 0) goto L27
            androidx.compose.ui.text.style.BrushStyle r0 = new androidx.compose.ui.text.style.BrushStyle
            r1 = r4
            androidx.compose.ui.text.style.BrushStyle r1 = (androidx.compose.ui.text.style.BrushStyle) r1
            androidx.compose.ui.graphics.ShaderBrush r1 = r1.getValue()
            float r4 = r4.getAlpha()
            androidx.compose.ui.text.style.TextForegroundStyle$merge$1 r2 = new androidx.compose.ui.text.style.TextForegroundStyle$merge$1
            r2.<init>(r3)
            kotlin.jvm.functions.Function0 r2 = (kotlin.jvm.functions.Function0) r2
            float r4 = androidx.compose.ui.text.style.TextDrawStyleKt.access$takeOrElse(r4, r2)
            r0.<init>(r1, r4)
            r4 = r0
            androidx.compose.ui.text.style.TextForegroundStyle r4 = (androidx.compose.ui.text.style.TextForegroundStyle) r4
            goto L41
        L27:
            if (r0 == 0) goto L2e
            boolean r1 = r3 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r1 != 0) goto L2e
            goto L41
        L2e:
            if (r0 != 0) goto L36
            boolean r0 = r3 instanceof androidx.compose.ui.text.style.BrushStyle
            if (r0 == 0) goto L36
            r4 = r3
            goto L41
        L36:
            androidx.compose.ui.text.style.TextForegroundStyle$merge$2 r0 = new androidx.compose.ui.text.style.TextForegroundStyle$merge$2
            r0.<init>(r3)
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.ui.text.style.TextForegroundStyle r4 = r4.takeOrElse(r0)
        L41:
            return r4
    }

    default androidx.compose.ui.text.style.TextForegroundStyle takeOrElse(kotlin.jvm.functions.Function0<? extends androidx.compose.ui.text.style.TextForegroundStyle> r2) {
            r1 = this;
            androidx.compose.ui.text.style.TextForegroundStyle$Unspecified r0 = androidx.compose.ui.text.style.TextForegroundStyle.Unspecified.INSTANCE
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto La
            r2 = r1
            goto L10
        La:
            java.lang.Object r2 = r2.invoke()
            androidx.compose.ui.text.style.TextForegroundStyle r2 = (androidx.compose.ui.text.style.TextForegroundStyle) r2
        L10:
            return r2
    }
}
