.class Lcom/nexvo/mods/MiniTerm$3;
.super Ljava/lang/Object;
.source "MiniTerm.java"

# interfaces
.implements Landroid/view/View$OnTouchListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = Lcom/nexvo/mods/MiniTerm;->show(Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field lastX:F

.field lastY:F

.field final synthetic val$wlp:Landroid/view/WindowManager$LayoutParams;

.field final synthetic val$wm:Landroid/view/WindowManager;


# direct methods
.method constructor <init>(Landroid/view/WindowManager$LayoutParams;Landroid/view/WindowManager;)V
    .locals 0
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    .line 129
    iput-object p1, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iput-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wm:Landroid/view/WindowManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onTouch(Landroid/view/View;Landroid/view/MotionEvent;)Z
    .locals 4

    const/4 p1, 0x1

    .line 133
    :try_start_0
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getActionMasked()I

    move-result v0

    if-nez v0, :cond_0

    .line 135
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    iput v0, p0, Lcom/nexvo/mods/MiniTerm$3;->lastX:F

    .line 136
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result p2

    iput p2, p0, Lcom/nexvo/mods/MiniTerm$3;->lastY:F

    return p1

    :cond_0
    const/4 v1, 0x2

    if-ne v0, v1, :cond_3

    .line 140
    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawX()F

    move-result v0

    invoke-virtual {p2}, Landroid/view/MotionEvent;->getRawY()F

    move-result p2

    .line 141
    iget-object v1, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    iget v3, p0, Lcom/nexvo/mods/MiniTerm$3;->lastX:F

    sub-float v3, v0, v3

    float-to-int v3, v3

    add-int/2addr v2, v3

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 142
    iget-object v1, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iget v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    iget v3, p0, Lcom/nexvo/mods/MiniTerm$3;->lastY:F

    sub-float v3, p2, v3

    float-to-int v3, v3

    add-int/2addr v2, v3

    iput v2, v1, Landroid/view/WindowManager$LayoutParams;->y:I

    .line 143
    iput v0, p0, Lcom/nexvo/mods/MiniTerm$3;->lastX:F

    .line 144
    iput p2, p0, Lcom/nexvo/mods/MiniTerm$3;->lastY:F

    .line 145
    iget-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    const/4 v0, 0x0

    if-gez p2, :cond_1

    iget-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iput v0, p2, Landroid/view/WindowManager$LayoutParams;->x:I

    .line 146
    :cond_1
    iget-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iget p2, p2, Landroid/view/WindowManager$LayoutParams;->y:I

    if-gez p2, :cond_2

    iget-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    iput v0, p2, Landroid/view/WindowManager$LayoutParams;->y:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    .line 147
    :cond_2
    :try_start_1
    iget-object p2, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wm:Landroid/view/WindowManager;

    invoke-static {}, Lcom/nexvo/mods/MiniTerm;->access$000()Landroid/view/View;

    move-result-object v0

    iget-object v1, p0, Lcom/nexvo/mods/MiniTerm$3;->val$wlp:Landroid/view/WindowManager$LayoutParams;

    invoke-interface {p2, v0, v1}, Landroid/view/WindowManager;->updateViewLayout(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    :catchall_0
    :cond_3
    return p1
.end method
