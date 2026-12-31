package androidx.compose.material3;
/* compiled from: SearchBar.android.kt */
@kotlin.Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0011\bÇ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002JÈ\u0001\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\u0012\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001c0 2\u0012\u0010!\u001a\u000e\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u001c0 2\u0006\u0010\"\u001a\u00020#2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u001c0 2\b\b\u0002\u0010%\u001a\u00020&2\b\b\u0002\u0010'\u001a\u00020#2\u0015\b\u0002\u0010(\u001a\u000f\u0012\u0004\u0012\u00020\u001c\u0018\u00010)¢\u0006\u0002\b*2\u0015\b\u0002\u0010+\u001a\u000f\u0012\u0004\u0012\u00020\u001c\u0018\u00010)¢\u0006\u0002\b*2\u0015\b\u0002\u0010,\u001a\u000f\u0012\u0004\u0012\u00020\u001c\u0018\u00010)¢\u0006\u0002\b*2\b\b\u0002\u0010-\u001a\u00020.2\n\b\u0002\u0010/\u001a\u0004\u0018\u000100H\u0007¢\u0006\u0002\u00101J&\u0010-\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u000204H\u0007ø\u0001\u0000¢\u0006\u0004\b6\u00107J0\u0010-\u001a\u0002022\b\b\u0002\u00103\u001a\u0002042\b\b\u0002\u00105\u001a\u0002042\b\b\u0002\u00108\u001a\u00020.H\u0007ø\u0001\u0000¢\u0006\u0004\b9\u0010:J\u008a\u0001\u00108\u001a\u00020.2\b\b\u0002\u0010;\u001a\u0002042\b\b\u0002\u0010<\u001a\u0002042\b\b\u0002\u0010=\u001a\u0002042\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u0002042\b\b\u0002\u0010A\u001a\u0002042\b\b\u0002\u0010B\u001a\u0002042\b\b\u0002\u0010C\u001a\u0002042\b\b\u0002\u0010D\u001a\u0002042\b\b\u0002\u0010E\u001a\u0002042\b\b\u0002\u0010F\u001a\u0002042\b\b\u0002\u0010G\u001a\u000204H\u0007ø\u0001\u0000¢\u0006\u0004\bH\u0010IJ\u009e\u0001\u00108\u001a\u00020.2\b\b\u0002\u0010J\u001a\u0002042\b\b\u0002\u0010K\u001a\u0002042\b\b\u0002\u0010<\u001a\u0002042\b\b\u0002\u0010=\u001a\u0002042\b\b\u0002\u0010>\u001a\u00020?2\b\b\u0002\u0010@\u001a\u0002042\b\b\u0002\u0010A\u001a\u0002042\b\b\u0002\u0010B\u001a\u0002042\b\b\u0002\u0010C\u001a\u0002042\b\b\u0002\u0010D\u001a\u0002042\b\b\u0002\u0010E\u001a\u0002042\b\b\u0002\u0010L\u001a\u0002042\b\b\u0002\u0010M\u001a\u0002042\b\b\u0002\u0010G\u001a\u000204H\u0007ø\u0001\u0000¢\u0006\u0004\bN\u0010OR$\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\u0010\n\u0002\u0010\b\u0012\u0004\b\u0005\u0010\u0002\u001a\u0004\b\u0006\u0010\u0007R\u0019\u0010\t\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\n\u0010\u0007R\u0019\u0010\u000b\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\f\u0010\u0007R\u0019\u0010\r\u001a\u00020\u0004ø\u0001\u0000ø\u0001\u0001¢\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u000e\u0010\u0007R\u0011\u0010\u000f\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0013\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0014\u0010\u0012R\u0011\u0010\u0015\u001a\u00020\u00108G¢\u0006\u0006\u001a\u0004\b\u0016\u0010\u0012R\u0011\u0010\u0017\u001a\u00020\u00188G¢\u0006\u0006\u001a\u0004\b\u0019\u0010\u001a\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006P"}, d2 = {"Landroidx/compose/material3/SearchBarDefaults;", "", "()V", "Elevation", "Landroidx/compose/ui/unit/Dp;", "getElevation-D9Ej5fM$annotations", "getElevation-D9Ej5fM", "()F", "F", "InputFieldHeight", "getInputFieldHeight-D9Ej5fM", "ShadowElevation", "getShadowElevation-D9Ej5fM", "TonalElevation", "getTonalElevation-D9Ej5fM", "dockedShape", "Landroidx/compose/ui/graphics/Shape;", "getDockedShape", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/graphics/Shape;", "fullScreenShape", "getFullScreenShape", "inputFieldShape", "getInputFieldShape", "windowInsets", "Landroidx/compose/foundation/layout/WindowInsets;", "getWindowInsets", "(Landroidx/compose/runtime/Composer;I)Landroidx/compose/foundation/layout/WindowInsets;", "InputField", "", "query", "", "onQueryChange", "Lkotlin/Function1;", "onSearch", "expanded", "", "onExpandedChange", "modifier", "Landroidx/compose/ui/Modifier;", "enabled", "placeholder", "Lkotlin/Function0;", "Landroidx/compose/runtime/Composable;", "leadingIcon", "trailingIcon", "colors", "Landroidx/compose/material3/TextFieldColors;", "interactionSource", "Landroidx/compose/foundation/interaction/MutableInteractionSource;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;Landroidx/compose/ui/Modifier;ZLkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function2;Landroidx/compose/material3/TextFieldColors;Landroidx/compose/foundation/interaction/MutableInteractionSource;Landroidx/compose/runtime/Composer;III)V", "Landroidx/compose/material3/SearchBarColors;", "containerColor", "Landroidx/compose/ui/graphics/Color;", "dividerColor", "colors-dgg9oW8", "(JJLandroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SearchBarColors;", "inputFieldColors", "colors-Klgx-Pg", "(JJLandroidx/compose/material3/TextFieldColors;Landroidx/compose/runtime/Composer;II)Landroidx/compose/material3/SearchBarColors;", "textColor", "disabledTextColor", "cursorColor", "selectionColors", "Landroidx/compose/foundation/text/selection/TextSelectionColors;", "focusedLeadingIconColor", "unfocusedLeadingIconColor", "disabledLeadingIconColor", "focusedTrailingIconColor", "unfocusedTrailingIconColor", "disabledTrailingIconColor", "placeholderColor", "disabledPlaceholderColor", "inputFieldColors--u-KgnY", "(JJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TextFieldColors;", "focusedTextColor", "unfocusedTextColor", "focusedPlaceholderColor", "unfocusedPlaceholderColor", "inputFieldColors-ITpI4ow", "(JJJJLandroidx/compose/foundation/text/selection/TextSelectionColors;JJJJJJJJJLandroidx/compose/runtime/Composer;III)Landroidx/compose/material3/TextFieldColors;", "material3_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class SearchBarDefaults {
    public static final int $stable = 0;
    private static final float Elevation = 0.0f;
    public static final androidx.compose.material3.SearchBarDefaults INSTANCE = null;
    private static final float InputFieldHeight = 0.0f;
    private static final float ShadowElevation = 0.0f;
    private static final float TonalElevation = 0.0f;

    static {
            androidx.compose.material3.SearchBarDefaults r0 = new androidx.compose.material3.SearchBarDefaults
            r0.<init>()
            androidx.compose.material3.SearchBarDefaults.INSTANCE = r0
            androidx.compose.material3.tokens.ElevationTokens r0 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r0 = r0.m2853getLevel0D9Ej5fM()
            androidx.compose.material3.SearchBarDefaults.TonalElevation = r0
            androidx.compose.material3.tokens.ElevationTokens r1 = androidx.compose.material3.tokens.ElevationTokens.INSTANCE
            float r1 = r1.m2853getLevel0D9Ej5fM()
            androidx.compose.material3.SearchBarDefaults.ShadowElevation = r1
            androidx.compose.material3.SearchBarDefaults.Elevation = r0
            androidx.compose.material3.tokens.SearchBarTokens r0 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            float r0 = r0.m3154getContainerHeightD9Ej5fM()
            androidx.compose.material3.SearchBarDefaults.InputFieldHeight = r0
            return
    }

    private SearchBarDefaults() {
            r0 = this;
            r0.<init>()
            return
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.WARNING, message = "Renamed to TonalElevation. Not to be confused with ShadowElevation.", replaceWith = @kotlin.ReplaceWith(expression = "TonalElevation", imports = {}))
    /* renamed from: getElevation-D9Ej5fM$annotations  reason: not valid java name */
    public static /* synthetic */ void m2094getElevationD9Ej5fM$annotations() {
            return
    }

    public final void InputField(java.lang.String r82, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r83, kotlin.jvm.functions.Function1<? super java.lang.String, kotlin.Unit> r84, boolean r85, kotlin.jvm.functions.Function1<? super java.lang.Boolean, kotlin.Unit> r86, androidx.compose.ui.Modifier r87, boolean r88, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r89, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r90, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r91, androidx.compose.material3.TextFieldColors r92, androidx.compose.foundation.interaction.MutableInteractionSource r93, androidx.compose.runtime.Composer r94, int r95, int r96, int r97) {
            r81 = this;
            r13 = r82
            r6 = r84
            r5 = r85
            r3 = r86
            r2 = r95
            r1 = r96
            r0 = r97
            r4 = 1451366815(0x5682199f, float:7.152328E13)
            r7 = r94
            androidx.compose.runtime.Composer r12 = r7.startRestartGroup(r4)
            java.lang.String r7 = "C(InputField)P(10,7,8,2,6,5,1,9,4,11)492@23517L18,498@23776L25,499@23837L29,500@23912L7,502@23951L34,503@24030L39,*506@24122L7,521@24685L44,522@24761L378,534@25242L7,537@25496L19,540@25625L1172,510@24250L2557,566@26894L320,566@26869L345:SearchBar.android.kt#uh7d8r"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r7)
            r7 = r0 & 1
            if (r7 == 0) goto L23
            r7 = r2 | 6
            goto L33
        L23:
            r7 = r2 & 6
            if (r7 != 0) goto L32
            boolean r7 = r12.changed(r13)
            if (r7 == 0) goto L2f
            r7 = 4
            goto L30
        L2f:
            r7 = 2
        L30:
            r7 = r7 | r2
            goto L33
        L32:
            r7 = r2
        L33:
            r10 = r0 & 2
            if (r10 == 0) goto L3a
            r7 = r7 | 48
            goto L4d
        L3a:
            r10 = r2 & 48
            if (r10 != 0) goto L4d
            r10 = r83
            boolean r15 = r12.changedInstance(r10)
            if (r15 == 0) goto L49
            r15 = 32
            goto L4b
        L49:
            r15 = 16
        L4b:
            r7 = r7 | r15
            goto L4f
        L4d:
            r10 = r83
        L4f:
            r15 = r0 & 4
            r16 = 128(0x80, float:1.8E-43)
            if (r15 == 0) goto L58
            r7 = r7 | 384(0x180, float:5.38E-43)
            goto L68
        L58:
            r15 = r2 & 384(0x180, float:5.38E-43)
            if (r15 != 0) goto L68
            boolean r15 = r12.changedInstance(r6)
            if (r15 == 0) goto L65
            r15 = 256(0x100, float:3.59E-43)
            goto L67
        L65:
            r15 = r16
        L67:
            r7 = r7 | r15
        L68:
            r15 = r0 & 8
            if (r15 == 0) goto L6f
            r7 = r7 | 3072(0xc00, float:4.305E-42)
            goto L7f
        L6f:
            r15 = r2 & 3072(0xc00, float:4.305E-42)
            if (r15 != 0) goto L7f
            boolean r15 = r12.changed(r5)
            if (r15 == 0) goto L7c
            r15 = 2048(0x800, float:2.87E-42)
            goto L7e
        L7c:
            r15 = 1024(0x400, float:1.435E-42)
        L7e:
            r7 = r7 | r15
        L7f:
            r15 = r0 & 16
            if (r15 == 0) goto L86
            r7 = r7 | 24576(0x6000, float:3.4438E-41)
            goto L96
        L86:
            r15 = r2 & 24576(0x6000, float:3.4438E-41)
            if (r15 != 0) goto L96
            boolean r15 = r12.changedInstance(r3)
            if (r15 == 0) goto L93
            r15 = 16384(0x4000, float:2.2959E-41)
            goto L95
        L93:
            r15 = 8192(0x2000, float:1.148E-41)
        L95:
            r7 = r7 | r15
        L96:
            r15 = r0 & 32
            r18 = 196608(0x30000, float:2.75506E-40)
            if (r15 == 0) goto La1
            r7 = r7 | r18
            r14 = r87
            goto Lb4
        La1:
            r18 = r2 & r18
            r14 = r87
            if (r18 != 0) goto Lb4
            boolean r19 = r12.changed(r14)
            if (r19 == 0) goto Lb0
            r19 = 131072(0x20000, float:1.83671E-40)
            goto Lb2
        Lb0:
            r19 = 65536(0x10000, float:9.1835E-41)
        Lb2:
            r7 = r7 | r19
        Lb4:
            r19 = r0 & 64
            r20 = 1572864(0x180000, float:2.204052E-39)
            if (r19 == 0) goto Lbf
            r7 = r7 | r20
            r8 = r88
            goto Ld2
        Lbf:
            r20 = r2 & r20
            r8 = r88
            if (r20 != 0) goto Ld2
            boolean r20 = r12.changed(r8)
            if (r20 == 0) goto Lce
            r20 = 1048576(0x100000, float:1.469368E-39)
            goto Ld0
        Lce:
            r20 = 524288(0x80000, float:7.34684E-40)
        Ld0:
            r7 = r7 | r20
        Ld2:
            r11 = r0 & 128(0x80, float:1.8E-43)
            r20 = 12582912(0xc00000, float:1.7632415E-38)
            if (r11 == 0) goto Ldd
            r7 = r7 | r20
            r9 = r89
            goto Lf0
        Ldd:
            r20 = r2 & r20
            r9 = r89
            if (r20 != 0) goto Lf0
            boolean r20 = r12.changedInstance(r9)
            if (r20 == 0) goto Lec
            r20 = 8388608(0x800000, float:1.1754944E-38)
            goto Lee
        Lec:
            r20 = 4194304(0x400000, float:5.877472E-39)
        Lee:
            r7 = r7 | r20
        Lf0:
            r4 = r0 & 256(0x100, float:3.59E-43)
            r20 = 100663296(0x6000000, float:2.4074124E-35)
            if (r4 == 0) goto Lfb
            r7 = r7 | r20
            r8 = r90
            goto L10e
        Lfb:
            r20 = r2 & r20
            r8 = r90
            if (r20 != 0) goto L10e
            boolean r20 = r12.changedInstance(r8)
            if (r20 == 0) goto L10a
            r20 = 67108864(0x4000000, float:1.5046328E-36)
            goto L10c
        L10a:
            r20 = 33554432(0x2000000, float:9.403955E-38)
        L10c:
            r7 = r7 | r20
        L10e:
            r8 = r0 & 512(0x200, float:7.17E-43)
            r20 = 805306368(0x30000000, float:4.656613E-10)
            if (r8 == 0) goto L119
            r7 = r7 | r20
            r9 = r91
            goto L12c
        L119:
            r20 = r2 & r20
            r9 = r91
            if (r20 != 0) goto L12c
            boolean r20 = r12.changedInstance(r9)
            if (r20 == 0) goto L128
            r20 = 536870912(0x20000000, float:1.0842022E-19)
            goto L12a
        L128:
            r20 = 268435456(0x10000000, float:2.524355E-29)
        L12a:
            r7 = r7 | r20
        L12c:
            r20 = r1 & 6
            if (r20 != 0) goto L146
            r9 = r0 & 1024(0x400, float:1.435E-42)
            if (r9 != 0) goto L13f
            r9 = r92
            boolean r20 = r12.changed(r9)
            if (r20 == 0) goto L141
            r20 = 4
            goto L143
        L13f:
            r9 = r92
        L141:
            r20 = 2
        L143:
            r20 = r1 | r20
            goto L14a
        L146:
            r9 = r92
            r20 = r1
        L14a:
            r9 = r0 & 2048(0x800, float:2.87E-42)
            if (r9 == 0) goto L151
            r20 = r20 | 48
            goto L164
        L151:
            r21 = r1 & 48
            r10 = r93
            if (r21 != 0) goto L164
            boolean r21 = r12.changed(r10)
            if (r21 == 0) goto L160
            r17 = 32
            goto L162
        L160:
            r17 = 16
        L162:
            r20 = r20 | r17
        L164:
            r10 = r20
            r14 = r0 & 4096(0x1000, float:5.74E-42)
            if (r14 == 0) goto L16d
            r10 = r10 | 384(0x180, float:5.38E-43)
            goto L17e
        L16d:
            r14 = r1 & 384(0x180, float:5.38E-43)
            if (r14 != 0) goto L17e
            r14 = r81
            boolean r17 = r12.changed(r14)
            if (r17 == 0) goto L17b
            r16 = 256(0x100, float:3.59E-43)
        L17b:
            r10 = r10 | r16
            goto L180
        L17e:
            r14 = r81
        L180:
            r16 = 306783379(0x12492493, float:6.34695E-28)
            r1 = r7 & r16
            r14 = 306783378(0x12492492, float:6.3469493E-28)
            if (r1 != r14) goto L1ab
            r1 = r10 & 147(0x93, float:2.06E-43)
            r14 = 146(0x92, float:2.05E-43)
            if (r1 != r14) goto L1ab
            boolean r1 = r12.getSkipping()
            if (r1 != 0) goto L197
            goto L1ab
        L197:
            r12.skipToGroupEnd()
            r7 = r87
            r8 = r88
            r9 = r89
            r10 = r90
            r11 = r91
            r13 = r93
            r3 = r12
            r12 = r92
            goto L546
        L1ab:
            r12.startDefaults()
            r1 = r2 & 1
            r14 = 0
            if (r1 == 0) goto L1d5
            boolean r1 = r12.getDefaultsInvalid()
            if (r1 == 0) goto L1ba
            goto L1d5
        L1ba:
            r12.skipToGroupEnd()
            r1 = r0 & 1024(0x400, float:1.435E-42)
            if (r1 == 0) goto L1c3
            r10 = r10 & (-15)
        L1c3:
            r20 = r87
            r1 = r88
            r21 = r89
            r22 = r90
            r23 = r91
            r24 = r93
            r4 = r10
            r11 = r14
            r10 = r92
            goto L24f
        L1d5:
            if (r15 == 0) goto L1dc
            androidx.compose.ui.Modifier$Companion r1 = androidx.compose.ui.Modifier.Companion
            androidx.compose.ui.Modifier r1 = (androidx.compose.ui.Modifier) r1
            goto L1de
        L1dc:
            r1 = r87
        L1de:
            if (r19 == 0) goto L1e3
            r47 = 1
            goto L1e5
        L1e3:
            r47 = r88
        L1e5:
            if (r11 == 0) goto L1e9
            r11 = r14
            goto L1eb
        L1e9:
            r11 = r89
        L1eb:
            if (r4 == 0) goto L1ef
            r4 = r14
            goto L1f1
        L1ef:
            r4 = r90
        L1f1:
            if (r8 == 0) goto L1f5
            r8 = r14
            goto L1f7
        L1f5:
            r8 = r91
        L1f7:
            r15 = r0 & 1024(0x400, float:1.435E-42)
            if (r15 == 0) goto L230
            r15 = 57344(0xe000, float:8.0356E-41)
            int r16 = r10 << 6
            r44 = r16 & r15
            r45 = 16383(0x3fff, float:2.2957E-41)
            r15 = 0
            r17 = 0
            r19 = 0
            r21 = 0
            r23 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r30 = 0
            r32 = 0
            r34 = 0
            r36 = 0
            r38 = 0
            r40 = 0
            r43 = 0
            r87 = r11
            r11 = r14
            r14 = r81
            r42 = r12
            androidx.compose.material3.TextFieldColors r14 = r14.m2102inputFieldColorsITpI4ow(r15, r17, r19, r21, r23, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r43, r44, r45)
            r10 = r10 & (-15)
            goto L235
        L230:
            r87 = r11
            r11 = r14
            r14 = r92
        L235:
            r21 = r87
            if (r9 == 0) goto L243
            r20 = r1
            r22 = r4
            r23 = r8
            r4 = r10
            r24 = r11
            goto L24c
        L243:
            r24 = r93
            r20 = r1
            r22 = r4
            r23 = r8
            r4 = r10
        L24c:
            r10 = r14
            r1 = r47
        L24f:
            r12.endDefaults()
            boolean r8 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r8 == 0) goto L260
            java.lang.String r8 = "androidx.compose.material3.SearchBarDefaults.InputField (SearchBar.android.kt:494)"
            r9 = 1451366815(0x5682199f, float:7.152328E13)
            androidx.compose.runtime.ComposerKt.traceEventStart(r9, r7, r4, r8)
        L260:
            r4 = -320443616(0xffffffffece66b20, float:-2.2284706E27)
            r12.startReplaceGroup(r4)
            java.lang.String r4 = "496@23695L39"
            androidx.compose.runtime.ComposerKt.sourceInformation(r12, r4)
            java.lang.String r9 = "CC(remember):SearchBar.android.kt#9igjgp"
            if (r24 != 0) goto L290
            r4 = -320442965(0xffffffffece66dab, float:-2.2285666E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r4, r9)
            java.lang.Object r4 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r8 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r8 = r8.getEmpty()
            if (r4 != r8) goto L288
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = androidx.compose.foundation.interaction.InteractionSourceKt.MutableInteractionSource()
            r12.updateRememberedValue(r4)
        L288:
            androidx.compose.foundation.interaction.MutableInteractionSource r4 = (androidx.compose.foundation.interaction.MutableInteractionSource) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r16 = r4
            goto L292
        L290:
            r16 = r24
        L292:
            r12.endReplaceGroup()
            r4 = r16
            androidx.compose.foundation.interaction.InteractionSource r4 = (androidx.compose.foundation.interaction.InteractionSource) r4
            r8 = 0
            androidx.compose.runtime.State r4 = androidx.compose.foundation.interaction.FocusInteractionKt.collectIsFocusedAsState(r4, r12, r8)
            java.lang.Object r4 = r4.getValue()
            java.lang.Boolean r4 = (java.lang.Boolean) r4
            boolean r4 = r4.booleanValue()
            r14 = -320438431(0xffffffffece67f61, float:-2.2292357E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r14, r9)
            java.lang.Object r14 = r12.rememberedValue()
            androidx.compose.runtime.Composer$Companion r15 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r15 = r15.getEmpty()
            if (r14 != r15) goto L2c2
            androidx.compose.ui.focus.FocusRequester r14 = new androidx.compose.ui.focus.FocusRequester
            r14.<init>()
            r12.updateRememberedValue(r14)
        L2c2:
            androidx.compose.ui.focus.FocusRequester r14 = (androidx.compose.ui.focus.FocusRequester) r14
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.runtime.ProvidableCompositionLocal r15 = androidx.compose.ui.platform.CompositionLocalsKt.getLocalFocusManager()
            androidx.compose.runtime.CompositionLocal r15 = (androidx.compose.runtime.CompositionLocal) r15
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r11 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r11)
            java.lang.Object r15 = r12.consume(r15)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.focus.FocusManager r15 = (androidx.compose.ui.focus.FocusManager) r15
            androidx.compose.material3.internal.Strings$Companion r17 = androidx.compose.material3.internal.Strings.Companion
            int r17 = androidx.compose.material3.R.string.m3c_search_bar_search
            int r2 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r17)
            java.lang.String r2 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r2, r12, r8)
            androidx.compose.material3.internal.Strings$Companion r17 = androidx.compose.material3.internal.Strings.Companion
            int r17 = androidx.compose.material3.R.string.m3c_suggestions_available
            int r0 = androidx.compose.material3.internal.Strings.m2585constructorimpl(r17)
            java.lang.String r0 = androidx.compose.material3.internal.Strings_androidKt.m2655getString2EP1pXo(r0, r12, r8)
            androidx.compose.runtime.ProvidableCompositionLocal r17 = androidx.compose.material3.TextKt.getLocalTextStyle()
            r8 = r17
            androidx.compose.runtime.CompositionLocal r8 = (androidx.compose.runtime.CompositionLocal) r8
            r17 = r15
            r15 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r15, r11)
            java.lang.Object r8 = r12.consume(r8)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.text.TextStyle r8 = (androidx.compose.ui.text.TextStyle) r8
            long r18 = r8.m5814getColor0d7_KjU()
            r28 = 16
            int r8 = (r18 > r28 ? 1 : (r18 == r28 ? 0 : -1))
            if (r8 == 0) goto L31a
            goto L31f
        L31a:
            r8 = 0
            long r18 = r10.m2342textColorXeAY9LY$material3_release(r1, r8, r4)
        L31f:
            r47 = r18
            float r8 = androidx.compose.material3.SearchBar_androidKt.getSearchBarMinWidth()
            float r15 = androidx.compose.material3.SearchBar_androidKt.access$getSearchBarMaxWidth$p()
            float r18 = androidx.compose.material3.SearchBarDefaults.InputFieldHeight
            r19 = 8
            r28 = 0
            r29 = 0
            r88 = r20
            r89 = r8
            r90 = r18
            r91 = r15
            r92 = r29
            r93 = r19
            r94 = r28
            androidx.compose.ui.Modifier r8 = androidx.compose.foundation.layout.SizeKt.m730sizeInqDBjuR0$default(r88, r89, r90, r91, r92, r93, r94)
            androidx.compose.ui.Modifier r8 = androidx.compose.ui.focus.FocusRequesterModifierKt.focusRequester(r8, r14)
            r15 = -320411280(0xffffffffece6e970, float:-2.2332425E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r15, r9)
            r15 = 57344(0xe000, float:8.0356E-41)
            r15 = r15 & r7
            r28 = r4
            r4 = 16384(0x4000, float:2.2959E-41)
            if (r15 != r4) goto L359
            r4 = 1
            goto L35a
        L359:
            r4 = 0
        L35a:
            java.lang.Object r15 = r12.rememberedValue()
            if (r4 != 0) goto L368
            androidx.compose.runtime.Composer$Companion r4 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r4 = r4.getEmpty()
            if (r15 != r4) goto L373
        L368:
            androidx.compose.material3.SearchBarDefaults$InputField$1$1 r4 = new androidx.compose.material3.SearchBarDefaults$InputField$1$1
            r4.<init>(r3)
            r15 = r4
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            r12.updateRememberedValue(r15)
        L373:
            kotlin.jvm.functions.Function1 r15 = (kotlin.jvm.functions.Function1) r15
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.Modifier r4 = androidx.compose.ui.focus.FocusChangedModifierKt.onFocusChanged(r8, r15)
            r8 = -320408514(0xffffffffece6f43e, float:-2.2336507E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r8, r9)
            boolean r8 = r12.changed(r2)
            r15 = r7 & 7168(0x1c00, float:1.0045E-41)
            r3 = 2048(0x800, float:2.87E-42)
            if (r15 != r3) goto L38e
            r3 = 1
            goto L38f
        L38e:
            r3 = 0
        L38f:
            r3 = r3 | r8
            boolean r8 = r12.changed(r0)
            r3 = r3 | r8
            java.lang.Object r8 = r12.rememberedValue()
            if (r3 != 0) goto L3a3
            androidx.compose.runtime.Composer$Companion r3 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r3 = r3.getEmpty()
            if (r8 != r3) goto L3ae
        L3a3:
            androidx.compose.material3.SearchBarDefaults$InputField$2$1 r3 = new androidx.compose.material3.SearchBarDefaults$InputField$2$1
            r3.<init>(r2, r5, r0, r14)
            r8 = r3
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            r12.updateRememberedValue(r8)
        L3ae:
            kotlin.jvm.functions.Function1 r8 = (kotlin.jvm.functions.Function1) r8
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            r0 = 0
            r2 = 0
            r3 = 1
            androidx.compose.ui.Modifier r29 = androidx.compose.ui.semantics.SemanticsModifierKt.semantics$default(r4, r2, r8, r3, r0)
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.material3.TextKt.getLocalTextStyle()
            androidx.compose.runtime.CompositionLocal r0 = (androidx.compose.runtime.CompositionLocal) r0
            r2 = 2023513938(0x789c5f52, float:2.5372864E34)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r11)
            java.lang.Object r0 = r12.consume(r0)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.ui.text.TextStyle r0 = (androidx.compose.ui.text.TextStyle) r0
            androidx.compose.ui.text.TextStyle r2 = new androidx.compose.ui.text.TextStyle
            r46 = r2
            r76 = 16777214(0xfffffe, float:2.3509884E-38)
            r77 = 0
            r49 = 0
            r51 = 0
            r52 = 0
            r53 = 0
            r54 = 0
            r55 = 0
            r56 = 0
            r58 = 0
            r59 = 0
            r60 = 0
            r61 = 0
            r63 = 0
            r64 = 0
            r65 = 0
            r66 = 0
            r67 = 0
            r68 = 0
            r70 = 0
            r71 = 0
            r72 = 0
            r73 = 0
            r74 = 0
            r75 = 0
            r46.<init>(r47, r49, r51, r52, r53, r54, r55, r56, r58, r59, r60, r61, r63, r64, r65, r66, r67, r68, r70, r71, r72, r73, r74, r75, r76, r77)
            androidx.compose.ui.text.TextStyle r30 = r0.merge(r2)
            androidx.compose.ui.graphics.SolidColor r0 = new androidx.compose.ui.graphics.SolidColor
            r8 = 0
            long r2 = r10.m2292cursorColorvNxB06k$material3_release(r8)
            r11 = 0
            r0.<init>(r2, r11)
            androidx.compose.foundation.text.KeyboardOptions r26 = new androidx.compose.foundation.text.KeyboardOptions
            androidx.compose.ui.text.input.ImeAction$Companion r2 = androidx.compose.ui.text.input.ImeAction.Companion
            int r35 = r2.m5968getSearcheUduSuo()
            r39 = 119(0x77, float:1.67E-43)
            r40 = 0
            r32 = 0
            r33 = 0
            r34 = 0
            r36 = 0
            r37 = 0
            r38 = 0
            r31 = r26
            r31.<init>(r32, r33, r34, r35, r36, r37, r38, r39, r40)
            r2 = -320385353(0xffffffffece74eb7, float:-2.2370687E27)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r12, r2, r9)
            r2 = r7 & 896(0x380, float:1.256E-42)
            r3 = 256(0x100, float:3.59E-43)
            if (r2 != r3) goto L443
            r2 = 1
            goto L444
        L443:
            r2 = r8
        L444:
            r3 = r7 & 14
            r4 = 4
            if (r3 != r4) goto L44b
            r4 = 1
            goto L44c
        L44b:
            r4 = r8
        L44c:
            r2 = r2 | r4
            java.lang.Object r4 = r12.rememberedValue()
            if (r2 != 0) goto L45b
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r4 != r2) goto L466
        L45b:
            androidx.compose.material3.SearchBarDefaults$InputField$3$1 r2 = new androidx.compose.material3.SearchBarDefaults$InputField$3$1
            r2.<init>(r6, r13)
            r4 = r2
            kotlin.jvm.functions.Function1 r4 = (kotlin.jvm.functions.Function1) r4
            r12.updateRememberedValue(r4)
        L466:
            r36 = r4
            kotlin.jvm.functions.Function1 r36 = (kotlin.jvm.functions.Function1) r36
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r12)
            androidx.compose.foundation.text.KeyboardActions r31 = new androidx.compose.foundation.text.KeyboardActions
            r2 = r7
            r7 = r31
            r32 = 0
            r33 = 0
            r34 = 0
            r35 = 0
            r37 = 0
            r38 = 47
            r39 = 0
            r31.<init>(r32, r33, r34, r35, r36, r37, r38, r39)
            r14 = r0
            androidx.compose.ui.graphics.Brush r14 = (androidx.compose.ui.graphics.Brush) r14
            androidx.compose.material3.SearchBarDefaults$InputField$4 r0 = new androidx.compose.material3.SearchBarDefaults$InputField$4
            r87 = r0
            r88 = r82
            r89 = r1
            r90 = r16
            r91 = r21
            r92 = r22
            r93 = r23
            r94 = r10
            r87.<init>(r88, r89, r90, r91, r92, r93, r94)
            r4 = 54
            r15 = -2029278807(0xffffffff870ba9a9, float:-1.0507056E-34)
            r11 = 1
            androidx.compose.runtime.internal.ComposableLambda r0 = androidx.compose.runtime.internal.ComposableLambdaKt.rememberComposableLambda(r15, r11, r0, r12, r4)
            r15 = r0
            kotlin.jvm.functions.Function3 r15 = (kotlin.jvm.functions.Function3) r15
            r0 = r17
            r4 = 102236160(0x6180000, float:2.8588023E-35)
            r3 = r3 | r4
            r4 = r2 & 112(0x70, float:1.57E-43)
            r3 = r3 | r4
            int r2 = r2 >> 9
            r4 = r2 & 7168(0x1c00, float:1.0045E-41)
            r17 = r3 | r4
            r18 = 196608(0x30000, float:2.75506E-40)
            r19 = 7696(0x1e10, float:1.0784E-41)
            r4 = 0
            r25 = r28
            r3 = 1
            r28 = r8
            r8 = r3
            r3 = 0
            r78 = r9
            r9 = r3
            r31 = r10
            r10 = r3
            r3 = 0
            r27 = r11
            r11 = r3
            r87 = r12
            r12 = r3
            r3 = r0
            r0 = r82
            r47 = r1
            r1 = r83
            r32 = r2
            r2 = r29
            r79 = r3
            r3 = r47
            r5 = r30
            r6 = r26
            r13 = r16
            r16 = r87
            androidx.compose.foundation.text.BasicTextFieldKt.BasicTextField(r0, r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            if (r85 != 0) goto L4f0
            if (r25 == 0) goto L4f0
            r2 = r27
            goto L4f2
        L4f0:
            r2 = r28
        L4f2:
            java.lang.Boolean r0 = java.lang.Boolean.valueOf(r85)
            r1 = -320340316(0xffffffffece7fea4, float:-2.243715E27)
            r3 = r87
            r4 = r78
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r4)
            boolean r1 = r3.changed(r2)
            r15 = r79
            boolean r4 = r3.changedInstance(r15)
            r1 = r1 | r4
            java.lang.Object r4 = r3.rememberedValue()
            if (r1 != 0) goto L519
            androidx.compose.runtime.Composer$Companion r1 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r1 = r1.getEmpty()
            if (r4 != r1) goto L525
        L519:
            androidx.compose.material3.SearchBarDefaults$InputField$5$1 r1 = new androidx.compose.material3.SearchBarDefaults$InputField$5$1
            r4 = 0
            r1.<init>(r2, r15, r4)
            r4 = r1
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            r3.updateRememberedValue(r4)
        L525:
            kotlin.jvm.functions.Function2 r4 = (kotlin.jvm.functions.Function2) r4
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            r1 = r32 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r0, r4, r3, r1)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L538
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L538:
            r7 = r20
            r9 = r21
            r10 = r22
            r11 = r23
            r13 = r24
            r12 = r31
            r8 = r47
        L546:
            androidx.compose.runtime.ScopeUpdateScope r15 = r3.endRestartGroup()
            if (r15 == 0) goto L570
            androidx.compose.material3.SearchBarDefaults$InputField$6 r17 = new androidx.compose.material3.SearchBarDefaults$InputField$6
            r0 = r17
            r1 = r81
            r2 = r82
            r3 = r83
            r4 = r84
            r5 = r85
            r6 = r86
            r14 = r95
            r80 = r15
            r15 = r96
            r16 = r97
            r0.<init>(r1, r2, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r13, r14, r15, r16)
            r0 = r17
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r1 = r80
            r1.updateScope(r0)
        L570:
            return
    }

    @kotlin.Deprecated(message = "Search bars now take the input field as a parameter. `inputFieldColors` should be passed explicitly to the input field. This parameter will be removed in a future version of the library.", replaceWith = @kotlin.ReplaceWith(expression = "colors(containerColor, dividerColor)", imports = {}))
    /* renamed from: colors-Klgx-Pg  reason: not valid java name */
    public final androidx.compose.material3.SearchBarColors m2095colorsKlgxPg(long r37, long r39, androidx.compose.material3.TextFieldColors r41, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r36 = this;
            r0 = r42
            r14 = r43
            java.lang.String r1 = "C(colors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color)586@27706L5,587@27773L5,588@27824L18:SearchBar.android.kt#uh7d8r"
            r15 = -1216168196(0xffffffffb782befc, float:-1.5586142E-5)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r15, r1)
            r1 = r44 & 1
            r2 = 6
            if (r1 == 0) goto L1e
            androidx.compose.material3.tokens.SearchBarTokens r1 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getContainerColor()
            long r3 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r2)
            r32 = r3
            goto L20
        L1e:
            r32 = r37
        L20:
            r1 = r44 & 2
            if (r1 == 0) goto L31
            androidx.compose.material3.tokens.SearchViewTokens r1 = androidx.compose.material3.tokens.SearchViewTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r1 = r1.getDividerColor()
            long r1 = androidx.compose.material3.ColorSchemeKt.getValue(r1, r0, r2)
            r34 = r1
            goto L33
        L31:
            r34 = r39
        L33:
            r1 = r44 & 4
            if (r1 == 0) goto L67
            int r1 = r14 << 3
            r2 = 57344(0xe000, float:8.0356E-41)
            r30 = r1 & r2
            r31 = 16383(0x3fff, float:2.2957E-41)
            r1 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r16 = 0
            r14 = r16
            r18 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r29 = 0
            r0 = r36
            r28 = r42
            androidx.compose.material3.TextFieldColors r0 = r0.m2102inputFieldColorsITpI4ow(r1, r3, r5, r7, r9, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r29, r30, r31)
            r10 = r0
            goto L69
        L67:
            r10 = r41
        L69:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L7a
            r0 = -1
            java.lang.String r1 = "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.android.kt:590)"
            r2 = r43
            r3 = -1216168196(0xffffffffb782befc, float:-1.5586142E-5)
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r2, r0, r1)
        L7a:
            androidx.compose.material3.SearchBarColors r0 = new androidx.compose.material3.SearchBarColors
            r11 = 0
            r5 = r0
            r6 = r32
            r8 = r34
            r5.<init>(r6, r8, r10, r11)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L8e
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L8e:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            return r0
    }

    /* renamed from: colors-dgg9oW8  reason: not valid java name */
    public final androidx.compose.material3.SearchBarColors m2096colorsdgg9oW8(long r38, long r40, androidx.compose.runtime.Composer r42, int r43, int r44) {
            r37 = this;
            r0 = r42
            r1 = r43
            java.lang.String r2 = "C(colors)P(0:c#ui.graphics.Color,1:c#ui.graphics.Color)375@16778L5,376@16845L5,381@17019L18:SearchBar.android.kt#uh7d8r"
            r3 = -1507037523(0xffffffffa62c6ead, float:-5.982448E-16)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r0, r3, r2)
            r2 = r44 & 1
            r4 = 6
            if (r2 == 0) goto L1e
            androidx.compose.material3.tokens.SearchBarTokens r2 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getContainerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r32 = r5
            goto L20
        L1e:
            r32 = r38
        L20:
            r2 = r44 & 2
            if (r2 == 0) goto L31
            androidx.compose.material3.tokens.SearchViewTokens r2 = androidx.compose.material3.tokens.SearchViewTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDividerColor()
            long r5 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r0, r4)
            r34 = r5
            goto L33
        L31:
            r34 = r40
        L33:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L3f
            r2 = -1
            java.lang.String r5 = "androidx.compose.material3.SearchBarDefaults.colors (SearchBar.android.kt:378)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r3, r1, r2, r5)
        L3f:
            androidx.compose.material3.SearchBarColors r36 = new androidx.compose.material3.SearchBarColors
            r2 = 57344(0xe000, float:8.0356E-41)
            int r1 = r1 << r4
            r30 = r1 & r2
            r31 = 16383(0x3fff, float:2.2957E-41)
            r1 = 0
            r3 = 0
            r5 = 0
            r7 = 0
            r9 = 0
            r10 = 0
            r12 = 0
            r14 = 0
            r16 = 0
            r18 = 0
            r20 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r29 = 0
            r0 = r37
            r28 = r42
            androidx.compose.material3.TextFieldColors r12 = r0.m2102inputFieldColorsITpI4ow(r1, r3, r5, r7, r9, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r29, r30, r31)
            r13 = 0
            r7 = r36
            r8 = r32
            r10 = r34
            r7.<init>(r8, r10, r12, r13)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L81
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L81:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r42)
            return r36
    }

    public final androidx.compose.ui.graphics.Shape getDockedShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C357@16094L5:SearchBar.android.kt#uh7d8r"
            r1 = 1006952150(0x3c04ded6, float:0.008109769)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SearchBarDefaults.<get-dockedShape> (SearchBar.android.kt:357)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SearchViewTokens r5 = androidx.compose.material3.tokens.SearchViewTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getDockedContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getElevation-D9Ej5fM  reason: not valid java name */
    public final float m2097getElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SearchBarDefaults.Elevation
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getFullScreenShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C353@15944L5:SearchBar.android.kt#uh7d8r"
            r1 = 1665502056(0x63458b68, float:3.644054E21)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SearchBarDefaults.<get-fullScreenShape> (SearchBar.android.kt:353)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SearchViewTokens r5 = androidx.compose.material3.tokens.SearchViewTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getFullScreenContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getInputFieldHeight-D9Ej5fM  reason: not valid java name */
    public final float m2098getInputFieldHeightD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SearchBarDefaults.InputFieldHeight
            return r0
    }

    public final androidx.compose.ui.graphics.Shape getInputFieldShape(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C349@15770L5:SearchBar.android.kt#uh7d8r"
            r1 = -971556142(0xffffffffc6173ad2, float:-9678.705)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SearchBarDefaults.<get-inputFieldShape> (SearchBar.android.kt:349)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.tokens.SearchBarTokens r5 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ShapeKeyTokens r5 = r5.getContainerShape()
            r0 = 6
            androidx.compose.ui.graphics.Shape r5 = androidx.compose.material3.ShapesKt.getValue(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    /* renamed from: getShadowElevation-D9Ej5fM  reason: not valid java name */
    public final float m2099getShadowElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SearchBarDefaults.ShadowElevation
            return r0
    }

    /* renamed from: getTonalElevation-D9Ej5fM  reason: not valid java name */
    public final float m2100getTonalElevationD9Ej5fM() {
            r1 = this;
            float r0 = androidx.compose.material3.SearchBarDefaults.TonalElevation
            return r0
    }

    public final androidx.compose.foundation.layout.WindowInsets getWindowInsets(androidx.compose.runtime.Composer r4, int r5) {
            r3 = this;
            java.lang.String r0 = "C361@16229L10:SearchBar.android.kt#uh7d8r"
            r1 = 2112270157(0x7de6af4d, float:3.8329082E37)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.SearchBarDefaults.<get-windowInsets> (SearchBar.android.kt:361)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.foundation.layout.WindowInsets$Companion r5 = androidx.compose.foundation.layout.WindowInsets.Companion
            r0 = 6
            androidx.compose.foundation.layout.WindowInsets r5 = androidx.compose.foundation.layout.WindowInsets_androidKt.getStatusBars(r5, r4, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L24
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L24:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r5
    }

    @kotlin.Deprecated(level = kotlin.DeprecationLevel.HIDDEN, message = "Maintained for binary compatibility")
    /* renamed from: inputFieldColors--u-KgnY  reason: not valid java name */
    public final /* synthetic */ androidx.compose.material3.TextFieldColors m2101inputFieldColorsuKgnY(long r35, long r37, long r39, androidx.compose.foundation.text.selection.TextSelectionColors r41, long r42, long r44, long r46, long r48, long r50, long r52, long r54, long r56, androidx.compose.runtime.Composer r58, int r59, int r60, int r61) {
            r34 = this;
            r14 = r58
            r0 = r59
            r1 = r60
            r2 = r61
            java.lang.String r3 = "C(inputFieldColors)P(9:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color,8,5:c#ui.graphics.Color,10:c#ui.graphics.Color,1:c#ui.graphics.Color,6:c#ui.graphics.Color,11:c#ui.graphics.Color,4:c#ui.graphics.Color,7:c#ui.graphics.Color,2:c#ui.graphics.Color)599@28228L5,601@28323L5,604@28479L5,605@28558L7,606@28641L5,607@28724L5,609@28832L5,612@29008L5,613@29093L5,615@29203L5,618@29374L5,620@29476L5,624@29586L825:SearchBar.android.kt#uh7d8r"
            r4 = 355927049(0x15370409, float:3.695974E-26)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r4, r3)
            r3 = r2 & 1
            r5 = 6
            if (r3 == 0) goto L20
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getInputTextColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto L22
        L20:
            r6 = r35
        L22:
            r3 = r2 & 2
            if (r3 == 0) goto L45
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledInputColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r17 = r3.getDisabledInputOpacity()
            r21 = 14
            r22 = 0
            r18 = 0
            r19 = 0
            r20 = 0
            long r8 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r15, r17, r18, r19, r20, r21, r22)
            goto L47
        L45:
            r8 = r37
        L47:
            r3 = r2 & 4
            if (r3 == 0) goto L56
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getCaretColor()
            long r10 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto L58
        L56:
            r10 = r39
        L58:
            r3 = r2 & 8
            if (r3 == 0) goto L75
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r12 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r13 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r14, r12, r13)
            java.lang.Object r3 = r14.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r58)
            androidx.compose.foundation.text.selection.TextSelectionColors r3 = (androidx.compose.foundation.text.selection.TextSelectionColors) r3
            r12 = r3
            goto L77
        L75:
            r12 = r41
        L77:
            r3 = r2 & 16
            if (r3 == 0) goto L86
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getLeadingIconColor()
            long r15 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto L88
        L86:
            r15 = r42
        L88:
            r3 = r2 & 32
            if (r3 == 0) goto L97
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getLeadingIconColor()
            long r17 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto L99
        L97:
            r17 = r44
        L99:
            r3 = r2 & 64
            if (r3 == 0) goto Lca
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledLeadingIconColor()
            long r19 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r3 = r3.getDisabledLeadingIconOpacity()
            r13 = 14
            r21 = 0
            r22 = 0
            r23 = 0
            r24 = 0
            r35 = r19
            r37 = r3
            r38 = r22
            r39 = r23
            r40 = r24
            r41 = r13
            r42 = r21
            long r19 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r35, r37, r38, r39, r40, r41, r42)
            goto Lcc
        Lca:
            r19 = r46
        Lcc:
            r3 = r2 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto Ldb
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getTrailingIconColor()
            long r21 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto Ldd
        Ldb:
            r21 = r48
        Ldd:
            r3 = r2 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto Lec
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getTrailingIconColor()
            long r23 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto Lee
        Lec:
            r23 = r50
        Lee:
            r3 = r2 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L11f
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledTrailingIconColor()
            long r25 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r3 = r3.getDisabledTrailingIconOpacity()
            r13 = 14
            r27 = 0
            r28 = 0
            r29 = 0
            r30 = 0
            r35 = r25
            r37 = r3
            r38 = r28
            r39 = r29
            r40 = r30
            r41 = r13
            r42 = r27
            long r25 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r35, r37, r38, r39, r40, r41, r42)
            goto L121
        L11f:
            r25 = r52
        L121:
            r3 = r2 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L130
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSupportingTextColor()
            long r27 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r14, r5)
            goto L132
        L130:
            r27 = r54
        L132:
            r2 = r2 & 2048(0x800, float:2.87E-42)
            if (r2 == 0) goto L165
            androidx.compose.material3.tokens.FilledTextFieldTokens r2 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r2 = r2.getDisabledInputColor()
            long r2 = androidx.compose.material3.ColorSchemeKt.getValue(r2, r14, r5)
            androidx.compose.material3.tokens.FilledTextFieldTokens r13 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r13 = r13.getDisabledInputOpacity()
            r29 = 14
            r30 = 0
            r31 = 0
            r32 = 0
            r33 = 0
            r35 = r2
            r37 = r13
            r38 = r31
            r39 = r32
            r40 = r33
            r41 = r29
            r42 = r30
            long r2 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r35, r37, r38, r39, r40, r41, r42)
            r32 = r2
            goto L167
        L165:
            r32 = r56
        L167:
            boolean r2 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r2 == 0) goto L172
            java.lang.String r2 = "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.android.kt:624)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r0, r1, r2)
        L172:
            r2 = r0 & 14
            int r3 = r0 << 3
            r4 = r3 & 112(0x70, float:1.57E-43)
            r2 = r2 | r4
            r4 = r3 & 896(0x380, float:1.256E-42)
            r2 = r2 | r4
            r4 = r3 & 7168(0x1c00, float:1.0045E-41)
            r2 = r2 | r4
            r4 = 57344(0xe000, float:8.0356E-41)
            r13 = r3 & r4
            r2 = r2 | r13
            r13 = 458752(0x70000, float:6.42848E-40)
            r13 = r13 & r3
            r2 = r2 | r13
            r13 = 3670016(0x380000, float:5.142788E-39)
            r13 = r13 & r3
            r2 = r2 | r13
            r13 = 29360128(0x1c00000, float:7.052966E-38)
            r13 = r13 & r3
            r2 = r2 | r13
            r13 = 234881024(0xe000000, float:1.5777218E-30)
            r13 = r13 & r3
            r2 = r2 | r13
            r13 = 1879048192(0x70000000, float:1.5845633E29)
            r3 = r3 & r13
            r29 = r2 | r3
            int r0 = r0 >> 27
            r0 = r0 & 14
            int r2 = r1 << 3
            r2 = r2 & 112(0x70, float:1.57E-43)
            r0 = r0 | r2
            int r1 = r1 << r5
            r2 = r1 & 896(0x380, float:1.256E-42)
            r0 = r0 | r2
            r2 = r1 & 7168(0x1c00, float:1.0045E-41)
            r0 = r0 | r2
            r1 = r1 & r4
            r30 = r0 | r1
            r31 = 0
            r0 = r34
            r1 = r6
            r3 = r6
            r5 = r8
            r7 = r10
            r9 = r12
            r10 = r15
            r12 = r17
            r14 = r19
            r16 = r21
            r18 = r23
            r20 = r25
            r22 = r27
            r24 = r27
            r26 = r32
            r28 = r58
            androidx.compose.material3.TextFieldColors r0 = r0.m2102inputFieldColorsITpI4ow(r1, r3, r5, r7, r9, r10, r12, r14, r16, r18, r20, r22, r24, r26, r28, r29, r30, r31)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L1d6
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L1d6:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r58)
            return r0
    }

    /* renamed from: inputFieldColors-ITpI4ow  reason: not valid java name */
    public final androidx.compose.material3.TextFieldColors m2102inputFieldColorsITpI4ow(long r101, long r103, long r105, long r107, androidx.compose.foundation.text.selection.TextSelectionColors r109, long r110, long r112, long r114, long r116, long r118, long r120, long r122, long r124, long r126, androidx.compose.runtime.Composer r128, int r129, int r130, int r131) {
            r100 = this;
            r5 = r128
            r1 = r129
            r2 = r130
            r0 = r131
            java.lang.String r3 = "C(inputFieldColors)P(7:c#ui.graphics.Color,12:c#ui.graphics.Color,3:c#ui.graphics.Color,0:c#ui.graphics.Color,9,5:c#ui.graphics.Color,10:c#ui.graphics.Color,1:c#ui.graphics.Color,8:c#ui.graphics.Color,13:c#ui.graphics.Color,4:c#ui.graphics.Color,6:c#ui.graphics.Color,11:c#ui.graphics.Color,2:c#ui.graphics.Color)410@18829L5,411@18903L5,413@18998L5,416@19154L5,417@19233L7,418@19316L5,419@19399L5,421@19507L5,424@19683L5,425@19768L5,427@19878L5,430@20056L5,431@20142L5,433@20244L5,437@20389L847:SearchBar.android.kt#uh7d8r"
            r4 = -602148837(0xffffffffdc1bf01b, float:-1.7557048E17)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r4, r3)
            r3 = r0 & 1
            r6 = 6
            if (r3 == 0) goto L22
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getInputTextColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r17 = r7
            goto L24
        L22:
            r17 = r101
        L24:
            r3 = r0 & 2
            if (r3 == 0) goto L35
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getInputTextColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r30 = r7
            goto L37
        L35:
            r30 = r103
        L37:
            r3 = r0 & 4
            if (r3 == 0) goto L58
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledInputColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r9 = r3.getDisabledInputOpacity()
            r13 = 14
            r14 = 0
            r10 = 0
            r11 = 0
            r12 = 0
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r7, r9, r10, r11, r12, r13, r14)
            r32 = r7
            goto L5a
        L58:
            r32 = r105
        L5a:
            r3 = r0 & 8
            if (r3 == 0) goto L6b
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getCaretColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r34 = r7
            goto L6d
        L6b:
            r34 = r107
        L6d:
            r3 = r0 & 16
            if (r3 == 0) goto L8b
            androidx.compose.runtime.ProvidableCompositionLocal r3 = androidx.compose.foundation.text.selection.TextSelectionColorsKt.getLocalTextSelectionColors()
            androidx.compose.runtime.CompositionLocal r3 = (androidx.compose.runtime.CompositionLocal) r3
            r7 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r8 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r5, r7, r8)
            java.lang.Object r3 = r5.consume(r3)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r128)
            androidx.compose.foundation.text.selection.TextSelectionColors r3 = (androidx.compose.foundation.text.selection.TextSelectionColors) r3
            r21 = r3
            goto L8d
        L8b:
            r21 = r109
        L8d:
            r3 = r0 & 32
            if (r3 == 0) goto L9e
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r38 = r7
            goto La0
        L9e:
            r38 = r110
        La0:
            r3 = r0 & 64
            if (r3 == 0) goto Lb1
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r40 = r7
            goto Lb3
        Lb1:
            r40 = r112
        Lb3:
            r3 = r0 & 128(0x80, float:1.8E-43)
            if (r3 == 0) goto Le2
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledLeadingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r3 = r3.getDisabledLeadingIconOpacity()
            r9 = 14
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r101 = r7
            r103 = r3
            r104 = r11
            r105 = r12
            r106 = r13
            r107 = r9
            r108 = r10
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r101, r103, r104, r105, r106, r107, r108)
            r42 = r7
            goto Le4
        Le2:
            r42 = r114
        Le4:
            r3 = r0 & 256(0x100, float:3.59E-43)
            if (r3 == 0) goto Lf5
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getTrailingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r54 = r7
            goto Lf7
        Lf5:
            r54 = r116
        Lf7:
            r3 = r0 & 512(0x200, float:7.17E-43)
            if (r3 == 0) goto L108
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getTrailingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r56 = r7
            goto L10a
        L108:
            r56 = r118
        L10a:
            r3 = r0 & 1024(0x400, float:1.435E-42)
            if (r3 == 0) goto L139
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getDisabledTrailingIconColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            androidx.compose.material3.tokens.FilledTextFieldTokens r3 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r3 = r3.getDisabledTrailingIconOpacity()
            r9 = 14
            r10 = 0
            r11 = 0
            r12 = 0
            r13 = 0
            r101 = r7
            r103 = r3
            r104 = r11
            r105 = r12
            r106 = r13
            r107 = r9
            r108 = r10
            long r7 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r101, r103, r104, r105, r106, r107, r108)
            r58 = r7
            goto L13b
        L139:
            r58 = r120
        L13b:
            r3 = r0 & 2048(0x800, float:2.87E-42)
            if (r3 == 0) goto L14c
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSupportingTextColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r94 = r7
            goto L14e
        L14c:
            r94 = r122
        L14e:
            r3 = r0 & 4096(0x1000, float:5.74E-42)
            if (r3 == 0) goto L15f
            androidx.compose.material3.tokens.SearchBarTokens r3 = androidx.compose.material3.tokens.SearchBarTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r3 = r3.getSupportingTextColor()
            long r7 = androidx.compose.material3.ColorSchemeKt.getValue(r3, r5, r6)
            r96 = r7
            goto L161
        L15f:
            r96 = r124
        L161:
            r0 = r0 & 8192(0x2000, float:1.148E-41)
            if (r0 == 0) goto L190
            androidx.compose.material3.tokens.FilledTextFieldTokens r0 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            androidx.compose.material3.tokens.ColorSchemeKeyTokens r0 = r0.getDisabledInputColor()
            long r6 = androidx.compose.material3.ColorSchemeKt.getValue(r0, r5, r6)
            androidx.compose.material3.tokens.FilledTextFieldTokens r0 = androidx.compose.material3.tokens.FilledTextFieldTokens.INSTANCE
            float r0 = r0.getDisabledInputOpacity()
            r3 = 14
            r8 = 0
            r9 = 0
            r10 = 0
            r11 = 0
            r101 = r6
            r103 = r0
            r104 = r9
            r105 = r10
            r106 = r11
            r107 = r3
            r108 = r8
            long r6 = androidx.compose.ui.graphics.Color.m3839copywmQWz5c$default(r101, r103, r104, r105, r106, r107, r108)
            r98 = r6
            goto L192
        L190:
            r98 = r126
        L192:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L19d
            java.lang.String r0 = "androidx.compose.material3.SearchBarDefaults.inputFieldColors (SearchBar.android.kt:437)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r4, r1, r2, r0)
        L19d:
            androidx.compose.material3.TextFieldDefaults r0 = androidx.compose.material3.TextFieldDefaults.INSTANCE
            r3 = r1 & 1022(0x3fe, float:1.432E-42)
            int r4 = r1 << 15
            r6 = 234881024(0xe000000, float:1.5777218E-30)
            r4 = r4 & r6
            r87 = r3 | r4
            int r3 = r1 >> 12
            r3 = r3 & 14
            r4 = 458752(0x70000, float:6.42848E-40)
            r4 = r4 & r1
            r3 = r3 | r4
            r4 = 3670016(0x380000, float:5.142788E-39)
            r4 = r4 & r1
            r3 = r3 | r4
            r4 = 29360128(0x1c00000, float:7.052966E-38)
            r7 = r1 & r4
            r3 = r3 | r7
            int r7 = r1 << 3
            r8 = 1879048192(0x70000000, float:1.5845633E29)
            r7 = r7 & r8
            r88 = r3 | r7
            int r1 = r1 >> 27
            r1 = r1 & 14
            int r3 = r2 << 3
            r3 = r3 & 112(0x70, float:1.57E-43)
            r1 = r1 | r3
            int r2 = r2 << 18
            r3 = r2 & r4
            r1 = r1 | r3
            r3 = r2 & r6
            r1 = r1 | r3
            r2 = r2 & r8
            r89 = r1 | r2
            r92 = 1204058872(0x47c47af8, float:100597.94)
            r93 = 4095(0xfff, float:5.738E-42)
            r7 = 0
            r9 = 0
            r11 = 0
            r13 = 0
            r15 = 0
            r19 = 0
            r22 = 0
            r24 = 0
            r26 = 0
            r28 = 0
            r36 = 0
            r44 = 0
            r46 = 0
            r48 = 0
            r50 = 0
            r52 = 0
            r60 = 0
            r62 = 0
            r64 = 0
            r66 = 0
            r68 = 0
            r70 = 0
            r72 = 0
            r74 = 0
            r76 = 0
            r78 = 0
            r80 = 0
            r82 = 0
            r84 = 0
            r90 = 0
            r91 = 3072(0xc00, float:4.305E-42)
            r1 = r17
            r3 = r30
            r5 = r32
            r17 = r34
            r30 = r38
            r32 = r40
            r34 = r42
            r38 = r54
            r40 = r56
            r42 = r58
            r54 = r94
            r56 = r96
            r58 = r98
            r86 = r128
            androidx.compose.material3.TextFieldColors r0 = r0.m2354colors0hiis_0(r1, r3, r5, r7, r9, r11, r13, r15, r17, r19, r21, r22, r24, r26, r28, r30, r32, r34, r36, r38, r40, r42, r44, r46, r48, r50, r52, r54, r56, r58, r60, r62, r64, r66, r68, r70, r72, r74, r76, r78, r80, r82, r84, r86, r87, r88, r89, r90, r91, r92, r93)
            boolean r1 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r1 == 0) goto L240
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L240:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r128)
            return r0
    }
}
