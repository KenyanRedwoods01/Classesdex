package androidx.transition;

import android.animation.Animator;
import android.animation.AnimatorListenerAdapter;
import android.content.Context;
import android.content.res.TypedArray;
import android.content.res.XmlResourceParser;
import android.graphics.PointF;
import android.graphics.Rect;
import android.util.AttributeSet;
import android.util.Property;
import android.view.View;
import android.view.ViewGroup;
import androidx.core.content.res.TypedArrayUtils;
import androidx.transition.Transition;

public class ChangeBounds extends Transition {
    private static final Property<View, PointF> BOTTOM_RIGHT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "bottomRight") {
        public PointF get(View view) {
            return null;
        }

        public void set(View view, PointF pointF) {
            ViewUtils.setLeftTopRightBottom(view, view.getLeft(), view.getTop(), Math.round(pointF.x), Math.round(pointF.y));
        }
    };
    private static final Property<ViewBounds, PointF> BOTTOM_RIGHT_PROPERTY = new Property<ViewBounds, PointF>(PointF.class, "bottomRight") {
        public PointF get(ViewBounds viewBounds) {
            return null;
        }

        public void set(ViewBounds viewBounds, PointF pointF) {
            viewBounds.setBottomRight(pointF);
        }
    };
    private static final Property<View, PointF> POSITION_PROPERTY = new Property<View, PointF>(PointF.class, "position") {
        public PointF get(View view) {
            return null;
        }

        public void set(View view, PointF pointF) {
            int round = Math.round(pointF.x);
            int round2 = Math.round(pointF.y);
            ViewUtils.setLeftTopRightBottom(view, round, round2, view.getWidth() + round, view.getHeight() + round2);
        }
    };
    private static final String PROPNAME_BOUNDS = "android:changeBounds:bounds";
    private static final String PROPNAME_CLIP = "android:changeBounds:clip";
    private static final String PROPNAME_PARENT = "android:changeBounds:parent";
    private static final String PROPNAME_WINDOW_X = "android:changeBounds:windowX";
    private static final String PROPNAME_WINDOW_Y = "android:changeBounds:windowY";
    private static final Property<View, PointF> TOP_LEFT_ONLY_PROPERTY = new Property<View, PointF>(PointF.class, "topLeft") {
        public PointF get(View view) {
            return null;
        }

        public void set(View view, PointF pointF) {
            ViewUtils.setLeftTopRightBottom(view, Math.round(pointF.x), Math.round(pointF.y), view.getRight(), view.getBottom());
        }
    };
    private static final Property<ViewBounds, PointF> TOP_LEFT_PROPERTY = new Property<ViewBounds, PointF>(PointF.class, "topLeft") {
        public PointF get(ViewBounds viewBounds) {
            return null;
        }

        public void set(ViewBounds viewBounds, PointF pointF) {
            viewBounds.setTopLeft(pointF);
        }
    };
    private static final RectEvaluator sRectEvaluator = new RectEvaluator();
    private static final String[] sTransitionProperties = {PROPNAME_BOUNDS, PROPNAME_CLIP, PROPNAME_PARENT, PROPNAME_WINDOW_X, PROPNAME_WINDOW_Y};
    private boolean mResizeClip = false;

    public boolean isSeekingSupported() {
        return true;
    }

    public ChangeBounds() {
    }

    public ChangeBounds(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, Styleable.CHANGE_BOUNDS);
        boolean namedBoolean = TypedArrayUtils.getNamedBoolean(obtainStyledAttributes, (XmlResourceParser) attributeSet, "resizeClip", 0, false);
        obtainStyledAttributes.recycle();
        setResizeClip(namedBoolean);
    }

    public String[] getTransitionProperties() {
        return sTransitionProperties;
    }

    public void setResizeClip(boolean z) {
        this.mResizeClip = z;
    }

    public boolean getResizeClip() {
        return this.mResizeClip;
    }

    private void captureValues(TransitionValues transitionValues) {
        View view = transitionValues.view;
        if (view.isLaidOut() || view.getWidth() != 0 || view.getHeight() != 0) {
            transitionValues.values.put(PROPNAME_BOUNDS, new Rect(view.getLeft(), view.getTop(), view.getRight(), view.getBottom()));
            transitionValues.values.put(PROPNAME_PARENT, transitionValues.view.getParent());
            if (this.mResizeClip) {
                transitionValues.values.put(PROPNAME_CLIP, view.getClipBounds());
            }
        }
    }

    public void captureStartValues(TransitionValues transitionValues) {
        Rect rect;
        captureValues(transitionValues);
        if (this.mResizeClip && (rect = (Rect) transitionValues.view.getTag(R.id.transition_clip)) != null) {
            transitionValues.values.put(PROPNAME_CLIP, rect);
        }
    }

    public void captureEndValues(TransitionValues transitionValues) {
        captureValues(transitionValues);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v1, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v2, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v3, resolved type: boolean} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v4, resolved type: int} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v5, resolved type: int} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public android.animation.Animator createAnimator(android.view.ViewGroup r23, androidx.transition.TransitionValues r24, androidx.transition.TransitionValues r25) {
        /*
            r22 = this;
            r0 = r22
            r1 = r24
            r2 = r25
            if (r1 == 0) goto L_0x01ed
            if (r2 != 0) goto L_0x000c
            goto L_0x01ed
        L_0x000c:
            java.util.Map<java.lang.String, java.lang.Object> r4 = r1.values
            java.util.Map<java.lang.String, java.lang.Object> r5 = r2.values
            java.lang.String r6 = "android:changeBounds:parent"
            java.lang.Object r4 = r4.get(r6)
            android.view.ViewGroup r4 = (android.view.ViewGroup) r4
            java.lang.Object r5 = r5.get(r6)
            android.view.ViewGroup r5 = (android.view.ViewGroup) r5
            if (r4 == 0) goto L_0x01eb
            if (r5 != 0) goto L_0x0024
            goto L_0x01eb
        L_0x0024:
            android.view.View r4 = r2.view
            java.util.Map<java.lang.String, java.lang.Object> r5 = r1.values
            java.lang.String r6 = "android:changeBounds:bounds"
            java.lang.Object r5 = r5.get(r6)
            android.graphics.Rect r5 = (android.graphics.Rect) r5
            java.util.Map<java.lang.String, java.lang.Object> r7 = r2.values
            java.lang.Object r6 = r7.get(r6)
            android.graphics.Rect r6 = (android.graphics.Rect) r6
            int r12 = r5.left
            int r15 = r6.left
            int r13 = r5.top
            int r14 = r6.top
            int r11 = r5.right
            int r10 = r6.right
            int r5 = r5.bottom
            int r9 = r6.bottom
            int r6 = r11 - r12
            int r7 = r5 - r13
            int r8 = r10 - r15
            int r3 = r9 - r14
            java.util.Map<java.lang.String, java.lang.Object> r1 = r1.values
            r20 = r4
            java.lang.String r4 = "android:changeBounds:clip"
            java.lang.Object r1 = r1.get(r4)
            android.graphics.Rect r1 = (android.graphics.Rect) r1
            java.util.Map<java.lang.String, java.lang.Object> r2 = r2.values
            java.lang.Object r2 = r2.get(r4)
            android.graphics.Rect r2 = (android.graphics.Rect) r2
            if (r6 == 0) goto L_0x0068
            if (r7 != 0) goto L_0x006c
        L_0x0068:
            if (r8 == 0) goto L_0x007d
            if (r3 == 0) goto L_0x007d
        L_0x006c:
            if (r12 != r15) goto L_0x0074
            if (r13 == r14) goto L_0x0071
            goto L_0x0074
        L_0x0071:
            r16 = 0
            goto L_0x0076
        L_0x0074:
            r16 = 1
        L_0x0076:
            if (r11 != r10) goto L_0x007a
            if (r5 == r9) goto L_0x007f
        L_0x007a:
            int r16 = r16 + 1
            goto L_0x007f
        L_0x007d:
            r16 = 0
        L_0x007f:
            if (r1 == 0) goto L_0x0087
            boolean r17 = r1.equals(r2)
            if (r17 == 0) goto L_0x008b
        L_0x0087:
            if (r1 != 0) goto L_0x008d
            if (r2 == 0) goto L_0x008d
        L_0x008b:
            int r16 = r16 + 1
        L_0x008d:
            r4 = r16
            if (r4 <= 0) goto L_0x01e9
            r16 = r2
            boolean r2 = r0.mResizeClip
            r17 = r1
            r1 = 2
            if (r2 != 0) goto L_0x012c
            r2 = r20
            androidx.transition.ViewUtils.setLeftTopRightBottom(r2, r12, r13, r11, r5)
            if (r4 != r1) goto L_0x00fe
            if (r6 != r8) goto L_0x00b8
            if (r7 != r3) goto L_0x00b8
            androidx.transition.PathMotion r1 = r22.getPathMotion()
            float r3 = (float) r12
            float r4 = (float) r13
            float r5 = (float) r15
            float r6 = (float) r14
            android.graphics.Path r1 = r1.getPath(r3, r4, r5, r6)
            android.util.Property<android.view.View, android.graphics.PointF> r3 = POSITION_PROPERTY
            android.animation.ObjectAnimator r1 = androidx.transition.ObjectAnimatorUtils.ofPointF(r2, r3, r1)
            goto L_0x0128
        L_0x00b8:
            androidx.transition.ChangeBounds$ViewBounds r3 = new androidx.transition.ChangeBounds$ViewBounds
            r3.<init>(r2)
            androidx.transition.PathMotion r4 = r22.getPathMotion()
            float r6 = (float) r12
            float r7 = (float) r13
            float r8 = (float) r15
            float r12 = (float) r14
            android.graphics.Path r4 = r4.getPath(r6, r7, r8, r12)
            android.util.Property<androidx.transition.ChangeBounds$ViewBounds, android.graphics.PointF> r6 = TOP_LEFT_PROPERTY
            android.animation.ObjectAnimator r4 = androidx.transition.ObjectAnimatorUtils.ofPointF(r3, r6, r4)
            androidx.transition.PathMotion r6 = r22.getPathMotion()
            float r7 = (float) r11
            float r5 = (float) r5
            float r8 = (float) r10
            float r9 = (float) r9
            android.graphics.Path r5 = r6.getPath(r7, r5, r8, r9)
            android.util.Property<androidx.transition.ChangeBounds$ViewBounds, android.graphics.PointF> r6 = BOTTOM_RIGHT_PROPERTY
            android.animation.ObjectAnimator r5 = androidx.transition.ObjectAnimatorUtils.ofPointF(r3, r6, r5)
            android.animation.AnimatorSet r6 = new android.animation.AnimatorSet
            r6.<init>()
            android.animation.Animator[] r1 = new android.animation.Animator[r1]
            r7 = 0
            r1[r7] = r4
            r4 = 1
            r1[r4] = r5
            r6.playTogether(r1)
            androidx.transition.ChangeBounds$6 r1 = new androidx.transition.ChangeBounds$6
            r1.<init>(r3)
            r6.addListener(r1)
            r25 = r2
            r1 = r6
            goto L_0x01ca
        L_0x00fe:
            if (r12 != r15) goto L_0x0116
            if (r13 == r14) goto L_0x0103
            goto L_0x0116
        L_0x0103:
            androidx.transition.PathMotion r1 = r22.getPathMotion()
            float r3 = (float) r11
            float r4 = (float) r5
            float r5 = (float) r10
            float r6 = (float) r9
            android.graphics.Path r1 = r1.getPath(r3, r4, r5, r6)
            android.util.Property<android.view.View, android.graphics.PointF> r3 = BOTTOM_RIGHT_ONLY_PROPERTY
            android.animation.ObjectAnimator r1 = androidx.transition.ObjectAnimatorUtils.ofPointF(r2, r3, r1)
            goto L_0x0128
        L_0x0116:
            androidx.transition.PathMotion r1 = r22.getPathMotion()
            float r3 = (float) r12
            float r4 = (float) r13
            float r5 = (float) r15
            float r6 = (float) r14
            android.graphics.Path r1 = r1.getPath(r3, r4, r5, r6)
            android.util.Property<android.view.View, android.graphics.PointF> r3 = TOP_LEFT_ONLY_PROPERTY
            android.animation.ObjectAnimator r1 = androidx.transition.ObjectAnimatorUtils.ofPointF(r2, r3, r1)
        L_0x0128:
            r25 = r2
            goto L_0x01ca
        L_0x012c:
            r2 = r20
            int r4 = java.lang.Math.max(r6, r8)
            int r18 = java.lang.Math.max(r7, r3)
            int r4 = r4 + r12
            int r1 = r13 + r18
            androidx.transition.ViewUtils.setLeftTopRightBottom(r2, r12, r13, r4, r1)
            if (r12 != r15) goto L_0x0149
            if (r13 == r14) goto L_0x0141
            goto L_0x0149
        L_0x0141:
            r18 = r9
            r20 = r10
            r21 = r11
            r1 = 0
            goto L_0x0161
        L_0x0149:
            androidx.transition.PathMotion r1 = r22.getPathMotion()
            float r4 = (float) r12
            r18 = r9
            float r9 = (float) r13
            r20 = r10
            float r10 = (float) r15
            r21 = r11
            float r11 = (float) r14
            android.graphics.Path r1 = r1.getPath(r4, r9, r10, r11)
            android.util.Property<android.view.View, android.graphics.PointF> r4 = POSITION_PROPERTY
            android.animation.ObjectAnimator r1 = androidx.transition.ObjectAnimatorUtils.ofPointF(r2, r4, r1)
        L_0x0161:
            if (r17 != 0) goto L_0x0165
            r9 = 1
            goto L_0x0166
        L_0x0165:
            r9 = 0
        L_0x0166:
            if (r9 == 0) goto L_0x016f
            android.graphics.Rect r4 = new android.graphics.Rect
            r10 = 0
            r4.<init>(r10, r10, r6, r7)
            goto L_0x0172
        L_0x016f:
            r10 = 0
            r4 = r17
        L_0x0172:
            if (r16 != 0) goto L_0x0176
            r11 = 1
            goto L_0x0177
        L_0x0176:
            r11 = r10
        L_0x0177:
            if (r11 == 0) goto L_0x0180
            android.graphics.Rect r6 = new android.graphics.Rect
            r6.<init>(r10, r10, r8, r3)
            r3 = r6
            goto L_0x0182
        L_0x0180:
            r3 = r16
        L_0x0182:
            boolean r6 = r4.equals(r3)
            if (r6 != 0) goto L_0x01c3
            r2.setClipBounds(r4)
            androidx.transition.RectEvaluator r6 = sRectEvaluator
            r7 = 2
            java.lang.Object[] r7 = new java.lang.Object[r7]
            r7[r10] = r4
            r8 = 1
            r7[r8] = r3
            java.lang.String r8 = "clipBounds"
            android.animation.ObjectAnimator r10 = android.animation.ObjectAnimator.ofObject(r2, r8, r6, r7)
            androidx.transition.ChangeBounds$ClipListener r8 = new androidx.transition.ChangeBounds$ClipListener
            r6 = r8
            r7 = r2
            r25 = r2
            r2 = r8
            r8 = r4
            r4 = r18
            r18 = r20
            r20 = r1
            r1 = r10
            r10 = r3
            r3 = r21
            r17 = r14
            r14 = r3
            r3 = r15
            r15 = r5
            r16 = r3
            r19 = r4
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r14, r15, r16, r17, r18, r19)
            r1.addListener(r2)
            r0.addListener(r2)
            r3 = r1
            r1 = r20
            goto L_0x01c6
        L_0x01c3:
            r25 = r2
            r3 = 0
        L_0x01c6:
            android.animation.Animator r1 = androidx.transition.TransitionUtils.mergeAnimators(r1, r3)
        L_0x01ca:
            android.view.ViewParent r2 = r25.getParent()
            boolean r2 = r2 instanceof android.view.ViewGroup
            if (r2 == 0) goto L_0x01e8
            android.view.ViewParent r2 = r25.getParent()
            android.view.ViewGroup r2 = (android.view.ViewGroup) r2
            r3 = 1
            androidx.transition.ViewGroupUtils.suppressLayout(r2, r3)
            androidx.transition.Transition r3 = r22.getRootTransition()
            androidx.transition.ChangeBounds$SuppressLayoutListener r4 = new androidx.transition.ChangeBounds$SuppressLayoutListener
            r4.<init>(r2)
            r3.addListener(r4)
        L_0x01e8:
            return r1
        L_0x01e9:
            r1 = 0
            return r1
        L_0x01eb:
            r1 = 0
            return r1
        L_0x01ed:
            r1 = 0
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.transition.ChangeBounds.createAnimator(android.view.ViewGroup, androidx.transition.TransitionValues, androidx.transition.TransitionValues):android.animation.Animator");
    }

    private static class ViewBounds {
        private int mBottom;
        private int mBottomRightCalls;
        private int mLeft;
        private int mRight;
        private int mTop;
        private int mTopLeftCalls;
        private final View mView;

        ViewBounds(View view) {
            this.mView = view;
        }

        /* access modifiers changed from: package-private */
        public void setTopLeft(PointF pointF) {
            this.mLeft = Math.round(pointF.x);
            this.mTop = Math.round(pointF.y);
            int i = this.mTopLeftCalls + 1;
            this.mTopLeftCalls = i;
            if (i == this.mBottomRightCalls) {
                setLeftTopRightBottom();
            }
        }

        /* access modifiers changed from: package-private */
        public void setBottomRight(PointF pointF) {
            this.mRight = Math.round(pointF.x);
            this.mBottom = Math.round(pointF.y);
            int i = this.mBottomRightCalls + 1;
            this.mBottomRightCalls = i;
            if (this.mTopLeftCalls == i) {
                setLeftTopRightBottom();
            }
        }

        private void setLeftTopRightBottom() {
            ViewUtils.setLeftTopRightBottom(this.mView, this.mLeft, this.mTop, this.mRight, this.mBottom);
            this.mTopLeftCalls = 0;
            this.mBottomRightCalls = 0;
        }
    }

    private static class ClipListener extends AnimatorListenerAdapter implements Transition.TransitionListener {
        private final int mEndBottom;
        private final Rect mEndClip;
        private final boolean mEndClipIsNull;
        private final int mEndLeft;
        private final int mEndRight;
        private final int mEndTop;
        private boolean mIsCanceled;
        private final int mStartBottom;
        private final Rect mStartClip;
        private final boolean mStartClipIsNull;
        private final int mStartLeft;
        private final int mStartRight;
        private final int mStartTop;
        private final View mView;

        public void onTransitionEnd(Transition transition) {
        }

        public void onTransitionStart(Transition transition) {
        }

        ClipListener(View view, Rect rect, boolean z, Rect rect2, boolean z2, int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8) {
            this.mView = view;
            this.mStartClip = rect;
            this.mStartClipIsNull = z;
            this.mEndClip = rect2;
            this.mEndClipIsNull = z2;
            this.mStartLeft = i;
            this.mStartTop = i2;
            this.mStartRight = i3;
            this.mStartBottom = i4;
            this.mEndLeft = i5;
            this.mEndTop = i6;
            this.mEndRight = i7;
            this.mEndBottom = i8;
        }

        public void onAnimationStart(Animator animator) {
            onAnimationStart(animator, false);
        }

        public void onAnimationEnd(Animator animator) {
            onAnimationEnd(animator, false);
        }

        public void onAnimationStart(Animator animator, boolean z) {
            int max = Math.max(this.mStartRight - this.mStartLeft, this.mEndRight - this.mEndLeft);
            int max2 = Math.max(this.mStartBottom - this.mStartTop, this.mEndBottom - this.mEndTop);
            int i = z ? this.mEndLeft : this.mStartLeft;
            int i2 = z ? this.mEndTop : this.mStartTop;
            ViewUtils.setLeftTopRightBottom(this.mView, i, i2, max + i, max2 + i2);
            this.mView.setClipBounds(z ? this.mEndClip : this.mStartClip);
        }

        public void onAnimationEnd(Animator animator, boolean z) {
            if (!this.mIsCanceled) {
                Rect rect = null;
                if (z) {
                    if (!this.mStartClipIsNull) {
                        rect = this.mStartClip;
                    }
                } else if (!this.mEndClipIsNull) {
                    rect = this.mEndClip;
                }
                this.mView.setClipBounds(rect);
                if (z) {
                    ViewUtils.setLeftTopRightBottom(this.mView, this.mStartLeft, this.mStartTop, this.mStartRight, this.mStartBottom);
                } else {
                    ViewUtils.setLeftTopRightBottom(this.mView, this.mEndLeft, this.mEndTop, this.mEndRight, this.mEndBottom);
                }
            }
        }

        public void onTransitionCancel(Transition transition) {
            this.mIsCanceled = true;
        }

        public void onTransitionPause(Transition transition) {
            this.mView.setTag(R.id.transition_clip, this.mView.getClipBounds());
            this.mView.setClipBounds(this.mEndClipIsNull ? null : this.mEndClip);
        }

        public void onTransitionResume(Transition transition) {
            this.mView.setTag(R.id.transition_clip, (Object) null);
            this.mView.setClipBounds((Rect) this.mView.getTag(R.id.transition_clip));
        }
    }

    private static class SuppressLayoutListener extends TransitionListenerAdapter {
        boolean mCanceled = false;
        final ViewGroup mParent;

        SuppressLayoutListener(ViewGroup viewGroup) {
            this.mParent = viewGroup;
        }

        public void onTransitionCancel(Transition transition) {
            ViewGroupUtils.suppressLayout(this.mParent, false);
            this.mCanceled = true;
        }

        public void onTransitionEnd(Transition transition) {
            if (!this.mCanceled) {
                ViewGroupUtils.suppressLayout(this.mParent, false);
            }
            transition.removeListener(this);
        }

        public void onTransitionPause(Transition transition) {
            ViewGroupUtils.suppressLayout(this.mParent, false);
        }

        public void onTransitionResume(Transition transition) {
            ViewGroupUtils.suppressLayout(this.mParent, true);
        }
    }
}
