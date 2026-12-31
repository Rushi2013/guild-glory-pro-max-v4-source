package androidx.compose.foundation.text.input.internal;
/* compiled from: TextFieldLayoutStateCache.kt */
@kotlin.Metadata(d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0000\u0018\u00002\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u00020\u0003:\u0003BCDB\u0005¢\u0006\u0002\u0010\u0004J \u0010 \u001a\u00020\u00022\u0006\u0010!\u001a\u00020\"2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0018\u0010#\u001a\u00020\u00022\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\nH\u0002J0\u0010$\u001a\u00020\u00022\u0006\u0010%\u001a\u00020&2\u0006\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*2\u0006\u0010+\u001a\u00020,ø\u0001\u0000¢\u0006\u0004\b-\u0010.J \u0010/\u001a\u00020\u00062\u0006\u00100\u001a\u00020\u00062\u0006\u00101\u001a\u00020\u00062\u0006\u00102\u001a\u00020\u0006H\u0016J\u0010\u00103\u001a\u00020\u001c2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0010\u00104\u001a\u0002052\u0006\u0010\u001d\u001a\u00020\u0006H\u0016J\"\u00106\u001a\u0002052\u0017\u00107\u001a\u0013\u0012\u0004\u0012\u00020\u001a\u0012\u0004\u0012\u00020508¢\u0006\u0002\b9H\u0082\bJ&\u0010:\u001a\u0002052\u0006\u0010;\u001a\u00020<2\u0006\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020@2\u0006\u0010A\u001a\u00020@R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR/\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\t\u001a\u0004\u0018\u00010\n8B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR/\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010\t\u001a\u0004\u0018\u00010\u00128B@BX\u0082\u008e\u0002¢\u0006\u0012\n\u0004\b\u0018\u0010\u0011\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\u001d\u001a\u0004\u0018\u00010\u00028VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006E"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache;", "Landroidx/compose/runtime/State;", "Landroidx/compose/ui/text/TextLayoutResult;", "Landroidx/compose/runtime/snapshots/StateObject;", "()V", "firstStateRecord", "Landroidx/compose/runtime/snapshots/StateRecord;", "getFirstStateRecord", "()Landroidx/compose/runtime/snapshots/StateRecord;", "<set-?>", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "measureInputs", "getMeasureInputs", "()Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "setMeasureInputs", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;)V", "measureInputs$delegate", "Landroidx/compose/runtime/MutableState;", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "nonMeasureInputs", "getNonMeasureInputs", "()Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "setNonMeasureInputs", "(Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;)V", "nonMeasureInputs$delegate", "record", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$CacheRecord;", "textMeasurer", "Landroidx/compose/ui/text/TextMeasurer;", "value", "getValue", "()Landroidx/compose/ui/text/TextLayoutResult;", "computeLayout", "visualText", "Landroidx/compose/foundation/text/input/TextFieldCharSequence;", "getOrComputeLayout", "layoutWithNewMeasureInputs", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "layoutWithNewMeasureInputs--hBUhpc", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;J)Landroidx/compose/ui/text/TextLayoutResult;", "mergeRecords", "previous", "current", "applied", "obtainTextMeasurer", "prependStateRecord", "", "updateCacheIfWritable", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "updateNonMeasureInputs", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "", "softWrap", "CacheRecord", "MeasureInputs", "NonMeasureInputs", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TextFieldLayoutStateCache implements androidx.compose.runtime.State<androidx.compose.ui.text.TextLayoutResult>, androidx.compose.runtime.snapshots.StateObject {
    public static final int $stable = 0;
    private final androidx.compose.runtime.MutableState measureInputs$delegate;
    private final androidx.compose.runtime.MutableState nonMeasureInputs$delegate;
    private androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord record;
    private androidx.compose.ui.text.TextMeasurer textMeasurer;

    /* compiled from: TextFieldLayoutStateCache.kt */
    @kotlin.Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010@\u001a\u00020A2\u0006\u0010B\u001a\u00020\u0001H\u0016J\b\u0010C\u001a\u00020\u0001H\u0016J\b\u0010D\u001a\u00020EH\u0016R\"\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\t\u001a\u00020\nX\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001bR\u001a\u0010\u001c\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u0013\"\u0004\b\u001e\u0010\u0015R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$R\u001c\u0010%\u001a\u0004\u0018\u00010&X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u001a\u0010+\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u001a\u00101\u001a\u00020,X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010.\"\u0004\b3\u00100R\u001c\u00104\u001a\u0004\u0018\u000105X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001c\u0010:\u001a\u0004\u0018\u00010;X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006F"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$CacheRecord;", "Landroidx/compose/runtime/snapshots/StateRecord;", "()V", "composition", "Landroidx/compose/ui/text/TextRange;", "getComposition-MzsxiRA", "()Landroidx/compose/ui/text/TextRange;", "setComposition-OEnZFl4", "(Landroidx/compose/ui/text/TextRange;)V", "constraints", "Landroidx/compose/ui/unit/Constraints;", "getConstraints-msEJaDk", "()J", "setConstraints-BRTryo0", "(J)V", "J", "densityValue", "", "getDensityValue", "()F", "setDensityValue", "(F)V", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "setFontFamilyResolver", "(Landroidx/compose/ui/text/font/FontFamily$Resolver;)V", "fontScale", "getFontScale", "setFontScale", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "setLayoutDirection", "(Landroidx/compose/ui/unit/LayoutDirection;)V", "layoutResult", "Landroidx/compose/ui/text/TextLayoutResult;", "getLayoutResult", "()Landroidx/compose/ui/text/TextLayoutResult;", "setLayoutResult", "(Landroidx/compose/ui/text/TextLayoutResult;)V", "singleLine", "", "getSingleLine", "()Z", "setSingleLine", "(Z)V", "softWrap", "getSoftWrap", "setSoftWrap", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "getTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "setTextStyle", "(Landroidx/compose/ui/text/TextStyle;)V", "visualText", "", "getVisualText", "()Ljava/lang/CharSequence;", "setVisualText", "(Ljava/lang/CharSequence;)V", "assign", "", "value", "create", "toString", "", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class CacheRecord extends androidx.compose.runtime.snapshots.StateRecord {
        private androidx.compose.ui.text.TextRange composition;
        private long constraints;
        private float densityValue;
        private androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
        private float fontScale;
        private androidx.compose.ui.unit.LayoutDirection layoutDirection;
        private androidx.compose.ui.text.TextLayoutResult layoutResult;
        private boolean singleLine;
        private boolean softWrap;
        private androidx.compose.ui.text.TextStyle textStyle;
        private java.lang.CharSequence visualText;

        public CacheRecord() {
                r7 = this;
                r7.<init>()
                r0 = 2143289344(0x7fc00000, float:NaN)
                r7.densityValue = r0
                r7.fontScale = r0
                r5 = 15
                r6 = 0
                r1 = 0
                r2 = 0
                r3 = 0
                r4 = 0
                long r0 = androidx.compose.ui.unit.ConstraintsKt.Constraints$default(r1, r2, r3, r4, r5, r6)
                r7.constraints = r0
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public void assign(androidx.compose.runtime.snapshots.StateRecord r3) {
                r2 = this;
                java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord"
                kotlin.jvm.internal.Intrinsics.checkNotNull(r3, r0)
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r3 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord) r3
                java.lang.CharSequence r0 = r3.visualText
                r2.visualText = r0
                androidx.compose.ui.text.TextRange r0 = r3.composition
                r2.composition = r0
                androidx.compose.ui.text.TextStyle r0 = r3.textStyle
                r2.textStyle = r0
                boolean r0 = r3.singleLine
                r2.singleLine = r0
                boolean r0 = r3.softWrap
                r2.softWrap = r0
                float r0 = r3.densityValue
                r2.densityValue = r0
                float r0 = r3.fontScale
                r2.fontScale = r0
                androidx.compose.ui.unit.LayoutDirection r0 = r3.layoutDirection
                r2.layoutDirection = r0
                androidx.compose.ui.text.font.FontFamily$Resolver r0 = r3.fontFamilyResolver
                r2.fontFamilyResolver = r0
                long r0 = r3.constraints
                r2.constraints = r0
                androidx.compose.ui.text.TextLayoutResult r3 = r3.layoutResult
                r2.layoutResult = r3
                return
        }

        @Override // androidx.compose.runtime.snapshots.StateRecord
        public androidx.compose.runtime.snapshots.StateRecord create() {
                r1 = this;
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord
                r0.<init>()
                androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
                return r0
        }

        /* renamed from: getComposition-MzsxiRA  reason: not valid java name */
        public final androidx.compose.ui.text.TextRange m1208getCompositionMzsxiRA() {
                r1 = this;
                androidx.compose.ui.text.TextRange r0 = r1.composition
                return r0
        }

        /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
        public final long m1209getConstraintsmsEJaDk() {
                r2 = this;
                long r0 = r2.constraints
                return r0
        }

        public final float getDensityValue() {
                r1 = this;
                float r0 = r1.densityValue
                return r0
        }

        public final androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver() {
                r1 = this;
                androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
                return r0
        }

        public final float getFontScale() {
                r1 = this;
                float r0 = r1.fontScale
                return r0
        }

        public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
                r1 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
                return r0
        }

        public final androidx.compose.ui.text.TextLayoutResult getLayoutResult() {
                r1 = this;
                androidx.compose.ui.text.TextLayoutResult r0 = r1.layoutResult
                return r0
        }

        public final boolean getSingleLine() {
                r1 = this;
                boolean r0 = r1.singleLine
                return r0
        }

        public final boolean getSoftWrap() {
                r1 = this;
                boolean r0 = r1.softWrap
                return r0
        }

        public final androidx.compose.ui.text.TextStyle getTextStyle() {
                r1 = this;
                androidx.compose.ui.text.TextStyle r0 = r1.textStyle
                return r0
        }

        public final java.lang.CharSequence getVisualText() {
                r1 = this;
                java.lang.CharSequence r0 = r1.visualText
                return r0
        }

        /* renamed from: setComposition-OEnZFl4  reason: not valid java name */
        public final void m1210setCompositionOEnZFl4(androidx.compose.ui.text.TextRange r1) {
                r0 = this;
                r0.composition = r1
                return
        }

        /* renamed from: setConstraints-BRTryo0  reason: not valid java name */
        public final void m1211setConstraintsBRTryo0(long r1) {
                r0 = this;
                r0.constraints = r1
                return
        }

        public final void setDensityValue(float r1) {
                r0 = this;
                r0.densityValue = r1
                return
        }

        public final void setFontFamilyResolver(androidx.compose.ui.text.font.FontFamily.Resolver r1) {
                r0 = this;
                r0.fontFamilyResolver = r1
                return
        }

        public final void setFontScale(float r1) {
                r0 = this;
                r0.fontScale = r1
                return
        }

        public final void setLayoutDirection(androidx.compose.ui.unit.LayoutDirection r1) {
                r0 = this;
                r0.layoutDirection = r1
                return
        }

        public final void setLayoutResult(androidx.compose.ui.text.TextLayoutResult r1) {
                r0 = this;
                r0.layoutResult = r1
                return
        }

        public final void setSingleLine(boolean r1) {
                r0 = this;
                r0.singleLine = r1
                return
        }

        public final void setSoftWrap(boolean r1) {
                r0 = this;
                r0.softWrap = r1
                return
        }

        public final void setTextStyle(androidx.compose.ui.text.TextStyle r1) {
                r0 = this;
                r0.textStyle = r1
                return
        }

        public final void setVisualText(java.lang.CharSequence r1) {
                r0 = this;
                r0.visualText = r1
                return
        }

        public java.lang.String toString() {
                r4 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "CacheRecord(visualText="
                r0.<init>(r1)
                java.lang.CharSequence r1 = r4.visualText
                java.lang.StringBuilder r1 = r0.append(r1)
                java.lang.String r2 = ", composition="
                java.lang.StringBuilder r1 = r1.append(r2)
                androidx.compose.ui.text.TextRange r2 = r4.composition
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", textStyle="
                java.lang.StringBuilder r1 = r1.append(r2)
                androidx.compose.ui.text.TextStyle r2 = r4.textStyle
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", singleLine="
                java.lang.StringBuilder r1 = r1.append(r2)
                boolean r2 = r4.singleLine
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", softWrap="
                java.lang.StringBuilder r1 = r1.append(r2)
                boolean r2 = r4.softWrap
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", densityValue="
                java.lang.StringBuilder r1 = r1.append(r2)
                float r2 = r4.densityValue
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", fontScale="
                java.lang.StringBuilder r1 = r1.append(r2)
                float r2 = r4.fontScale
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", layoutDirection="
                java.lang.StringBuilder r1 = r1.append(r2)
                androidx.compose.ui.unit.LayoutDirection r2 = r4.layoutDirection
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", fontFamilyResolver="
                java.lang.StringBuilder r1 = r1.append(r2)
                androidx.compose.ui.text.font.FontFamily$Resolver r2 = r4.fontFamilyResolver
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", constraints="
                java.lang.StringBuilder r1 = r1.append(r2)
                long r2 = r4.constraints
                java.lang.String r2 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r2)
                java.lang.StringBuilder r1 = r1.append(r2)
                java.lang.String r2 = ", layoutResult="
                java.lang.StringBuilder r1 = r1.append(r2)
                androidx.compose.ui.text.TextLayoutResult r2 = r4.layoutResult
                java.lang.StringBuilder r1 = r1.append(r2)
                r2 = 41
                r1.append(r2)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: TextFieldLayoutStateCache.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0007\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\b\u0010\u001a\u001a\u00020\u001bH\u0016R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\r\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0016\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001d"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "", "density", "Landroidx/compose/ui/unit/Density;", "layoutDirection", "Landroidx/compose/ui/unit/LayoutDirection;", "fontFamilyResolver", "Landroidx/compose/ui/text/font/FontFamily$Resolver;", "constraints", "Landroidx/compose/ui/unit/Constraints;", "(Landroidx/compose/ui/unit/Density;Landroidx/compose/ui/unit/LayoutDirection;Landroidx/compose/ui/text/font/FontFamily$Resolver;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getConstraints-msEJaDk", "()J", "J", "getDensity", "()Landroidx/compose/ui/unit/Density;", "densityValue", "", "getDensityValue", "()F", "getFontFamilyResolver", "()Landroidx/compose/ui/text/font/FontFamily$Resolver;", "fontScale", "getFontScale", "getLayoutDirection", "()Landroidx/compose/ui/unit/LayoutDirection;", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class MeasureInputs {
        public static final androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.Companion Companion = null;
        private static final androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs> mutationPolicy = null;
        private final long constraints;
        private final androidx.compose.ui.unit.Density density;
        private final float densityValue;
        private final androidx.compose.ui.text.font.FontFamily.Resolver fontFamilyResolver;
        private final float fontScale;
        private final androidx.compose.ui.unit.LayoutDirection layoutDirection;

        /* compiled from: TextFieldLayoutStateCache.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs$Companion;", "", "()V", "mutationPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$MeasureInputs;", "getMutationPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            public final androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs> getMutationPolicy() {
                    r1 = this;
                    androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.access$getMutationPolicy$cp()
                    return r0
            }
        }

        static {
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.Companion = r0
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1 r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion$mutationPolicy$1
                r0.<init>()
                androidx.compose.runtime.SnapshotMutationPolicy r0 = (androidx.compose.runtime.SnapshotMutationPolicy) r0
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.mutationPolicy = r0
                return
        }

        private MeasureInputs(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, long r4) {
                r0 = this;
                r0.<init>()
                r0.density = r1
                r0.layoutDirection = r2
                r0.fontFamilyResolver = r3
                r0.constraints = r4
                float r2 = r1.getDensity()
                r0.densityValue = r2
                float r1 = r1.getFontScale()
                r0.fontScale = r1
                return
        }

        public /* synthetic */ MeasureInputs(androidx.compose.ui.unit.Density r1, androidx.compose.ui.unit.LayoutDirection r2, androidx.compose.ui.text.font.FontFamily.Resolver r3, long r4, kotlin.jvm.internal.DefaultConstructorMarker r6) {
                r0 = this;
                r0.<init>(r1, r2, r3, r4)
                return
        }

        public static final /* synthetic */ androidx.compose.runtime.SnapshotMutationPolicy access$getMutationPolicy$cp() {
                androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs> r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.mutationPolicy
                return r0
        }

        /* renamed from: getConstraints-msEJaDk  reason: not valid java name */
        public final long m1212getConstraintsmsEJaDk() {
                r2 = this;
                long r0 = r2.constraints
                return r0
        }

        public final androidx.compose.ui.unit.Density getDensity() {
                r1 = this;
                androidx.compose.ui.unit.Density r0 = r1.density
                return r0
        }

        public final float getDensityValue() {
                r1 = this;
                float r0 = r1.densityValue
                return r0
        }

        public final androidx.compose.ui.text.font.FontFamily.Resolver getFontFamilyResolver() {
                r1 = this;
                androidx.compose.ui.text.font.FontFamily$Resolver r0 = r1.fontFamilyResolver
                return r0
        }

        public final float getFontScale() {
                r1 = this;
                float r0 = r1.fontScale
                return r0
        }

        public final androidx.compose.ui.unit.LayoutDirection getLayoutDirection() {
                r1 = this;
                androidx.compose.ui.unit.LayoutDirection r0 = r1.layoutDirection
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "MeasureInputs(density="
                r0.<init>(r1)
                androidx.compose.ui.unit.Density r1 = r3.density
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", densityValue="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r3.densityValue
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", fontScale="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r3.fontScale
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", layoutDirection="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.unit.LayoutDirection r1 = r3.layoutDirection
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", fontFamilyResolver="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.text.font.FontFamily$Resolver r1 = r3.fontFamilyResolver
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", constraints="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.constraints
                java.lang.String r1 = androidx.compose.ui.unit.Constraints.m6257toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    /* compiled from: TextFieldLayoutStateCache.kt */
    @kotlin.Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\b\u0010\u0011\u001a\u00020\u0012H\u0016R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0014"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "", "textFieldState", "Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "textStyle", "Landroidx/compose/ui/text/TextStyle;", "singleLine", "", "softWrap", "(Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;Landroidx/compose/ui/text/TextStyle;ZZ)V", "getSingleLine", "()Z", "getSoftWrap", "getTextFieldState", "()Landroidx/compose/foundation/text/input/internal/TransformedTextFieldState;", "getTextStyle", "()Landroidx/compose/ui/text/TextStyle;", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class NonMeasureInputs {
        public static final androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.Companion Companion = null;
        private static final androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs> mutationPolicy = null;
        private final boolean singleLine;
        private final boolean softWrap;
        private final androidx.compose.foundation.text.input.internal.TransformedTextFieldState textFieldState;
        private final androidx.compose.ui.text.TextStyle textStyle;

        /* compiled from: TextFieldLayoutStateCache.kt */
        @kotlin.Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"}, d2 = {"Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs$Companion;", "", "()V", "mutationPolicy", "Landroidx/compose/runtime/SnapshotMutationPolicy;", "Landroidx/compose/foundation/text/input/internal/TextFieldLayoutStateCache$NonMeasureInputs;", "getMutationPolicy", "()Landroidx/compose/runtime/SnapshotMutationPolicy;", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

            public final androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs> getMutationPolicy() {
                    r1 = this;
                    androidx.compose.runtime.SnapshotMutationPolicy r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.access$getMutationPolicy$cp()
                    return r0
            }
        }

        static {
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion
                r1 = 0
                r0.<init>(r1)
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.Companion = r0
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion$mutationPolicy$1 r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion$mutationPolicy$1
                r0.<init>()
                androidx.compose.runtime.SnapshotMutationPolicy r0 = (androidx.compose.runtime.SnapshotMutationPolicy) r0
                androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.mutationPolicy = r0
                return
        }

        public NonMeasureInputs(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1, androidx.compose.ui.text.TextStyle r2, boolean r3, boolean r4) {
                r0 = this;
                r0.<init>()
                r0.textFieldState = r1
                r0.textStyle = r2
                r0.singleLine = r3
                r0.softWrap = r4
                return
        }

        public static final /* synthetic */ androidx.compose.runtime.SnapshotMutationPolicy access$getMutationPolicy$cp() {
                androidx.compose.runtime.SnapshotMutationPolicy<androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs> r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.mutationPolicy
                return r0
        }

        public final boolean getSingleLine() {
                r1 = this;
                boolean r0 = r1.singleLine
                return r0
        }

        public final boolean getSoftWrap() {
                r1 = this;
                boolean r0 = r1.softWrap
                return r0
        }

        public final androidx.compose.foundation.text.input.internal.TransformedTextFieldState getTextFieldState() {
                r1 = this;
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r1.textFieldState
                return r0
        }

        public final androidx.compose.ui.text.TextStyle getTextStyle() {
                r1 = this;
                androidx.compose.ui.text.TextStyle r0 = r1.textStyle
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "NonMeasureInputs(textFieldState="
                r0.<init>(r1)
                androidx.compose.foundation.text.input.internal.TransformedTextFieldState r1 = r2.textFieldState
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", textStyle="
                java.lang.StringBuilder r0 = r0.append(r1)
                androidx.compose.ui.text.TextStyle r1 = r2.textStyle
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", singleLine="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.singleLine
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = ", softWrap="
                java.lang.StringBuilder r0 = r0.append(r1)
                boolean r1 = r2.softWrap
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }
    }

    static {
            return
    }

    public TextFieldLayoutStateCache() {
            r2 = this;
            r2.<init>()
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs$Companion r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs.Companion
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r0.getMutationPolicy()
            r1 = 0
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r0)
            r2.nonMeasureInputs$delegate = r0
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs$Companion r0 = androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs.Companion
            androidx.compose.runtime.SnapshotMutationPolicy r0 = r0.getMutationPolicy()
            androidx.compose.runtime.MutableState r0 = androidx.compose.runtime.SnapshotStateKt.mutableStateOf(r1, r0)
            r2.measureInputs$delegate = r0
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord
            r0.<init>()
            r2.record = r0
            return
    }

    private final androidx.compose.ui.text.TextLayoutResult computeLayout(androidx.compose.foundation.text.input.TextFieldCharSequence r31, androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs r32, androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs r33) {
            r30 = this;
            r0 = r30
            r1 = r33
            androidx.compose.ui.text.TextMeasurer r2 = r0.obtainTextMeasurer(r1)
            androidx.compose.ui.text.AnnotatedString$Builder r3 = new androidx.compose.ui.text.AnnotatedString$Builder
            r4 = 0
            r5 = 0
            r6 = 1
            r3.<init>(r5, r6, r4)
            java.lang.String r4 = r31.toString()
            r3.append(r4)
            androidx.compose.ui.text.TextRange r4 = r31.m1107getCompositionMzsxiRA()
            if (r4 == 0) goto L63
            androidx.compose.ui.text.SpanStyle r4 = new androidx.compose.ui.text.SpanStyle
            r7 = r4
            androidx.compose.ui.text.style.TextDecoration$Companion r5 = androidx.compose.ui.text.style.TextDecoration.Companion
            androidx.compose.ui.text.style.TextDecoration r24 = r5.getUnderline()
            r28 = 61439(0xefff, float:8.6094E-41)
            r29 = 0
            r8 = 0
            r10 = 0
            r12 = 0
            r13 = 0
            r14 = 0
            r15 = 0
            r16 = 0
            r17 = 0
            r19 = 0
            r20 = 0
            r21 = 0
            r22 = 0
            r25 = 0
            r26 = 0
            r27 = 0
            r7.<init>(r8, r10, r12, r13, r14, r15, r16, r17, r19, r20, r21, r22, r24, r25, r26, r27, r28, r29)
            androidx.compose.ui.text.TextRange r5 = r31.m1107getCompositionMzsxiRA()
            long r7 = r5.m5788unboximpl()
            int r5 = androidx.compose.ui.text.TextRange.m5782getMinimpl(r7)
            androidx.compose.ui.text.TextRange r7 = r31.m1107getCompositionMzsxiRA()
            long r7 = r7.m5788unboximpl()
            int r7 = androidx.compose.ui.text.TextRange.m5781getMaximpl(r7)
            r3.addStyle(r4, r5, r7)
        L63:
            androidx.compose.ui.text.AnnotatedString r3 = r3.toAnnotatedString()
            androidx.compose.ui.text.TextStyle r4 = r32.getTextStyle()
            boolean r5 = r32.getSoftWrap()
            boolean r7 = r32.getSingleLine()
            if (r7 == 0) goto L76
            goto L79
        L76:
            r6 = 2147483647(0x7fffffff, float:NaN)
        L79:
            long r8 = r33.m1212getConstraintsmsEJaDk()
            androidx.compose.ui.unit.LayoutDirection r10 = r33.getLayoutDirection()
            androidx.compose.ui.unit.Density r11 = r33.getDensity()
            androidx.compose.ui.text.font.FontFamily$Resolver r12 = r33.getFontFamilyResolver()
            r14 = 1060(0x424, float:1.485E-42)
            r15 = 0
            r7 = 0
            r13 = 0
            r16 = 0
            r1 = r2
            r2 = r3
            r3 = r4
            r4 = r7
            r7 = r13
            r13 = r16
            androidx.compose.ui.text.TextLayoutResult r1 = androidx.compose.ui.text.TextMeasurer.m5760measurexDpz5zY$default(r1, r2, r3, r4, r5, r6, r7, r8, r10, r11, r12, r13, r14, r15)
            return r1
    }

    private final androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs getMeasureInputs() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.measureInputs$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs r0 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs) r0
            return r0
    }

    private final androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs getNonMeasureInputs() {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.nonMeasureInputs$delegate
            androidx.compose.runtime.State r0 = (androidx.compose.runtime.State) r0
            java.lang.Object r0 = r0.getValue()
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs r0 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs) r0
            return r0
    }

    private final androidx.compose.ui.text.TextLayoutResult getOrComputeLayout(androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs r20, androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs r21) {
            r19 = this;
            r1 = r19
            androidx.compose.foundation.text.input.internal.TransformedTextFieldState r0 = r20.getTextFieldState()
            androidx.compose.foundation.text.input.TextFieldCharSequence r0 = r0.getVisualText()
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r2 = r1.record
            androidx.compose.runtime.snapshots.StateRecord r2 = (androidx.compose.runtime.snapshots.StateRecord) r2
            androidx.compose.runtime.snapshots.StateRecord r2 = androidx.compose.runtime.snapshots.SnapshotKt.current(r2)
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r2 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord) r2
            androidx.compose.ui.text.TextLayoutResult r3 = r2.getLayoutResult()
            if (r3 == 0) goto L123
            java.lang.CharSequence r4 = r2.getVisualText()
            if (r4 == 0) goto L123
            r5 = r0
            java.lang.CharSequence r5 = (java.lang.CharSequence) r5
            boolean r4 = kotlin.text.StringsKt.contentEquals(r4, r5)
            r5 = 1
            if (r4 != r5) goto L123
            androidx.compose.ui.text.TextRange r4 = r2.m1208getCompositionMzsxiRA()
            androidx.compose.ui.text.TextRange r5 = r0.m1107getCompositionMzsxiRA()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L123
            boolean r4 = r2.getSingleLine()
            boolean r5 = r20.getSingleLine()
            if (r4 != r5) goto L123
            boolean r4 = r2.getSoftWrap()
            boolean r5 = r20.getSoftWrap()
            if (r4 != r5) goto L123
            androidx.compose.ui.unit.LayoutDirection r4 = r2.getLayoutDirection()
            androidx.compose.ui.unit.LayoutDirection r5 = r21.getLayoutDirection()
            if (r4 != r5) goto L123
            float r4 = r2.getDensityValue()
            androidx.compose.ui.unit.Density r5 = r21.getDensity()
            float r5 = r5.getDensity()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L123
            float r4 = r2.getFontScale()
            androidx.compose.ui.unit.Density r5 = r21.getDensity()
            float r5 = r5.getFontScale()
            int r4 = (r4 > r5 ? 1 : (r4 == r5 ? 0 : -1))
            if (r4 != 0) goto L123
            long r4 = r2.m1209getConstraintsmsEJaDk()
            long r6 = r21.m1212getConstraintsmsEJaDk()
            boolean r4 = androidx.compose.ui.unit.Constraints.m6245equalsimpl0(r4, r6)
            if (r4 == 0) goto L123
            androidx.compose.ui.text.font.FontFamily$Resolver r4 = r2.getFontFamilyResolver()
            androidx.compose.ui.text.font.FontFamily$Resolver r5 = r21.getFontFamilyResolver()
            boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r4, r5)
            if (r4 == 0) goto L123
            androidx.compose.ui.text.MultiParagraph r4 = r3.getMultiParagraph()
            androidx.compose.ui.text.MultiParagraphIntrinsics r4 = r4.getIntrinsics()
            boolean r4 = r4.getHasStaleResolvedFonts()
            if (r4 != 0) goto L123
            androidx.compose.ui.text.TextStyle r4 = r2.getTextStyle()
            r5 = 0
            if (r4 == 0) goto Lb0
            androidx.compose.ui.text.TextStyle r6 = r20.getTextStyle()
            boolean r4 = r4.hasSameLayoutAffectingAttributes(r6)
            goto Lb1
        Lb0:
            r4 = r5
        Lb1:
            androidx.compose.ui.text.TextStyle r2 = r2.getTextStyle()
            if (r2 == 0) goto Lbf
            androidx.compose.ui.text.TextStyle r5 = r20.getTextStyle()
            boolean r5 = r2.hasSameDrawAffectingAttributes(r5)
        Lbf:
            if (r4 == 0) goto Lc4
            if (r5 == 0) goto Lc4
            return r3
        Lc4:
            if (r4 == 0) goto L123
            androidx.compose.ui.text.TextLayoutInput r4 = new androidx.compose.ui.text.TextLayoutInput
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            androidx.compose.ui.text.AnnotatedString r7 = r0.getText()
            androidx.compose.ui.text.TextStyle r8 = r20.getTextStyle()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            java.util.List r9 = r0.getPlaceholders()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            int r10 = r0.getMaxLines()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            boolean r11 = r0.getSoftWrap()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            int r12 = r0.m5753getOverflowgIe3tQ8()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            androidx.compose.ui.unit.Density r13 = r0.getDensity()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            androidx.compose.ui.unit.LayoutDirection r14 = r0.getLayoutDirection()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            androidx.compose.ui.text.font.FontFamily$Resolver r15 = r0.getFontFamilyResolver()
            androidx.compose.ui.text.TextLayoutInput r0 = r3.getLayoutInput()
            long r16 = r0.m5752getConstraintsmsEJaDk()
            r18 = 0
            r6 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r18)
            r7 = 2
            r8 = 0
            r5 = 0
            androidx.compose.ui.text.TextLayoutResult r0 = androidx.compose.ui.text.TextLayoutResult.m5754copyO0kMr_c$default(r3, r4, r5, r7, r8)
            return r0
        L123:
            r2 = r20
            r4 = r21
            androidx.compose.ui.text.TextLayoutResult r5 = r1.computeLayout(r0, r2, r4)
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual(r5, r3)
            if (r3 != 0) goto L1a4
            androidx.compose.runtime.snapshots.Snapshot$Companion r3 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r3 = r3.getCurrent()
            boolean r6 = r3.getReadOnly()
            if (r6 != 0) goto L1a4
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r6 = r1.record
            androidx.compose.runtime.snapshots.StateRecord r6 = (androidx.compose.runtime.snapshots.StateRecord) r6
            java.lang.Object r7 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r7)
            r8 = r1
            androidx.compose.runtime.snapshots.StateObject r8 = (androidx.compose.runtime.snapshots.StateObject) r8     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.runtime.snapshots.StateRecord r6 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r6, r8, r3)     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r6 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord) r6     // Catch: java.lang.Throwable -> L1a1
            r8 = r0
            java.lang.CharSequence r8 = (java.lang.CharSequence) r8     // Catch: java.lang.Throwable -> L1a1
            r6.setVisualText(r8)     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.ui.text.TextRange r0 = r0.m1107getCompositionMzsxiRA()     // Catch: java.lang.Throwable -> L1a1
            r6.m1210setCompositionOEnZFl4(r0)     // Catch: java.lang.Throwable -> L1a1
            boolean r0 = r20.getSingleLine()     // Catch: java.lang.Throwable -> L1a1
            r6.setSingleLine(r0)     // Catch: java.lang.Throwable -> L1a1
            boolean r0 = r20.getSoftWrap()     // Catch: java.lang.Throwable -> L1a1
            r6.setSoftWrap(r0)     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.ui.text.TextStyle r0 = r20.getTextStyle()     // Catch: java.lang.Throwable -> L1a1
            r6.setTextStyle(r0)     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.ui.unit.LayoutDirection r0 = r21.getLayoutDirection()     // Catch: java.lang.Throwable -> L1a1
            r6.setLayoutDirection(r0)     // Catch: java.lang.Throwable -> L1a1
            float r0 = r21.getDensityValue()     // Catch: java.lang.Throwable -> L1a1
            r6.setDensityValue(r0)     // Catch: java.lang.Throwable -> L1a1
            float r0 = r21.getFontScale()     // Catch: java.lang.Throwable -> L1a1
            r6.setFontScale(r0)     // Catch: java.lang.Throwable -> L1a1
            long r8 = r21.m1212getConstraintsmsEJaDk()     // Catch: java.lang.Throwable -> L1a1
            r6.m1211setConstraintsBRTryo0(r8)     // Catch: java.lang.Throwable -> L1a1
            androidx.compose.ui.text.font.FontFamily$Resolver r0 = r21.getFontFamilyResolver()     // Catch: java.lang.Throwable -> L1a1
            r6.setFontFamilyResolver(r0)     // Catch: java.lang.Throwable -> L1a1
            r6.setLayoutResult(r5)     // Catch: java.lang.Throwable -> L1a1
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L1a1
            monitor-exit(r7)
            r0 = r1
            androidx.compose.runtime.snapshots.StateObject r0 = (androidx.compose.runtime.snapshots.StateObject) r0
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r3, r0)
            goto L1a4
        L1a1:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        L1a4:
            return r5
    }

    private final androidx.compose.ui.text.TextMeasurer obtainTextMeasurer(androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs r5) {
            r4 = this;
            androidx.compose.ui.text.TextMeasurer r0 = r4.textMeasurer
            if (r0 != 0) goto L18
            androidx.compose.ui.text.TextMeasurer r0 = new androidx.compose.ui.text.TextMeasurer
            androidx.compose.ui.text.font.FontFamily$Resolver r1 = r5.getFontFamilyResolver()
            androidx.compose.ui.unit.Density r2 = r5.getDensity()
            androidx.compose.ui.unit.LayoutDirection r5 = r5.getLayoutDirection()
            r3 = 1
            r0.<init>(r1, r2, r5, r3)
            r4.textMeasurer = r0
        L18:
            return r0
    }

    private final void setMeasureInputs(androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.MeasureInputs r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.measureInputs$delegate
            r0.setValue(r2)
            return
    }

    private final void setNonMeasureInputs(androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.NonMeasureInputs r2) {
            r1 = this;
            androidx.compose.runtime.MutableState r0 = r1.nonMeasureInputs$delegate
            r0.setValue(r2)
            return
    }

    private final void updateCacheIfWritable(kotlin.jvm.functions.Function1<? super androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord, kotlin.Unit> r6) {
            r5 = this;
            androidx.compose.runtime.snapshots.Snapshot$Companion r0 = androidx.compose.runtime.snapshots.Snapshot.Companion
            androidx.compose.runtime.snapshots.Snapshot r0 = r0.getCurrent()
            boolean r1 = r0.getReadOnly()
            if (r1 != 0) goto L37
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r1 = r5.record
            androidx.compose.runtime.snapshots.StateRecord r1 = (androidx.compose.runtime.snapshots.StateRecord) r1
            java.lang.Object r2 = androidx.compose.runtime.snapshots.SnapshotKt.getLock()
            monitor-enter(r2)
            r3 = 1
            r4 = r5
            androidx.compose.runtime.snapshots.StateObject r4 = (androidx.compose.runtime.snapshots.StateObject) r4     // Catch: java.lang.Throwable -> L2e
            androidx.compose.runtime.snapshots.StateRecord r1 = androidx.compose.runtime.snapshots.SnapshotKt.writableRecord(r1, r4, r0)     // Catch: java.lang.Throwable -> L2e
            r6.invoke(r1)     // Catch: java.lang.Throwable -> L2e
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            r6 = r5
            androidx.compose.runtime.snapshots.StateObject r6 = (androidx.compose.runtime.snapshots.StateObject) r6
            androidx.compose.runtime.snapshots.SnapshotKt.notifyWrite(r0, r6)
            goto L37
        L2e:
            r6 = move-exception
            kotlin.jvm.internal.InlineMarker.finallyStart(r3)
            monitor-exit(r2)
            kotlin.jvm.internal.InlineMarker.finallyEnd(r3)
            throw r6
        L37:
            return
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord getFirstStateRecord() {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r0 = r1.record
            androidx.compose.runtime.snapshots.StateRecord r0 = (androidx.compose.runtime.snapshots.StateRecord) r0
            return r0
    }

    /* JADX WARN: Can't rename method to resolve collision */
    @Override // androidx.compose.runtime.State
    public androidx.compose.ui.text.TextLayoutResult getValue() {
            r3 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs r0 = r3.getNonMeasureInputs()
            r1 = 0
            if (r0 != 0) goto L8
            return r1
        L8:
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs r2 = r3.getMeasureInputs()
            if (r2 != 0) goto Lf
            return r1
        Lf:
            androidx.compose.ui.text.TextLayoutResult r0 = r3.getOrComputeLayout(r0, r2)
            return r0
    }

    @Override // androidx.compose.runtime.State
    public /* bridge */ /* synthetic */ androidx.compose.ui.text.TextLayoutResult getValue() {
            r1 = this;
            androidx.compose.ui.text.TextLayoutResult r0 = r1.getValue()
            return r0
    }

    /* renamed from: layoutWithNewMeasureInputs--hBUhpc  reason: not valid java name */
    public final androidx.compose.ui.text.TextLayoutResult m1207layoutWithNewMeasureInputshBUhpc(androidx.compose.ui.unit.Density r9, androidx.compose.ui.unit.LayoutDirection r10, androidx.compose.ui.text.font.FontFamily.Resolver r11, long r12) {
            r8 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs r7 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$MeasureInputs
            r6 = 0
            r0 = r7
            r1 = r9
            r2 = r10
            r3 = r11
            r4 = r12
            r0.<init>(r1, r2, r3, r4, r6)
            r8.setMeasureInputs(r7)
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs r9 = r8.getNonMeasureInputs()
            if (r9 == 0) goto L19
            androidx.compose.ui.text.TextLayoutResult r9 = r8.getOrComputeLayout(r9, r7)
            return r9
        L19:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r10 = "Called layoutWithNewMeasureInputs before updateNonMeasureInputs"
            java.lang.String r10 = r10.toString()
            r9.<init>(r10)
            throw r9
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public androidx.compose.runtime.snapshots.StateRecord mergeRecords(androidx.compose.runtime.snapshots.StateRecord r1, androidx.compose.runtime.snapshots.StateRecord r2, androidx.compose.runtime.snapshots.StateRecord r3) {
            r0 = this;
            return r3
    }

    @Override // androidx.compose.runtime.snapshots.StateObject
    public void prependStateRecord(androidx.compose.runtime.snapshots.StateRecord r2) {
            r1 = this;
            java.lang.String r0 = "null cannot be cast to non-null type androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord"
            kotlin.jvm.internal.Intrinsics.checkNotNull(r2, r0)
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$CacheRecord r2 = (androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache.CacheRecord) r2
            r1.record = r2
            return
    }

    public final void updateNonMeasureInputs(androidx.compose.foundation.text.input.internal.TransformedTextFieldState r2, androidx.compose.ui.text.TextStyle r3, boolean r4, boolean r5) {
            r1 = this;
            androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs r0 = new androidx.compose.foundation.text.input.internal.TextFieldLayoutStateCache$NonMeasureInputs
            r0.<init>(r2, r3, r4, r5)
            r1.setNonMeasureInputs(r0)
            return
    }
}
