package androidx.activity.compose;
/* compiled from: ReportDrawn.kt */
@kotlin.Metadata(d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\r\u0010\u0000\u001a\u00020\u0001H\u0007¢\u0006\u0002\u0010\u0002\u001a+\u0010\u0003\u001a\u00020\u00012\u001c\u0010\u0004\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0005H\u0007¢\u0006\u0002\u0010\b\u001a\u001b\u0010\t\u001a\u00020\u00012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\f0\u000bH\u0007¢\u0006\u0002\u0010\r¨\u0006\u000e"}, d2 = {"ReportDrawn", "", "(Landroidx/compose/runtime/Composer;I)V", "ReportDrawnAfter", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/Composer;I)V", "ReportDrawnWhen", "predicate", "Lkotlin/Function0;", "", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/Composer;I)V", "activity-compose_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class ReportDrawnKt {
    public static final void ReportDrawn(androidx.compose.runtime.Composer r2, int r3) {
            r0 = -1357012904(0xffffffffaf1da058, float:-1.4336032E-10)
            androidx.compose.runtime.Composer r2 = r2.startRestartGroup(r0)
            java.lang.String r0 = "C(ReportDrawn)152@5068L24:ReportDrawn.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r2, r0)
            if (r3 != 0) goto L19
            boolean r0 = r2.getSkipping()
            if (r0 != 0) goto L15
            goto L19
        L15:
            r2.skipToGroupEnd()
            goto L21
        L19:
            androidx.activity.compose.ReportDrawnKt$ReportDrawn$1 r0 = androidx.activity.compose.ReportDrawnKt$ReportDrawn$1.INSTANCE
            kotlin.jvm.functions.Function0 r0 = (kotlin.jvm.functions.Function0) r0
            r1 = 6
            ReportDrawnWhen(r0, r2, r1)
        L21:
            androidx.compose.runtime.ScopeUpdateScope r2 = r2.endRestartGroup()
            if (r2 == 0) goto L31
            androidx.activity.compose.ReportDrawnKt$ReportDrawn$2 r0 = new androidx.activity.compose.ReportDrawnKt$ReportDrawn$2
            r0.<init>(r3)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r2.updateScope(r0)
        L31:
            return
    }

    public static final void ReportDrawnAfter(kotlin.jvm.functions.Function1<? super kotlin.coroutines.Continuation<? super kotlin.Unit>, ? extends java.lang.Object> r4, androidx.compose.runtime.Composer r5, int r6) {
            r0 = 945311272(0x38584e28, float:5.15712E-5)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r0 = "C(ReportDrawnAfter)170@5599L7,171@5683L60,171@5641L102:ReportDrawn.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            r0 = r6 & 6
            r1 = 2
            if (r0 != 0) goto L1c
            boolean r0 = r5.changed(r4)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = r1
        L1a:
            r0 = r0 | r6
            goto L1d
        L1c:
            r0 = r6
        L1d:
            r2 = r0 & 3
            if (r2 != r1) goto L2c
            boolean r1 = r5.getSkipping()
            if (r1 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L74
        L2c:
            androidx.activity.compose.LocalFullyDrawnReporterOwner r1 = androidx.activity.compose.LocalFullyDrawnReporterOwner.INSTANCE
            r2 = 6
            androidx.activity.FullyDrawnReporterOwner r1 = r1.getCurrent(r5, r2)
            if (r1 == 0) goto L85
            androidx.activity.FullyDrawnReporter r1 = r1.getFullyDrawnReporter()
            if (r1 != 0) goto L3c
            goto L85
        L3c:
            r2 = -100805929(0xfffffffff9fdd2d7, float:-1.6474093E35)
            r5.startReplaceableGroup(r2)
            java.lang.String r2 = "CC(remember):ReportDrawn.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r2)
            boolean r2 = r5.changed(r1)
            boolean r3 = r5.changed(r4)
            r2 = r2 | r3
            java.lang.Object r3 = r5.rememberedValue()
            if (r2 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L6a
        L5e:
            androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1 r2 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$1$1
            r3 = 0
            r2.<init>(r1, r4, r3)
            r3 = r2
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r5.updateRememberedValue(r3)
        L6a:
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            r5.endReplaceableGroup()
            r0 = r0 & 14
            androidx.compose.runtime.EffectsKt.LaunchedEffect(r4, r1, r3, r5, r0)
        L74:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L84
            androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$2 r0 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$2
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L84:
            return
        L85:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L95
            androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1 r0 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnAfter$fullyDrawnReporter$1
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L95:
            return
    }

    public static final void ReportDrawnWhen(kotlin.jvm.functions.Function0<java.lang.Boolean> r4, androidx.compose.runtime.Composer r5, int r6) {
            r0 = -2047119994(0xffffffff85fb6d86, float:-2.3644159E-35)
            androidx.compose.runtime.Composer r5 = r5.startRestartGroup(r0)
            java.lang.String r0 = "C(ReportDrawnWhen)131@4432L7,132@4522L291,132@4474L339:ReportDrawn.kt#q1dkbc"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r0)
            r0 = r6 & 6
            r1 = 2
            if (r0 != 0) goto L1c
            boolean r0 = r5.changed(r4)
            if (r0 == 0) goto L19
            r0 = 4
            goto L1a
        L19:
            r0 = r1
        L1a:
            r0 = r0 | r6
            goto L1d
        L1c:
            r0 = r6
        L1d:
            r2 = r0 & 3
            if (r2 != r1) goto L2c
            boolean r1 = r5.getSkipping()
            if (r1 != 0) goto L28
            goto L2c
        L28:
            r5.skipToGroupEnd()
            goto L75
        L2c:
            androidx.activity.compose.LocalFullyDrawnReporterOwner r1 = androidx.activity.compose.LocalFullyDrawnReporterOwner.INSTANCE
            r2 = 6
            androidx.activity.FullyDrawnReporterOwner r1 = r1.getCurrent(r5, r2)
            if (r1 == 0) goto L86
            androidx.activity.FullyDrawnReporter r1 = r1.getFullyDrawnReporter()
            if (r1 != 0) goto L3c
            goto L86
        L3c:
            r2 = -537074000(0xffffffffdffce6b0, float:-3.6446893E19)
            r5.startReplaceableGroup(r2)
            java.lang.String r2 = "CC(remember):ReportDrawn.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformation(r5, r2)
            boolean r2 = r5.changed(r1)
            boolean r3 = r5.changed(r4)
            r2 = r2 | r3
            java.lang.Object r3 = r5.rememberedValue()
            if (r2 != 0) goto L5e
            androidx.compose.runtime.Composer$Companion r2 = androidx.compose.runtime.Composer.Companion
            java.lang.Object r2 = r2.getEmpty()
            if (r3 != r2) goto L69
        L5e:
            androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1 r2 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$1$1
            r2.<init>(r1, r4)
            r3 = r2
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5.updateRememberedValue(r3)
        L69:
            kotlin.jvm.functions.Function1 r3 = (kotlin.jvm.functions.Function1) r3
            r5.endReplaceableGroup()
            int r0 = r0 << 3
            r0 = r0 & 112(0x70, float:1.57E-43)
            androidx.compose.runtime.EffectsKt.DisposableEffect(r1, r4, r3, r5, r0)
        L75:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L85
            androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2 r0 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$2
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L85:
            return
        L86:
            androidx.compose.runtime.ScopeUpdateScope r5 = r5.endRestartGroup()
            if (r5 == 0) goto L96
            androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1 r0 = new androidx.activity.compose.ReportDrawnKt$ReportDrawnWhen$fullyDrawnReporter$1
            r0.<init>(r4, r6)
            kotlin.jvm.functions.Function2 r0 = (kotlin.jvm.functions.Function2) r0
            r5.updateScope(r0)
        L96:
            return
    }
}
