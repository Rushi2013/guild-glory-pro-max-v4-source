.class public final Lw/f0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:Ljava/lang/Object;

.field public i:I

.field public final synthetic j:LG/c0;

.field public final synthetic k:J

.field public final synthetic l:Lq/i;


# direct methods
.method public constructor <init>(LG/c0;JLq/i;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lw/f0;->j:LG/c0;

    .line 2
    .line 3
    iput-wide p2, p0, Lw/f0;->k:J

    .line 4
    .line 5
    iput-object p4, p0, Lw/f0;->l:Lq/i;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 6

    .line 1
    new-instance p1, Lw/f0;

    .line 2
    .line 3
    iget-wide v2, p0, Lw/f0;->k:J

    .line 4
    .line 5
    iget-object v4, p0, Lw/f0;->l:Lq/i;

    .line 6
    .line 7
    iget-object v1, p0, Lw/f0;->j:LG/c0;

    .line 8
    .line 9
    move-object v0, p1

    .line 10
    move-object v5, p2

    .line 11
    invoke-direct/range {v0 .. v5}, Lw/f0;-><init>(LG/c0;JLq/i;Lv1/d;)V

    .line 12
    .line 13
    .line 14
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 8

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lw/f0;->i:I

    .line 4
    .line 5
    iget-object v2, p0, Lw/f0;->l:Lq/i;

    .line 6
    .line 7
    const/4 v3, 0x2

    .line 8
    const/4 v4, 0x1

    .line 9
    iget-object v5, p0, Lw/f0;->j:LG/c0;

    .line 10
    .line 11
    if-eqz v1, :cond_2

    .line 12
    .line 13
    if-eq v1, v4, :cond_1

    .line 14
    .line 15
    if-ne v1, v3, :cond_0

    .line 16
    .line 17
    iget-object v0, p0, Lw/f0;->h:Ljava/lang/Object;

    .line 18
    .line 19
    check-cast v0, Lq/k;

    .line 20
    .line 21
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 22
    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 26
    .line 27
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 28
    .line 29
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 30
    .line 31
    .line 32
    throw p1

    .line 33
    :cond_1
    iget-object v1, p0, Lw/f0;->h:Ljava/lang/Object;

    .line 34
    .line 35
    check-cast v1, LG/c0;

    .line 36
    .line 37
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 38
    .line 39
    .line 40
    goto :goto_0

    .line 41
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 42
    .line 43
    .line 44
    invoke-interface {v5}, LG/S0;->getValue()Ljava/lang/Object;

    .line 45
    .line 46
    .line 47
    move-result-object p1

    .line 48
    check-cast p1, Lq/k;

    .line 49
    .line 50
    if-eqz p1, :cond_4

    .line 51
    .line 52
    new-instance v1, Lq/j;

    .line 53
    .line 54
    invoke-direct {v1, p1}, Lq/j;-><init>(Lq/k;)V

    .line 55
    .line 56
    .line 57
    if-eqz v2, :cond_3

    .line 58
    .line 59
    iput-object v5, p0, Lw/f0;->h:Ljava/lang/Object;

    .line 60
    .line 61
    iput v4, p0, Lw/f0;->i:I

    .line 62
    .line 63
    invoke-virtual {v2, v1, p0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 64
    .line 65
    .line 66
    move-result-object p1

    .line 67
    if-ne p1, v0, :cond_3

    .line 68
    .line 69
    return-object v0

    .line 70
    :cond_3
    move-object v1, v5

    .line 71
    :goto_0
    const/4 p1, 0x0

    .line 72
    invoke-interface {v1, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 73
    .line 74
    .line 75
    :cond_4
    new-instance p1, Lq/k;

    .line 76
    .line 77
    iget-wide v6, p0, Lw/f0;->k:J

    .line 78
    .line 79
    invoke-direct {p1, v6, v7}, Lq/k;-><init>(J)V

    .line 80
    .line 81
    .line 82
    if-eqz v2, :cond_6

    .line 83
    .line 84
    iput-object p1, p0, Lw/f0;->h:Ljava/lang/Object;

    .line 85
    .line 86
    iput v3, p0, Lw/f0;->i:I

    .line 87
    .line 88
    invoke-virtual {v2, p1, p0}, Lq/i;->a(Lq/h;Lx1/c;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v1

    .line 92
    if-ne v1, v0, :cond_5

    .line 93
    .line 94
    return-object v0

    .line 95
    :cond_5
    move-object v0, p1

    .line 96
    :goto_1
    move-object p1, v0

    .line 97
    :cond_6
    invoke-interface {v5, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 98
    .line 99
    .line 100
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 101
    .line 102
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
    invoke-virtual {p0, p1, p2}, Lw/f0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lw/f0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lw/f0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
