.class public abstract Landroidx/compose/foundation/d;
.super Ljava/lang/Object;
.source "SourceFile"


# static fields
.field public static final a:LG/T0;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .line 1
    sget-object v0, Ln/L;->f:Ln/L;

    .line 2
    .line 3
    new-instance v1, LG/T0;

    .line 4
    .line 5
    invoke-direct {v1, v0}, LG/p0;-><init>(Lkotlin/jvm/functions/Function0;)V

    .line 6
    .line 7
    .line 8
    sput-object v1, Landroidx/compose/foundation/d;->a:LG/T0;

    .line 9
    .line 10
    return-void
.end method

.method public static final a(Lq/i;Ln/J;)LS/q;
    .locals 4

    .line 1
    sget-object v0, LS/n;->a:LS/n;

    .line 2
    .line 3
    if-nez p1, :cond_0

    .line 4
    .line 5
    return-object v0

    .line 6
    :cond_0
    instance-of v1, p1, Ln/O;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    new-instance v0, Landroidx/compose/foundation/IndicationModifierElement;

    .line 11
    .line 12
    check-cast p1, Ln/O;

    .line 13
    .line 14
    invoke-direct {v0, p0, p1}, Landroidx/compose/foundation/IndicationModifierElement;-><init>(Lq/i;Ln/O;)V

    .line 15
    .line 16
    .line 17
    return-object v0

    .line 18
    :cond_1
    sget-object v1, Lr0/n;->k:Lr0/n;

    .line 19
    .line 20
    new-instance v2, LA/J;

    .line 21
    .line 22
    const/4 v3, 0x2

    .line 23
    invoke-direct {v2, p1, v3, p0}, LA/J;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 24
    .line 25
    .line 26
    invoke-static {v0, v1, v2}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 27
    .line 28
    .line 29
    move-result-object p0

    .line 30
    return-object p0
.end method
