.class public final Lo1/P;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:LG/c0;

.field public i:I

.field public final synthetic j:Landroid/content/Context;

.field public final synthetic k:LG/c0;


# direct methods
.method public constructor <init>(Landroid/content/Context;LG/c0;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/P;->j:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/P;->k:LG/c0;

    .line 4
    .line 5
    const/4 p1, 0x2

    .line 6
    invoke-direct {p0, p1, p3}, Lx1/i;-><init>(ILv1/d;)V

    .line 7
    .line 8
    .line 9
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 2

    .line 1
    new-instance p1, Lo1/P;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/P;->j:Landroid/content/Context;

    .line 4
    .line 5
    iget-object v1, p0, Lo1/P;->k:LG/c0;

    .line 6
    .line 7
    invoke-direct {p1, v0, v1, p2}, Lo1/P;-><init>(Landroid/content/Context;LG/c0;Lv1/d;)V

    .line 8
    .line 9
    .line 10
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 6

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lo1/P;->i:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    if-eqz v1, :cond_1

    .line 7
    .line 8
    if-ne v1, v2, :cond_0

    .line 9
    .line 10
    iget-object v0, p0, Lo1/P;->h:LG/c0;

    .line 11
    .line 12
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, Lp1/w;->a:Lp1/w;

    .line 28
    .line 29
    iget-object v1, p0, Lo1/P;->k:LG/c0;

    .line 30
    .line 31
    invoke-interface {v1, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 32
    .line 33
    .line 34
    sget-object p1, Lp1/m;->a:Ljava/util/concurrent/ExecutorService;

    .line 35
    .line 36
    iget-object p1, p0, Lo1/P;->j:Landroid/content/Context;

    .line 37
    .line 38
    invoke-static {p1}, LD1/i;->b(Ljava/lang/Object;)V

    .line 39
    .line 40
    .line 41
    invoke-virtual {p1}, Landroid/content/Context;->getApplicationContext()Landroid/content/Context;

    .line 42
    .line 43
    .line 44
    move-result-object v3

    .line 45
    new-instance v4, Lj1/f;

    .line 46
    .line 47
    const/4 v5, 0x2

    .line 48
    invoke-direct {v4, v3, v5}, Lj1/f;-><init>(Landroid/content/Context;I)V

    .line 49
    .line 50
    .line 51
    sget-object v3, Lp1/m;->a:Ljava/util/concurrent/ExecutorService;

    .line 52
    .line 53
    invoke-interface {v3, v4}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    .line 54
    .line 55
    .line 56
    sget-object v3, LM1/D;->b:LT1/c;

    .line 57
    .line 58
    new-instance v4, Lo1/O;

    .line 59
    .line 60
    const/4 v5, 0x0

    .line 61
    invoke-direct {v4, p1, v5}, Lo1/O;-><init>(Landroid/content/Context;Lv1/d;)V

    .line 62
    .line 63
    .line 64
    iput-object v1, p0, Lo1/P;->h:LG/c0;

    .line 65
    .line 66
    iput v2, p0, Lo1/P;->i:I

    .line 67
    .line 68
    invoke-static {v3, v4, p0}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 69
    .line 70
    .line 71
    move-result-object p1

    .line 72
    if-ne p1, v0, :cond_2

    .line 73
    .line 74
    return-object v0

    .line 75
    :cond_2
    move-object v0, v1

    .line 76
    :goto_0
    check-cast p1, Lp1/A;

    .line 77
    .line 78
    invoke-interface {v0, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 79
    .line 80
    .line 81
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 82
    .line 83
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
    invoke-virtual {p0, p1, p2}, Lo1/P;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo1/P;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lo1/P;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
