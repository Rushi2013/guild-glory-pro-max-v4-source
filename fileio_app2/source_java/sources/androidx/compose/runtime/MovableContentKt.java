package androidx.compose.runtime;
/* compiled from: MovableContent.kt */
@kotlin.Metadata(d1 = {"\u0000>\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u001a)\u0010\u0002\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u00052\u0011\u0010\u0006\u001a\r\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u0007\u001a;\u0010\u0002\u001a\u0013\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u0005\"\u0004\b\u0000\u0010\t2\u0017\u0010\u0006\u001a\u0013\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\n\u001aM\u0010\u0002\u001a\u0019\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u0005\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r2\u001d\u0010\u0006\u001a\u0019\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u000e\u001a_\u0010\u0002\u001a\u001f\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u00102#\u0010\u0006\u001a\u001f\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u0011\u001aq\u0010\u0002\u001a%\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0005\"\u0004\b\u0000\u0010\f\"\u0004\b\u0001\u0010\r\"\u0004\b\u0002\u0010\u0010\"\u0004\b\u0003\u0010\u00132)\u0010\u0006\u001a%\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u0002H\u0013\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0005¢\u0006\u0002\u0010\u0014\u001aE\u0010\u0015\u001a\u0018\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017\"\u0004\b\u0000\u0010\u00162\u001c\u0010\u0006\u001a\u0018\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u00020\u00040\b¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\n\u001aW\u0010\u0015\u001a\u001e\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\t2\"\u0010\u0006\u001a\u001e\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00040\u000b¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\u000e\u001ai\u0010\u0015\u001a$\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\f\"\u0004\b\u0002\u0010\r2(\u0010\u0006\u001a$\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u00020\u00040\u000f¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\u0011\u001a{\u0010\u0015\u001a*\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017\"\u0004\b\u0000\u0010\u0016\"\u0004\b\u0001\u0010\f\"\u0004\b\u0002\u0010\r\"\u0004\b\u0003\u0010\u00102.\u0010\u0006\u001a*\u0012\u0004\u0012\u0002H\u0016\u0012\u0004\u0012\u0002H\f\u0012\u0004\u0012\u0002H\r\u0012\u0004\u0012\u0002H\u0010\u0012\u0004\u0012\u00020\u00040\u0012¢\u0006\u0002\b\u0005¢\u0006\u0002\b\u0017¢\u0006\u0002\u0010\u0014\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000¨\u0006\u0018"}, d2 = {"movableContentKey", "", "movableContentOf", "Lkotlin/Function0;", "", "Landroidx/compose/runtime/Composable;", "content", "(Lkotlin/jvm/functions/Function2;)Lkotlin/jvm/functions/Function2;", "Lkotlin/Function1;", "P", "(Lkotlin/jvm/functions/Function3;)Lkotlin/jvm/functions/Function3;", "Lkotlin/Function2;", "P1", "P2", "(Lkotlin/jvm/functions/Function4;)Lkotlin/jvm/functions/Function4;", "Lkotlin/Function3;", "P3", "(Lkotlin/jvm/functions/Function5;)Lkotlin/jvm/functions/Function5;", "Lkotlin/Function4;", "P4", "(Lkotlin/jvm/functions/Function6;)Lkotlin/jvm/functions/Function6;", "movableContentWithReceiverOf", "R", "Lkotlin/ExtensionFunctionType;", "runtime_release"}, k = 2, mv = {1, 8, 0}, xi = 48)
/* loaded from: /home/user/fileio_app2/apk_extracted/classes.dex */
public final class MovableContentKt {
    public static final int movableContentKey = 126665345;

    public static final kotlin.jvm.functions.Function2<androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentOf(kotlin.jvm.functions.Function2<? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$1 r1 = new androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$1
            r1.<init>(r3)
            r3 = -1079330685(0xffffffffbfaab883, float:-1.3337559)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentOf$1 r3 = new androidx.compose.runtime.MovableContentKt$movableContentOf$1
            r3.<init>(r0)
            r0 = -642339857(0xffffffffd9b6abef, float:-6.427186E15)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function2 r3 = (kotlin.jvm.functions.Function2) r3
            return r3
    }

    public static final <P> kotlin.jvm.functions.Function3<P, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentOf(kotlin.jvm.functions.Function3<? super P, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r2) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            r0.<init>(r2)
            androidx.compose.runtime.MovableContentKt$movableContentOf$2 r2 = new androidx.compose.runtime.MovableContentKt$movableContentOf$2
            r2.<init>(r0)
            r0 = -434707029(0xffffffffe616e5ab, float:-1.781479E23)
            r1 = 1
            androidx.compose.runtime.internal.ComposableLambda r2 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r1, r2)
            kotlin.jvm.functions.Function3 r2 = (kotlin.jvm.functions.Function3) r2
            return r2
    }

    public static final <P1, P2> kotlin.jvm.functions.Function4<P1, P2, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentOf(kotlin.jvm.functions.Function4<? super P1, ? super P2, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$2 r1 = new androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$2
            r1.<init>(r3)
            r3 = 1849814513(0x6e41edf1, float:1.5004565E28)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentOf$3 r3 = new androidx.compose.runtime.MovableContentKt$movableContentOf$3
            r3.<init>(r0)
            r0 = -1200019734(0xffffffffb87926ea, float:-5.9402468E-5)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            return r3
    }

    public static final <P1, P2, P3> kotlin.jvm.functions.Function5<P1, P2, P3, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentOf(kotlin.jvm.functions.Function5<? super P1, ? super P2, ? super P3, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$3 r1 = new androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$3
            r1.<init>(r3)
            r3 = -284417101(0xffffffffef0c23b3, float:-4.337106E28)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentOf$4 r3 = new androidx.compose.runtime.MovableContentKt$movableContentOf$4
            r3.<init>(r0)
            r0 = -1083870185(0xffffffffbf657417, float:-0.89630264)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function5 r3 = (kotlin.jvm.functions.Function5) r3
            return r3
    }

    public static final <P1, P2, P3, P4> kotlin.jvm.functions.Function6<P1, P2, P3, P4, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentOf(kotlin.jvm.functions.Function6<? super P1, ? super P2, ? super P3, ? super P4, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$4 r1 = new androidx.compose.runtime.MovableContentKt$movableContentOf$movableContent$4
            r1.<init>(r3)
            r3 = 1876318581(0x6fd65975, float:1.3267588E29)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentOf$5 r3 = new androidx.compose.runtime.MovableContentKt$movableContentOf$5
            r3.<init>(r0)
            r0 = -1741877681(0xffffffff982d0e4f, float:-2.236695E-24)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function6 r3 = (kotlin.jvm.functions.Function6) r3
            return r3
    }

    public static final <R> kotlin.jvm.functions.Function3<R, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentWithReceiverOf(kotlin.jvm.functions.Function3<? super R, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$1 r1 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$1
            r1.<init>(r3)
            r3 = 250838178(0xef37ca2, float:6.0024142E-30)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$1 r3 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$1
            r3.<init>(r0)
            r0 = 506997506(0x1e382b02, float:9.749773E-21)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            return r3
    }

    public static final <R, P> kotlin.jvm.functions.Function4<R, P, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentWithReceiverOf(kotlin.jvm.functions.Function4<? super R, ? super P, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$2 r1 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$2
            r1.<init>(r3)
            r3 = 812082854(0x306766a6, float:8.418318E-10)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$2 r3 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$2
            r3.<init>(r0)
            r0 = 627354118(0x2564aa06, float:1.9833454E-16)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function4 r3 = (kotlin.jvm.functions.Function4) r3
            return r3
    }

    public static final <R, P1, P2> kotlin.jvm.functions.Function5<R, P1, P2, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentWithReceiverOf(kotlin.jvm.functions.Function5<? super R, ? super P1, ? super P2, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$3 r1 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$3
            r1.<init>(r3)
            r3 = -1322148760(0xffffffffb1319c68, float:-2.5845797E-9)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$3 r3 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$3
            r3.<init>(r0)
            r0 = 583402949(0x22c605c5, float:5.3674116E-18)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function5 r3 = (kotlin.jvm.functions.Function5) r3
            return r3
    }

    public static final <R, P1, P2, P3> kotlin.jvm.functions.Function6<R, P1, P2, P3, androidx.compose.runtime.Composer, java.lang.Integer, kotlin.Unit> movableContentWithReceiverOf(kotlin.jvm.functions.Function6<? super R, ? super P1, ? super P2, ? super P3, ? super androidx.compose.runtime.Composer, ? super java.lang.Integer, kotlin.Unit> r3) {
            androidx.compose.runtime.MovableContent r0 = new androidx.compose.runtime.MovableContent
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$4 r1 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$movableContent$4
            r1.<init>(r3)
            r3 = 838586922(0x31fbd22a, float:7.3289543E-9)
            r2 = 1
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r3, r2, r1)
            kotlin.jvm.functions.Function3 r3 = (kotlin.jvm.functions.Function3) r3
            r0.<init>(r3)
            androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$4 r3 = new androidx.compose.runtime.MovableContentKt$movableContentWithReceiverOf$4
            r3.<init>(r0)
            r0 = 1468683306(0x578a542a, float:3.0418817E14)
            androidx.compose.runtime.internal.ComposableLambda r3 = androidx.compose.runtime.internal.ComposableLambdaKt.composableLambdaInstance(r0, r2, r3)
            kotlin.jvm.functions.Function6 r3 = (kotlin.jvm.functions.Function6) r3
            return r3
    }
}
