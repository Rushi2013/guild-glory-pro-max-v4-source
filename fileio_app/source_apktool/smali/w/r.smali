.class public final Lw/r;
.super LD1/j;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# instance fields
.field public final synthetic e:I

.field public final synthetic f:Lw/Q;


# direct methods
.method public synthetic constructor <init>(Lw/Q;I)V
    .locals 0

    .line 1
    iput p2, p0, Lw/r;->e:I

    iput-object p1, p0, Lw/r;->f:Lw/Q;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method

.method public constructor <init>(Lw/Q;Lx0/i;)V
    .locals 0

    const/4 p2, 0x3

    iput p2, p0, Lw/r;->e:I

    .line 2
    iput-object p1, p0, Lw/r;->f:Lw/Q;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, LD1/j;-><init>(I)V

    return-void
.end method


# virtual methods
.method public final invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 11

    .line 1
    const/4 v0, 0x4

    .line 2
    const/4 v1, 0x2

    .line 3
    const/4 v2, 0x0

    .line 4
    const/4 v3, 0x0

    .line 5
    const/4 v4, 0x1

    .line 6
    sget-object v5, Lr1/m;->a:Lr1/m;

    .line 7
    .line 8
    iget-object v6, p0, Lw/r;->f:Lw/Q;

    .line 9
    .line 10
    iget v7, p0, Lw/r;->e:I

    .line 11
    .line 12
    packed-switch v7, :pswitch_data_0

    .line 13
    .line 14
    .line 15
    check-cast p1, LF0/y;

    .line 16
    .line 17
    iget-object v0, p1, LF0/y;->a:Lz0/f;

    .line 18
    .line 19
    iget-object v0, v0, Lz0/f;->a:Ljava/lang/String;

    .line 20
    .line 21
    iget-object v1, v6, Lw/Q;->j:Lz0/f;

    .line 22
    .line 23
    if-eqz v1, :cond_0

    .line 24
    .line 25
    iget-object v1, v1, Lz0/f;->a:Ljava/lang/String;

    .line 26
    .line 27
    goto :goto_0

    .line 28
    :cond_0
    move-object v1, v3

    .line 29
    :goto_0
    invoke-static {v0, v1}, LD1/i;->a(Ljava/lang/Object;Ljava/lang/Object;)Z

    .line 30
    .line 31
    .line 32
    move-result v0

    .line 33
    if-nez v0, :cond_1

    .line 34
    .line 35
    sget-object v0, Lw/G;->d:Lw/G;

    .line 36
    .line 37
    iget-object v1, v6, Lw/Q;->k:LG/j0;

    .line 38
    .line 39
    invoke-virtual {v1, v0}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 40
    .line 41
    .line 42
    :cond_1
    sget-wide v0, Lz0/F;->b:J

    .line 43
    .line 44
    invoke-virtual {v6, v0, v1}, Lw/Q;->f(J)V

    .line 45
    .line 46
    .line 47
    invoke-virtual {v6, v0, v1}, Lw/Q;->e(J)V

    .line 48
    .line 49
    .line 50
    iget-object v0, v6, Lw/Q;->s:Lkotlin/jvm/functions/Function1;

    .line 51
    .line 52
    invoke-interface {v0, p1}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 53
    .line 54
    .line 55
    iget-object p1, v6, Lw/Q;->b:LG/s0;

    .line 56
    .line 57
    iget-object v0, p1, LG/s0;->b:LG/u;

    .line 58
    .line 59
    if-eqz v0, :cond_2

    .line 60
    .line 61
    invoke-virtual {v0, p1, v3}, LG/u;->p(LG/s0;Ljava/lang/Object;)I

    .line 62
    .line 63
    .line 64
    :cond_2
    return-object v5

    .line 65
    :pswitch_0
    check-cast p1, LF0/l;

    .line 66
    .line 67
    iget p1, p1, LF0/l;->a:I

    .line 68
    .line 69
    iget-object v6, v6, Lw/Q;->r:LF0/n;

    .line 70
    .line 71
    invoke-virtual {v6}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    .line 72
    .line 73
    .line 74
    const/4 v7, 0x7

    .line 75
    invoke-static {p1, v7}, LF0/l;->a(II)Z

    .line 76
    .line 77
    .line 78
    move-result v8

    .line 79
    const/4 v9, 0x5

    .line 80
    const/4 v10, 0x6

    .line 81
    if-eqz v8, :cond_3

    .line 82
    .line 83
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 84
    .line 85
    .line 86
    move-result-object v0

    .line 87
    iget-object v0, v0, Lw/O;->a:Lkotlin/jvm/functions/Function1;

    .line 88
    .line 89
    goto :goto_2

    .line 90
    :cond_3
    invoke-static {p1, v1}, LF0/l;->a(II)Z

    .line 91
    .line 92
    .line 93
    move-result v8

    .line 94
    if-eqz v8, :cond_4

    .line 95
    .line 96
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 97
    .line 98
    .line 99
    move-result-object v0

    .line 100
    iget-object v0, v0, Lw/O;->b:Lkotlin/jvm/functions/Function1;

    .line 101
    .line 102
    goto :goto_2

    .line 103
    :cond_4
    invoke-static {p1, v10}, LF0/l;->a(II)Z

    .line 104
    .line 105
    .line 106
    move-result v8

    .line 107
    if-eqz v8, :cond_5

    .line 108
    .line 109
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 110
    .line 111
    .line 112
    move-result-object v0

    .line 113
    iget-object v0, v0, Lw/O;->c:Lkotlin/jvm/functions/Function1;

    .line 114
    .line 115
    goto :goto_2

    .line 116
    :cond_5
    invoke-static {p1, v9}, LF0/l;->a(II)Z

    .line 117
    .line 118
    .line 119
    move-result v8

    .line 120
    if-eqz v8, :cond_6

    .line 121
    .line 122
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 123
    .line 124
    .line 125
    move-result-object v0

    .line 126
    iget-object v0, v0, Lw/O;->d:Lkotlin/jvm/functions/Function1;

    .line 127
    .line 128
    goto :goto_2

    .line 129
    :cond_6
    const/4 v8, 0x3

    .line 130
    invoke-static {p1, v8}, LF0/l;->a(II)Z

    .line 131
    .line 132
    .line 133
    move-result v8

    .line 134
    if-eqz v8, :cond_7

    .line 135
    .line 136
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 137
    .line 138
    .line 139
    move-result-object v0

    .line 140
    iget-object v0, v0, Lw/O;->e:Lkotlin/jvm/functions/Function1;

    .line 141
    .line 142
    goto :goto_2

    .line 143
    :cond_7
    invoke-static {p1, v0}, LF0/l;->a(II)Z

    .line 144
    .line 145
    .line 146
    move-result v0

    .line 147
    if-eqz v0, :cond_8

    .line 148
    .line 149
    invoke-virtual {v6}, LF0/n;->m()Lw/O;

    .line 150
    .line 151
    .line 152
    move-result-object v0

    .line 153
    iget-object v0, v0, Lw/O;->f:Lkotlin/jvm/functions/Function1;

    .line 154
    .line 155
    goto :goto_2

    .line 156
    :cond_8
    invoke-static {p1, v4}, LF0/l;->a(II)Z

    .line 157
    .line 158
    .line 159
    move-result v0

    .line 160
    if-eqz v0, :cond_9

    .line 161
    .line 162
    move v0, v4

    .line 163
    goto :goto_1

    .line 164
    :cond_9
    invoke-static {p1, v2}, LF0/l;->a(II)Z

    .line 165
    .line 166
    .line 167
    move-result v0

    .line 168
    :goto_1
    if-eqz v0, :cond_10

    .line 169
    .line 170
    move-object v0, v3

    .line 171
    :goto_2
    if-eqz v0, :cond_a

    .line 172
    .line 173
    invoke-interface {v0, v6}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 174
    .line 175
    .line 176
    move-object v0, v5

    .line 177
    goto :goto_3

    .line 178
    :cond_a
    move-object v0, v3

    .line 179
    :goto_3
    if-nez v0, :cond_f

    .line 180
    .line 181
    invoke-static {p1, v10}, LF0/l;->a(II)Z

    .line 182
    .line 183
    .line 184
    move-result v0

    .line 185
    const-string v2, "focusManager"

    .line 186
    .line 187
    if-eqz v0, :cond_c

    .line 188
    .line 189
    iget-object p1, v6, LF0/n;->c:Ljava/lang/Object;

    .line 190
    .line 191
    check-cast p1, LX/h;

    .line 192
    .line 193
    if-eqz p1, :cond_b

    .line 194
    .line 195
    check-cast p1, Landroidx/compose/ui/focus/b;

    .line 196
    .line 197
    invoke-virtual {p1, v4}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 198
    .line 199
    .line 200
    goto :goto_4

    .line 201
    :cond_b
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 202
    .line 203
    .line 204
    throw v3

    .line 205
    :cond_c
    invoke-static {p1, v9}, LF0/l;->a(II)Z

    .line 206
    .line 207
    .line 208
    move-result v0

    .line 209
    if-eqz v0, :cond_e

    .line 210
    .line 211
    iget-object p1, v6, LF0/n;->c:Ljava/lang/Object;

    .line 212
    .line 213
    check-cast p1, LX/h;

    .line 214
    .line 215
    if-eqz p1, :cond_d

    .line 216
    .line 217
    check-cast p1, Landroidx/compose/ui/focus/b;

    .line 218
    .line 219
    invoke-virtual {p1, v1}, Landroidx/compose/ui/focus/b;->d(I)Z

    .line 220
    .line 221
    .line 222
    goto :goto_4

    .line 223
    :cond_d
    invoke-static {v2}, LD1/i;->h(Ljava/lang/String;)V

    .line 224
    .line 225
    .line 226
    throw v3

    .line 227
    :cond_e
    invoke-static {p1, v7}, LF0/l;->a(II)Z

    .line 228
    .line 229
    .line 230
    move-result p1

    .line 231
    if-eqz p1, :cond_f

    .line 232
    .line 233
    iget-object p1, v6, LF0/n;->b:Ljava/lang/Object;

    .line 234
    .line 235
    check-cast p1, Lr0/S0;

    .line 236
    .line 237
    if-eqz p1, :cond_f

    .line 238
    .line 239
    check-cast p1, Lr0/n0;

    .line 240
    .line 241
    invoke-virtual {p1}, Lr0/n0;->a()V

    .line 242
    .line 243
    .line 244
    :cond_f
    :goto_4
    return-object v5

    .line 245
    :cond_10
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 246
    .line 247
    const-string v0, "invalid ImeAction"

    .line 248
    .line 249
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 250
    .line 251
    .line 252
    throw p1

    .line 253
    :pswitch_1
    check-cast p1, Lz0/f;

    .line 254
    .line 255
    iget-object v7, v6, Lw/Q;->e:LF0/E;

    .line 256
    .line 257
    iget-object v8, v6, Lw/Q;->t:Lw/r;

    .line 258
    .line 259
    if-eqz v7, :cond_11

    .line 260
    .line 261
    new-instance v9, LF0/f;

    .line 262
    .line 263
    invoke-direct {v9}, Ljava/lang/Object;-><init>()V

    .line 264
    .line 265
    .line 266
    new-instance v10, LF0/a;

    .line 267
    .line 268
    invoke-direct {v10, p1, v4}, LF0/a;-><init>(Lz0/f;I)V

    .line 269
    .line 270
    .line 271
    new-array v1, v1, [LF0/i;

    .line 272
    .line 273
    aput-object v9, v1, v2

    .line 274
    .line 275
    aput-object v10, v1, v4

    .line 276
    .line 277
    invoke-static {v1}, Ls1/m;->H([Ljava/lang/Object;)Ljava/util/List;

    .line 278
    .line 279
    .line 280
    move-result-object v1

    .line 281
    iget-object v2, v6, Lw/Q;->d:Ly/s;

    .line 282
    .line 283
    invoke-virtual {v2, v1}, Ly/s;->p(Ljava/util/List;)LF0/y;

    .line 284
    .line 285
    .line 286
    move-result-object v1

    .line 287
    invoke-virtual {v7, v3, v1}, LF0/E;->a(LF0/y;LF0/y;)V

    .line 288
    .line 289
    .line 290
    invoke-virtual {v8, v1}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 291
    .line 292
    .line 293
    move-object v3, v5

    .line 294
    :cond_11
    if-nez v3, :cond_12

    .line 295
    .line 296
    new-instance v1, LF0/y;

    .line 297
    .line 298
    iget-object p1, p1, Lz0/f;->a:Ljava/lang/String;

    .line 299
    .line 300
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    .line 301
    .line 302
    .line 303
    move-result v2

    .line 304
    invoke-static {v2, v2}, LY/f;->e(II)J

    .line 305
    .line 306
    .line 307
    move-result-wide v2

    .line 308
    invoke-direct {v1, p1, v2, v3, v0}, LF0/y;-><init>(Ljava/lang/String;JI)V

    .line 309
    .line 310
    .line 311
    invoke-virtual {v8, v1}, Lw/r;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    .line 312
    .line 313
    .line 314
    :cond_12
    sget-object p1, Ljava/lang/Boolean;->TRUE:Ljava/lang/Boolean;

    .line 315
    .line 316
    return-object p1

    .line 317
    :pswitch_2
    check-cast p1, Ljava/util/List;

    .line 318
    .line 319
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 320
    .line 321
    .line 322
    move-result-object v0

    .line 323
    if-eqz v0, :cond_13

    .line 324
    .line 325
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 326
    .line 327
    .line 328
    move-result-object v0

    .line 329
    invoke-static {v0}, LD1/i;->b(Ljava/lang/Object;)V

    .line 330
    .line 331
    .line 332
    iget-object v0, v0, Lw/p0;->a:Lz0/D;

    .line 333
    .line 334
    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    .line 335
    .line 336
    .line 337
    move v2, v4

    .line 338
    :cond_13
    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    .line 339
    .line 340
    .line 341
    move-result-object p1

    .line 342
    return-object p1

    .line 343
    :pswitch_3
    check-cast p1, Ljava/lang/Boolean;

    .line 344
    .line 345
    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    .line 346
    .line 347
    .line 348
    iget-object v0, v6, Lw/Q;->q:LG/j0;

    .line 349
    .line 350
    invoke-virtual {v0, p1}, LG/j0;->setValue(Ljava/lang/Object;)V

    .line 351
    .line 352
    .line 353
    return-object v5

    .line 354
    :pswitch_4
    check-cast p1, Lo0/p;

    .line 355
    .line 356
    invoke-virtual {v6}, Lw/Q;->d()Lw/p0;

    .line 357
    .line 358
    .line 359
    move-result-object v0

    .line 360
    if-nez v0, :cond_14

    .line 361
    .line 362
    goto :goto_5

    .line 363
    :cond_14
    iput-object p1, v0, Lw/p0;->c:Lo0/p;

    .line 364
    .line 365
    :goto_5
    return-object v5

    .line 366
    nop

    .line 367
    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method
