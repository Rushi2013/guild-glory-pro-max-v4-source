.class public final Lz/g;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lz/h;


# direct methods
.method public synthetic constructor <init>(Lz/h;I)V
    .locals 0

    .line 1
    iput p2, p0, Lz/g;->e:I

    iput-object p1, p0, Lz/g;->f:Lz/h;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 30

    .line 1
    move-object/from16 v0, p0

    .line 2
    .line 3
    iget v1, v0, Lz/g;->e:I

    .line 4
    .line 5
    packed-switch v1, :pswitch_data_0

    .line 6
    .line 7
    .line 8
    move-object/from16 v1, p1

    .line 9
    .line 10
    check-cast v1, Ljava/lang/Boolean;

    .line 11
    .line 12
    invoke-virtual {v1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 13
    .line 14
    .line 15
    move-result v1

    .line 16
    iget-object v2, v0, Lz/g;->f:Lz/h;

    .line 17
    .line 18
    iget-object v3, v2, Lz/h;->F:Lz/f;

    .line 19
    .line 20
    if-nez v3, :cond_0

    .line 21
    .line 22
    sget-object v1, Ljava/lang/Boolean;->FALSE:Ljava/lang/Boolean;

    .line 23
    .line 24
    goto :goto_1

    .line 25
    :cond_0
    iget-object v4, v2, Lz/h;->B:Lkotlin/jvm/functions/Function1;

    .line 26
    .line 27
    if-eqz v4, :cond_1

    .line 28
    .line 29
    invoke-interface {v4, v3}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 30
    .line 31
    .line 32
    :cond_1
    iget-object v3, v2, Lz/h;->F:Lz/f;

    .line 33
    .line 34
    if-nez v3, :cond_2

    .line 35
    .line 36
    goto :goto_0

    .line 37
    :cond_2
    iput-boolean v1, v3, Lz/f;->c:Z

    .line 38
    .line 39
    :goto_0
    invoke-static {v2}, Lq0/f;->o(Lq0/m0;)V

    .line 40
    .line 41
    .line 42
    invoke-static {v2}, Lq0/f;->n(Lq0/w;)V

    .line 43
    .line 44
    .line 45
    invoke-static {v2}, Lq0/f;->m(Lq0/o;)V

    .line 46
    .line 47
    .line 48
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 49
    .line 50
    :goto_1
    return-object v1

    .line 51
    :pswitch_0
    move-object/from16 v3, p1

    .line 52
    .line 53
    check-cast v3, Lz0/f;

    .line 54
    .line 55
    iget-object v1, v0, Lz/g;->f:Lz/h;

    .line 56
    .line 57
    iget-object v2, v1, Lz/h;->F:Lz/f;

    .line 58
    .line 59
    if-eqz v2, :cond_4

    .line 60
    .line 61
    iget-object v4, v2, Lz/f;->b:Lz0/f;

    .line 62
    .line 63
    invoke-static {v3, v4}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 64
    .line 65
    .line 66
    move-result v4

    .line 67
    if-eqz v4, :cond_3

    .line 68
    .line 69
    goto :goto_2

    .line 70
    :cond_3
    iput-object v3, v2, Lz/f;->b:Lz0/f;

    .line 71
    .line 72
    iget-object v2, v2, Lz/f;->d:Lz/d;

    .line 73
    .line 74
    const/4 v4, 0x0

    .line 75
    if-eqz v2, :cond_5

    .line 76
    .line 77
    iget-object v5, v1, Lz/h;->r:Lz0/G;

    .line 78
    .line 79
    iget-object v6, v1, Lz/h;->s:LE0/e;

    .line 80
    .line 81
    iget v7, v1, Lz/h;->u:I

    .line 82
    .line 83
    iget-boolean v8, v1, Lz/h;->v:Z

    .line 84
    .line 85
    iget v9, v1, Lz/h;->w:I

    .line 86
    .line 87
    iget v10, v1, Lz/h;->x:I

    .line 88
    .line 89
    iget-object v11, v1, Lz/h;->y:Ljava/util/List;

    .line 90
    .line 91
    iput-object v3, v2, Lz/d;->a:Lz0/f;

    .line 92
    .line 93
    iput-object v5, v2, Lz/d;->b:Lz0/G;

    .line 94
    .line 95
    iput-object v6, v2, Lz/d;->c:LE0/e;

    .line 96
    .line 97
    iput v7, v2, Lz/d;->d:I

    .line 98
    .line 99
    iput-boolean v8, v2, Lz/d;->e:Z

    .line 100
    .line 101
    iput v9, v2, Lz/d;->f:I

    .line 102
    .line 103
    iput v10, v2, Lz/d;->g:I

    .line 104
    .line 105
    iput-object v11, v2, Lz/d;->h:Ljava/util/List;

    .line 106
    .line 107
    iput-object v4, v2, Lz/d;->l:LA0/t;

    .line 108
    .line 109
    iput-object v4, v2, Lz/d;->n:Lz0/D;

    .line 110
    .line 111
    const/4 v3, -0x1

    .line 112
    iput v3, v2, Lz/d;->p:I

    .line 113
    .line 114
    iput v3, v2, Lz/d;->o:I

    .line 115
    .line 116
    sget-object v4, Lr1/m;->a:Lr1/m;

    .line 117
    .line 118
    goto :goto_2

    .line 119
    :cond_4
    new-instance v11, Lz/f;

    .line 120
    .line 121
    iget-object v2, v1, Lz/h;->q:Lz0/f;

    .line 122
    .line 123
    invoke-direct {v11, v2, v3}, Lz/f;-><init>(Lz0/f;Lz0/f;)V

    .line 124
    .line 125
    .line 126
    new-instance v12, Lz/d;

    .line 127
    .line 128
    iget-object v4, v1, Lz/h;->r:Lz0/G;

    .line 129
    .line 130
    iget-object v5, v1, Lz/h;->s:LE0/e;

    .line 131
    .line 132
    iget v6, v1, Lz/h;->u:I

    .line 133
    .line 134
    iget-boolean v7, v1, Lz/h;->v:Z

    .line 135
    .line 136
    iget v8, v1, Lz/h;->w:I

    .line 137
    .line 138
    iget v9, v1, Lz/h;->x:I

    .line 139
    .line 140
    iget-object v10, v1, Lz/h;->y:Ljava/util/List;

    .line 141
    .line 142
    move-object v2, v12

    .line 143
    invoke-direct/range {v2 .. v10}, Lz/d;-><init>(Lz0/f;Lz0/G;LE0/e;IZIILjava/util/List;)V

    .line 144
    .line 145
    .line 146
    invoke-virtual {v1}, Lz/h;->w0()Lz/d;

    .line 147
    .line 148
    .line 149
    move-result-object v2

    .line 150
    iget-object v2, v2, Lz/d;->k:LL0/b;

    .line 151
    .line 152
    invoke-virtual {v12, v2}, Lz/d;->c(LL0/b;)V

    .line 153
    .line 154
    .line 155
    iput-object v12, v11, Lz/f;->d:Lz/d;

    .line 156
    .line 157
    iput-object v11, v1, Lz/h;->F:Lz/f;

    .line 158
    .line 159
    :cond_5
    :goto_2
    invoke-static {v1}, Lq0/f;->o(Lq0/m0;)V

    .line 160
    .line 161
    .line 162
    invoke-static {v1}, Lq0/f;->n(Lq0/w;)V

    .line 163
    .line 164
    .line 165
    invoke-static {v1}, Lq0/f;->m(Lq0/o;)V

    .line 166
    .line 167
    .line 168
    sget-object v1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 169
    .line 170
    return-object v1

    .line 171
    :pswitch_1
    move-object/from16 v1, p1

    .line 172
    .line 173
    check-cast v1, Ljava/util/List;

    .line 174
    .line 175
    iget-object v2, v0, Lz/g;->f:Lz/h;

    .line 176
    .line 177
    invoke-virtual {v2}, Lz/h;->w0()Lz/d;

    .line 178
    .line 179
    .line 180
    move-result-object v3

    .line 181
    iget-object v3, v3, Lz/d;->n:Lz0/D;

    .line 182
    .line 183
    if-eqz v3, :cond_7

    .line 184
    .line 185
    new-instance v14, Lz0/C;

    .line 186
    .line 187
    iget-object v4, v3, Lz0/D;->a:Lz0/C;

    .line 188
    .line 189
    iget-object v5, v4, Lz0/C;->a:Lz0/f;

    .line 190
    .line 191
    iget-object v15, v2, Lz/h;->r:Lz0/G;

    .line 192
    .line 193
    iget-object v2, v2, Lz/h;->A:LA/Z;

    .line 194
    .line 195
    if-eqz v2, :cond_6

    .line 196
    .line 197
    invoke-virtual {v2}, LA/Z;->u()J

    .line 198
    .line 199
    .line 200
    move-result-wide v6

    .line 201
    :goto_3
    move-wide/from16 v16, v6

    .line 202
    .line 203
    goto :goto_4

    .line 204
    :cond_6
    sget-wide v6, LZ/t;->g:J

    .line 205
    .line 206
    goto :goto_3

    .line 207
    :goto_4
    const-wide/16 v27, 0x0

    .line 208
    .line 209
    const v29, 0xfffffe

    .line 210
    .line 211
    .line 212
    const-wide/16 v18, 0x0

    .line 213
    .line 214
    const/16 v20, 0x0

    .line 215
    .line 216
    const/16 v21, 0x0

    .line 217
    .line 218
    const/16 v22, 0x0

    .line 219
    .line 220
    const-wide/16 v23, 0x0

    .line 221
    .line 222
    const/16 v25, 0x0

    .line 223
    .line 224
    const/16 v26, 0x0

    .line 225
    .line 226
    invoke-static/range {v15 .. v29}, Lz0/G;->e(Lz0/G;JJLE0/l;LE0/j;LE0/r;JLK0/h;IJI)Lz0/G;

    .line 227
    .line 228
    .line 229
    move-result-object v6

    .line 230
    iget-object v13, v4, Lz0/C;->i:LE0/e;

    .line 231
    .line 232
    iget-wide v11, v4, Lz0/C;->j:J

    .line 233
    .line 234
    iget-object v7, v4, Lz0/C;->c:Ljava/util/List;

    .line 235
    .line 236
    iget v8, v4, Lz0/C;->d:I

    .line 237
    .line 238
    iget-boolean v9, v4, Lz0/C;->e:Z

    .line 239
    .line 240
    iget v10, v4, Lz0/C;->f:I

    .line 241
    .line 242
    iget-object v2, v4, Lz0/C;->g:LL0/b;

    .line 243
    .line 244
    iget-object v15, v4, Lz0/C;->h:LL0/k;

    .line 245
    .line 246
    move-object v4, v14

    .line 247
    move-wide/from16 v16, v11

    .line 248
    .line 249
    move-object v11, v2

    .line 250
    move-object v12, v15

    .line 251
    move-object v2, v14

    .line 252
    move-wide/from16 v14, v16

    .line 253
    .line 254
    invoke-direct/range {v4 .. v15}, Lz0/C;-><init>(Lz0/f;Lz0/G;Ljava/util/List;IZILL0/b;LL0/k;LE0/e;J)V

    .line 255
    .line 256
    .line 257
    new-instance v4, Lz0/D;

    .line 258
    .line 259
    iget-object v5, v3, Lz0/D;->b:Lz0/m;

    .line 260
    .line 261
    iget-wide v6, v3, Lz0/D;->c:J

    .line 262
    .line 263
    invoke-direct {v4, v2, v5, v6, v7}, Lz0/D;-><init>(Lz0/C;Lz0/m;J)V

    .line 264
    .line 265
    .line 266
    invoke-interface {v1, v4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 267
    .line 268
    .line 269
    goto :goto_5

    .line 270
    :cond_7
    const/4 v4, 0x0

    .line 271
    :goto_5
    if-eqz v4, :cond_8

    .line 272
    .line 273
    const/4 v1, 0x1

    .line 274
    goto :goto_6

    .line 275
    :cond_8
    const/4 v1, 0x0

    .line 276
    :goto_6
    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 277
    .line 278
    .line 279
    move-result-object v1

    .line 280
    return-object v1

    .line 281
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
