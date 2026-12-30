.class public final LG/D0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/X;


# static fields
.field public static final d:LG/D0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    .line 1
    new-instance v0, LG/D0;

    .line 2
    .line 3
    invoke-direct {v0}, Ljava/lang/Object;-><init>()V

    .line 4
    .line 5
    .line 6
    sput-object v0, LG/D0;->d:LG/D0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final d(Lv1/h;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->f0(Lv1/g;Lv1/h;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final g(Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)Ljava/lang/Object;
    .locals 0

    .line 1
    invoke-interface {p2, p1, p0}, Lkotlin/jvm/functions/Function2;->invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final j(Lv1/h;)Lv1/g;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->R(Lv1/g;Lv1/h;)Lv1/g;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final o(Lv1/i;)Lv1/i;
    .locals 0

    .line 1
    invoke-static {p0, p1}, LY/d;->g0(Lv1/g;Lv1/i;)Lv1/i;

    .line 2
    .line 3
    .line 4
    move-result-object p1

    .line 5
    return-object p1
.end method

.method public final v(Lkotlin/jvm/functions/Function1;Lx1/c;)Ljava/lang/Object;
    .locals 3

    .line 1
    sget-object v0, LM1/D;->a:LT1/d;

    .line 2
    .line 3
    sget-object v0, LR1/n;->a:LN1/d;

    .line 4
    .line 5
    new-instance v1, LG/C0;

    .line 6
    .line 7
    const/4 v2, 0x0

    .line 8
    invoke-direct {v1, p1, v2}, LG/C0;-><init>(Lkotlin/jvm/functions/Function1;Lv1/d;)V

    .line 9
    .line 10
    .line 11
    invoke-static {v0, v1, p2}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 12
    .line 13
    .line 14
    move-result-object p1

    .line 15
    return-object p1
.end method
