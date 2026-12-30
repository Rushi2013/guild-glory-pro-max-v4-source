.class public final Lp/l;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:LD1/q;

.field public i:Lm/j;

.field public j:I

.field public final synthetic k:F

.field public final synthetic l:Lp/m;

.field public final synthetic m:Lp/p0;


# direct methods
.method public constructor <init>(FLp/m;Lp/p0;Lv1/d;)V
    .locals 0

    .line 1
    iput p1, p0, Lp/l;->k:F

    .line 2
    .line 3
    iput-object p2, p0, Lp/l;->l:Lp/m;

    .line 4
    .line 5
    iput-object p3, p0, Lp/l;->m:Lp/p0;

    .line 6
    .line 7
    const/4 p1, 0x2

    .line 8
    invoke-direct {p0, p1, p4}, Lx1/i;-><init>(ILv1/d;)V

    .line 9
    .line 10
    .line 11
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 3

    .line 1
    new-instance p1, Lp/l;

    .line 2
    .line 3
    iget-object v0, p0, Lp/l;->m:Lp/p0;

    .line 4
    .line 5
    iget v1, p0, Lp/l;->k:F

    .line 6
    .line 7
    iget-object v2, p0, Lp/l;->l:Lp/m;

    .line 8
    .line 9
    invoke-direct {p1, v1, v2, v0, p2}, Lp/l;-><init>(FLp/m;Lp/p0;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 24

    .line 1
    move-object/from16 v6, p0

    .line 2
    .line 3
    sget-object v7, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v0, v6, Lp/l;->j:I

    .line 6
    .line 7
    const/4 v1, 0x1

    .line 8
    if-eqz v0, :cond_1

    .line 9
    .line 10
    if-ne v0, v1, :cond_0

    .line 11
    .line 12
    iget-object v0, v6, Lp/l;->i:Lm/j;

    .line 13
    .line 14
    iget-object v1, v6, Lp/l;->h:LD1/q;

    .line 15
    .line 16
    :try_start_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V
    :try_end_0
    .catch Ljava/util/concurrent/CancellationException; {:try_start_0 .. :try_end_0} :catch_2

    .line 17
    .line 18
    .line 19
    goto/16 :goto_3

    .line 20
    .line 21
    :cond_0
    new-instance v0, Ljava/lang/IllegalStateException;

    .line 22
    .line 23
    const-string v1, "call to \'resume\' before \'invoke\' with coroutine"

    .line 24
    .line 25
    invoke-direct {v0, v1}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 26
    .line 27
    .line 28
    throw v0

    .line 29
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 30
    .line 31
    .line 32
    iget v0, v6, Lp/l;->k:F

    .line 33
    .line 34
    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    .line 35
    .line 36
    .line 37
    move-result v2

    .line 38
    const/high16 v3, 0x3f800000    # 1.0f

    .line 39
    .line 40
    cmpl-float v2, v2, v3

    .line 41
    .line 42
    if-lez v2, :cond_4

    .line 43
    .line 44
    new-instance v14, LD1/q;

    .line 45
    .line 46
    invoke-direct {v14}, Ljava/lang/Object;-><init>()V

    .line 47
    .line 48
    .line 49
    iput v0, v14, LD1/q;->d:F

    .line 50
    .line 51
    new-instance v9, LD1/q;

    .line 52
    .line 53
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 54
    .line 55
    .line 56
    new-instance v5, Lm/j;

    .line 57
    .line 58
    sget-object v2, Lm/n0;->a:Ly/s;

    .line 59
    .line 60
    const/4 v3, 0x0

    .line 61
    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    .line 62
    .line 63
    .line 64
    move-result-object v17

    .line 65
    new-instance v3, Lm/k;

    .line 66
    .line 67
    invoke-direct {v3, v0}, Lm/k;-><init>(F)V

    .line 68
    .line 69
    .line 70
    const-wide/high16 v21, -0x8000000000000000L

    .line 71
    .line 72
    const/16 v23, 0x0

    .line 73
    .line 74
    const-wide/high16 v19, -0x8000000000000000L

    .line 75
    .line 76
    move-object v15, v5

    .line 77
    move-object/from16 v16, v2

    .line 78
    .line 79
    move-object/from16 v18, v3

    .line 80
    .line 81
    invoke-direct/range {v15 .. v23}, Lm/j;-><init>(Ly/s;Ljava/lang/Object;Lm/o;JJZ)V

    .line 82
    .line 83
    .line 84
    :try_start_1
    iget-object v12, v6, Lp/l;->l:Lp/m;

    .line 85
    .line 86
    iget-object v0, v12, Lp/m;->a:Lm/u;

    .line 87
    .line 88
    new-instance v4, Lm/a;

    .line 89
    .line 90
    iget-object v10, v6, Lp/l;->m:Lp/p0;

    .line 91
    .line 92
    const/4 v13, 0x2

    .line 93
    move-object v8, v4

    .line 94
    move-object v11, v14

    .line 95
    invoke-direct/range {v8 .. v13}, Lm/a;-><init>(Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;Ljava/lang/Object;I)V

    .line 96
    .line 97
    .line 98
    iput-object v14, v6, Lp/l;->h:LD1/q;

    .line 99
    .line 100
    iput-object v5, v6, Lp/l;->i:Lm/j;

    .line 101
    .line 102
    iput v1, v6, Lp/l;->j:I

    .line 103
    .line 104
    iget-object v1, v5, Lm/j;->e:LG/j0;

    .line 105
    .line 106
    invoke-virtual {v1}, LG/j0;->getValue()Ljava/lang/Object;

    .line 107
    .line 108
    .line 109
    move-result-object v1

    .line 110
    iget-object v3, v5, Lm/j;->f:Lm/o;

    .line 111
    .line 112
    new-instance v8, Lm/t;

    .line 113
    .line 114
    invoke-direct {v8, v0, v2, v1, v3}, Lm/t;-><init>(Lm/u;Ly/s;Ljava/lang/Object;Lm/o;)V
    :try_end_1
    .catch Ljava/util/concurrent/CancellationException; {:try_start_1 .. :try_end_1} :catch_1

    .line 115
    .line 116
    .line 117
    const-wide/high16 v2, -0x8000000000000000L

    .line 118
    .line 119
    move-object v0, v5

    .line 120
    move-object v1, v8

    .line 121
    move-object v8, v5

    .line 122
    move-object/from16 v5, p0

    .line 123
    .line 124
    :try_start_2
    invoke-static/range {v0 .. v5}, Lm/e;->b(Lm/j;Lm/f;JLkotlin/jvm/functions/Function1;Lv1/d;)Ljava/lang/Object;

    .line 125
    .line 126
    .line 127
    move-result-object v0

    .line 128
    if-ne v0, v7, :cond_2

    .line 129
    .line 130
    goto :goto_0

    .line 131
    :cond_2
    sget-object v0, Lr1/m;->a:Lr1/m;
    :try_end_2
    .catch Ljava/util/concurrent/CancellationException; {:try_start_2 .. :try_end_2} :catch_0

    .line 132
    .line 133
    :goto_0
    if-ne v0, v7, :cond_3

    .line 134
    .line 135
    return-object v7

    .line 136
    :cond_3
    move-object v1, v14

    .line 137
    goto :goto_3

    .line 138
    :catch_0
    :goto_1
    move-object v0, v8

    .line 139
    move-object v1, v14

    .line 140
    goto :goto_2

    .line 141
    :catch_1
    move-object v8, v5

    .line 142
    goto :goto_1

    .line 143
    :catch_2
    :goto_2
    iget-object v2, v0, Lm/j;->d:Ly/s;

    .line 144
    .line 145
    iget-object v2, v2, Ly/s;->f:Ljava/lang/Object;

    .line 146
    .line 147
    check-cast v2, Lkotlin/jvm/functions/Function1;

    .line 148
    .line 149
    iget-object v0, v0, Lm/j;->f:Lm/o;

    .line 150
    .line 151
    invoke-interface {v2, v0}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 152
    .line 153
    .line 154
    move-result-object v0

    .line 155
    check-cast v0, Ljava/lang/Number;

    .line 156
    .line 157
    invoke-virtual {v0}, Ljava/lang/Number;->floatValue()F

    .line 158
    .line 159
    .line 160
    move-result v0

    .line 161
    iput v0, v1, LD1/q;->d:F

    .line 162
    .line 163
    :goto_3
    iget v0, v1, LD1/q;->d:F

    .line 164
    .line 165
    :cond_4
    new-instance v1, Ljava/lang/Float;

    .line 166
    .line 167
    invoke-direct {v1, v0}, Ljava/lang/Float;-><init>(F)V

    .line 168
    .line 169
    .line 170
    return-object v1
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
    invoke-virtual {p0, p1, p2}, Lp/l;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lp/l;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lp/l;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
