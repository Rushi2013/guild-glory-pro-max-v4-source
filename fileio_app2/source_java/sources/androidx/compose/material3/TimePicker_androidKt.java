package androidx.compose.material3;
/* compiled from: TimePicker.android.kt */
@kotlin.Metadata(d1 = {"\u0000\n\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\"\u001a\u0010\u0000\u001a\u00020\u00018AX\u0080\u0004¢\u0006\f\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, d2 = {"defaultTimePickerLayoutType", "Landroidx/compose/material3/TimePickerLayoutType;", "getDefaultTimePickerLayoutType$annotations", "()V", "getDefaultTimePickerLayoutType", "(Landroidx/compose/runtime/Composer;I)I", "material3_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class TimePicker_androidKt {
    public static final int getDefaultTimePickerLayoutType(androidx.compose.runtime.Composer r3, int r4) {
            java.lang.String r0 = "C*27@997L7:TimePicker.android.kt#uh7d8r"
            r1 = -1979410629(0xffffffff8a04973b, float:-6.384012E-33)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r1, r0)
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L14
            r0 = -1
            java.lang.String r2 = "androidx.compose.material3.<get-defaultTimePickerLayoutType> (TimePicker.android.kt:27)"
            androidx.compose.runtime.ComposerKt.traceEventStart(r1, r4, r0, r2)
        L14:
            androidx.compose.runtime.ProvidableCompositionLocal r4 = androidx.compose.ui.platform.AndroidCompositionLocals_androidKt.getLocalConfiguration()
            androidx.compose.runtime.CompositionLocal r4 = (androidx.compose.runtime.CompositionLocal) r4
            r0 = 2023513938(0x789c5f52, float:2.5372864E34)
            java.lang.String r1 = "CC:CompositionLocal.kt#9igjgp"
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerStart(r3, r0, r1)
            java.lang.Object r4 = r3.consume(r4)
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            android.content.res.Configuration r4 = (android.content.res.Configuration) r4
            int r0 = r4.screenHeightDp
            int r4 = r4.screenWidthDp
            if (r0 >= r4) goto L38
            androidx.compose.material3.TimePickerLayoutType$Companion r4 = androidx.compose.material3.TimePickerLayoutType.Companion
            int r4 = r4.m2422getHorizontalQJTpgSE()
            goto L3e
        L38:
            androidx.compose.material3.TimePickerLayoutType$Companion r4 = androidx.compose.material3.TimePickerLayoutType.Companion
            int r4 = r4.m2423getVerticalQJTpgSE()
        L3e:
            boolean r0 = androidx.compose.runtime.ComposerKt.isTraceInProgress()
            if (r0 == 0) goto L47
            androidx.compose.runtime.ComposerKt.traceEventEnd()
        L47:
            androidx.compose.runtime.ComposerKt.sourceInformationMarkerEnd(r3)
            return r4
    }

    public static /* synthetic */ void getDefaultTimePickerLayoutType$annotations() {
            return
    }
}
