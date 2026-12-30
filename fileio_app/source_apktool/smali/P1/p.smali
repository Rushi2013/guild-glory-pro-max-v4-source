.class public final LP1/p;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:LP1/D;

.field public final synthetic j:LP1/e;

.field public final synthetic k:LP1/G;

.field public final synthetic l:Ljava/lang/Float;


# direct methods
.method public constructor <init>(LP1/D;LP1/e;LP1/G;Ljava/lang/Float;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, LP1/p;->i:LP1/D;

    .line 2
    .line 3
    iput-object p2, p0, LP1/p;->j:LP1/e;

    .line 4
    .line 5
    iput-object p3, p0, LP1/p;->k:LP1/G;

    .line 6
    .line 7
    iput-object p4, p0, LP1/p;->l:Ljava/lang/Float;

    .line 8
    .line 9
    const/4 p1, 0x2

    .line 10
    invoke-direct {p0, p1, p5}, Lx1/i;-><init>(ILv1/d;)V

    .line 11
    .line 12
    .line 13
    return-void
.end method


# virtual methods
.method public final b(Ljava/lang/Object;Lv1/d;)Lv1/d;
    .locals 6

    .line 1
    new-instance p1, LP1/p;

    .line 2
    .line 3
    iget-object v3, p0, LP1/p;->k:LP1/G;

    .line 4
    .line 5
    iget-object v4, p0, LP1/p;->l:Ljava/lang/Float;

    .line 6
    .line 7
    iget-object v1, p0, LP1/p;->i:LP1/D;

    .line 8
    .line 9
    iget-object v2, p0, LP1/p;->j:LP1/e;

    .line 10
    .line 11
    move-object v0, p1

    .line 12
    move-object v5, p2

    .line 13
    invoke-direct/range {v0 .. v5}, LP1/p;-><init>(LP1/D;LP1/e;LP1/G;Ljava/lang/Float;Lv1/d;)V

    .line 14
    .line 15
    .line 16
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 21

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    sget-object v1, Lw1/a;->d:Lw1/a;

    .line 4
    .line 5
    iget v2, v0, LP1/p;->h:I

    .line 6
    .line 7
    sget-object v3, Lr1/m;->a:Lr1/m;

    .line 8
    .line 9
    iget-object v4, v0, LP1/p;->j:LP1/e;

    .line 10
    .line 11
    iget-object v5, v0, LP1/p;->k:LP1/G;

    .line 12
    .line 13
    const/4 v6, 0x2

    .line 14
    const/4 v7, 0x1

    .line 15
    const/4 v8, 0x4

    .line 16
    const/4 v9, 0x3

    .line 17
    if-eqz v2, :cond_3

    .line 18
    .line 19
    if-eq v2, v7, :cond_2

    .line 20
    .line 21
    if-eq v2, v6, :cond_1

    .line 22
    .line 23
    if-eq v2, v9, :cond_2

    .line 24
    .line 25
    if-ne v2, v8, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    new-instance v1, Ljava/lang/IllegalStateException;

    .line 29
    .line 30
    const-string v2, "call to \'resume\' before \'invoke\' with coroutine"

    .line 31
    .line 32
    invoke-direct {v1, v2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 33
    .line 34
    .line 35
    throw v1

    .line 36
    :cond_1
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 37
    .line 38
    .line 39
    goto :goto_1

    .line 40
    :cond_2
    :goto_0
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 41
    .line 42
    .line 43
    goto/16 :goto_4

    .line 44
    .line 45
    :cond_3
    invoke-static/range {p1 .. p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 46
    .line 47
    .line 48
    sget-object v2, LP1/z;->a:LP1/A;

    .line 49
    .line 50
    iget-object v10, v0, LP1/p;->i:LP1/D;

    .line 51
    .line 52
    if-ne v10, v2, :cond_4

    .line 53
    .line 54
    iput v7, v0, LP1/p;->h:I

    .line 55
    .line 56
    invoke-interface {v4, v5, v0}, LP1/e;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 57
    .line 58
    .line 59
    move-result-object v2

    .line 60
    if-ne v2, v1, :cond_9

    .line 61
    .line 62
    return-object v1

    .line 63
    :cond_4
    sget-object v2, LP1/z;->b:LP1/A;

    .line 64
    .line 65
    const/4 v11, 0x0

    .line 66
    if-ne v10, v2, :cond_6

    .line 67
    .line 68
    invoke-virtual {v5}, LQ1/b;->f()LQ1/y;

    .line 69
    .line 70
    .line 71
    move-result-object v2

    .line 72
    new-instance v7, LP1/n;

    .line 73
    .line 74
    invoke-direct {v7, v6, v11}, Lx1/i;-><init>(ILv1/d;)V

    .line 75
    .line 76
    .line 77
    iput v6, v0, LP1/p;->h:I

    .line 78
    .line 79
    invoke-static {v2, v7, v0}, LP1/w;->e(LP1/e;Lkotlin/jvm/functions/Function2;Lx1/c;)Ljava/lang/Object;

    .line 80
    .line 81
    .line 82
    move-result-object v2

    .line 83
    if-ne v2, v1, :cond_5

    .line 84
    .line 85
    return-object v1

    .line 86
    :cond_5
    :goto_1
    iput v9, v0, LP1/p;->h:I

    .line 87
    .line 88
    invoke-interface {v4, v5, v0}, LP1/e;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 89
    .line 90
    .line 91
    move-result-object v2

    .line 92
    if-ne v2, v1, :cond_9

    .line 93
    .line 94
    return-object v1

    .line 95
    :cond_6
    invoke-virtual {v5}, LQ1/b;->f()LQ1/y;

    .line 96
    .line 97
    .line 98
    move-result-object v14

    .line 99
    new-instance v13, LP1/B;

    .line 100
    .line 101
    invoke-direct {v13, v10, v11}, LP1/B;-><init>(LP1/D;Lv1/d;)V

    .line 102
    .line 103
    .line 104
    sget v2, LP1/k;->a:I

    .line 105
    .line 106
    new-instance v2, LQ1/n;

    .line 107
    .line 108
    sget-object v9, Lv1/j;->d:Lv1/j;

    .line 109
    .line 110
    const/16 v16, -0x2

    .line 111
    .line 112
    const/16 v17, 0x1

    .line 113
    .line 114
    move-object v12, v2

    .line 115
    move-object v15, v9

    .line 116
    invoke-direct/range {v12 .. v17}, LQ1/n;-><init>(Lkotlin/jvm/functions/Function3;LP1/e;Lv1/i;II)V

    .line 117
    .line 118
    .line 119
    new-instance v10, LP1/C;

    .line 120
    .line 121
    invoke-direct {v10, v6, v11}, Lx1/i;-><init>(ILv1/d;)V

    .line 122
    .line 123
    .line 124
    new-instance v6, Ly/s;

    .line 125
    .line 126
    const/4 v12, 0x6

    .line 127
    invoke-direct {v6, v2, v12, v10}, Ly/s;-><init>(Ljava/lang/Object;ILjava/lang/Object;)V

    .line 128
    .line 129
    .line 130
    invoke-static {v6}, LP1/w;->c(LP1/e;)LP1/e;

    .line 131
    .line 132
    .line 133
    move-result-object v2

    .line 134
    invoke-static {v2}, LP1/w;->c(LP1/e;)LP1/e;

    .line 135
    .line 136
    .line 137
    move-result-object v17

    .line 138
    new-instance v2, LP1/o;

    .line 139
    .line 140
    iget-object v6, v0, LP1/p;->l:Ljava/lang/Float;

    .line 141
    .line 142
    invoke-direct {v2, v4, v5, v6, v11}, LP1/o;-><init>(LP1/e;LP1/G;Ljava/lang/Float;Lv1/d;)V

    .line 143
    .line 144
    .line 145
    iput v8, v0, LP1/p;->h:I

    .line 146
    .line 147
    new-instance v4, LP1/j;

    .line 148
    .line 149
    invoke-direct {v4, v2, v11}, LP1/j;-><init>(LP1/o;Lv1/d;)V

    .line 150
    .line 151
    .line 152
    new-instance v2, LQ1/n;

    .line 153
    .line 154
    const/16 v19, -0x2

    .line 155
    .line 156
    const/16 v20, 0x1

    .line 157
    .line 158
    move-object v15, v2

    .line 159
    move-object/from16 v16, v4

    .line 160
    .line 161
    move-object/from16 v18, v9

    .line 162
    .line 163
    invoke-direct/range {v15 .. v20}, LQ1/n;-><init>(Lkotlin/jvm/functions/Function3;LP1/e;Lv1/i;II)V

    .line 164
    .line 165
    .line 166
    const/4 v4, 0x0

    .line 167
    invoke-interface {v2, v9, v4, v7}, LQ1/p;->h(Lv1/i;II)LP1/e;

    .line 168
    .line 169
    .line 170
    move-result-object v2

    .line 171
    sget-object v4, LQ1/r;->d:LQ1/r;

    .line 172
    .line 173
    invoke-interface {v2, v4, v0}, LP1/e;->i(LP1/f;Lv1/d;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-result-object v2

    .line 177
    if-ne v2, v1, :cond_7

    .line 178
    .line 179
    goto :goto_2

    .line 180
    :cond_7
    move-object v2, v3

    .line 181
    :goto_2
    if-ne v2, v1, :cond_8

    .line 182
    .line 183
    goto :goto_3

    .line 184
    :cond_8
    move-object v2, v3

    .line 185
    :goto_3
    if-ne v2, v1, :cond_9

    .line 186
    .line 187
    return-object v1

    .line 188
    :cond_9
    :goto_4
    return-object v3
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
    invoke-virtual {p0, p1, p2}, LP1/p;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, LP1/p;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, LP1/p;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
