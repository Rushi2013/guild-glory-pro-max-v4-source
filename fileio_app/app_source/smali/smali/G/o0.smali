.class public final LG/o0;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements LG/c0;
.implements LM1/w;


# instance fields
.field public final d:Lv1/i;

.field public final synthetic e:LG/c0;


# direct methods
.method public constructor <init>(LG/c0;Lv1/i;)V
    .locals 0

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p2, p0, LG/o0;->d:Lv1/i;

    .line 5
    .line 6
    iput-object p1, p0, LG/o0;->e:LG/c0;

    .line 7
    .line 8
    return-void
.end method


# virtual methods
.method public final getValue()Ljava/lang/Object;
    .locals 1

    .line 1
    iget-object v0, p0, LG/o0;->e:LG/c0;

    .line 2
    .line 3
    invoke-interface {v0}, LG/S0;->getValue()Ljava/lang/Object;

    .line 4
    .line 5
    .line 6
    move-result-object v0

    .line 7
    return-object v0
.end method

.method public final n()Lv1/i;
    .locals 1

    .line 1
    iget-object v0, p0, LG/o0;->d:Lv1/i;

    .line 2
    .line 3
    return-object v0
.end method

.method public final setValue(Ljava/lang/Object;)V
    .locals 1

    .line 1
    iget-object v0, p0, LG/o0;->e:LG/c0;

    .line 2
    .line 3
    invoke-interface {v0, p1}, LG/c0;->setValue(Ljava/lang/Object;)V

    .line 4
    .line 5
    .line 6
    return-void
.end method
