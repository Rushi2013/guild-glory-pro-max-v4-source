.class public final synthetic Lp1/j;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Ljava/lang/Runnable;


# instance fields
.field public final synthetic d:Lcom/guild/glory/updated/dbs3/engine/BotService;

.field public final synthetic e:I

.field public final synthetic f:I

.field public final synthetic g:I

.field public final synthetic h:Ljava/lang/String;

.field public final synthetic i:Ljava/lang/String;

.field public final synthetic j:Z

.field public final synthetic k:I

.field public final synthetic l:Z


# direct methods
.method public synthetic constructor <init>(Lcom/guild/glory/updated/dbs3/engine/BotService;IIILjava/lang/String;Ljava/lang/String;ZIZ)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, Lp1/j;->d:Lcom/guild/glory/updated/dbs3/engine/BotService;

    iput p2, p0, Lp1/j;->e:I

    iput p3, p0, Lp1/j;->f:I

    iput p4, p0, Lp1/j;->g:I

    iput-object p5, p0, Lp1/j;->h:Ljava/lang/String;

    iput-object p6, p0, Lp1/j;->i:Ljava/lang/String;

    iput-boolean p7, p0, Lp1/j;->j:Z

    iput p8, p0, Lp1/j;->k:I

    iput-boolean p9, p0, Lp1/j;->l:Z

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 7

    .line 1
    iget-object v0, p0, Lp1/j;->d:Lcom/guild/glory/updated/dbs3/engine/BotService;

    .line 2
    .line 3
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayMatches$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;

    .line 4
    .line 5
    .line 6
    move-result-object v1

    .line 7
    if-eqz v1, :cond_0

    .line 8
    .line 9
    new-instance v2, Ljava/lang/StringBuilder;

    .line 10
    .line 11
    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    .line 12
    .line 13
    .line 14
    iget v3, p0, Lp1/j;->e:I

    .line 15
    .line 16
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 17
    .line 18
    .line 19
    const-string v3, "\nMatches done"

    .line 20
    .line 21
    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 22
    .line 23
    .line 24
    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 25
    .line 26
    .line 27
    move-result-object v2

    .line 28
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 29
    .line 30
    .line 31
    :cond_0
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayOnline$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;

    .line 32
    .line 33
    .line 34
    move-result-object v1

    .line 35
    iget v2, p0, Lp1/j;->f:I

    .line 36
    .line 37
    if-eqz v1, :cond_1

    .line 38
    .line 39
    new-instance v3, Ljava/lang/StringBuilder;

    .line 40
    .line 41
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 42
    .line 43
    .line 44
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 45
    .line 46
    .line 47
    const-string v4, "/"

    .line 48
    .line 49
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 50
    .line 51
    .line 52
    iget v4, p0, Lp1/j;->g:I

    .line 53
    .line 54
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 55
    .line 56
    .line 57
    const-string v4, "\nOnline"

    .line 58
    .line 59
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 60
    .line 61
    .line 62
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 63
    .line 64
    .line 65
    move-result-object v3

    .line 66
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 67
    .line 68
    .line 69
    :cond_1
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayUptime$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;

    .line 70
    .line 71
    .line 72
    move-result-object v1

    .line 73
    if-eqz v1, :cond_2

    .line 74
    .line 75
    new-instance v3, Ljava/lang/StringBuilder;

    .line 76
    .line 77
    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    .line 78
    .line 79
    .line 80
    iget-object v4, p0, Lp1/j;->h:Ljava/lang/String;

    .line 81
    .line 82
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 83
    .line 84
    .line 85
    const-string v4, "\nUptime"

    .line 86
    .line 87
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 88
    .line 89
    .line 90
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 91
    .line 92
    .line 93
    move-result-object v3

    .line 94
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 95
    .line 96
    .line 97
    :cond_2
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayLog$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;

    .line 98
    .line 99
    .line 100
    move-result-object v1

    .line 101
    if-eqz v1, :cond_4

    .line 102
    .line 103
    iget-object v3, p0, Lp1/j;->i:Ljava/lang/String;

    .line 104
    .line 105
    invoke-static {v3}, LL1/g;->v0(Ljava/lang/CharSequence;)Z

    .line 106
    .line 107
    .line 108
    move-result v4

    .line 109
    if-eqz v4, :cond_3

    .line 110
    .line 111
    const-string v3, "\u25cf  Waiting for live logs\u2026"

    .line 112
    .line 113
    goto :goto_0

    .line 114
    :cond_3
    const-string v4, "\u25cf  "

    .line 115
    .line 116
    invoke-virtual {v4, v3}, Ljava/lang/String;->concat(Ljava/lang/String;)Ljava/lang/String;

    .line 117
    .line 118
    .line 119
    move-result-object v3

    .line 120
    :goto_0
    invoke-virtual {v1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 121
    .line 122
    .line 123
    :cond_4
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayStatus$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/widget/TextView;

    .line 124
    .line 125
    .line 126
    move-result-object v1

    .line 127
    if-eqz v1, :cond_9

    .line 128
    .line 129
    iget-boolean v3, p0, Lp1/j;->j:Z

    .line 130
    .line 131
    if-eqz v3, :cond_5

    .line 132
    .line 133
    const-string v2, "\u25cf Finishing live match\u2026"

    .line 134
    .line 135
    goto :goto_1

    .line 136
    :cond_5
    iget v3, p0, Lp1/j;->k:I

    .line 137
    .line 138
    const-string v4, " online"

    .line 139
    .line 140
    const-string v5, "\u25cf "

    .line 141
    .line 142
    if-lez v3, :cond_6

    .line 143
    .line 144
    new-instance v6, Ljava/lang/StringBuilder;

    .line 145
    .line 146
    invoke-direct {v6, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 147
    .line 148
    .line 149
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 150
    .line 151
    .line 152
    const-string v3, " live \u00b7 "

    .line 153
    .line 154
    invoke-virtual {v6, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 155
    .line 156
    .line 157
    invoke-virtual {v6, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 158
    .line 159
    .line 160
    invoke-virtual {v6, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 161
    .line 162
    .line 163
    invoke-virtual {v6}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 164
    .line 165
    .line 166
    move-result-object v2

    .line 167
    goto :goto_1

    .line 168
    :cond_6
    if-lez v2, :cond_7

    .line 169
    .line 170
    new-instance v3, Ljava/lang/StringBuilder;

    .line 171
    .line 172
    invoke-direct {v3, v5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    .line 173
    .line 174
    .line 175
    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    .line 176
    .line 177
    .line 178
    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    .line 179
    .line 180
    .line 181
    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    .line 182
    .line 183
    .line 184
    move-result-object v2

    .line 185
    goto :goto_1

    .line 186
    :cond_7
    iget-boolean v2, p0, Lp1/j;->l:Z

    .line 187
    .line 188
    if-eqz v2, :cond_8

    .line 189
    .line 190
    const-string v2, "\u25cf Engine running"

    .line 191
    .line 192
    goto :goto_1

    .line 193
    :cond_8
    const-string v2, "\u25cf Idle"

    .line 194
    .line 195
    :goto_1
    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    .line 196
    .line 197
    .line 198
    :cond_9
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayHandler$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Landroid/os/Handler;

    .line 199
    .line 200
    .line 201
    move-result-object v1

    .line 202
    invoke-static {v0}, Lcom/guild/glory/updated/dbs3/engine/BotService;->access$getOverlayPoll$p(Lcom/guild/glory/updated/dbs3/engine/BotService;)Ljava/lang/Runnable;

    .line 203
    .line 204
    .line 205
    move-result-object v0

    .line 206
    const-wide/16 v2, 0x5dc

    .line 207
    .line 208
    invoke-virtual {v1, v0, v2, v3}, Landroid/os/Handler;->postDelayed(Ljava/lang/Runnable;J)Z

    .line 209
    .line 210
    .line 211
    return-void
.end method
