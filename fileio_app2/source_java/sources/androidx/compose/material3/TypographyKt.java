package androidx.compose.material3;
/* compiled from: Typography.kt */
@kotlin.Metadata(d1 = {"\u0000\u001a\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0014\u0010\n\u001a\u00020\u0006*\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0007H\u0002\"\u001a\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\"\u0018\u0010\u0005\u001a\u00020\u0006*\u00020\u00078AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\b\u0010\t¨\u0006\u000b"}, d2 = {"LocalTypography", "Landroidx/compose/runtime/ProvidableCompositionLocal;", "Landroidx/compose/material3/Typography;", "getLocalTypography", "()Landroidx/compose/runtime/ProvidableCompositionLocal;", "value", "Landroidx/compose/ui/text/TextStyle;", "Landroidx/compose/material3/tokens/TypographyKeyTokens;", "getValue", "(Landroidx/compose/material3/tokens/TypographyKeyTokens;Landroidx/compose/runtime/Composer;I)Landroidx/compose/ui/text/TextStyle;", "fromToken", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TypographyKt {
    private static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Typography> LocalTypography = null;

    /* compiled from: Typography.kt */
    @kotlin.Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0 = null;

        static {
                androidx.compose.material3.tokens.TypographyKeyTokens[] r0 = androidx.compose.material3.tokens.TypographyKeyTokens.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.DisplayLarge     // Catch: java.lang.NoSuchFieldError -> L10
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L10
                r2 = 1
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L10
            L10:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.DisplayMedium     // Catch: java.lang.NoSuchFieldError -> L19
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L19
                r2 = 2
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L19
            L19:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.DisplaySmall     // Catch: java.lang.NoSuchFieldError -> L22
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L22
                r2 = 3
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L22
            L22:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.HeadlineLarge     // Catch: java.lang.NoSuchFieldError -> L2b
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L2b
                r2 = 4
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L2b
            L2b:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.HeadlineMedium     // Catch: java.lang.NoSuchFieldError -> L34
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L34
                r2 = 5
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L34
            L34:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.HeadlineSmall     // Catch: java.lang.NoSuchFieldError -> L3d
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L3d
                r2 = 6
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L3d
            L3d:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.TitleLarge     // Catch: java.lang.NoSuchFieldError -> L46
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L46
                r2 = 7
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L46
            L46:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.TitleMedium     // Catch: java.lang.NoSuchFieldError -> L50
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L50
                r2 = 8
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L50
            L50:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.TitleSmall     // Catch: java.lang.NoSuchFieldError -> L5a
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L5a
                r2 = 9
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L5a
            L5a:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.BodyLarge     // Catch: java.lang.NoSuchFieldError -> L64
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L64
                r2 = 10
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L64
            L64:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.BodyMedium     // Catch: java.lang.NoSuchFieldError -> L6e
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L6e
                r2 = 11
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L6e
            L6e:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.BodySmall     // Catch: java.lang.NoSuchFieldError -> L78
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L78
                r2 = 12
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L78
            L78:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.LabelLarge     // Catch: java.lang.NoSuchFieldError -> L82
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L82
                r2 = 13
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L82
            L82:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.LabelMedium     // Catch: java.lang.NoSuchFieldError -> L8c
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L8c
                r2 = 14
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L8c
            L8c:
                androidx.compose.material3.tokens.TypographyKeyTokens r1 = androidx.compose.material3.tokens.TypographyKeyTokens.LabelSmall     // Catch: java.lang.NoSuchFieldError -> L96
                int r1 = r1.ordinal()     // Catch: java.lang.NoSuchFieldError -> L96
                r2 = 15
                r0[r1] = r2     // Catch: java.lang.NoSuchFieldError -> L96
            L96:
                androidx.compose.material3.TypographyKt.WhenMappings.$EnumSwitchMapping$0 = r0
                return
        }
    }

    static {
            androidx.compose.material3.TypographyKt$LocalTypography$1 r0 = androidx.compose.material3.TypographyKt$LocalTypography$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            androidx.compose.runtime.ProvidableCompositionLocal r0 = androidx.compose.runtime.CompositionLocalKt.staticCompositionLocalOf(r0)
            androidx.compose.material3.TypographyKt.LocalTypography = r0
            return
    }

    private static final androidx.compose.ui.text.TextStyle fromToken(androidx.compose.material3.Typography r1, androidx.compose.material3.tokens.TypographyKeyTokens r2) {
            int[] r0 = androidx.compose.material3.TypographyKt.WhenMappings.$EnumSwitchMapping$0
            int r2 = r2.ordinal()
            r2 = r0[r2]
            switch(r2) {
                case 1: goto L57;
                case 2: goto L52;
                case 3: goto L4d;
                case 4: goto L48;
                case 5: goto L43;
                case 6: goto L3e;
                case 7: goto L39;
                case 8: goto L34;
                case 9: goto L2f;
                case 10: goto L2a;
                case 11: goto L25;
                case 12: goto L20;
                case 13: goto L1b;
                case 14: goto L16;
                case 15: goto L11;
                default: goto Lb;
            }
        Lb:
            kotlin.NoWhenBranchMatchedException r1 = new kotlin.NoWhenBranchMatchedException
            r1.<init>()
            throw r1
        L11:
            androidx.compose.ui.text.TextStyle r1 = r1.getLabelSmall()
            goto L5b
        L16:
            androidx.compose.ui.text.TextStyle r1 = r1.getLabelMedium()
            goto L5b
        L1b:
            androidx.compose.ui.text.TextStyle r1 = r1.getLabelLarge()
            goto L5b
        L20:
            androidx.compose.ui.text.TextStyle r1 = r1.getBodySmall()
            goto L5b
        L25:
            androidx.compose.ui.text.TextStyle r1 = r1.getBodyMedium()
            goto L5b
        L2a:
            androidx.compose.ui.text.TextStyle r1 = r1.getBodyLarge()
            goto L5b
        L2f:
            androidx.compose.ui.text.TextStyle r1 = r1.getTitleSmall()
            goto L5b
        L34:
            androidx.compose.ui.text.TextStyle r1 = r1.getTitleMedium()
            goto L5b
        L39:
            androidx.compose.ui.text.TextStyle r1 = r1.getTitleLarge()
            goto L5b
        L3e:
            androidx.compose.ui.text.TextStyle r1 = r1.getHeadlineSmall()
            goto L5b
        L43:
            androidx.compose.ui.text.TextStyle r1 = r1.getHeadlineMedium()
            goto L5b
        L48:
            androidx.compose.ui.text.TextStyle r1 = r1.getHeadlineLarge()
            goto L5b
        L4d:
            androidx.compose.ui.text.TextStyle r1 = r1.getDisplaySmall()
            goto L5b
        L52:
            androidx.compose.ui.text.TextStyle r1 = r1.getDisplayMedium()
            goto L5b
        L57:
            androidx.compose.ui.text.TextStyle r1 = r1.getDisplayLarge()
        L5b:
            return r1
    }

    public static final androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Typography> getLocalTypography() {
            androidx.compose.runtime.ProvidableCompositionLocal<androidx.compose.material3.Typography> r0 = androidx.compose.material3.TypographyKt.LocalTypography
            return r0
    }

    public static final androidx.compose.ui.text.TextStyle getValue(androidx.compose.material3.tokens.TypographyKeyTokens r3, androidx.compose.runtime.Composer r4, int r5) {
            java.lang.String r0 = "C209@10713L10:Typography.kt#uh7d8r"
            r1 = -1049072145(0xffffffffc1786def, float:-15.526839)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r4, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.<get-value> (Typography.kt:209)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r5, r0, r2)
        L14:
            androidx.compose.material3.MaterialTheme r5 = androidx.compose.material3.MaterialTheme.INSTANCE
            r0 = 6
            androidx.compose.material3.Typography r5 = r5.getTypography(r4, r0)
            androidx.compose.ui.text.TextStyle r3 = fromToken(r5, r3)
            boolean r5 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r5 == 0) goto L28
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L28:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r4)
            return r3
    }
}
