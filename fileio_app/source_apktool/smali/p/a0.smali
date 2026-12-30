.class public final Lp/a0;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public synthetic i:Ljava/lang/Object;

.field public final synthetic j:Lp/u0;

.field public final synthetic k:J

.field public final synthetic l:LD1/q;


# direct methods
.method public constructor <init>(Lp/u0;JLD1/q;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lp/a0;->j:Lp/u0;

    .line 2
    .line 3
    iput-wide p2, p0, Lp/a0;->k:J

    .line 4
    .line 5
    iput-object p4, p0, Lp/a0;->l:LD1/q;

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
    .locals 7

    .line 1
    new-instance v6, Lp/a0;

    .line 2
    .line 3
    iget-wide v2, p0, Lp/a0;->k:J

    .line 4
    .line 5
    iget-object v4, p0, Lp/a0;->l:LD1/q;

    .line 6
    .line 7
    iget-object v1, p0, Lp/a0;->j:Lp/u0;

    .line 8
    .line 9
    move-object v0, v6

    .line 10
    move-object v5, p2

    .line 11
    invoke-direct/range {v0 .. v5}, Lp/a0;-><init>(Lp/u0;JLD1/q;Lv1/d;)V

    .line 12
    .line 13
    .line 14
    iput-object p1, v6, Lp/a0;->i:Ljava/lang/Object;

    .line 15
    .line 16
    return-object v6
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 15

    .line 1
    move-object v6, p0

    .line 2
    sget-object v7, Lw1/a;->d:Lw1/a;

    .line 3
    .line 4
    iget v0, v6, Lp/a0;->h:I

    .line 5
    .line 6
    sget-object v8, Lr1/m;->a:Lr1/m;

    .line 7
    .line 8
    const/4 v1, 0x1

    .line 9
    if-eqz v0, :cond_1

    .line 10
    .line 11
    if-ne v0, v1, :cond_0

    .line 12
    .line 13
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 14
    .line 15
    .line 16
    goto/16 :goto_2

    .line 17
    .line 18
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 19
    .line 20
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 21
    .line 22
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 23
    .line 24
    .line 25
    throw v0

    .line 26
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 27
    .line 28
    .line 29
    iget-object v0, v6, Lp/a0;->i:Ljava/lang/Object;

    .line 30
    .line 31
    check-cast v0, Lp/r0;

    .line 32
    .line 33
    iget-object v2, v6, Lp/a0;->j:Lp/u0;

    .line 34
    .line 35
    iget-wide v3, v6, Lp/a0;->k:J

    .line 36
    .line 37
    invoke-virtual {v2, v3, v4}, Lp/u0;->f(J)F

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    new-instance v4, LD/W;

    .line 42
    .line 43
    iget-object v5, v6, Lp/a0;->l:LD1/q;

    .line 44
    .line 45
    const/4 v9, 0x3

    .line 46
    invoke-direct {v4, v5, v2, v0, v9}, LD/W;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 47
    .line 48
    .line 49
    iput v1, v6, Lp/a0;->h:I

    .line 50
    .line 51
    const/4 v0, 0x0

    .line 52
    const/4 v1, 0x0

    .line 53
    const/4 v2, 0x7

    .line 54
    invoke-static {v0, v1, v2}, Lm/e;->k(FLjava/lang/Object;I)Lm/Q;

    .line 55
    .line 56
    .line 57
    move-result-object v10

    .line 58
    sget-object v1, Lm/n0;->a:Ly/s;

    .line 59
    .line 60
    new-instance v2, Ljava/lang/Float;

    .line 61
    .line 62
    invoke-direct {v2, v0}, Ljava/lang/Float;-><init>(F)V

    .line 63
    .line 64
    .line 65
    new-instance v13, Ljava/lang/Float;

    .line 66
    .line 67
    invoke-direct {v13, v3}, Ljava/lang/Float;-><init>(F)V

    .line 68
    .line 69
    .line 70
    new-instance v3, Ljava/lang/Float;

    .line 71
    .line 72
    invoke-direct {v3, v0}, Ljava/lang/Float;-><init>(F)V

    .line 73
    .line 74
    .line 75
    invoke-virtual {v3}, Ljava/lang/Number;->floatValue()F

    .line 76
    .line 77
    .line 78
    move-result v0

    .line 79
    new-instance v3, Lm/k;

    .line 80
    .line 81
    invoke-direct {v3, v0}, Lm/k;-><init>(F)V

    .line 82
    .line 83
    .line 84
    new-instance v5, Lm/Y;

    .line 85
    .line 86
    move-object v9, v5

    .line 87
    move-object v11, v1

    .line 88
    move-object v12, v2

    .line 89
    move-object v14, v3

    .line 90
    invoke-direct/range {v9 .. v14}, Lm/Y;-><init>(Lm/i;Ly/s;Ljava/lang/Object;Ljava/lang/Object;Lm/o;)V

    .line 91
    .line 92
    .line 93
    new-instance v0, Lm/j;

    .line 94
    .line 95
    const/16 v9, 0x38

    .line 96
    .line 97
    invoke-direct {v0, v1, v2, v3, v9}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;I)V

    .line 98
    .line 99
    .line 100
    new-instance v9, LA/h0;

    .line 101
    .line 102
    invoke-direct {v9, v4}, LA/h0;-><init>(LD/W;)V

    .line 103
    .line 104
    .line 105
    const-wide/high16 v2, -0x8000000000000000L

    .line 106
    .line 107
    move-object v1, v5

    .line 108
    move-object v4, v9

    .line 109
    move-object v5, p0

    .line 110
    invoke-static/range {v0 .. v5}, Lm/e;->b(Lm/j;Lm/f;JLkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 111
    .line 112
    .line 113
    move-result-object v0

    .line 114
    if-ne v0, v7, :cond_2

    .line 115
    .line 116
    goto :goto_0

    .line 117
    :cond_2
    move-object v0, v8

    .line 118
    :goto_0
    if-ne v0, v7, :cond_3

    .line 119
    .line 120
    goto :goto_1

    .line 121
    :cond_3
    move-object v0, v8

    .line 122
    :goto_1
    if-ne v0, v7, :cond_4

    .line 123
    .line 124
    return-object v7

    .line 125
    :cond_4
    :goto_2
    return-object v8
.end method

.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 0

    .line 1
    check-cast p1, Lp/r0;

    .line 2
    .line 3
    check-cast p2, Lv1/d;

    .line 4
    .line 5
    invoke-virtual {p0, p1, p2}, Lp/a0;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/a0;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/a0;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
