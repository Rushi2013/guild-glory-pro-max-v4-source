.class public final Lo1/I;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic d:Lq1/i;

.field public final synthetic e:Ls/u;


# direct methods
.method public constructor <init>(Lq1/i;Ls/u;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lo1/I;->d:Lq1/i;

    .line 5
    .line 6
    iput-object p2, p0, Lo1/I;->e:Ls/u;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 27

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x0

    .line 4
    move-object/from16 v9, p1

    .line 5
    .line 6
    check-cast v9, LG/p;

    .line 7
    .line 8
    move-object/from16 v2, p2

    .line 9
    .line 10
    check-cast v2, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v2}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v2

    .line 16
    and-int/lit8 v2, v2, 0x3

    .line 17
    .line 18
    const/4 v3, 0x2

    .line 19
    if-ne v2, v3, :cond_1

    .line 20
    .line 21
    invoke-virtual {v9}, LG/p;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v2

    .line 25
    if-nez v2, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v9}, LG/p;->P()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_2

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v2, v0, Lo1/I;->d:Lq1/i;

    .line 34
    .line 35
    iget-object v3, v2, Lq1/i;->p:Ljava/util/List;

    .line 36
    .line 37
    invoke-interface {v3}, Ljava/util/List;->isEmpty()Z

    .line 38
    .line 39
    .line 40
    move-result v3

    .line 41
    if-eqz v3, :cond_5

    .line 42
    .line 43
    const v2, -0x406b16d6

    .line 44
    .line 45
    .line 46
    invoke-virtual {v9, v2}, LG/p;->U(I)V

    .line 47
    .line 48
    .line 49
    const/16 v2, 0x12

    .line 50
    .line 51
    int-to-float v2, v2

    .line 52
    sget-object v3, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    .line 53
    .line 54
    invoke-static {v3, v2}, Landroidx/compose/foundation/layout/b;->i(LS/q;F)LS/q;

    .line 55
    .line 56
    .line 57
    move-result-object v2

    .line 58
    sget-object v3, LS/b;->d:LS/i;

    .line 59
    .line 60
    invoke-static {v3, v1}, Lr/n;->e(LS/i;Z)Lo0/E;

    .line 61
    .line 62
    .line 63
    move-result-object v3

    .line 64
    iget v4, v9, LG/p;->P:I

    .line 65
    .line 66
    invoke-virtual {v9}, LG/p;->m()LG/n0;

    .line 67
    .line 68
    .line 69
    move-result-object v5

    .line 70
    invoke-static {v9, v2}, LS/a;->d(LG/p;LS/q;)LS/q;

    .line 71
    .line 72
    .line 73
    move-result-object v2

    .line 74
    sget-object v6, Lq0/j;->c:Lq0/i;

    .line 75
    .line 76
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 77
    .line 78
    .line 79
    sget-object v6, Lq0/i;->b:Lq0/n;

    .line 80
    .line 81
    invoke-virtual {v9}, LG/p;->Y()V

    .line 82
    .line 83
    .line 84
    iget-boolean v7, v9, LG/p;->O:Z

    .line 85
    .line 86
    if-eqz v7, :cond_2

    .line 87
    .line 88
    invoke-virtual {v9, v6}, LG/p;->l(Lq0/n;)V

    .line 89
    .line 90
    .line 91
    goto :goto_1

    .line 92
    :cond_2
    invoke-virtual {v9}, LG/p;->h0()V

    .line 93
    .line 94
    .line 95
    :goto_1
    sget-object v6, Lq0/i;->e:Lq0/h;

    .line 96
    .line 97
    invoke-static {v9, v3, v6}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 98
    .line 99
    .line 100
    sget-object v3, Lq0/i;->d:Lq0/h;

    .line 101
    .line 102
    invoke-static {v9, v5, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 103
    .line 104
    .line 105
    sget-object v3, Lq0/i;->f:Lq0/h;

    .line 106
    .line 107
    iget-boolean v5, v9, LG/p;->O:Z

    .line 108
    .line 109
    if-nez v5, :cond_3

    .line 110
    .line 111
    invoke-virtual {v9}, LG/p;->K()Ljava/lang/Object;

    .line 112
    .line 113
    .line 114
    move-result-object v5

    .line 115
    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    .line 116
    .line 117
    .line 118
    move-result-object v6

    .line 119
    invoke-static {v5, v6}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 120
    .line 121
    .line 122
    move-result v5

    .line 123
    if-nez v5, :cond_4

    .line 124
    .line 125
    :cond_3
    invoke-static {v4, v9, v4, v3}, LA/m;->k(ILG/p;ILq0/h;)V

    .line 126
    .line 127
    .line 128
    :cond_4
    sget-object v3, Lq0/i;->c:Lq0/h;

    .line 129
    .line 130
    invoke-static {v9, v2, v3}, LG/d;->Q(LG/p;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V

    .line 131
    .line 132
    .line 133
    sget-wide v4, Lq1/h;->e:J

    .line 134
    .line 135
    const/16 v2, 0xd

    .line 136
    .line 137
    invoke-static {v2}, LF1/a;->O(I)J

    .line 138
    .line 139
    .line 140
    move-result-wide v6

    .line 141
    sget-object v23, LE0/l;->g:LE0/l;

    .line 142
    .line 143
    const/16 v25, 0x0

    .line 144
    .line 145
    const v26, 0x1ffd2

    .line 146
    .line 147
    .line 148
    const-string v2, "No accounts yet. Tap Generate."

    .line 149
    .line 150
    const/4 v3, 0x0

    .line 151
    const/4 v8, 0x0

    .line 152
    const/4 v10, 0x0

    .line 153
    const-wide/16 v11, 0x0

    .line 154
    .line 155
    const/4 v13, 0x0

    .line 156
    const/4 v14, 0x0

    .line 157
    const-wide/16 v15, 0x0

    .line 158
    .line 159
    const/16 v17, 0x0

    .line 160
    .line 161
    const/16 v18, 0x0

    .line 162
    .line 163
    const/16 v19, 0x0

    .line 164
    .line 165
    const/16 v20, 0x0

    .line 166
    .line 167
    const/16 v21, 0x0

    .line 168
    .line 169
    const/16 v22, 0x0

    .line 170
    .line 171
    const v24, 0x30d86

    .line 172
    .line 173
    .line 174
    move-object/from16 p1, v9

    .line 175
    .line 176
    move-object/from16 v9, v23

    .line 177
    .line 178
    move-object/from16 v23, p1

    .line 179
    .line 180
    invoke-static/range {v2 .. v26}, LD/C0;->b(Ljava/lang/String;LS/q;JJLE0/j;LE0/l;LE0/r;JLK0/h;LK0/g;JIZIILkotlin/jvm/functions/Function1;Lz0/G;LG/p;III)V

    .line 181
    .line 182
    .line 183
    const/4 v2, 0x1

    .line 184
    move-object/from16 v13, p1

    .line 185
    .line 186
    invoke-virtual {v13, v2}, LG/p;->p(Z)V

    .line 187
    .line 188
    .line 189
    invoke-virtual {v13, v1}, LG/p;->p(Z)V

    .line 190
    .line 191
    .line 192
    goto :goto_2

    .line 193
    :cond_5
    move-object v13, v9

    .line 194
    const v3, -0x4065ca39

    .line 195
    .line 196
    .line 197
    invoke-virtual {v13, v3}, LG/p;->U(I)V

    .line 198
    .line 199
    .line 200
    const/16 v3, 0xe

    .line 201
    .line 202
    int-to-float v3, v3

    .line 203
    new-instance v4, Lr/H;

    .line 204
    .line 205
    invoke-direct {v4, v3, v3, v3, v3}, Lr/H;-><init>(FFFF)V

    .line 206
    .line 207
    .line 208
    sget-object v3, Lr/j;->a:Lr/b;

    .line 209
    .line 210
    const/16 v3, 0x8

    .line 211
    .line 212
    int-to-float v3, v3

    .line 213
    new-instance v6, Lr/g;

    .line 214
    .line 215
    invoke-direct {v6, v3}, Lr/g;-><init>(F)V

    .line 216
    .line 217
    .line 218
    const v3, -0x5cea5e00

    .line 219
    .line 220
    .line 221
    invoke-virtual {v13, v3}, LG/p;->U(I)V

    .line 222
    .line 223
    .line 224
    invoke-virtual {v13, v2}, LG/p;->h(Ljava/lang/Object;)Z

    .line 225
    .line 226
    .line 227
    move-result v3

    .line 228
    invoke-virtual {v13}, LG/p;->K()Ljava/lang/Object;

    .line 229
    .line 230
    .line 231
    move-result-object v5

    .line 232
    if-nez v3, :cond_6

    .line 233
    .line 234
    sget-object v3, LG/l;->a:LG/W;

    .line 235
    .line 236
    if-ne v5, v3, :cond_7

    .line 237
    .line 238
    :cond_6
    new-instance v5, Lo1/G;

    .line 239
    .line 240
    invoke-direct {v5, v1, v2}, Lo1/G;-><init>(ILjava/lang/Object;)V

    .line 241
    .line 242
    .line 243
    invoke-virtual {v13, v5}, LG/p;->e0(Ljava/lang/Object;)V

    .line 244
    .line 245
    .line 246
    :cond_7
    move-object v10, v5

    .line 247
    check-cast v10, Lkotlin/jvm/functions/Function1;

    .line 248
    .line 249
    invoke-virtual {v13, v1}, LG/p;->p(Z)V

    .line 250
    .line 251
    .line 252
    const/4 v7, 0x0

    .line 253
    const/16 v12, 0x6186

    .line 254
    .line 255
    sget-object v2, Landroidx/compose/foundation/layout/b;->b:Landroidx/compose/foundation/layout/FillElement;

    .line 256
    .line 257
    iget-object v3, v0, Lo1/I;->e:Ls/u;

    .line 258
    .line 259
    const/4 v5, 0x0

    .line 260
    const/4 v8, 0x0

    .line 261
    const/4 v9, 0x0

    .line 262
    move-object v11, v13

    .line 263
    invoke-static/range {v2 .. v12}, LY/h;->a(LS/q;Ls/u;Lr/H;ZLr/h;LS/c;Lp/m;ZLkotlin/jvm/functions/Function1;LG/p;I)V

    .line 264
    .line 265
    .line 266
    invoke-virtual {v13, v1}, LG/p;->p(Z)V

    .line 267
    .line 268
    .line 269
    :goto_2
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 270
    .line 271
    return-object v1
.end method
