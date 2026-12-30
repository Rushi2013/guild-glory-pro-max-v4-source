.class public final Lw/p;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public final synthetic e:Lw/Q;

.field public final synthetic f:Lz0/G;

.field public final synthetic g:I

.field public final synthetic h:I

.field public final synthetic i:Lw/n0;

.field public final synthetic j:LF0/y;

.field public final synthetic k:LA/s;

.field public final synthetic l:LS/q;

.field public final synthetic m:LS/q;

.field public final synthetic n:LS/q;

.field public final synthetic o:LS/q;

.field public final synthetic p:Lu/c;

.field public final synthetic q:LA/b0;

.field public final synthetic r:Z

.field public final synthetic s:Z

.field public final synthetic t:Lkotlin/jvm/functions/Function1;

.field public final synthetic u:LD/N;

.field public final synthetic v:LL0/b;


# direct methods
.method public constructor <init>(Lw/Q;Lz0/G;IILw/n0;LF0/y;LA/s;LS/q;LS/q;LS/q;LS/q;Lu/c;LA/b0;ZZLkotlin/jvm/functions/Function1;LD/N;LL0/b;)V
    .locals 2

    move-object v0, p0

    move-object v1, p1

    .line 1
    iput-object v1, v0, Lw/p;->e:Lw/Q;

    move-object v1, p2

    iput-object v1, v0, Lw/p;->f:Lz0/G;

    move v1, p3

    iput v1, v0, Lw/p;->g:I

    move v1, p4

    iput v1, v0, Lw/p;->h:I

    move-object v1, p5

    iput-object v1, v0, Lw/p;->i:Lw/n0;

    move-object v1, p6

    iput-object v1, v0, Lw/p;->j:LF0/y;

    move-object v1, p7

    iput-object v1, v0, Lw/p;->k:LA/s;

    move-object v1, p8

    iput-object v1, v0, Lw/p;->l:LS/q;

    move-object v1, p9

    iput-object v1, v0, Lw/p;->m:LS/q;

    move-object v1, p10

    iput-object v1, v0, Lw/p;->n:LS/q;

    move-object v1, p11

    iput-object v1, v0, Lw/p;->o:LS/q;

    move-object v1, p12

    iput-object v1, v0, Lw/p;->p:Lu/c;

    move-object v1, p13

    iput-object v1, v0, Lw/p;->q:LA/b0;

    move/from16 v1, p14

    iput-boolean v1, v0, Lw/p;->r:Z

    move/from16 v1, p15

    iput-boolean v1, v0, Lw/p;->s:Z

    move-object/from16 v1, p16

    iput-object v1, v0, Lw/p;->t:Lkotlin/jvm/functions/Function1;

    move-object/from16 v1, p17

    iput-object v1, v0, Lw/p;->u:LD/N;

    move-object/from16 v1, p18

    iput-object v1, v0, Lw/p;->v:LL0/b;

    const/4 v1, 0x2

    invoke-direct {p0, v1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 17

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    const/4 v1, 0x1

    .line 4
    move-object/from16 v2, p1

    .line 5
    .line 6
    check-cast v2, LG/p;

    .line 7
    .line 8
    move-object/from16 v3, p2

    .line 9
    .line 10
    check-cast v3, Ljava/lang/Number;

    .line 11
    .line 12
    invoke-virtual {v3}, Ljava/lang/Number;->intValue()I

    .line 13
    .line 14
    .line 15
    move-result v3

    .line 16
    and-int/lit8 v3, v3, 0x3

    .line 17
    .line 18
    const/4 v4, 0x2

    .line 19
    if-ne v3, v4, :cond_1

    .line 20
    .line 21
    invoke-virtual {v2}, LG/p;->B()Z

    .line 22
    .line 23
    .line 24
    move-result v3

    .line 25
    if-nez v3, :cond_0

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    invoke-virtual {v2}, LG/p;->P()V

    .line 29
    .line 30
    .line 31
    goto/16 :goto_3

    .line 32
    .line 33
    :cond_1
    :goto_0
    iget-object v6, v0, Lw/p;->e:Lw/Q;

    .line 34
    .line 35
    iget-object v3, v6, Lw/Q;->g:LG/j0;

    .line 36
    .line 37
    invoke-virtual {v3}, LG/j0;->getValue()Ljava/lang/Object;

    .line 38
    .line 39
    .line 40
    move-result-object v3

    .line 41
    check-cast v3, LL0/e;

    .line 42
    .line 43
    iget v3, v3, LL0/e;->d:F

    .line 44
    .line 45
    const/high16 v4, 0x7fc00000    # Float.NaN

    .line 46
    .line 47
    invoke-static {v3, v4}, Landroidx/compose/foundation/layout/b;->g(FF)LS/q;

    .line 48
    .line 49
    .line 50
    move-result-object v3

    .line 51
    sget-object v4, Lr0/n;->k:Lr0/n;

    .line 52
    .line 53
    new-instance v5, Lw/H;

    .line 54
    .line 55
    iget v7, v0, Lw/p;->g:I

    .line 56
    .line 57
    iget v8, v0, Lw/p;->h:I

    .line 58
    .line 59
    iget-object v9, v0, Lw/p;->f:Lz0/G;

    .line 60
    .line 61
    invoke-direct {v5, v7, v8, v9}, Lw/H;-><init>(IILz0/G;)V

    .line 62
    .line 63
    .line 64
    invoke-static {v3, v4, v5}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 65
    .line 66
    .line 67
    move-result-object v3

    .line 68
    invoke-virtual {v2, v6}, LG/p;->h(Ljava/lang/Object;)Z

    .line 69
    .line 70
    .line 71
    move-result v5

    .line 72
    invoke-virtual {v2}, LG/p;->K()Ljava/lang/Object;

    .line 73
    .line 74
    .line 75
    move-result-object v7

    .line 76
    if-nez v5, :cond_2

    .line 77
    .line 78
    sget-object v5, LG/l;->a:LG/W;

    .line 79
    .line 80
    if-ne v7, v5, :cond_3

    .line 81
    .line 82
    :cond_2
    new-instance v7, Lw/i;

    .line 83
    .line 84
    invoke-direct {v7, v1, v6}, Lw/i;-><init>(ILjava/lang/Object;)V

    .line 85
    .line 86
    .line 87
    invoke-virtual {v2, v7}, LG/p;->e0(Ljava/lang/Object;)V

    .line 88
    .line 89
    .line 90
    :cond_3
    check-cast v7, Lkotlin/jvm/functions/Function0;

    .line 91
    .line 92
    iget-object v5, v0, Lw/p;->i:Lw/n0;

    .line 93
    .line 94
    iget-object v8, v5, Lw/n0;->e:LG/j0;

    .line 95
    .line 96
    invoke-virtual {v8}, LG/j0;->getValue()Ljava/lang/Object;

    .line 97
    .line 98
    .line 99
    move-result-object v8

    .line 100
    check-cast v8, Lp/N;

    .line 101
    .line 102
    iget-object v10, v0, Lw/p;->j:LF0/y;

    .line 103
    .line 104
    sget v11, Lz0/F;->c:I

    .line 105
    .line 106
    iget-wide v11, v10, LF0/y;->b:J

    .line 107
    .line 108
    const/16 v13, 0x20

    .line 109
    .line 110
    shr-long v14, v11, v13

    .line 111
    .line 112
    long-to-int v14, v14

    .line 113
    move-object/from16 p1, v2

    .line 114
    .line 115
    iget-wide v1, v5, Lw/n0;->d:J

    .line 116
    .line 117
    move-object/from16 v16, v3

    .line 118
    .line 119
    move-object/from16 p2, v4

    .line 120
    .line 121
    shr-long v3, v1, v13

    .line 122
    .line 123
    long-to-int v3, v3

    .line 124
    if-eq v14, v3, :cond_4

    .line 125
    .line 126
    goto :goto_1

    .line 127
    :cond_4
    const-wide v3, 0xffffffffL

    .line 128
    .line 129
    .line 130
    .line 131
    .line 132
    and-long v13, v11, v3

    .line 133
    .line 134
    long-to-int v14, v13

    .line 135
    and-long/2addr v1, v3

    .line 136
    long-to-int v1, v1

    .line 137
    if-eq v14, v1, :cond_5

    .line 138
    .line 139
    goto :goto_1

    .line 140
    :cond_5
    invoke-static {v11, v12}, Lz0/F;->e(J)I

    .line 141
    .line 142
    .line 143
    move-result v14

    .line 144
    :goto_1
    iput-wide v11, v5, Lw/n0;->d:J

    .line 145
    .line 146
    iget-object v1, v10, LF0/y;->a:Lz0/f;

    .line 147
    .line 148
    iget-object v2, v0, Lw/p;->k:LA/s;

    .line 149
    .line 150
    invoke-static {v2, v1}, Lw/N;->l(LA/s;Lz0/f;)LF0/F;

    .line 151
    .line 152
    .line 153
    move-result-object v1

    .line 154
    invoke-virtual {v8}, Ljava/lang/Enum;->ordinal()I

    .line 155
    .line 156
    .line 157
    move-result v2

    .line 158
    if-eqz v2, :cond_7

    .line 159
    .line 160
    const/4 v3, 0x1

    .line 161
    if-ne v2, v3, :cond_6

    .line 162
    .line 163
    new-instance v2, Lw/I;

    .line 164
    .line 165
    invoke-direct {v2, v5, v14, v1, v7}, Lw/I;-><init>(Lw/n0;ILF0/F;Lkotlin/jvm/functions/Function0;)V

    .line 166
    .line 167
    .line 168
    goto :goto_2

    .line 169
    :cond_6
    new-instance v1, LM1/o;

    .line 170
    .line 171
    invoke-direct {v1}, Ljava/lang/RuntimeException;-><init>()V

    .line 172
    .line 173
    .line 174
    throw v1

    .line 175
    :cond_7
    new-instance v2, Lw/r0;

    .line 176
    .line 177
    invoke-direct {v2, v5, v14, v1, v7}, Lw/r0;-><init>(Lw/n0;ILF0/F;Lkotlin/jvm/functions/Function0;)V

    .line 178
    .line 179
    .line 180
    :goto_2
    invoke-static/range {v16 .. v16}, La/a;->q(LS/q;)LS/q;

    .line 181
    .line 182
    .line 183
    move-result-object v1

    .line 184
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 185
    .line 186
    .line 187
    move-result-object v1

    .line 188
    iget-object v2, v0, Lw/p;->l:LS/q;

    .line 189
    .line 190
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 191
    .line 192
    .line 193
    move-result-object v1

    .line 194
    iget-object v2, v0, Lw/p;->m:LS/q;

    .line 195
    .line 196
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 197
    .line 198
    .line 199
    move-result-object v1

    .line 200
    new-instance v2, LA/j0;

    .line 201
    .line 202
    const/4 v3, 0x5

    .line 203
    invoke-direct {v2, v3, v9}, LA/j0;-><init>(ILjava/lang/Object;)V

    .line 204
    .line 205
    .line 206
    move-object/from16 v3, p2

    .line 207
    .line 208
    invoke-static {v1, v3, v2}, LS/a;->b(LS/q;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function3;)LS/q;

    .line 209
    .line 210
    .line 211
    move-result-object v1

    .line 212
    iget-object v2, v0, Lw/p;->n:LS/q;

    .line 213
    .line 214
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 215
    .line 216
    .line 217
    move-result-object v1

    .line 218
    iget-object v2, v0, Lw/p;->o:LS/q;

    .line 219
    .line 220
    invoke-interface {v1, v2}, LS/q;->i(LS/q;)LS/q;

    .line 221
    .line 222
    .line 223
    move-result-object v1

    .line 224
    iget-object v2, v0, Lw/p;->p:Lu/c;

    .line 225
    .line 226
    invoke-static {v1, v2}, Landroidx/compose/foundation/relocation/a;->a(LS/q;Lu/c;)LS/q;

    .line 227
    .line 228
    .line 229
    move-result-object v1

    .line 230
    new-instance v2, Lw/o;

    .line 231
    .line 232
    iget-object v11, v0, Lw/p;->u:LD/N;

    .line 233
    .line 234
    iget-object v5, v0, Lw/p;->q:LA/b0;

    .line 235
    .line 236
    iget-object v12, v0, Lw/p;->v:LL0/b;

    .line 237
    .line 238
    iget v13, v0, Lw/p;->h:I

    .line 239
    .line 240
    iget-boolean v7, v0, Lw/p;->r:Z

    .line 241
    .line 242
    iget-boolean v8, v0, Lw/p;->s:Z

    .line 243
    .line 244
    iget-object v9, v0, Lw/p;->t:Lkotlin/jvm/functions/Function1;

    .line 245
    .line 246
    move-object v4, v2

    .line 247
    invoke-direct/range {v4 .. v13}, Lw/o;-><init>(LA/b0;Lw/Q;ZZLkotlin/jvm/functions/Function1;LF0/y;LD/N;LL0/b;I)V

    .line 248
    .line 249
    .line 250
    const v3, -0x15a57eaf

    .line 251
    .line 252
    .line 253
    move-object/from16 v4, p1

    .line 254
    .line 255
    invoke-static {v3, v2, v4}, LO/t;->b(ILr1/c;LG/p;)LO/o;

    .line 256
    .line 257
    .line 258
    move-result-object v2

    .line 259
    const/16 v3, 0x30

    .line 260
    .line 261
    invoke-static {v1, v2, v4, v3}, LF1/a;->f(LS/q;LO/o;LG/p;I)V

    .line 262
    .line 263
    .line 264
    :goto_3
    sget-object v1, Lr1/m;->a:Lr1/m;

    .line 265
    .line 266
    return-object v1
.end method
