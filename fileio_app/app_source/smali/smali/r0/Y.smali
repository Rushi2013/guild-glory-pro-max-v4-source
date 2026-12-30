.class public final Lr0/Y;
.super Ljava/lang/Object;
.source "SourceFile"

# interfaces
.implements Lr0/T0;


# instance fields
.field public final a:Lr0/w;

.field public b:Landroid/view/ActionMode;

.field public final c:Lt0/b;

.field public d:I


# direct methods
.method public constructor <init>(Lr0/w;)V
    .locals 2

    .line 1
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    .line 2
    .line 3
    .line 4
    iput-object p1, p0, Lr0/Y;->a:Lr0/w;

    .line 5
    .line 6
    new-instance p1, Lt0/b;

    .line 7
    .line 8
    new-instance v0, LA/K;

    .line 9
    .line 10
    const/16 v1, 0x1c

    .line 11
    .line 12
    invoke-direct {v0, v1, p0}, LA/K;-><init>(ILjava/lang/Object;)V

    .line 13
    .line 14
    .line 15
    invoke-direct {p1, v0}, Lt0/b;-><init>(LA/K;)V

    .line 16
    .line 17
    .line 18
    iput-object p1, p0, Lr0/Y;->c:Lt0/b;

    .line 19
    .line 20
    const/4 p1, 0x2

    .line 21
    iput p1, p0, Lr0/Y;->d:I

    .line 22
    .line 23
    return-void
.end method
