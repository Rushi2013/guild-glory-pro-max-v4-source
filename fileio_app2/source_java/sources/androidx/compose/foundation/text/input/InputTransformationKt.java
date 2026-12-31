package androidx.compose.foundation.text.input;
/* compiled from: InputTransformation.kt */
@kotlin.Metadata(d1 = {"\u0000(\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0007\u001aD\u0010\u0004\u001a\u00020\u0001*\u00020\u000126\u0010\u0005\u001a2\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u000b\u0012\u0004\u0012\u00020\u00070\u0006H\u0007\u001a\u0014\u0010\f\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\f\u001a\u00020\rH\u0007\u001a\u0014\u0010\u000e\u001a\u00020\u0001*\u00020\u00012\u0006\u0010\u000f\u001a\u00020\u0001H\u0007¨\u0006\u0010"}, d2 = {"allCaps", "Landroidx/compose/foundation/text/input/InputTransformation;", "locale", "Landroidx/compose/ui/text/intl/Locale;", "byValue", "transformation", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "current", "proposed", "maxLength", "", "then", "next", "foundation_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class InputTransformationKt {
    public static final androidx.compose.foundation.text.input.InputTransformation allCaps(androidx.compose.foundation.text.input.InputTransformation r1, androidx.compose.ui.text.intl.Locale r2) {
            androidx.compose.foundation.text.input.AllCapsTransformation r0 = new androidx.compose.foundation.text.input.AllCapsTransformation
            r0.<init>(r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = (androidx.compose.foundation.text.input.InputTransformation) r0
            androidx.compose.foundation.text.input.InputTransformation r1 = then(r1, r0)
            return r1
    }

    public static final androidx.compose.foundation.text.input.InputTransformation byValue(androidx.compose.foundation.text.input.InputTransformation r1, kotlin.jvm.functions.Function2<? super java.lang.CharSequence, ? super java.lang.CharSequence, ? extends java.lang.CharSequence> r2) {
            androidx.compose.foundation.text.input.InputTransformationByValue r0 = new androidx.compose.foundation.text.input.InputTransformationByValue
            r0.<init>(r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = (androidx.compose.foundation.text.input.InputTransformation) r0
            androidx.compose.foundation.text.input.InputTransformation r1 = then(r1, r0)
            return r1
    }

    public static final androidx.compose.foundation.text.input.InputTransformation maxLength(androidx.compose.foundation.text.input.InputTransformation r1, int r2) {
            androidx.compose.foundation.text.input.MaxLengthFilter r0 = new androidx.compose.foundation.text.input.MaxLengthFilter
            r0.<init>(r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = (androidx.compose.foundation.text.input.InputTransformation) r0
            androidx.compose.foundation.text.input.InputTransformation r1 = then(r1, r0)
            return r1
    }

    public static final androidx.compose.foundation.text.input.InputTransformation then(androidx.compose.foundation.text.input.InputTransformation r1, androidx.compose.foundation.text.input.InputTransformation r2) {
            androidx.compose.foundation.text.input.FilterChain r0 = new androidx.compose.foundation.text.input.FilterChain
            r0.<init>(r1, r2)
            androidx.compose.foundation.text.input.InputTransformation r0 = (androidx.compose.foundation.text.input.InputTransformation) r0
            return r0
    }
}
