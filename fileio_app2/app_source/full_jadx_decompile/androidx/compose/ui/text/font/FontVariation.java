package androidx.compose.ui.text.font;
/* compiled from: FontVariation.kt */
@kotlin.Metadata(d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\bÇ\u0002\u0018\u00002\u00020\u0001:\u0005\u0003\u001d\u001e\u001f\tB\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bJ4\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0010\"\u00020\u0004ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012J\u000e\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0014J\u000e\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u0018\u0010\u0016\u001a\u00020\u00042\u0006\u0010\u0017\u001a\u00020\u0018ø\u0001\u0000¢\u0006\u0004\b\u0019\u0010\u001aJ\u000e\u0010\u001b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0014J\u000e\u0010\u001c\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\b\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, d2 = {"Landroidx/compose/ui/text/font/FontVariation;", "", "()V", "Setting", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "name", "", "value", "", "Settings", "Landroidx/compose/ui/text/font/FontVariation$Settings;", "weight", "Landroidx/compose/ui/text/font/FontWeight;", "style", "Landroidx/compose/ui/text/font/FontStyle;", "settings", "", "Settings-6EWAqTQ", "(Landroidx/compose/ui/text/font/FontWeight;I[Landroidx/compose/ui/text/font/FontVariation$Setting;)Landroidx/compose/ui/text/font/FontVariation$Settings;", "grade", "", "italic", "opticalSizing", "textSize", "Landroidx/compose/ui/unit/TextUnit;", "opticalSizing--R2X_6o", "(J)Landroidx/compose/ui/text/font/FontVariation$Setting;", "slant", "width", "SettingFloat", "SettingInt", "SettingTextUnit", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class FontVariation {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.font.FontVariation INSTANCE = null;

    /* compiled from: FontVariation.kt */
    @kotlin.Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bw\u0018\u00002\u00020\u0001J\u0012\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\rH&R\u0012\u0010\u0002\u001a\u00020\u0003X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0012\u0010\u0006\u001a\u00020\u0007X¦\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t\u0082\u0001\u0003\u000e\u000f\u0010ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0011À\u0006\u0001"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$Setting;", "", "axisName", "", "getAxisName", "()Ljava/lang/String;", "needsDensity", "", "getNeedsDensity", "()Z", "toVariationValue", "", "density", "Landroidx/compose/ui/unit/Density;", "Landroidx/compose/ui/text/font/FontVariation$SettingFloat;", "Landroidx/compose/ui/text/font/FontVariation$SettingInt;", "Landroidx/compose/ui/text/font/FontVariation$SettingTextUnit;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public interface Setting {
        java.lang.String getAxisName();

        boolean getNeedsDensity();

        float toVariationValue(androidx.compose.ui.unit.Density r1);
    }

    /* compiled from: FontVariation.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0013H\u0016J\b\u0010\u0014\u001a\u00020\u0003H\u0016J\u0012\u0010\u0015\u001a\u00020\u00052\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingFloat;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "axisName", "", "value", "", "(Ljava/lang/String;F)V", "getAxisName", "()Ljava/lang/String;", "needsDensity", "", "getNeedsDensity", "()Z", "getValue", "()F", "equals", "other", "", "hashCode", "", "toString", "toVariationValue", "density", "Landroidx/compose/ui/unit/Density;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SettingFloat implements androidx.compose.ui.text.font.FontVariation.Setting {
        private final java.lang.String axisName;
        private final boolean needsDensity;
        private final float value;

        public SettingFloat(java.lang.String r1, float r2) {
                r0 = this;
                r0.<init>()
                r0.axisName = r1
                r0.value = r2
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.font.FontVariation.SettingFloat
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.lang.String r1 = r4.getAxisName()
                androidx.compose.ui.text.font.FontVariation$SettingFloat r5 = (androidx.compose.ui.text.font.FontVariation.SettingFloat) r5
                java.lang.String r3 = r5.getAxisName()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L1b
                return r2
            L1b:
                float r1 = r4.value
                float r5 = r5.value
                int r5 = (r1 > r5 ? 1 : (r1 == r5 ? 0 : -1))
                if (r5 != 0) goto L24
                return r0
            L24:
                return r2
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public java.lang.String getAxisName() {
                r1 = this;
                java.lang.String r0 = r1.axisName
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public boolean getNeedsDensity() {
                r1 = this;
                boolean r0 = r1.needsDensity
                return r0
        }

        public final float getValue() {
                r1 = this;
                float r0 = r1.value
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.getAxisName()
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                float r1 = r2.value
                int r1 = java.lang.Float.hashCode(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FontVariation.Setting(axisName='"
                r0.<init>(r1)
                java.lang.String r1 = r2.getAxisName()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "', value="
                java.lang.StringBuilder r0 = r0.append(r1)
                float r1 = r2.value
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public float toVariationValue(androidx.compose.ui.unit.Density r1) {
                r0 = this;
                float r1 = r0.value
                return r1
        }
    }

    /* compiled from: FontVariation.kt */
    @kotlin.Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u000f\u001a\u00020\n2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\b\u0010\u0012\u001a\u00020\u0005H\u0016J\b\u0010\u0013\u001a\u00020\u0003H\u0016J\u0012\u0010\u0014\u001a\u00020\u00152\b\u0010\u0016\u001a\u0004\u0018\u00010\u0017H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e¨\u0006\u0018"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingInt;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "axisName", "", "value", "", "(Ljava/lang/String;I)V", "getAxisName", "()Ljava/lang/String;", "needsDensity", "", "getNeedsDensity", "()Z", "getValue", "()I", "equals", "other", "", "hashCode", "toString", "toVariationValue", "", "density", "Landroidx/compose/ui/unit/Density;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SettingInt implements androidx.compose.ui.text.font.FontVariation.Setting {
        private final java.lang.String axisName;
        private final boolean needsDensity;
        private final int value;

        public SettingInt(java.lang.String r1, int r2) {
                r0 = this;
                r0.<init>()
                r0.axisName = r1
                r0.value = r2
                return
        }

        public boolean equals(java.lang.Object r5) {
                r4 = this;
                r0 = 1
                if (r4 != r5) goto L4
                return r0
            L4:
                boolean r1 = r5 instanceof androidx.compose.ui.text.font.FontVariation.SettingInt
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.lang.String r1 = r4.getAxisName()
                androidx.compose.ui.text.font.FontVariation$SettingInt r5 = (androidx.compose.ui.text.font.FontVariation.SettingInt) r5
                java.lang.String r3 = r5.getAxisName()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L1b
                return r2
            L1b:
                int r1 = r4.value
                int r5 = r5.value
                if (r1 == r5) goto L22
                return r2
            L22:
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public java.lang.String getAxisName() {
                r1 = this;
                java.lang.String r0 = r1.axisName
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public boolean getNeedsDensity() {
                r1 = this;
                boolean r0 = r1.needsDensity
                return r0
        }

        public final int getValue() {
                r1 = this;
                int r0 = r1.value
                return r0
        }

        public int hashCode() {
                r2 = this;
                java.lang.String r0 = r2.getAxisName()
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                int r1 = r2.value
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r2 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FontVariation.Setting(axisName='"
                r0.<init>(r1)
                java.lang.String r1 = r2.getAxisName()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "', value="
                java.lang.StringBuilder r0 = r0.append(r1)
                int r1 = r2.value
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public float toVariationValue(androidx.compose.ui.unit.Density r1) {
                r0 = this;
                int r1 = r0.value
                float r1 = (float) r1
                return r1
        }
    }

    /* compiled from: FontVariation.kt */
    @kotlin.Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0003\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0013\u0010\u0010\u001a\u00020\n2\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u0096\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0016J\b\u0010\u0015\u001a\u00020\u0003H\u0016J\u0012\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0016R\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\t\u001a\u00020\nX\u0096D¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u001a"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$SettingTextUnit;", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "axisName", "", "value", "Landroidx/compose/ui/unit/TextUnit;", "(Ljava/lang/String;JLkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAxisName", "()Ljava/lang/String;", "needsDensity", "", "getNeedsDensity", "()Z", "getValue-XSAIIZE", "()J", "J", "equals", "other", "", "hashCode", "", "toString", "toVariationValue", "", "density", "Landroidx/compose/ui/unit/Density;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    private static final class SettingTextUnit implements androidx.compose.ui.text.font.FontVariation.Setting {
        private final java.lang.String axisName;
        private final boolean needsDensity;
        private final long value;

        private SettingTextUnit(java.lang.String r1, long r2) {
                r0 = this;
                r0.<init>()
                r0.axisName = r1
                r0.value = r2
                r1 = 1
                r0.needsDensity = r1
                return
        }

        public /* synthetic */ SettingTextUnit(java.lang.String r1, long r2, kotlin.jvm.internal.DefaultConstructorMarker r4) {
                r0 = this;
                r0.<init>(r1, r2)
                return
        }

        public boolean equals(java.lang.Object r8) {
                r7 = this;
                r0 = 1
                if (r7 != r8) goto L4
                return r0
            L4:
                boolean r1 = r8 instanceof androidx.compose.ui.text.font.FontVariation.SettingTextUnit
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.lang.String r1 = r7.getAxisName()
                androidx.compose.ui.text.font.FontVariation$SettingTextUnit r8 = (androidx.compose.ui.text.font.FontVariation.SettingTextUnit) r8
                java.lang.String r3 = r8.getAxisName()
                boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
                if (r1 != 0) goto L1b
                return r2
            L1b:
                long r3 = r7.value
                long r5 = r8.value
                boolean r8 = androidx.compose.ui.unit.TextUnit.m6489equalsimpl0(r3, r5)
                if (r8 != 0) goto L26
                return r2
            L26:
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public java.lang.String getAxisName() {
                r1 = this;
                java.lang.String r0 = r1.axisName
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public boolean getNeedsDensity() {
                r1 = this;
                boolean r0 = r1.needsDensity
                return r0
        }

        /* renamed from: getValue-XSAIIZE  reason: not valid java name */
        public final long m5918getValueXSAIIZE() {
                r2 = this;
                long r0 = r2.value
                return r0
        }

        public int hashCode() {
                r3 = this;
                java.lang.String r0 = r3.getAxisName()
                int r0 = r0.hashCode()
                int r0 = r0 * 31
                long r1 = r3.value
                int r1 = androidx.compose.ui.unit.TextUnit.m6493hashCodeimpl(r1)
                int r0 = r0 + r1
                return r0
        }

        public java.lang.String toString() {
                r3 = this;
                java.lang.StringBuilder r0 = new java.lang.StringBuilder
                java.lang.String r1 = "FontVariation.Setting(axisName='"
                r0.<init>(r1)
                java.lang.String r1 = r3.getAxisName()
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r1 = "', value="
                java.lang.StringBuilder r0 = r0.append(r1)
                long r1 = r3.value
                java.lang.String r1 = androidx.compose.ui.unit.TextUnit.m6499toStringimpl(r1)
                java.lang.StringBuilder r0 = r0.append(r1)
                r1 = 41
                java.lang.StringBuilder r0 = r0.append(r1)
                java.lang.String r0 = r0.toString()
                return r0
        }

        @Override // androidx.compose.ui.text.font.FontVariation.Setting
        public float toVariationValue(androidx.compose.ui.unit.Density r3) {
                r2 = this;
                if (r3 == 0) goto Le
                long r0 = r2.value
                float r0 = androidx.compose.ui.unit.TextUnit.m6492getValueimpl(r0)
                float r3 = r3.getFontScale()
                float r0 = r0 * r3
                return r0
            Le:
                java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
                java.lang.String r0 = "density must not be null"
                java.lang.String r0 = r0.toString()
                r3.<init>(r0)
                throw r3
        }
    }

    /* compiled from: FontVariation.kt */
    @kotlin.Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0012\u0010\u0002\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00040\u0003\"\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0013\u0010\r\u001a\u00020\u00072\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010\u000f\u001a\u00020\u0010H\u0016R\u0014\u0010\u0006\u001a\u00020\u0007X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\n¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f¨\u0006\u0011"}, d2 = {"Landroidx/compose/ui/text/font/FontVariation$Settings;", "", "settings", "", "Landroidx/compose/ui/text/font/FontVariation$Setting;", "([Landroidx/compose/ui/text/font/FontVariation$Setting;)V", "needsDensity", "", "getNeedsDensity$ui_text_release", "()Z", "", "getSettings", "()Ljava/util/List;", "equals", "other", "hashCode", "", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public static final class Settings {
        public static final int $stable = 0;
        private final boolean needsDensity;
        private final java.util.List<androidx.compose.ui.text.font.FontVariation.Setting> settings;

        static {
                return
        }

        public Settings(androidx.compose.ui.text.font.FontVariation.Setting... r12) {
                r11 = this;
                r11.<init>()
                java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
                r0.<init>()
                java.util.Map r0 = (java.util.Map) r0
                int r1 = r12.length
                r2 = 0
                r3 = r2
            Ld:
                if (r3 >= r1) goto L2d
                r4 = r12[r3]
                java.lang.String r5 = r4.getAxisName()
                java.lang.Object r6 = r0.get(r5)
                if (r6 != 0) goto L25
                java.util.ArrayList r6 = new java.util.ArrayList
                r6.<init>()
                java.util.List r6 = (java.util.List) r6
                r0.put(r5, r6)
            L25:
                java.util.List r6 = (java.util.List) r6
                r6.add(r4)
                int r3 = r3 + 1
                goto Ld
            L2d:
                java.util.ArrayList r12 = new java.util.ArrayList
                r12.<init>()
                java.util.Collection r12 = (java.util.Collection) r12
                java.util.Set r0 = r0.entrySet()
                java.util.Iterator r0 = r0.iterator()
            L3c:
                boolean r1 = r0.hasNext()
                r3 = 1
                if (r1 == 0) goto L9a
                java.lang.Object r1 = r0.next()
                java.util.Map$Entry r1 = (java.util.Map.Entry) r1
                java.lang.Object r4 = r1.getKey()
                java.lang.String r4 = (java.lang.String) r4
                java.lang.Object r1 = r1.getValue()
                java.util.List r1 = (java.util.List) r1
                int r5 = r1.size()
                if (r5 != r3) goto L61
                java.lang.Iterable r1 = (java.lang.Iterable) r1
                kotlin.collections.CollectionsKt.addAll(r12, r1)
                goto L3c
            L61:
                java.lang.StringBuilder r12 = new java.lang.StringBuilder
                java.lang.String r0 = "'"
                r12.<init>(r0)
                java.lang.StringBuilder r12 = r12.append(r4)
                java.lang.String r0 = "' must be unique. Actual [ ["
                java.lang.StringBuilder r12 = r12.append(r0)
                r2 = r1
                java.lang.Iterable r2 = (java.lang.Iterable) r2
                r9 = 63
                r10 = 0
                r3 = 0
                r4 = 0
                r5 = 0
                r6 = 0
                r7 = 0
                r8 = 0
                java.lang.String r0 = kotlin.collections.CollectionsKt.joinToString$default(r2, r3, r4, r5, r6, r7, r8, r9, r10)
                java.lang.StringBuilder r12 = r12.append(r0)
                r0 = 93
                java.lang.StringBuilder r12 = r12.append(r0)
                java.lang.String r12 = r12.toString()
                java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
                java.lang.String r12 = r12.toString()
                r0.<init>(r12)
                throw r0
            L9a:
                java.util.List r12 = (java.util.List) r12
                java.util.Collection r12 = (java.util.Collection) r12
                java.util.ArrayList r0 = new java.util.ArrayList
                r0.<init>(r12)
                java.util.List r0 = (java.util.List) r0
                r11.settings = r0
                int r12 = r0.size()
                r1 = r2
            Lac:
                if (r1 >= r12) goto Lbf
                java.lang.Object r4 = r0.get(r1)
                androidx.compose.ui.text.font.FontVariation$Setting r4 = (androidx.compose.ui.text.font.FontVariation.Setting) r4
                boolean r4 = r4.getNeedsDensity()
                if (r4 == 0) goto Lbc
                r2 = r3
                goto Lbf
            Lbc:
                int r1 = r1 + 1
                goto Lac
            Lbf:
                r11.needsDensity = r2
                return
        }

        public boolean equals(java.lang.Object r4) {
                r3 = this;
                r0 = 1
                if (r3 != r4) goto L4
                return r0
            L4:
                boolean r1 = r4 instanceof androidx.compose.ui.text.font.FontVariation.Settings
                r2 = 0
                if (r1 != 0) goto La
                return r2
            La:
                java.util.List<androidx.compose.ui.text.font.FontVariation$Setting> r1 = r3.settings
                androidx.compose.ui.text.font.FontVariation$Settings r4 = (androidx.compose.ui.text.font.FontVariation.Settings) r4
                java.util.List<androidx.compose.ui.text.font.FontVariation$Setting> r4 = r4.settings
                boolean r4 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r4)
                if (r4 != 0) goto L17
                return r2
            L17:
                return r0
        }

        public final boolean getNeedsDensity$ui_text_release() {
                r1 = this;
                boolean r0 = r1.needsDensity
                return r0
        }

        public final java.util.List<androidx.compose.ui.text.font.FontVariation.Setting> getSettings() {
                r1 = this;
                java.util.List<androidx.compose.ui.text.font.FontVariation$Setting> r0 = r1.settings
                return r0
        }

        public int hashCode() {
                r1 = this;
                java.util.List<androidx.compose.ui.text.font.FontVariation$Setting> r0 = r1.settings
                int r0 = r0.hashCode()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.font.FontVariation r0 = new androidx.compose.ui.text.font.FontVariation
            r0.<init>()
            androidx.compose.ui.text.font.FontVariation.INSTANCE = r0
            return
    }

    private FontVariation() {
            r0 = this;
            r0.<init>()
            return
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting Setting(java.lang.String r3, float r4) {
            r2 = this;
            int r0 = r3.length()
            r1 = 4
            if (r0 != r1) goto Lf
            androidx.compose.ui.text.font.FontVariation$SettingFloat r0 = new androidx.compose.ui.text.font.FontVariation$SettingFloat
            r0.<init>(r3, r4)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        Lf:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r0 = "Name must be exactly four characters. Actual: '"
            r4.<init>(r0)
            java.lang.StringBuilder r3 = r4.append(r3)
            r4 = 39
            java.lang.StringBuilder r3 = r3.append(r4)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r4.<init>(r3)
            throw r4
    }

    /* renamed from: Settings-6EWAqTQ  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontVariation.Settings m5916Settings6EWAqTQ(androidx.compose.ui.text.font.FontWeight r4, int r5, androidx.compose.ui.text.font.FontVariation.Setting... r6) {
            r3 = this;
            androidx.compose.ui.text.font.FontVariation$Settings r0 = new androidx.compose.ui.text.font.FontVariation$Settings
            kotlin.jvm.internal.SpreadBuilder r1 = new kotlin.jvm.internal.SpreadBuilder
            r2 = 3
            r1.<init>(r2)
            int r4 = r4.getWeight()
            androidx.compose.ui.text.font.FontVariation$Setting r4 = r3.weight(r4)
            r1.add(r4)
            float r4 = (float) r5
            androidx.compose.ui.text.font.FontVariation$Setting r4 = r3.italic(r4)
            r1.add(r4)
            r1.addSpread(r6)
            int r4 = r1.size()
            androidx.compose.ui.text.font.FontVariation$Setting[] r4 = new androidx.compose.ui.text.font.FontVariation.Setting[r4]
            java.lang.Object[] r4 = r1.toArray(r4)
            androidx.compose.ui.text.font.FontVariation$Setting[] r4 = (androidx.compose.ui.text.font.FontVariation.Setting[]) r4
            r0.<init>(r4)
            return r0
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting grade(int r3) {
            r2 = this;
            r0 = -1000(0xfffffffffffffc18, float:NaN)
            if (r0 > r3) goto L12
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r3 >= r0) goto L12
            androidx.compose.ui.text.font.FontVariation$SettingInt r0 = new androidx.compose.ui.text.font.FontVariation$SettingInt
            java.lang.String r1 = "GRAD"
            r0.<init>(r1, r3)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L12:
            java.lang.IllegalArgumentException r3 = new java.lang.IllegalArgumentException
            java.lang.String r0 = "'GRAD' must be in -1000..1000"
            java.lang.String r0 = r0.toString()
            r3.<init>(r0)
            throw r3
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting italic(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L15
            r0 = 1065353216(0x3f800000, float:1.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L15
            androidx.compose.ui.text.font.FontVariation$SettingFloat r0 = new androidx.compose.ui.text.font.FontVariation$SettingFloat
            java.lang.String r1 = "ital"
            r0.<init>(r1, r3)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L15:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'ital' must be in 0.0f..1.0f. Actual: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    /* renamed from: opticalSizing--R2X_6o  reason: not valid java name */
    public final androidx.compose.ui.text.font.FontVariation.Setting m5917opticalSizingR2X_6o(long r4) {
            r3 = this;
            boolean r0 = androidx.compose.ui.unit.TextUnit.m6495isSpimpl(r4)
            if (r0 == 0) goto L11
            androidx.compose.ui.text.font.FontVariation$SettingTextUnit r0 = new androidx.compose.ui.text.font.FontVariation$SettingTextUnit
            java.lang.String r1 = "opsz"
            r2 = 0
            r0.<init>(r1, r4, r2)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L11:
            java.lang.IllegalArgumentException r4 = new java.lang.IllegalArgumentException
            java.lang.String r5 = "'opsz' must be provided in sp units"
            java.lang.String r5 = r5.toString()
            r4.<init>(r5)
            throw r4
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting slant(float r3) {
            r2 = this;
            r0 = -1028390912(0xffffffffc2b40000, float:-90.0)
            int r0 = (r0 > r3 ? 1 : (r0 == r3 ? 0 : -1))
            if (r0 > 0) goto L17
            r0 = 1119092736(0x42b40000, float:90.0)
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 > 0) goto L17
            androidx.compose.ui.text.font.FontVariation$SettingFloat r0 = new androidx.compose.ui.text.font.FontVariation$SettingFloat
            java.lang.String r1 = "slnt"
            r0.<init>(r1, r3)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L17:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'slnt' must be in -90f..90f. Actual: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting weight(int r3) {
            r2 = this;
            r0 = 1
            if (r0 > r3) goto L12
            r0 = 1001(0x3e9, float:1.403E-42)
            if (r3 >= r0) goto L12
            androidx.compose.ui.text.font.FontVariation$SettingInt r0 = new androidx.compose.ui.text.font.FontVariation$SettingInt
            java.lang.String r1 = "wght"
            r0.<init>(r1, r3)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L12:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'wght' value must be in [1, 1000]. Actual: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }

    public final androidx.compose.ui.text.font.FontVariation.Setting width(float r3) {
            r2 = this;
            r0 = 0
            int r0 = (r3 > r0 ? 1 : (r3 == r0 ? 0 : -1))
            if (r0 <= 0) goto L10
            androidx.compose.ui.text.font.FontVariation$SettingFloat r0 = new androidx.compose.ui.text.font.FontVariation$SettingFloat
            java.lang.String r1 = "wdth"
            r0.<init>(r1, r3)
            androidx.compose.ui.text.font.FontVariation$Setting r0 = (androidx.compose.ui.text.font.FontVariation.Setting) r0
            return r0
        L10:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "'wdth' must be strictly > 0.0f. Actual: "
            r0.<init>(r1)
            java.lang.StringBuilder r3 = r0.append(r3)
            java.lang.String r3 = r3.toString()
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r3 = r3.toString()
            r0.<init>(r3)
            throw r0
    }
}
