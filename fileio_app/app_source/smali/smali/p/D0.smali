.class public final Lp/D0;
.super Lx1/h;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public f:I

.field public synthetic g:Ljava/lang/Object;

.field public final synthetic h:LM1/w;

.field public final synthetic i:Lx1/i;

.field public final synthetic j:LD1/j;

.field public final synthetic k:Lp/Q;


# direct methods
.method public constructor <init>(LM1/w;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/D0;->h:LM1/w;

    .line 2
    .line 3
    check-cast p2, Lx1/i;

    .line 4
    .line 5
    iput-object p2, p0, Lp/D0;->i:Lx1/i;

    .line 6
    .line 7
    check-cast p3, LD1/j;

    .line 8
    .line 9
    iput-object p3, p0, Lp/D0;->j:LD1/j;

    .line 10
    .line 11
    iput-object p4, p0, Lp/D0;->k:Lp/Q;

    .line 12
    .line 13
    invoke-direct {p0, p5}, Lx1/h;-><init>(Lv1/d;)V

    .line 14
    .line 15
    .line 16
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 7

    .line 1
    new-instance v6, Lp/D0;

    .line 2
    .line 3
    iget-object v3, p0, Lp/D0;->j:LD1/j;

    .line 4
    .line 5
    iget-object v4, p0, Lp/D0;->k:Lp/Q;

    .line 6
    .line 7
    iget-object v2, p0, Lp/D0;->i:Lx1/i;

    .line 8
    .line 9
    iget-object v1, p0, Lp/D0;->h:LM1/w;

    .line 10
    .line 11
    move-object v0, v6

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, Lp/D0;-><init>(LM1/w;Lkotlin/jvm/functions/Function3;Lkotlin/jvm/functions/Function1;Lp/Q;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    iput-object p1, v6, Lp/D0;->g:Ljava/lang/Object;

    .line 17
    .line 18
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lp/D0;->f:I

    .line 4
    .line 5
    iget-object v2, p0, Lp/D0;->k:Lp/Q;

    .line 6
    .line 7
    const/4 v3, 0x0

    .line 8
    iget-object v4, p0, Lp/D0;->h:LM1/w;

    .line 9
    .line 10
    const/4 v5, 0x3

    .line 11
    const/4 v6, 0x0

    .line 12
    const/4 v7, 0x2

    .line 13
    const/4 v8, 0x1

    .line 14
    if-eqz v1, :cond_2

    .line 15
    .line 16
    if-eq v1, v8, :cond_1

    .line 17
    .line 18
    if-ne v1, v7, :cond_0

    .line 19
    .line 20
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 21
    .line 22
    .line 23
    goto :goto_1

    .line 24
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 25
    .line 26
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 27
    .line 28
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 29
    .line 30
    .line 31
    throw p1

    .line 32
    :cond_1
    iget-object v1, p0, Lp/D0;->g:Ljava/lang/Object;

    .line 33
    .line 34
    check-cast v1, Lk0/A;

    .line 35
    .line 36
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_0

    .line 40
    :cond_2
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    iget-object p1, p0, Lp/D0;->g:Ljava/lang/Object;

    .line 44
    .line 45
    move-object v1, p1

    .line 46
    check-cast v1, Lk0/A;

    .line 47
    .line 48
    new-instance p1, Lp/z0;

    .line 49
    .line 50
    invoke-direct {p1, v2, v6}, Lp/z0;-><init>(Lp/Q;Lv1/d;)V

    .line 51
    .line 52
    .line 53
    invoke-static {v4, v6, v3, p1, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 54
    .line 55
    .line 56
    iput-object v1, p0, Lp/D0;->g:Ljava/lang/Object;

    .line 57
    .line 58
    iput v8, p0, Lp/D0;->f:I

    .line 59
    .line 60
    invoke-static {v1, p0, v5}, Lp/U0;->c(Lk0/A;Lx1/h;I)Ljava/lang/Object;

    .line 61
    .line 62
    .line 63
    move-result-object p1

    .line 64
    if-ne p1, v0, :cond_3

    .line 65
    .line 66
    return-object v0

    .line 67
    :cond_3
    :goto_0
    check-cast p1, Lk0/s;

    .line 68
    .line 69
    invoke-virtual {p1}, Lk0/s;->a()V

    .line 70
    .line 71
    .line 72
    sget-object v8, Lp/U0;->a:Lp/v0;

    .line 73
    .line 74
    iget-object v9, p0, Lp/D0;->i:Lx1/i;

    .line 75
    .line 76
    if-eq v9, v8, :cond_4

    .line 77
    .line 78
    new-instance v8, Lp/A0;

    .line 79
    .line 80
    invoke-direct {v8, v9, v2, p1, v6}, Lp/A0;-><init>(Lkotlin/jvm/functions/Function3;Lp/Q;Lk0/s;Lv1/d;)V

    .line 81
    .line 82
    .line 83
    invoke-static {v4, v6, v3, v8, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 84
    .line 85
    .line 86
    :cond_4
    iput-object v6, p0, Lp/D0;->g:Ljava/lang/Object;

    .line 87
    .line 88
    iput v7, p0, Lp/D0;->f:I

    .line 89
    .line 90
    sget-object p1, Lk0/j;->e:Lk0/j;

    .line 91
    .line 92
    invoke-static {v1, p1, p0}, Lp/U0;->e(Lk0/A;Lk0/j;Lx1/a;)Ljava/lang/Object;

    .line 93
    .line 94
    .line 95
    move-result-object p1

    .line 96
    if-ne p1, v0, :cond_5

    .line 97
    .line 98
    return-object v0

    .line 99
    :cond_5
    :goto_1
    check-cast p1, Lk0/s;

    .line 100
    .line 101
    if-nez p1, :cond_6

    .line 102
    .line 103
    new-instance p1, Lp/B0;

    .line 104
    .line 105
    invoke-direct {p1, v2, v6}, Lp/B0;-><init>(Lp/Q;Lv1/d;)V

    .line 106
    .line 107
    .line 108
    invoke-static {v4, v6, v3, p1, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 109
    .line 110
    .line 111
    goto :goto_2

    .line 112
    :cond_6
    invoke-virtual {p1}, Lk0/s;->a()V

    .line 113
    .line 114
    .line 115
    new-instance v0, Lp/C0;

    .line 116
    .line 117
    invoke-direct {v0, v2, v6}, Lp/C0;-><init>(Lp/Q;Lv1/d;)V

    .line 118
    .line 119
    .line 120
    invoke-static {v4, v6, v3, v0, v5}, LM1/x;->p(LM1/w;Lv1/a;ILkotlin/jvm/functions/Function2;I)LM1/k0;

    .line 121
    .line 122
    .line 123
    iget-object v0, p0, Lp/D0;->j:LD1/j;

    .line 124
    .line 125
    new-instance v1, LY/c;

    .line 126
    .line 127
    iget-wide v2, p1, Lk0/s;->c:J

    .line 128
    .line 129
    invoke-direct {v1, v2, v3}, LY/c;-><init>(J)V

    .line 130
    .line 131
    .line 132
    invoke-interface {v0, v1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 133
    .line 134
    .line 135
    :goto_2
    sget-object p1, Lr1/m;->a:Lr1/m;

    .line 136
    .line 137
    return-object p1
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lk0/A;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/D0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/D0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/D0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
