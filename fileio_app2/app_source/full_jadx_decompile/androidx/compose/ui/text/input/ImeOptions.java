package androidx.compose.ui.text.input;
/* compiled from: ImeOptions.kt */
@kotlin.Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+BE\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\rB9\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0002\u0010\u000eBM\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0010¢\u0006\u0002\u0010\u0011JD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\nH\u0007ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010 JP\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0007ø\u0001\u0000¢\u0006\u0004\b!\u0010\"JX\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000f\u001a\u00020\u0010ø\u0001\u0000¢\u0006\u0004\b#\u0010$J\u0013\u0010%\u001a\u00020\u00032\b\u0010&\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\b\u0010'\u001a\u00020(H\u0016J\b\u0010)\u001a\u00020*H\u0016R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0004\u001a\u00020\u0005ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u000f\u001a\u00020\u0010¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0019\u0010\t\u001a\u00020\nø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0019\u0010\u0015R\u0019\u0010\u0007\u001a\u00020\bø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u001a\u0010\u0015R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006,"}, d2 = {"Landroidx/compose/ui/text/input/ImeOptions;", "", "singleLine", "", "capitalization", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "autoCorrect", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "platformImeOptions", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(ZIZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "hintLocales", "Landroidx/compose/ui/text/intl/LocaleList;", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;Landroidx/compose/ui/text/intl/LocaleList;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAutoCorrect", "()Z", "getCapitalization-IUNYP9k", "()I", "I", "getHintLocales", "()Landroidx/compose/ui/text/intl/LocaleList;", "getImeAction-eUduSuo", "getKeyboardType-PjHm6EE", "getPlatformImeOptions", "()Landroidx/compose/ui/text/input/PlatformImeOptions;", "getSingleLine", "copy", "copy-uxg59PA", "(ZIZII)Landroidx/compose/ui/text/input/ImeOptions;", "copy-YTHSh70", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;)Landroidx/compose/ui/text/input/ImeOptions;", "copy-wBHncE4", "(ZIZIILandroidx/compose/ui/text/input/PlatformImeOptions;Landroidx/compose/ui/text/intl/LocaleList;)Landroidx/compose/ui/text/input/ImeOptions;", "equals", "other", "hashCode", "", "toString", "", "Companion", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ImeOptions {
    public static final int $stable = 0;
    public static final androidx.compose.ui.text.input.ImeOptions.Companion Companion = null;
    private static final androidx.compose.ui.text.input.ImeOptions Default = null;
    private final boolean autoCorrect;
    private final int capitalization;
    private final androidx.compose.ui.text.intl.LocaleList hintLocales;
    private final int imeAction;
    private final int keyboardType;
    private final androidx.compose.ui.text.input.PlatformImeOptions platformImeOptions;
    private final boolean singleLine;

    /* compiled from: ImeOptions.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, d2 = {"Landroidx/compose/ui/text/input/ImeOptions$Companion;", "", "()V", "Default", "Landroidx/compose/ui/text/input/ImeOptions;", "getDefault", "()Landroidx/compose/ui/text/input/ImeOptions;", "ui-text_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public final androidx.compose.ui.text.input.ImeOptions getDefault() {
                r1 = this;
                androidx.compose.ui.text.input.ImeOptions r0 = androidx.compose.ui.text.input.ImeOptions.access$getDefault$cp()
                return r0
        }
    }

    static {
            androidx.compose.ui.text.input.ImeOptions$Companion r0 = new androidx.compose.ui.text.input.ImeOptions$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.ui.text.input.ImeOptions.Companion = r0
            androidx.compose.ui.text.input.ImeOptions r0 = new androidx.compose.ui.text.input.ImeOptions
            r10 = 127(0x7f, float:1.78E-43)
            r11 = 0
            r3 = 0
            r4 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r8 = 0
            r9 = 0
            r2 = r0
            r2.<init>(r3, r4, r5, r6, r7, r8, r9, r10, r11)
            androidx.compose.ui.text.input.ImeOptions.Default = r0
            return
    }

    private ImeOptions(boolean r11, int r12, boolean r13, int r14, int r15) {
            r10 = this;
            r8 = 64
            r9 = 0
            r6 = 0
            r7 = 0
            r0 = r10
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ ImeOptions(boolean r8, int r9, boolean r10, int r11, int r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto L5
            r8 = 0
        L5:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto L10
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r8 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r9 = r8.m5995getNoneIUNYP9k()
        L10:
            r2 = r9
            r8 = r13 & 4
            if (r8 == 0) goto L16
            r10 = 1
        L16:
            r3 = r10
            r8 = r13 & 8
            if (r8 == 0) goto L21
            androidx.compose.ui.text.input.KeyboardType$Companion r8 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r11 = r8.m6023getTextPjHm6EE()
        L21:
            r4 = r11
            r8 = r13 & 16
            if (r8 == 0) goto L2c
            androidx.compose.ui.text.input.ImeAction$Companion r8 = androidx.compose.ui.text.input.ImeAction.Companion
            int r12 = r8.m5962getDefaulteUduSuo()
        L2c:
            r5 = r12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private ImeOptions(boolean r11, int r12, boolean r13, int r14, int r15, androidx.compose.ui.text.input.PlatformImeOptions r16) {
            r10 = this;
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r8 = r0.getEmpty()
            r9 = 0
            r1 = r10
            r2 = r11
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ ImeOptions(boolean r8, int r9, boolean r10, int r11, int r12, androidx.compose.ui.text.input.PlatformImeOptions r13, int r14, kotlin.jvm.internal.DefaultConstructorMarker r15) {
            r7 = this;
            r0 = r14 & 1
            if (r0 == 0) goto L6
            r0 = 0
            goto L7
        L6:
            r0 = r8
        L7:
            r1 = r14 & 2
            if (r1 == 0) goto L12
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5995getNoneIUNYP9k()
            goto L13
        L12:
            r1 = r9
        L13:
            r2 = r14 & 4
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = r10
        L1a:
            r3 = r14 & 8
            if (r3 == 0) goto L25
            androidx.compose.ui.text.input.KeyboardType$Companion r3 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r3 = r3.m6023getTextPjHm6EE()
            goto L26
        L25:
            r3 = r11
        L26:
            r4 = r14 & 16
            if (r4 == 0) goto L31
            androidx.compose.ui.text.input.ImeAction$Companion r4 = androidx.compose.ui.text.input.ImeAction.Companion
            int r4 = r4.m5962getDefaulteUduSuo()
            goto L32
        L31:
            r4 = r12
        L32:
            r5 = r14 & 32
            if (r5 == 0) goto L38
            r5 = 0
            goto L39
        L38:
            r5 = r13
        L39:
            r6 = 0
            r8 = r7
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r8.<init>(r9, r10, r11, r12, r13, r14, r15)
            return
    }

    private ImeOptions(boolean r1, int r2, boolean r3, int r4, int r5, androidx.compose.ui.text.input.PlatformImeOptions r6, androidx.compose.ui.text.intl.LocaleList r7) {
            r0 = this;
            r0.<init>()
            r0.singleLine = r1
            r0.capitalization = r2
            r0.autoCorrect = r3
            r0.keyboardType = r4
            r0.imeAction = r5
            r0.platformImeOptions = r6
            r0.hintLocales = r7
            return
    }

    public /* synthetic */ ImeOptions(boolean r9, int r10, boolean r11, int r12, int r13, androidx.compose.ui.text.input.PlatformImeOptions r14, androidx.compose.ui.text.intl.LocaleList r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r8 = this;
            r0 = r16 & 1
            if (r0 == 0) goto L6
            r0 = 0
            goto L7
        L6:
            r0 = r9
        L7:
            r1 = r16 & 2
            if (r1 == 0) goto L12
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5995getNoneIUNYP9k()
            goto L13
        L12:
            r1 = r10
        L13:
            r2 = r16 & 4
            if (r2 == 0) goto L19
            r2 = 1
            goto L1a
        L19:
            r2 = r11
        L1a:
            r3 = r16 & 8
            if (r3 == 0) goto L25
            androidx.compose.ui.text.input.KeyboardType$Companion r3 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r3 = r3.m6023getTextPjHm6EE()
            goto L26
        L25:
            r3 = r12
        L26:
            r4 = r16 & 16
            if (r4 == 0) goto L31
            androidx.compose.ui.text.input.ImeAction$Companion r4 = androidx.compose.ui.text.input.ImeAction.Companion
            int r4 = r4.m5962getDefaulteUduSuo()
            goto L32
        L31:
            r4 = r13
        L32:
            r5 = r16 & 32
            if (r5 == 0) goto L38
            r5 = 0
            goto L39
        L38:
            r5 = r14
        L39:
            r6 = r16 & 64
            if (r6 == 0) goto L44
            androidx.compose.ui.text.intl.LocaleList$Companion r6 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r6 = r6.getEmpty()
            goto L45
        L44:
            r6 = r15
        L45:
            r7 = 0
            r9 = r8
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            r15 = r5
            r16 = r6
            r17 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public /* synthetic */ ImeOptions(boolean r1, int r2, boolean r3, int r4, int r5, androidx.compose.ui.text.input.PlatformImeOptions r6, androidx.compose.ui.text.intl.LocaleList r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional hintLocales parameter.")
    public /* synthetic */ ImeOptions(boolean r1, int r2, boolean r3, int r4, int r5, androidx.compose.ui.text.input.PlatformImeOptions r6, kotlin.jvm.internal.DefaultConstructorMarker r7) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ ImeOptions(boolean r1, int r2, boolean r3, int r4, int r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    public static final /* synthetic */ androidx.compose.ui.text.input.ImeOptions access$getDefault$cp() {
            androidx.compose.ui.text.input.ImeOptions r0 = androidx.compose.ui.text.input.ImeOptions.Default
            return r0
    }

    /* renamed from: copy-YTHSh70$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.input.ImeOptions m5971copyYTHSh70$default(androidx.compose.ui.text.input.ImeOptions r4, boolean r5, int r6, boolean r7, int r8, int r9, androidx.compose.ui.text.input.PlatformImeOptions r10, int r11, java.lang.Object r12) {
            r12 = r11 & 1
            if (r12 == 0) goto L6
            boolean r5 = r4.singleLine
        L6:
            r12 = r11 & 2
            if (r12 == 0) goto Lc
            int r6 = r4.capitalization
        Lc:
            r12 = r6
            r6 = r11 & 4
            if (r6 == 0) goto L13
            boolean r7 = r4.autoCorrect
        L13:
            r0 = r7
            r6 = r11 & 8
            if (r6 == 0) goto L1a
            int r8 = r4.keyboardType
        L1a:
            r1 = r8
            r6 = r11 & 16
            if (r6 == 0) goto L21
            int r9 = r4.imeAction
        L21:
            r2 = r9
            r6 = r11 & 32
            if (r6 == 0) goto L28
            androidx.compose.ui.text.input.PlatformImeOptions r10 = r4.platformImeOptions
        L28:
            r3 = r10
            r6 = r4
            r7 = r5
            r8 = r12
            r9 = r0
            r10 = r1
            r11 = r2
            r12 = r3
            androidx.compose.ui.text.input.ImeOptions r4 = r6.m5974copyYTHSh70(r7, r8, r9, r10, r11, r12)
            return r4
    }

    /* renamed from: copy-uxg59PA$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.input.ImeOptions m5972copyuxg59PA$default(androidx.compose.ui.text.input.ImeOptions r3, boolean r4, int r5, boolean r6, int r7, int r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            boolean r4 = r3.singleLine
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Lc
            int r5 = r3.capitalization
        Lc:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L13
            boolean r6 = r3.autoCorrect
        L13:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1a
            int r7 = r3.keyboardType
        L1a:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L21
            int r8 = r3.imeAction
        L21:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.ui.text.input.ImeOptions r3 = r5.m5975copyuxg59PA(r6, r7, r8, r9, r10)
            return r3
    }

    /* renamed from: copy-wBHncE4$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.ui.text.input.ImeOptions m5973copywBHncE4$default(androidx.compose.ui.text.input.ImeOptions r5, boolean r6, int r7, boolean r8, int r9, int r10, androidx.compose.ui.text.input.PlatformImeOptions r11, androidx.compose.ui.text.intl.LocaleList r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            boolean r6 = r5.singleLine
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            int r7 = r5.capitalization
        Lc:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L13
            boolean r8 = r5.autoCorrect
        L13:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1a
            int r9 = r5.keyboardType
        L1a:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L21
            int r10 = r5.imeAction
        L21:
            r2 = r10
            r7 = r13 & 32
            if (r7 == 0) goto L28
            androidx.compose.ui.text.input.PlatformImeOptions r11 = r5.platformImeOptions
        L28:
            r3 = r11
            r7 = r13 & 64
            if (r7 == 0) goto L2f
            androidx.compose.ui.text.intl.LocaleList r12 = r5.hintLocales
        L2f:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.ui.text.input.ImeOptions r5 = r7.m5976copywBHncE4(r8, r9, r10, r11, r12, r13, r14)
            return r5
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional hintLocales parameter.")
    /* renamed from: copy-YTHSh70  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.input.ImeOptions m5974copyYTHSh70(boolean r12, int r13, boolean r14, int r15, int r16, androidx.compose.ui.text.input.PlatformImeOptions r17) {
            r11 = this;
            androidx.compose.ui.text.input.ImeOptions r9 = new androidx.compose.ui.text.input.ImeOptions
            r10 = r11
            androidx.compose.ui.text.intl.LocaleList r7 = r10.hintLocales
            r8 = 0
            r0 = r9
            r1 = r12
            r2 = r13
            r3 = r14
            r4 = r15
            r5 = r16
            r6 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    /* renamed from: copy-uxg59PA  reason: not valid java name */
    public final /* synthetic */ androidx.compose.ui.text.input.ImeOptions m5975copyuxg59PA(boolean r11, int r12, boolean r13, int r14, int r15) {
            r10 = this;
            androidx.compose.ui.text.input.ImeOptions r9 = new androidx.compose.ui.text.input.ImeOptions
            androidx.compose.ui.text.input.PlatformImeOptions r6 = r10.platformImeOptions
            androidx.compose.ui.text.intl.LocaleList r7 = r10.hintLocales
            r8 = 0
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    /* renamed from: copy-wBHncE4  reason: not valid java name */
    public final androidx.compose.ui.text.input.ImeOptions m5976copywBHncE4(boolean r11, int r12, boolean r13, int r14, int r15, androidx.compose.ui.text.input.PlatformImeOptions r16, androidx.compose.ui.text.intl.LocaleList r17) {
            r10 = this;
            androidx.compose.ui.text.input.ImeOptions r9 = new androidx.compose.ui.text.input.ImeOptions
            r8 = 0
            r0 = r9
            r1 = r11
            r2 = r12
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.ui.text.input.ImeOptions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            boolean r1 = r4.singleLine
            androidx.compose.ui.text.input.ImeOptions r5 = (androidx.compose.ui.text.input.ImeOptions) r5
            boolean r3 = r5.singleLine
            if (r1 == r3) goto L13
            return r2
        L13:
            int r1 = r4.capitalization
            int r3 = r5.capitalization
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r1, r3)
            if (r1 != 0) goto L1e
            return r2
        L1e:
            boolean r1 = r4.autoCorrect
            boolean r3 = r5.autoCorrect
            if (r1 == r3) goto L25
            return r2
        L25:
            int r1 = r4.keyboardType
            int r3 = r5.keyboardType
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r1, r3)
            if (r1 != 0) goto L30
            return r2
        L30:
            int r1 = r4.imeAction
            int r3 = r5.imeAction
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r1, r3)
            if (r1 != 0) goto L3b
            return r2
        L3b:
            androidx.compose.ui.text.input.PlatformImeOptions r1 = r4.platformImeOptions
            androidx.compose.ui.text.input.PlatformImeOptions r3 = r5.platformImeOptions
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L46
            return r2
        L46:
            androidx.compose.ui.text.intl.LocaleList r1 = r4.hintLocales
            androidx.compose.ui.text.intl.LocaleList r5 = r5.hintLocales
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L51
            return r2
        L51:
            return r0
    }

    public final boolean getAutoCorrect() {
            r1 = this;
            boolean r0 = r1.autoCorrect
            return r0
    }

    /* renamed from: getCapitalization-IUNYP9k  reason: not valid java name */
    public final int m5977getCapitalizationIUNYP9k() {
            r1 = this;
            int r0 = r1.capitalization
            return r0
    }

    public final androidx.compose.ui.text.intl.LocaleList getHintLocales() {
            r1 = this;
            androidx.compose.ui.text.intl.LocaleList r0 = r1.hintLocales
            return r0
    }

    /* renamed from: getImeAction-eUduSuo  reason: not valid java name */
    public final int m5978getImeActioneUduSuo() {
            r1 = this;
            int r0 = r1.imeAction
            return r0
    }

    /* renamed from: getKeyboardType-PjHm6EE  reason: not valid java name */
    public final int m5979getKeyboardTypePjHm6EE() {
            r1 = this;
            int r0 = r1.keyboardType
            return r0
    }

    public final androidx.compose.ui.text.input.PlatformImeOptions getPlatformImeOptions() {
            r1 = this;
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r1.platformImeOptions
            return r0
    }

    public final boolean getSingleLine() {
            r1 = this;
            boolean r0 = r1.singleLine
            return r0
    }

    public int hashCode() {
            r2 = this;
            boolean r0 = r2.singleLine
            int r0 = java.lang.Boolean.hashCode(r0)
            int r0 = r0 * 31
            int r1 = r2.capitalization
            int r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5986hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            boolean r1 = r2.autoCorrect
            int r1 = java.lang.Boolean.hashCode(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.keyboardType
            int r1 = androidx.compose.ui.text.input.KeyboardType.m6003hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r2.imeAction
            int r1 = androidx.compose.ui.text.input.ImeAction.m5950hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.input.PlatformImeOptions r1 = r2.platformImeOptions
            if (r1 == 0) goto L35
            int r1 = r1.hashCode()
            goto L36
        L35:
            r1 = 0
        L36:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.intl.LocaleList r1 = r2.hintLocales
            int r1 = r1.hashCode()
            int r0 = r0 + r1
            return r0
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "ImeOptions(singleLine="
            r0.<init>(r1)
            boolean r1 = r2.singleLine
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", capitalization="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.capitalization
            java.lang.String r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5987toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", autoCorrect="
            java.lang.StringBuilder r0 = r0.append(r1)
            boolean r1 = r2.autoCorrect
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", keyboardType="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.keyboardType
            java.lang.String r1 = androidx.compose.ui.text.input.KeyboardType.m6004toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", imeAction="
            java.lang.StringBuilder r0 = r0.append(r1)
            int r1 = r2.imeAction
            java.lang.String r1 = androidx.compose.ui.text.input.ImeAction.m5951toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", platformImeOptions="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.input.PlatformImeOptions r1 = r2.platformImeOptions
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", hintLocales="
            java.lang.StringBuilder r0 = r0.append(r1)
            androidx.compose.ui.text.intl.LocaleList r1 = r2.hintLocales
            java.lang.StringBuilder r0 = r0.append(r1)
            r1 = 41
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r0 = r0.toString()
            return r0
    }
}
