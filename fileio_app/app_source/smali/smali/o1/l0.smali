.class public final Lo1/l0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:J

.field public final synthetic e:Ljava/lang/String;


# direct methods
.method public constructor <init>(Ljava/lang/String;J)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-wide p2, p0, Lo1/l0;->d:J

    .line 5
    .line 6
    iput-object p1, p0, Lo1/l0;->e:Ljava/lang/String;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 28

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    move-object/from16 v8, p1

    .line 4
    .line 5
    check-cast v8, LG/p;

    .line 6
    .line 7
    move-object/from16 v1, p2

    .line 8
    .line 9
    check-cast v1, Ljava/lang/Number;

    .line 10
    .line 11
    invoke-virtual {v1}, Ljava/lang/Number;->intValue()I

    .line 12
    .line 13
    .line 14
    move-result v1

    .line 15
    and-int/lit8 v1, v1, 0x3

    .line 16
    .line 17
    const/4 v2, 0x2

    .line 18
    if-ne v1, v2, :cond_1

    .line 19
    .line 20
    invoke-virtual {v8}, LG/p;->B()Z

    .line 21
    .line 22
    .line 23
    move-result v1

    .line 24
    if-nez v1, :cond_0

    .line 25
    .line 26
    goto :goto_0

    .line 27
    :cond_0
    invoke-virtual {v8}, LG/p;->P()V

    .line 28
    .line 29
    .line 30
    goto/16 :goto_2

    .line 31
    .line 32
    :cond_1
    :goto_0
    sget-object v1, LS/n;->a:LS/n;

    .line 33
    .line 34
    const/16 v2, 0xc

    .line 35
    .line 36
    int-to-float v2, v2

    .line 37
    const/16 v3, 0x8

    .line 38
    .line 39
    int-to-float v3, v3

    .line 40
    invoke-static {v1, v2, v3}, Landroidx/compose/foundation/layout/b;->j(LS/q;FF)LS/q;

    .line 41
    .line 42
    .line 43
    move-result-object v2

    .line 44
    sget-object v3, LS/b;->n:LS/h;

    .line 45
    .line 46
    sget-object v4, Lr/j;->a:Lr/b;

    .line 47
    .line 48
    const/16 v5, 0x30

    .line 49
    .line 50
    invoke-static {v4, v3, v8, v5}, Lr/L;->a(Lr/f;LS/h;LG/p;I)Lr/M;

    .line 51
    .line 52
    .line 53
    move-result-object v3

    .line 54
    iget v4, v8, LG/p;->P:I

    .line 55
    .line 56
    invoke-virtual {v8}, LG/p;->m()LG/n0;

    .line 57
    .line 58
    .line 59
    move-result-object v5

    .line 60
    invoke-static {v8, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 61
    .line 62
    .line 63
    move-result-object v2

    .line 64
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 65
    .line 66
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 67
    .line 68
    .line 69
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 70
    .line 71
    invoke-virtual {v8}, LG/p;->Y()V

    .line 72
    .line 73
    .line 74
    iget-boolean v7, v8, LG/p;->O:Z

    .line 75
    .line 76
    if-eqz v7, :cond_2

    .line 77
    .line 78
    invoke-virtual {v8, v6}, LG/p;->l(Lq0/n;)V

    .line 79
    .line 80
    .line 81
    goto :goto_1

    .line 82
    :cond_2
    invoke-virtual {v8}, LG/p;->h0()V

    .line 83
    .line 84
    .line 85
    :goto_1
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 86
    .line 87
    invoke-static {v8, v3, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 88
    .line 89
    .line 90
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 91
    .line 92
    invoke-static {v8, v5, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 93
    .line 94
    .line 95
    sget-object v3, Lq0/i;->f:Lq0/h;

    .line 96
    .line 97
    iget-boolean v5, v8, LG/p;->O:Z

    .line 98
    .line 99
    if-nez v5, :cond_3

    .line 100
    .line 101
    invoke-virtual {v8}, LG/p;->K()Ljava/lang/Object;

    .line 102
    .line 103
    .line 104
    move-result-object v5

    .line 105
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 106
    .line 107
    .line 108
    move-result-object v6

    .line 109
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 110
    .line 111
    .line 112
    move-result v5

    .line 113
    if-nez v5, :cond_4

    .line 114
    .line 115
    :cond_3
    invoke-static {v4, v8, v4, v3}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 116
    .line 117
    .line 118
    :cond_4
    sget-object v3, Lq0/i;->c:Lq0/h;

    .line 119
    .line 120
    invoke-static {v8, v2, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 121
    .line 122
    .line 123
    invoke-static {}, La/a;->B()Lf0/e;

    .line 124
    .line 125
    .line 126
    move-result-object v2

    .line 127
    const/16 v3, 0x10

    .line 128
    .line 129
    int-to-float v3, v3

    .line 130
    invoke-static {v1, v3}, Landroidx/compose/foundation/layout/b;->o(LS/q;F)LS/q;

    .line 131
    .line 132
    .line 133
    move-result-object v3

    .line 134
    const/16 v7, 0x1b0

    .line 135
    .line 136
    const/4 v4, 0x0

    .line 137
    iget-wide v14, v0, Lo1/l0;->d:J

    .line 138
    .line 139
    move-object v1, v2

    .line 140
    move-object v2, v4

    .line 141
    move-wide v4, v14

    .line 142
    move-object v6, v8

    .line 143
    invoke-static/range {v1 .. v7}, LD/P;->a(Lf0/e;Ljava/lang/String;LS/q;JLG/p;I)V

    .line 144
    .line 145
    .line 146
    const/4 v1, 0x5

    .line 147
    int-to-float v1, v1

    .line 148
    invoke-static {v1}, Landroidx/compose/foundation/layout/b;->t(F)LS/q;

    .line 149
    .line 150
    .line 151
    move-result-object v1

    .line 152
    invoke-static {v8, v1}, Lr/c;->a(LG/p;LS/q;)V

    .line 153
    .line 154
    .line 155
    const-wide/high16 v1, 0x4025000000000000L    # 10.5

    .line 156
    .line 157
    invoke-static {v1, v2}, LF1/a;->N(D)J

    .line 158
    .line 159
    .line 160
    move-result-wide v5

    .line 161
    sget-object v22, LE0/l;->i:LE0/l;

    .line 162
    .line 163
    const-wide v1, 0x3fe999999999999aL    # 0.8

    .line 164
    .line 165
    .line 166
    .line 167
    .line 168
    invoke-static {v1, v2}, LF1/a;->N(D)J

    .line 169
    .line 170
    .line 171
    move-result-wide v10

    .line 172
    iget-object v1, v0, Lo1/l0;->e:Ljava/lang/String;

    .line 173
    .line 174
    const/16 v24, 0x0

    .line 175
    .line 176
    const v25, 0x1ff52

    .line 177
    .line 178
    .line 179
    const/4 v2, 0x0

    .line 180
    const/4 v7, 0x0

    .line 181
    const/4 v9, 0x0

    .line 182
    const/4 v12, 0x0

    .line 183
    const/4 v13, 0x0

    .line 184
    const-wide/16 v3, 0x0

    .line 185
    .line 186
    move-wide/from16 v26, v14

    .line 187
    .line 188
    move-wide v14, v3

    .line 189
    const/16 v16, 0x0

    .line 190
    .line 191
    const/16 v17, 0x0

    .line 192
    .line 193
    const/16 v18, 0x0

    .line 194
    .line 195
    const/16 v19, 0x0

    .line 196
    .line 197
    const/16 v20, 0x0

    .line 198
    .line 199
    const/16 v21, 0x0

    .line 200
    .line 201
    const v23, 0xc30c00

    .line 202
    .line 203
    .line 204
    move-wide/from16 v3, v26

    .line 205
    .line 206
    move-object/from16 p1, v8

    .line 207
    .line 208
    move-object/from16 v8, v22

    .line 209
    .line 210
    move-object/from16 v22, p1

    .line 211
    .line 212
    invoke-static/range {v1 .. v25}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 213
    .line 214
    .line 215
    const/4 v1, 0x1

    .line 216
    move-object/from16 v2, p1

    .line 217
    .line 218
    invoke-virtual {v2, v1}, LG/p;->p(Z)V

    .line 219
    .line 220
    .line 221
    :goto_2
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 222
    .line 223
    return-object v1
.end method
