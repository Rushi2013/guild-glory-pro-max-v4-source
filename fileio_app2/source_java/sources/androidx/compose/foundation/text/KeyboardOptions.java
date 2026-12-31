package androidx.compose.foundation.text;
/* compiled from: KeyboardOptions.kt */
@kotlin.Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b3\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0007\u0018\u0000 J2\u00020\u0001:\u0001JBQ\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u000fB/\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\u0010B;\b\u0017\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\u0011BS\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0007\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\u0002\u0010\u0013J:\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107JF\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000bH\u0007ø\u0001\u0000¢\u0006\u0004\b8\u00109J^\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eH\u0007ø\u0001\u0000¢\u0006\u0004\b:\u0010;J^\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000eø\u0001\u0000¢\u0006\u0004\b:\u0010<J\u0013\u0010=\u001a\u00020\u00052\b\u0010>\u001a\u0004\u0018\u00010\u0001H\u0096\u0002J\u0017\u0010?\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0000H\u0001¢\u0006\u0002\b@J\b\u0010A\u001a\u00020BH\u0016J\u0010\u0010C\u001a\u00020\u00002\b\u0010>\u001a\u0004\u0018\u00010\u0000J\u0017\u0010D\u001a\u00020E2\b\b\u0002\u0010F\u001a\u00020\u0005H\u0000¢\u0006\u0002\bGJ\b\u0010H\u001a\u00020IH\u0016R\u001a\u0010\u0004\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0014\u0010\u001b\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u0017R\u0019\u0010\u0002\u001a\u00020\u0003ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b\u001d\u0010\u001eR\u001a\u0010 \u001a\u00020\u00038BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b!\u0010\u001eR\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0014\u0010$\u001a\u00020\u000e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010#R\u0019\u0010\b\u001a\u00020\tø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b&\u0010\u001eR\u001a\u0010'\u001a\u00020\t8@X\u0080\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b(\u0010\u001eR\u0014\u0010)\u001a\u00020\u00058BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b)\u0010\u0017R\u0019\u0010\u0006\u001a\u00020\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\u001f\u001a\u0004\b*\u0010\u001eR\u001a\u0010+\u001a\u00020\u00078BX\u0082\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\u001a\u0004\b,\u0010\u001eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b¢\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001a\u0010/\u001a\u00020\u00058FX\u0087\u0004¢\u0006\f\u0012\u0004\b0\u0010\u0015\u001a\u0004\b1\u0010\u0017R\u0015\u0010\f\u001a\u0004\u0018\u00010\u0005¢\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b2\u0010\u0019R\u0014\u00103\u001a\u00020\u00058@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b4\u0010\u0017\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006K"}, d2 = {"Landroidx/compose/foundation/text/KeyboardOptions;", "", "capitalization", "Landroidx/compose/ui/text/input/KeyboardCapitalization;", "autoCorrect", "", "keyboardType", "Landroidx/compose/ui/text/input/KeyboardType;", "imeAction", "Landroidx/compose/ui/text/input/ImeAction;", "platformImeOptions", "Landroidx/compose/ui/text/input/PlatformImeOptions;", "showKeyboardOnFocus", "hintLocales", "Landroidx/compose/ui/text/intl/LocaleList;", "(IZIILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "(IZIILkotlin/jvm/internal/DefaultConstructorMarker;)V", "(IZIILandroidx/compose/ui/text/input/PlatformImeOptions;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "autoCorrectEnabled", "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getAutoCorrect$annotations", "()V", "getAutoCorrect", "()Z", "getAutoCorrectEnabled", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "autoCorrectOrDefault", "getAutoCorrectOrDefault", "getCapitalization-IUNYP9k", "()I", "I", "capitalizationOrDefault", "getCapitalizationOrDefault-IUNYP9k", "getHintLocales", "()Landroidx/compose/ui/text/intl/LocaleList;", "hintLocalesOrDefault", "getHintLocalesOrDefault", "getImeAction-eUduSuo", "imeActionOrDefault", "getImeActionOrDefault-eUduSuo$foundation_release", "isCompletelyUnspecified", "getKeyboardType-PjHm6EE", "keyboardTypeOrDefault", "getKeyboardTypeOrDefault-PjHm6EE", "getPlatformImeOptions", "()Landroidx/compose/ui/text/input/PlatformImeOptions;", "shouldShowKeyboardOnFocus", "getShouldShowKeyboardOnFocus$annotations", "getShouldShowKeyboardOnFocus", "getShowKeyboardOnFocus", "showKeyboardOnFocusOrDefault", "getShowKeyboardOnFocusOrDefault$foundation_release", "copy", "copy-3m2b7yw", "(IZII)Landroidx/compose/foundation/text/KeyboardOptions;", "copy-ij11fho", "(IZIILandroidx/compose/ui/text/input/PlatformImeOptions;)Landroidx/compose/foundation/text/KeyboardOptions;", "copy-INvB4aQ", "(IZIILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;)Landroidx/compose/foundation/text/KeyboardOptions;", "(ILjava/lang/Boolean;IILandroidx/compose/ui/text/input/PlatformImeOptions;Ljava/lang/Boolean;Landroidx/compose/ui/text/intl/LocaleList;)Landroidx/compose/foundation/text/KeyboardOptions;", "equals", "other", "fillUnspecifiedValuesWith", "fillUnspecifiedValuesWith$foundation_release", "hashCode", "", "merge", "toImeOptions", "Landroidx/compose/ui/text/input/ImeOptions;", "singleLine", "toImeOptions$foundation_release", "toString", "", "Companion", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class KeyboardOptions {
    public static final int $stable = 0;
    public static final androidx.compose.foundation.text.KeyboardOptions.Companion Companion = null;
    private static final androidx.compose.foundation.text.KeyboardOptions Default = null;
    private static final androidx.compose.foundation.text.KeyboardOptions SecureTextField = null;
    private final java.lang.Boolean autoCorrectEnabled;
    private final int capitalization;
    private final androidx.compose.ui.text.intl.LocaleList hintLocales;
    private final int imeAction;
    private final int keyboardType;
    private final androidx.compose.ui.text.input.PlatformImeOptions platformImeOptions;
    private final java.lang.Boolean showKeyboardOnFocus;

    /* compiled from: KeyboardOptions.kt */
    @kotlin.Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u001c\u0010\b\u001a\u00020\u00048\u0000X\u0081\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\u0002\u001a\u0004\b\n\u0010\u0007¨\u0006\u000b"}, d2 = {"Landroidx/compose/foundation/text/KeyboardOptions$Companion;", "", "()V", "Default", "Landroidx/compose/foundation/text/KeyboardOptions;", "getDefault$annotations", "getDefault", "()Landroidx/compose/foundation/text/KeyboardOptions;", "SecureTextField", "getSecureTextField$foundation_release$annotations", "getSecureTextField$foundation_release", "foundation_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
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

        public static /* synthetic */ void getDefault$annotations() {
                return
        }

        public static /* synthetic */ void getSecureTextField$foundation_release$annotations() {
                return
        }

        public final androidx.compose.foundation.text.KeyboardOptions getDefault() {
                r1 = this;
                androidx.compose.foundation.text.KeyboardOptions r0 = androidx.compose.foundation.text.KeyboardOptions.access$getDefault$cp()
                return r0
        }

        public final androidx.compose.foundation.text.KeyboardOptions getSecureTextField$foundation_release() {
                r1 = this;
                androidx.compose.foundation.text.KeyboardOptions r0 = androidx.compose.foundation.text.KeyboardOptions.access$getSecureTextField$cp()
                return r0
        }
    }

    static {
            androidx.compose.foundation.text.KeyboardOptions$Companion r0 = new androidx.compose.foundation.text.KeyboardOptions$Companion
            r1 = 0
            r0.<init>(r1)
            androidx.compose.foundation.text.KeyboardOptions.Companion = r0
            androidx.compose.foundation.text.KeyboardOptions r0 = new androidx.compose.foundation.text.KeyboardOptions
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
            androidx.compose.foundation.text.KeyboardOptions.Default = r0
            androidx.compose.foundation.text.KeyboardOptions r0 = new androidx.compose.foundation.text.KeyboardOptions
            r1 = 0
            java.lang.Boolean r14 = java.lang.Boolean.valueOf(r1)
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r15 = r1.m6021getPasswordPjHm6EE()
            r20 = 121(0x79, float:1.7E-43)
            r21 = 0
            r13 = 0
            r16 = 0
            r17 = 0
            r18 = 0
            r19 = 0
            r12 = r0
            r12.<init>(r13, r14, r15, r16, r17, r18, r19, r20, r21)
            androidx.compose.foundation.text.KeyboardOptions.SecureTextField = r0
            return
    }

    private KeyboardOptions(int r1, java.lang.Boolean r2, int r3, int r4, androidx.compose.ui.text.input.PlatformImeOptions r5, java.lang.Boolean r6, androidx.compose.ui.text.intl.LocaleList r7) {
            r0 = this;
            r0.<init>()
            r0.capitalization = r1
            r0.autoCorrectEnabled = r2
            r0.keyboardType = r3
            r0.imeAction = r4
            r0.platformImeOptions = r5
            r0.showKeyboardOnFocus = r6
            r0.hintLocales = r7
            return
    }

    public /* synthetic */ KeyboardOptions(int r9, java.lang.Boolean r10, int r11, int r12, androidx.compose.ui.text.input.PlatformImeOptions r13, java.lang.Boolean r14, androidx.compose.ui.text.intl.LocaleList r15, int r16, kotlin.jvm.internal.DefaultConstructorMarker r17) {
            r8 = this;
            r0 = r16 & 1
            if (r0 == 0) goto Lb
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r0 = r0.m5997getUnspecifiedIUNYP9k()
            goto Lc
        Lb:
            r0 = r9
        Lc:
            r1 = r16 & 2
            r2 = 0
            if (r1 == 0) goto L13
            r1 = r2
            goto L14
        L13:
            r1 = r10
        L14:
            r3 = r16 & 4
            if (r3 == 0) goto L1f
            androidx.compose.ui.text.input.KeyboardType$Companion r3 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r3 = r3.m6024getUnspecifiedPjHm6EE()
            goto L20
        L1f:
            r3 = r11
        L20:
            r4 = r16 & 8
            if (r4 == 0) goto L2b
            androidx.compose.ui.text.input.ImeAction$Companion r4 = androidx.compose.ui.text.input.ImeAction.Companion
            int r4 = r4.m5970getUnspecifiedeUduSuo()
            goto L2c
        L2b:
            r4 = r12
        L2c:
            r5 = r16 & 16
            if (r5 == 0) goto L32
            r5 = r2
            goto L33
        L32:
            r5 = r13
        L33:
            r6 = r16 & 32
            if (r6 == 0) goto L39
            r6 = r2
            goto L3a
        L39:
            r6 = r14
        L3a:
            r7 = r16 & 64
            if (r7 == 0) goto L3f
            goto L40
        L3f:
            r2 = r15
        L40:
            r7 = 0
            r9 = r8
            r10 = r0
            r11 = r1
            r12 = r3
            r13 = r4
            r14 = r5
            r15 = r6
            r16 = r2
            r17 = r7
            r9.<init>(r10, r11, r12, r13, r14, r15, r16, r17)
            return
    }

    public /* synthetic */ KeyboardOptions(int r1, java.lang.Boolean r2, int r3, int r4, androidx.compose.ui.text.input.PlatformImeOptions r5, java.lang.Boolean r6, androidx.compose.ui.text.intl.LocaleList r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    private KeyboardOptions(int r11, boolean r12, int r13, int r14) {
            r10 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r8 = 96
            r9 = 0
            r5 = 0
            r6 = 0
            r7 = 0
            r0 = r10
            r1 = r11
            r3 = r13
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ KeyboardOptions(int r7, boolean r8, int r9, int r10, int r11, kotlin.jvm.internal.DefaultConstructorMarker r12) {
            r6 = this;
            r12 = r11 & 1
            if (r12 == 0) goto La
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r7 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r7 = r7.m5997getUnspecifiedIUNYP9k()
        La:
            r1 = r7
            r7 = r11 & 2
            if (r7 == 0) goto L15
            androidx.compose.foundation.text.KeyboardOptions r7 = androidx.compose.foundation.text.KeyboardOptions.Default
            boolean r8 = r7.getAutoCorrectOrDefault()
        L15:
            r2 = r8
            r7 = r11 & 4
            if (r7 == 0) goto L20
            androidx.compose.ui.text.input.KeyboardType$Companion r7 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r9 = r7.m6024getUnspecifiedPjHm6EE()
        L20:
            r3 = r9
            r7 = r11 & 8
            if (r7 == 0) goto L2b
            androidx.compose.ui.text.input.ImeAction$Companion r7 = androidx.compose.ui.text.input.ImeAction.Companion
            int r10 = r7.m5962getDefaulteUduSuo()
        L2b:
            r4 = r10
            r5 = 0
            r0 = r6
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    private KeyboardOptions(int r11, boolean r12, int r13, int r14, androidx.compose.ui.text.input.PlatformImeOptions r15) {
            r10 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            androidx.compose.foundation.text.KeyboardOptions r12 = androidx.compose.foundation.text.KeyboardOptions.Default
            boolean r12 = r12.getShowKeyboardOnFocusOrDefault$foundation_release()
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r12)
            r8 = 64
            r9 = 0
            r7 = 0
            r0 = r10
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    public /* synthetic */ KeyboardOptions(int r8, boolean r9, int r10, int r11, androidx.compose.ui.text.input.PlatformImeOptions r12, int r13, kotlin.jvm.internal.DefaultConstructorMarker r14) {
            r7 = this;
            r14 = r13 & 1
            if (r14 == 0) goto La
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r8 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r8 = r8.m5995getNoneIUNYP9k()
        La:
            r1 = r8
            r8 = r13 & 2
            if (r8 == 0) goto L15
            androidx.compose.foundation.text.KeyboardOptions r8 = androidx.compose.foundation.text.KeyboardOptions.Default
            boolean r9 = r8.getAutoCorrectOrDefault()
        L15:
            r2 = r9
            r8 = r13 & 4
            if (r8 == 0) goto L20
            androidx.compose.ui.text.input.KeyboardType$Companion r8 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r10 = r8.m6023getTextPjHm6EE()
        L20:
            r3 = r10
            r8 = r13 & 8
            if (r8 == 0) goto L2b
            androidx.compose.ui.text.input.ImeAction$Companion r8 = androidx.compose.ui.text.input.ImeAction.Companion
            int r11 = r8.m5962getDefaulteUduSuo()
        L2b:
            r4 = r11
            r8 = r13 & 16
            if (r8 == 0) goto L31
            r12 = 0
        L31:
            r5 = r12
            r6 = 0
            r0 = r7
            r0.<init>(r1, r2, r3, r4, r5, r6)
            return
    }

    private KeyboardOptions(int r10, boolean r11, int r12, int r13, androidx.compose.ui.text.input.PlatformImeOptions r14, java.lang.Boolean r15, androidx.compose.ui.text.intl.LocaleList r16) {
            r9 = this;
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r11)
            r8 = 0
            r0 = r9
            r1 = r10
            r3 = r12
            r4 = r13
            r5 = r14
            r6 = r15
            r7 = r16
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return
    }

    public /* synthetic */ KeyboardOptions(int r11, boolean r12, int r13, int r14, androidx.compose.ui.text.input.PlatformImeOptions r15, java.lang.Boolean r16, androidx.compose.ui.text.intl.LocaleList r17, int r18, kotlin.jvm.internal.DefaultConstructorMarker r19) {
            r10 = this;
            r0 = r18 & 1
            if (r0 == 0) goto Lc
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r0 = r0.m5997getUnspecifiedIUNYP9k()
            r2 = r0
            goto Ld
        Lc:
            r2 = r11
        Ld:
            r0 = r18 & 4
            if (r0 == 0) goto L19
            androidx.compose.ui.text.input.KeyboardType$Companion r0 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r0 = r0.m6024getUnspecifiedPjHm6EE()
            r4 = r0
            goto L1a
        L19:
            r4 = r13
        L1a:
            r0 = r18 & 8
            if (r0 == 0) goto L26
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5970getUnspecifiedeUduSuo()
            r5 = r0
            goto L27
        L26:
            r5 = r14
        L27:
            r0 = r18 & 16
            r1 = 0
            if (r0 == 0) goto L2e
            r6 = r1
            goto L2f
        L2e:
            r6 = r15
        L2f:
            r0 = r18 & 32
            if (r0 == 0) goto L35
            r7 = r1
            goto L37
        L35:
            r7 = r16
        L37:
            r0 = r18 & 64
            if (r0 == 0) goto L3d
            r8 = r1
            goto L3f
        L3d:
            r8 = r17
        L3f:
            r9 = 0
            r1 = r10
            r3 = r12
            r1.<init>(r2, r3, r4, r5, r6, r7, r8, r9)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Please use the new constructor that takes optional autoCorrectEnabled parameter.", replaceWith = @kotlin.ReplaceWith(expression = "KeyboardOptions(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus,hintLocales = hintLocales)", imports = {}))
    public /* synthetic */ KeyboardOptions(int r1, boolean r2, int r3, int r4, androidx.compose.ui.text.input.PlatformImeOptions r5, java.lang.Boolean r6, androidx.compose.ui.text.intl.LocaleList r7, kotlin.jvm.internal.DefaultConstructorMarker r8) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5, r6, r7)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compat")
    public /* synthetic */ KeyboardOptions(int r1, boolean r2, int r3, int r4, androidx.compose.ui.text.input.PlatformImeOptions r5, kotlin.jvm.internal.DefaultConstructorMarker r6) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4, r5)
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new constructor that takes optional platformImeOptions parameter.")
    public /* synthetic */ KeyboardOptions(int r1, boolean r2, int r3, int r4, kotlin.jvm.internal.DefaultConstructorMarker r5) {
            r0 = this;
            r0.<init>(r1, r2, r3, r4)
            return
    }

    public static final /* synthetic */ androidx.compose.foundation.text.KeyboardOptions access$getDefault$cp() {
            androidx.compose.foundation.text.KeyboardOptions r0 = androidx.compose.foundation.text.KeyboardOptions.Default
            return r0
    }

    public static final /* synthetic */ androidx.compose.foundation.text.KeyboardOptions access$getSecureTextField$cp() {
            androidx.compose.foundation.text.KeyboardOptions r0 = androidx.compose.foundation.text.KeyboardOptions.SecureTextField
            return r0
    }

    /* renamed from: copy-3m2b7yw$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1000copy3m2b7yw$default(androidx.compose.foundation.text.KeyboardOptions r0, int r1, boolean r2, int r3, int r4, int r5, java.lang.Object r6) {
            r6 = r5 & 1
            if (r6 == 0) goto L6
            int r1 = r0.capitalization
        L6:
            r6 = r5 & 2
            if (r6 == 0) goto Le
            boolean r2 = r0.getAutoCorrectOrDefault()
        Le:
            r6 = r5 & 4
            if (r6 == 0) goto L14
            int r3 = r0.keyboardType
        L14:
            r5 = r5 & 8
            if (r5 == 0) goto L1a
            int r4 = r0.imeAction
        L1a:
            androidx.compose.foundation.text.KeyboardOptions r0 = r0.m1006copy3m2b7yw(r1, r2, r3, r4)
            return r0
    }

    /* renamed from: copy-INvB4aQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1001copyINvB4aQ$default(androidx.compose.foundation.text.KeyboardOptions r5, int r6, java.lang.Boolean r7, int r8, int r9, androidx.compose.ui.text.input.PlatformImeOptions r10, java.lang.Boolean r11, androidx.compose.ui.text.intl.LocaleList r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            int r6 = r5.capitalization
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Lc
            java.lang.Boolean r7 = r5.autoCorrectEnabled
        Lc:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L13
            int r8 = r5.keyboardType
        L13:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1a
            int r9 = r5.imeAction
        L1a:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L21
            androidx.compose.ui.text.input.PlatformImeOptions r10 = r5.platformImeOptions
        L21:
            r2 = r10
            r7 = r13 & 32
            r8 = 0
            if (r7 == 0) goto L29
            r3 = r8
            goto L2a
        L29:
            r3 = r11
        L2a:
            r7 = r13 & 64
            if (r7 == 0) goto L30
            r4 = r8
            goto L31
        L30:
            r4 = r12
        L31:
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.foundation.text.KeyboardOptions r5 = r7.m1007copyINvB4aQ(r8, r9, r10, r11, r12, r13, r14)
            return r5
    }

    /* renamed from: copy-INvB4aQ$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1002copyINvB4aQ$default(androidx.compose.foundation.text.KeyboardOptions r5, int r6, boolean r7, int r8, int r9, androidx.compose.ui.text.input.PlatformImeOptions r10, java.lang.Boolean r11, androidx.compose.ui.text.intl.LocaleList r12, int r13, java.lang.Object r14) {
            r14 = r13 & 1
            if (r14 == 0) goto L6
            int r6 = r5.capitalization
        L6:
            r14 = r13 & 2
            if (r14 == 0) goto Le
            boolean r7 = r5.getAutoCorrectOrDefault()
        Le:
            r14 = r7
            r7 = r13 & 4
            if (r7 == 0) goto L15
            int r8 = r5.keyboardType
        L15:
            r0 = r8
            r7 = r13 & 8
            if (r7 == 0) goto L1c
            int r9 = r5.imeAction
        L1c:
            r1 = r9
            r7 = r13 & 16
            if (r7 == 0) goto L23
            androidx.compose.ui.text.input.PlatformImeOptions r10 = r5.platformImeOptions
        L23:
            r2 = r10
            r7 = r13 & 32
            if (r7 == 0) goto L30
            boolean r7 = r5.getShowKeyboardOnFocusOrDefault$foundation_release()
            java.lang.Boolean r11 = java.lang.Boolean.valueOf(r7)
        L30:
            r3 = r11
            r7 = r13 & 64
            if (r7 == 0) goto L37
            androidx.compose.ui.text.intl.LocaleList r12 = r5.hintLocales
        L37:
            r4 = r12
            r7 = r5
            r8 = r6
            r9 = r14
            r10 = r0
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r4
            androidx.compose.foundation.text.KeyboardOptions r5 = r7.m1008copyINvB4aQ(r8, r9, r10, r11, r12, r13, r14)
            return r5
    }

    /* renamed from: copy-ij11fho$default  reason: not valid java name */
    public static /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1003copyij11fho$default(androidx.compose.foundation.text.KeyboardOptions r3, int r4, boolean r5, int r6, int r7, androidx.compose.ui.text.input.PlatformImeOptions r8, int r9, java.lang.Object r10) {
            r10 = r9 & 1
            if (r10 == 0) goto L6
            int r4 = r3.capitalization
        L6:
            r10 = r9 & 2
            if (r10 == 0) goto Le
            boolean r5 = r3.getAutoCorrectOrDefault()
        Le:
            r10 = r5
            r5 = r9 & 4
            if (r5 == 0) goto L15
            int r6 = r3.keyboardType
        L15:
            r0 = r6
            r5 = r9 & 8
            if (r5 == 0) goto L1c
            int r7 = r3.imeAction
        L1c:
            r1 = r7
            r5 = r9 & 16
            if (r5 == 0) goto L23
            androidx.compose.ui.text.input.PlatformImeOptions r8 = r3.platformImeOptions
        L23:
            r2 = r8
            r5 = r3
            r6 = r4
            r7 = r10
            r8 = r0
            r9 = r1
            r10 = r2
            androidx.compose.foundation.text.KeyboardOptions r3 = r5.m1009copyij11fho(r6, r7, r8, r9, r10)
            return r3
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Please use the autoCorrectEnabled property.")
    public static /* synthetic */ void getAutoCorrect$annotations() {
            return
    }

    private final boolean getAutoCorrectOrDefault() {
            r1 = this;
            java.lang.Boolean r0 = r1.autoCorrectEnabled
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            goto La
        L9:
            r0 = 1
        La:
            return r0
    }

    /* renamed from: getCapitalizationOrDefault-IUNYP9k  reason: not valid java name */
    private final int m1004getCapitalizationOrDefaultIUNYP9k() {
            r3 = this;
            int r0 = r3.capitalization
            androidx.compose.ui.text.input.KeyboardCapitalization r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5982boximpl(r0)
            int r1 = r0.m5988unboximpl()
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r2 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r2 = r2.m5997getUnspecifiedIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r1, r2)
            if (r1 != 0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 == 0) goto L1f
            int r0 = r0.m5988unboximpl()
            goto L25
        L1f:
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r0 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r0 = r0.m5995getNoneIUNYP9k()
        L25:
            return r0
    }

    private final androidx.compose.ui.text.intl.LocaleList getHintLocalesOrDefault() {
            r1 = this;
            androidx.compose.ui.text.intl.LocaleList r0 = r1.hintLocales
            if (r0 != 0) goto La
            androidx.compose.ui.text.intl.LocaleList$Companion r0 = androidx.compose.ui.text.intl.LocaleList.Companion
            androidx.compose.ui.text.intl.LocaleList r0 = r0.getEmpty()
        La:
            return r0
    }

    /* renamed from: getKeyboardTypeOrDefault-PjHm6EE  reason: not valid java name */
    private final int m1005getKeyboardTypeOrDefaultPjHm6EE() {
            r3 = this;
            int r0 = r3.keyboardType
            androidx.compose.ui.text.input.KeyboardType r0 = androidx.compose.ui.text.input.KeyboardType.m5999boximpl(r0)
            int r1 = r0.m6005unboximpl()
            androidx.compose.ui.text.input.KeyboardType$Companion r2 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r2 = r2.m6024getUnspecifiedPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r1, r2)
            if (r1 != 0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 == 0) goto L1f
            int r0 = r0.m6005unboximpl()
            goto L25
        L1f:
            androidx.compose.ui.text.input.KeyboardType$Companion r0 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r0 = r0.m6023getTextPjHm6EE()
        L25:
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Included for binary compatibility. Use showKeyboardOnFocus.")
    public static /* synthetic */ void getShouldShowKeyboardOnFocus$annotations() {
            return
    }

    private final boolean isCompletelyUnspecified() {
            r2 = this;
            int r0 = r2.capitalization
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r1 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r1 = r1.m5997getUnspecifiedIUNYP9k()
            boolean r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r0, r1)
            if (r0 == 0) goto L3c
            java.lang.Boolean r0 = r2.autoCorrectEnabled
            if (r0 != 0) goto L3c
            int r0 = r2.keyboardType
            androidx.compose.ui.text.input.KeyboardType$Companion r1 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r1 = r1.m6024getUnspecifiedPjHm6EE()
            boolean r0 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r0, r1)
            if (r0 == 0) goto L3c
            int r0 = r2.imeAction
            androidx.compose.ui.text.input.ImeAction$Companion r1 = androidx.compose.ui.text.input.ImeAction.Companion
            int r1 = r1.m5970getUnspecifiedeUduSuo()
            boolean r0 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r0, r1)
            if (r0 == 0) goto L3c
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r2.platformImeOptions
            if (r0 != 0) goto L3c
            java.lang.Boolean r0 = r2.showKeyboardOnFocus
            if (r0 != 0) goto L3c
            androidx.compose.ui.text.intl.LocaleList r0 = r2.hintLocales
            if (r0 != 0) goto L3c
            r0 = 1
            goto L3d
        L3c:
            r0 = 0
        L3d:
            return r0
    }

    public static /* synthetic */ androidx.compose.ui.text.input.ImeOptions toImeOptions$foundation_release$default(androidx.compose.foundation.text.KeyboardOptions r0, boolean r1, int r2, java.lang.Object r3) {
            r2 = r2 & 1
            if (r2 == 0) goto Le
            androidx.compose.ui.text.input.ImeOptions$Companion r1 = androidx.compose.ui.text.input.ImeOptions.Companion
            androidx.compose.ui.text.input.ImeOptions r1 = r1.getDefault()
            boolean r1 = r1.getSingleLine()
        Le:
            androidx.compose.ui.text.input.ImeOptions r0 = r0.toImeOptions$foundation_release(r1)
            return r0
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the new copy function that takes optional platformImeOptions parameter.")
    /* renamed from: copy-3m2b7yw  reason: not valid java name */
    public final /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1006copy3m2b7yw(int r11, boolean r12, int r13, int r14) {
            r10 = this;
            androidx.compose.foundation.text.KeyboardOptions r9 = new androidx.compose.foundation.text.KeyboardOptions
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            androidx.compose.ui.text.input.PlatformImeOptions r5 = r10.platformImeOptions
            java.lang.Boolean r6 = r10.showKeyboardOnFocus
            androidx.compose.ui.text.intl.LocaleList r7 = r10.hintLocales
            r8 = 0
            r0 = r9
            r1 = r11
            r3 = r13
            r4 = r14
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    /* renamed from: copy-INvB4aQ  reason: not valid java name */
    public final androidx.compose.foundation.text.KeyboardOptions m1007copyINvB4aQ(int r11, java.lang.Boolean r12, int r13, int r14, androidx.compose.ui.text.input.PlatformImeOptions r15, java.lang.Boolean r16, androidx.compose.ui.text.intl.LocaleList r17) {
            r10 = this;
            androidx.compose.foundation.text.KeyboardOptions r9 = new androidx.compose.foundation.text.KeyboardOptions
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

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Please use the copy function that takes an autoCorrectEnabled parameter.", replaceWith = @kotlin.ReplaceWith(expression = "copy(capitalization = capitalization, autoCorrectEnabled = autoCorrect, keyboardType = keyboardType, imeAction = imeAction,platformImeOptions = platformImeOptions, showKeyboardOnFocus = showKeyboardOnFocus ?: true,hintLocales = hintLocales)", imports = {}))
    /* renamed from: copy-INvB4aQ  reason: not valid java name */
    public final /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1008copyINvB4aQ(int r11, boolean r12, int r13, int r14, androidx.compose.ui.text.input.PlatformImeOptions r15, java.lang.Boolean r16, androidx.compose.ui.text.intl.LocaleList r17) {
            r10 = this;
            androidx.compose.foundation.text.KeyboardOptions r9 = new androidx.compose.foundation.text.KeyboardOptions
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            r8 = 0
            r0 = r9
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r15
            r6 = r16
            r7 = r17
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: copy-ij11fho  reason: not valid java name */
    public final /* synthetic */ androidx.compose.foundation.text.KeyboardOptions m1009copyij11fho(int r11, boolean r12, int r13, int r14, androidx.compose.ui.text.input.PlatformImeOptions r15) {
            r10 = this;
            androidx.compose.foundation.text.KeyboardOptions r9 = new androidx.compose.foundation.text.KeyboardOptions
            java.lang.Boolean r2 = java.lang.Boolean.valueOf(r12)
            java.lang.Boolean r6 = r10.showKeyboardOnFocus
            androidx.compose.ui.text.intl.LocaleList r7 = r10.hintLocales
            r8 = 0
            r0 = r9
            r1 = r11
            r3 = r13
            r4 = r14
            r5 = r15
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public boolean equals(java.lang.Object r5) {
            r4 = this;
            r0 = 1
            if (r4 != r5) goto L4
            return r0
        L4:
            boolean r1 = r5 instanceof androidx.compose.foundation.text.KeyboardOptions
            r2 = 0
            if (r1 != 0) goto La
            return r2
        La:
            int r1 = r4.capitalization
            androidx.compose.foundation.text.KeyboardOptions r5 = (androidx.compose.foundation.text.KeyboardOptions) r5
            int r3 = r5.capitalization
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r1, r3)
            if (r1 != 0) goto L17
            return r2
        L17:
            java.lang.Boolean r1 = r4.autoCorrectEnabled
            java.lang.Boolean r3 = r5.autoCorrectEnabled
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L22
            return r2
        L22:
            int r1 = r4.keyboardType
            int r3 = r5.keyboardType
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r1, r3)
            if (r1 != 0) goto L2d
            return r2
        L2d:
            int r1 = r4.imeAction
            int r3 = r5.imeAction
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r1, r3)
            if (r1 != 0) goto L38
            return r2
        L38:
            androidx.compose.ui.text.input.PlatformImeOptions r1 = r4.platformImeOptions
            androidx.compose.ui.text.input.PlatformImeOptions r3 = r5.platformImeOptions
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L43
            return r2
        L43:
            java.lang.Boolean r1 = r4.showKeyboardOnFocus
            java.lang.Boolean r3 = r5.showKeyboardOnFocus
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r3)
            if (r1 != 0) goto L4e
            return r2
        L4e:
            androidx.compose.ui.text.intl.LocaleList r1 = r4.hintLocales
            androidx.compose.ui.text.intl.LocaleList r5 = r5.hintLocales
            boolean r5 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r5)
            if (r5 != 0) goto L59
            return r2
        L59:
            return r0
    }

    public final androidx.compose.foundation.text.KeyboardOptions fillUnspecifiedValuesWith$foundation_release(androidx.compose.foundation.text.KeyboardOptions r13) {
            r12 = this;
            if (r13 == 0) goto La3
            boolean r0 = r13.isCompletelyUnspecified()
            if (r0 != 0) goto La3
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r13, r12)
            if (r0 == 0) goto L10
            goto La3
        L10:
            boolean r0 = r12.isCompletelyUnspecified()
            if (r0 == 0) goto L17
            return r13
        L17:
            int r0 = r12.capitalization
            androidx.compose.ui.text.input.KeyboardCapitalization r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5982boximpl(r0)
            int r1 = r0.m5988unboximpl()
            androidx.compose.ui.text.input.KeyboardCapitalization$Companion r2 = androidx.compose.ui.text.input.KeyboardCapitalization.Companion
            int r2 = r2.m5997getUnspecifiedIUNYP9k()
            boolean r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5985equalsimpl0(r1, r2)
            r2 = 0
            if (r1 != 0) goto L2f
            goto L30
        L2f:
            r0 = r2
        L30:
            if (r0 == 0) goto L37
            int r0 = r0.m5988unboximpl()
            goto L39
        L37:
            int r0 = r13.capitalization
        L39:
            r4 = r0
            java.lang.Boolean r0 = r12.autoCorrectEnabled
            if (r0 != 0) goto L40
            java.lang.Boolean r0 = r13.autoCorrectEnabled
        L40:
            r5 = r0
            int r0 = r12.keyboardType
            androidx.compose.ui.text.input.KeyboardType r0 = androidx.compose.ui.text.input.KeyboardType.m5999boximpl(r0)
            int r1 = r0.m6005unboximpl()
            androidx.compose.ui.text.input.KeyboardType$Companion r3 = androidx.compose.ui.text.input.KeyboardType.Companion
            int r3 = r3.m6024getUnspecifiedPjHm6EE()
            boolean r1 = androidx.compose.ui.text.input.KeyboardType.m6002equalsimpl0(r1, r3)
            if (r1 != 0) goto L58
            goto L59
        L58:
            r0 = r2
        L59:
            if (r0 == 0) goto L60
            int r0 = r0.m6005unboximpl()
            goto L62
        L60:
            int r0 = r13.keyboardType
        L62:
            r6 = r0
            int r0 = r12.imeAction
            androidx.compose.ui.text.input.ImeAction r0 = androidx.compose.ui.text.input.ImeAction.m5946boximpl(r0)
            int r1 = r0.m5952unboximpl()
            androidx.compose.ui.text.input.ImeAction$Companion r3 = androidx.compose.ui.text.input.ImeAction.Companion
            int r3 = r3.m5970getUnspecifiedeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r1, r3)
            if (r1 != 0) goto L7a
            r2 = r0
        L7a:
            if (r2 == 0) goto L81
            int r0 = r2.m5952unboximpl()
            goto L83
        L81:
            int r0 = r13.imeAction
        L83:
            r7 = r0
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r12.platformImeOptions
            if (r0 != 0) goto L8a
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r13.platformImeOptions
        L8a:
            r8 = r0
            java.lang.Boolean r0 = r12.showKeyboardOnFocus
            if (r0 != 0) goto L91
            java.lang.Boolean r0 = r13.showKeyboardOnFocus
        L91:
            r9 = r0
            androidx.compose.ui.text.intl.LocaleList r0 = r12.hintLocales
            if (r0 != 0) goto L9a
            androidx.compose.ui.text.intl.LocaleList r13 = r13.hintLocales
            r10 = r13
            goto L9b
        L9a:
            r10 = r0
        L9b:
            androidx.compose.foundation.text.KeyboardOptions r13 = new androidx.compose.foundation.text.KeyboardOptions
            r11 = 0
            r3 = r13
            r3.<init>(r4, r5, r6, r7, r8, r9, r10, r11)
            return r13
        La3:
            return r12
    }

    public final boolean getAutoCorrect() {
            r1 = this;
            boolean r0 = r1.getAutoCorrectOrDefault()
            return r0
    }

    public final java.lang.Boolean getAutoCorrectEnabled() {
            r1 = this;
            java.lang.Boolean r0 = r1.autoCorrectEnabled
            return r0
    }

    /* renamed from: getCapitalization-IUNYP9k  reason: not valid java name */
    public final int m1010getCapitalizationIUNYP9k() {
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
    public final int m1011getImeActioneUduSuo() {
            r1 = this;
            int r0 = r1.imeAction
            return r0
    }

    /* renamed from: getImeActionOrDefault-eUduSuo$foundation_release  reason: not valid java name */
    public final int m1012getImeActionOrDefaulteUduSuo$foundation_release() {
            r3 = this;
            int r0 = r3.imeAction
            androidx.compose.ui.text.input.ImeAction r0 = androidx.compose.ui.text.input.ImeAction.m5946boximpl(r0)
            int r1 = r0.m5952unboximpl()
            androidx.compose.ui.text.input.ImeAction$Companion r2 = androidx.compose.ui.text.input.ImeAction.Companion
            int r2 = r2.m5970getUnspecifiedeUduSuo()
            boolean r1 = androidx.compose.ui.text.input.ImeAction.m5949equalsimpl0(r1, r2)
            if (r1 != 0) goto L17
            goto L18
        L17:
            r0 = 0
        L18:
            if (r0 == 0) goto L1f
            int r0 = r0.m5952unboximpl()
            goto L25
        L1f:
            androidx.compose.ui.text.input.ImeAction$Companion r0 = androidx.compose.ui.text.input.ImeAction.Companion
            int r0 = r0.m5962getDefaulteUduSuo()
        L25:
            return r0
    }

    /* renamed from: getKeyboardType-PjHm6EE  reason: not valid java name */
    public final int m1013getKeyboardTypePjHm6EE() {
            r1 = this;
            int r0 = r1.keyboardType
            return r0
    }

    public final androidx.compose.ui.text.input.PlatformImeOptions getPlatformImeOptions() {
            r1 = this;
            androidx.compose.ui.text.input.PlatformImeOptions r0 = r1.platformImeOptions
            return r0
    }

    public final /* synthetic */ boolean getShouldShowKeyboardOnFocus() {
            r1 = this;
            java.lang.Boolean r0 = r1.showKeyboardOnFocus
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            goto La
        L9:
            r0 = 1
        La:
            return r0
    }

    public final java.lang.Boolean getShowKeyboardOnFocus() {
            r1 = this;
            java.lang.Boolean r0 = r1.showKeyboardOnFocus
            return r0
    }

    public final boolean getShowKeyboardOnFocusOrDefault$foundation_release() {
            r1 = this;
            java.lang.Boolean r0 = r1.showKeyboardOnFocus
            if (r0 == 0) goto L9
            boolean r0 = r0.booleanValue()
            goto La
        L9:
            r0 = 1
        La:
            return r0
    }

    public int hashCode() {
            r3 = this;
            int r0 = r3.capitalization
            int r0 = androidx.compose.ui.text.input.KeyboardCapitalization.m5986hashCodeimpl(r0)
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.autoCorrectEnabled
            r2 = 0
            if (r1 == 0) goto L12
            int r1 = r1.hashCode()
            goto L13
        L12:
            r1 = r2
        L13:
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.keyboardType
            int r1 = androidx.compose.ui.text.input.KeyboardType.m6003hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            int r1 = r3.imeAction
            int r1 = androidx.compose.ui.text.input.ImeAction.m5950hashCodeimpl(r1)
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.input.PlatformImeOptions r1 = r3.platformImeOptions
            if (r1 == 0) goto L31
            int r1 = r1.hashCode()
            goto L32
        L31:
            r1 = r2
        L32:
            int r0 = r0 + r1
            int r0 = r0 * 31
            java.lang.Boolean r1 = r3.showKeyboardOnFocus
            if (r1 == 0) goto L3e
            int r1 = r1.hashCode()
            goto L3f
        L3e:
            r1 = r2
        L3f:
            int r0 = r0 + r1
            int r0 = r0 * 31
            androidx.compose.ui.text.intl.LocaleList r1 = r3.hintLocales
            if (r1 == 0) goto L4a
            int r2 = r1.hashCode()
        L4a:
            int r0 = r0 + r2
            return r0
    }

    public final androidx.compose.foundation.text.KeyboardOptions merge(androidx.compose.foundation.text.KeyboardOptions r1) {
            r0 = this;
            if (r1 == 0) goto L8
            androidx.compose.foundation.text.KeyboardOptions r1 = r1.fillUnspecifiedValuesWith$foundation_release(r0)
            if (r1 != 0) goto L9
        L8:
            r1 = r0
        L9:
            return r1
    }

    public final androidx.compose.ui.text.input.ImeOptions toImeOptions$foundation_release(boolean r11) {
            r10 = this;
            androidx.compose.ui.text.input.ImeOptions r9 = new androidx.compose.ui.text.input.ImeOptions
            int r2 = r10.m1004getCapitalizationOrDefaultIUNYP9k()
            boolean r3 = r10.getAutoCorrectOrDefault()
            int r4 = r10.m1005getKeyboardTypeOrDefaultPjHm6EE()
            int r5 = r10.m1012getImeActionOrDefaulteUduSuo$foundation_release()
            androidx.compose.ui.text.input.PlatformImeOptions r6 = r10.platformImeOptions
            androidx.compose.ui.text.intl.LocaleList r7 = r10.getHintLocalesOrDefault()
            r8 = 0
            r0 = r9
            r1 = r11
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8)
            return r9
    }

    public java.lang.String toString() {
            r2 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "KeyboardOptions(capitalization="
            r0.<init>(r1)
            int r1 = r2.capitalization
            java.lang.String r1 = androidx.compose.ui.text.input.KeyboardCapitalization.m5987toStringimpl(r1)
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.String r1 = ", autoCorrectEnabled="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Boolean r1 = r2.autoCorrectEnabled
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
            java.lang.String r1 = "showKeyboardOnFocus="
            java.lang.StringBuilder r0 = r0.append(r1)
            java.lang.Boolean r1 = r2.showKeyboardOnFocus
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
