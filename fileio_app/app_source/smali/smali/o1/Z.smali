.class public final Lo1/Z;
.super Lx1/i;
.source "SourceFile"

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# instance fields
.field public h:I

.field public final synthetic i:Landroid/content/Context;

.field public final synthetic j:Lq1/f;

.field public final synthetic k:Landroid/net/Uri;


# direct methods
.method public constructor <init>(Landroid/content/Context;Lq1/f;Landroid/net/Uri;Lv1/d;)V
    .locals 0

    .line 1
    iput-object p1, p0, Lo1/Z;->i:Landroid/content/Context;

    .line 2
    .line 3
    iput-object p2, p0, Lo1/Z;->j:Lq1/f;

    .line 4
    .line 5
    iput-object p3, p0, Lo1/Z;->k:Landroid/net/Uri;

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
    new-instance p1, Lo1/Z;

    .line 2
    .line 3
    iget-object v0, p0, Lo1/Z;->j:Lq1/f;

    .line 4
    .line 5
    iget-object v1, p0, Lo1/Z;->k:Landroid/net/Uri;

    .line 6
    .line 7
    iget-object v2, p0, Lo1/Z;->i:Landroid/content/Context;

    .line 8
    .line 9
    invoke-direct {p1, v2, v0, v1, p2}, Lo1/Z;-><init>(Landroid/content/Context;Lq1/f;Landroid/net/Uri;Lv1/d;)V

    .line 10
    .line 11
    .line 12
    return-object p1
.end method

.method public final d(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 10

    .line 1
    sget-object v0, Lw1/a;->d:Lw1/a;

    .line 2
    .line 3
    iget v1, p0, Lo1/Z;->h:I

    .line 4
    .line 5
    const/4 v2, 0x1

    .line 6
    iget-object v3, p0, Lo1/Z;->i:Landroid/content/Context;

    .line 7
    .line 8
    if-eqz v1, :cond_1

    .line 9
    .line 10
    if-ne v1, v2, :cond_0

    .line 11
    .line 12
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    goto :goto_0

    .line 16
    :cond_0
    new-instance p1, Ljava/lang/IllegalStateException;

    .line 17
    .line 18
    const-string v0, "call to \'resume\' before \'invoke\' with coroutine"

    .line 19
    .line 20
    invoke-direct {p1, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    .line 21
    .line 22
    .line 23
    throw p1

    .line 24
    :cond_1
    invoke-static {p1}, LY/d;->o0(Ljava/lang/Object;)V

    .line 25
    .line 26
    .line 27
    sget-object p1, LM1/D;->b:LT1/c;

    .line 28
    .line 29
    new-instance v1, Lo1/Y;

    .line 30
    .line 31
    iget-object v4, p0, Lo1/Z;->k:Landroid/net/Uri;

    .line 32
    .line 33
    const/4 v5, 0x0

    .line 34
    invoke-direct {v1, v3, v4, v5}, Lo1/Y;-><init>(Landroid/content/Context;Landroid/net/Uri;Lv1/d;)V

    .line 35
    .line 36
    .line 37
    iput v2, p0, Lo1/Z;->h:I

    .line 38
    .line 39
    invoke-static {p1, v1, p0}, LM1/x;->w(Lv1/i;Lkotlin/jvm/functions/Function2;Lv1/d;)Ljava/lang/Object;

    .line 40
    .line 41
    .line 42
    move-result-object p1

    .line 43
    if-ne p1, v0, :cond_2

    .line 44
    .line 45
    return-object v0

    .line 46
    :cond_2
    :goto_0
    check-cast p1, Ljava/lang/String;

    .line 47
    .line 48
    sget-object v0, Lr1/m;->a:Lr1/m;

    .line 49
    .line 50
    if-nez p1, :cond_3

    .line 51
    .line 52
    const-string p1, "Could not read the selected file."

    .line 53
    .line 54
    invoke-static {v3, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 55
    .line 56
    .line 57
    move-result-object p1

    .line 58
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 59
    .line 60
    .line 61
    return-object v0

    .line 62
    :cond_3
    :try_start_0
    invoke-static {p1}, Lp1/b;->d(Ljava/lang/String;)Lp1/p;

    .line 63
    .line 64
    .line 65
    move-result-object p1

    .line 66
    iget-object v1, p0, Lo1/Z;->j:Lq1/f;

    .line 67
    .line 68
    iget-object v4, p1, Lp1/p;->a:Ljava/util/ArrayList;

    .line 69
    .line 70
    invoke-virtual {v1, v4}, Lq1/f;->i(Ljava/util/ArrayList;)V

    .line 71
    .line 72
    .line 73
    new-instance v1, Lt1/b;

    .line 74
    .line 75
    const/16 v4, 0xa

    .line 76
    .line 77
    invoke-direct {v1, v4}, Lt1/b;-><init>(I)V

    .line 78
    .line 79
    .line 80
    iget v4, p1, Lp1/p;->b:I

    .line 81
    .line 82
    if-lez v4, :cond_4

    .line 83
    .line 84
    new-instance v5, Ljava/lang/StringBuilder;

    .line 85
    .line 86
    invoke-direct {v5}, Ljava/lang/StringBuilder;-><init>()V

    .line 87
    .line 88
    .line 89
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 90
    .line 91
    .line 92
    const-string v4, " invalid/duplicate skipped"

    .line 93
    .line 94
    invoke-virtual {v5, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 95
    .line 96
    .line 97
    invoke-virtual {v5}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 98
    .line 99
    .line 100
    move-result-object v4

    .line 101
    invoke-virtual {v1, v4}, Lt1/b;->add(Ljava/lang/Object;)Z

    .line 102
    .line 103
    .line 104
    goto :goto_1

    .line 105
    :catchall_0
    move-exception p1

    .line 106
    goto :goto_4

    .line 107
    :cond_4
    :goto_1
    iget p1, p1, Lp1/p;->c:I

    .line 108
    .line 109
    if-lez p1, :cond_5

    .line 110
    .line 111
    new-instance v4, Ljava/lang/StringBuilder;

    .line 112
    .line 113
    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    .line 114
    .line 115
    .line 116
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 117
    .line 118
    .line 119
    const-string p1, " over 40-account limit ignored"

    .line 120
    .line 121
    invoke-virtual {v4, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 122
    .line 123
    .line 124
    invoke-virtual {v4}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 125
    .line 126
    .line 127
    move-result-object p1

    .line 128
    invoke-virtual {v1, p1}, Lt1/b;->add(Ljava/lang/Object;)Z

    .line 129
    .line 130
    .line 131
    :cond_5
    invoke-virtual {v1}, Lt1/b;->f()V

    .line 132
    .line 133
    .line 134
    iput-boolean v2, v1, Lt1/b;->f:Z

    .line 135
    .line 136
    iget p1, v1, Lt1/b;->e:I

    .line 137
    .line 138
    if-lez p1, :cond_6

    .line 139
    .line 140
    :goto_2
    move-object v4, v1

    .line 141
    goto :goto_3

    .line 142
    :cond_6
    sget-object v1, Lt1/b;->g:Lt1/b;

    .line 143
    .line 144
    goto :goto_2

    .line 145
    :goto_3
    invoke-virtual {v4}, Lt1/b;->isEmpty()Z

    .line 146
    .line 147
    .line 148
    move-result p1

    .line 149
    if-nez p1, :cond_9

    .line 150
    .line 151
    const-string v5, " \u00b7 "

    .line 152
    .line 153
    const/16 v9, 0x3e

    .line 154
    .line 155
    const/4 v6, 0x0

    .line 156
    const/4 v7, 0x0

    .line 157
    const/4 v8, 0x0

    .line 158
    invoke-static/range {v4 .. v9}, Ls1/l;->U(Ljava/lang/Iterable;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;I)Ljava/lang/String;

    .line 159
    .line 160
    .line 161
    move-result-object p1

    .line 162
    invoke-static {v3, p1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 163
    .line 164
    .line 165
    move-result-object p1

    .line 166
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 167
    .line 168
    .line 169
    goto :goto_5

    .line 170
    :goto_4
    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    .line 171
    .line 172
    .line 173
    move-result-object p1

    .line 174
    const-string v1, "Invalid accounts file"

    .line 175
    .line 176
    if-eqz p1, :cond_8

    .line 177
    .line 178
    invoke-static {p1}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 179
    .line 180
    .line 181
    move-result v4

    .line 182
    if-eqz v4, :cond_7

    .line 183
    .line 184
    move-object p1, v1

    .line 185
    :cond_7
    move-object v1, p1

    .line 186
    :cond_8
    invoke-static {v3, v1, v2}, Landroid/widget/Toast;->makeText(Landroid/content/Context;Ljava/lang/CharSequence;I)Landroid/widget/Toast;

    .line 187
    .line 188
    .line 189
    move-result-object p1

    .line 190
    invoke-virtual {p1}, Landroid/widget/Toast;->show()V

    .line 191
    .line 192
    .line 193
    :cond_9
    :goto_5
    return-object v0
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
    invoke-virtual {p0, p1, p2}, Lo1/Z;->b(Ljava/lang/Object;Lv1/d;)Lv1/d;

    .line 6
    .line 7
    .line 8
    move-result-object p1

    .line 9
    check-cast p1, Lo1/Z;

    .line 10
    .line 11
    sget-object p2, Lr1/m;->a:Lr1/m;

    .line 12
    .line 13
    invoke-virtual {p1, p2}, Lo1/Z;->d(Ljava/lang/Object;)Ljava/lang/Object;

    .line 14
    .line 15
    .line 16
    move-result-object p1

    .line 17
    return-object p1
.end method
