.class public final Lp/J0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic h:Lp/Q;


# direct methods
.method public constructor <init>(Lp/Q;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/J0;->h:Lp/Q;

    .line 2
    .line 3
    const/4 p1, 0x2

    .line 4
    invoke-direct {p0, p1, p2}, Lx1/i;-><init>(ILv1/d;)V

    .line 5
    .line 6
    .line 7
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 1

    .line 1
    new-instance p1, Lp/J0;

    .line 2
    .line 3
    iget-object v0, p0, Lp/J0;->h:Lp/Q;

    .line 4
    .line 5
    invoke-direct {p1, v0, p2}, Lp/J0;-><init>(Lp/Q;Lv1/d;)V

    .line 6
    .line 7
    .line 8
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    .line 1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 2
    .line 3
    .line 4
    iget-object p1, p0, Lp/J0;->h:Lp/Q;

    .line 5
    .line 6
    const/4 v0, 0x1

    .line 7
    iput-boolean v0, p1, Lp/Q;->f:Z

    .line 8
    .line 9
    const/4 v0, 0x0

    .line 10
    iget-object p1, p1, Lp/Q;->g:LU1/d;

    .line 11
    .line 12
    invoke-virtual {p1, v0}, LU1/d;->d(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 16
    .line 17
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, LM1/w;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/J0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/J0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/J0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    return-object p2
.end method
