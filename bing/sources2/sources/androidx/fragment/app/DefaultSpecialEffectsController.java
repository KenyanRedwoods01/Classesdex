package androidx.fragment.app;

import android.animation.Animator;
import android.content.Context;
import android.graphics.Rect;
import android.util.Log;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import androidx.core.os.CancellationSignal;
import androidx.core.view.OneShotPreDrawListener;
import androidx.core.view.ViewCompat;
import androidx.core.view.ViewGroupCompat;
import androidx.fragment.app.FragmentAnim;
import androidx.fragment.app.SpecialEffectsController;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00020\u0001:\u0003*+,B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0002J(\u0010\t\u001a\u00020\u00062\u0016\u0010\n\u001a\u0012\u0012\u0004\u0012\u00020\f0\u000bj\b\u0012\u0004\u0012\u00020\f`\r2\u0006\u0010\u000e\u001a\u00020\fH\u0002J\u001e\u0010\u000f\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u00112\u0006\u0010\u0012\u001a\u00020\u0013H\u0016J$\u0010\u0014\u001a\u00020\u00062\u0012\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0\u00162\u0006\u0010\u000e\u001a\u00020\fH\u0002J@\u0010\u0018\u001a\u00020\u00062\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010\u001d\u001a\u00020\u00132\u0012\u0010\u001e\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u001fH\u0002JL\u0010 \u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u00130\u001f2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\"0\u00112\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001c2\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\b2\b\u0010$\u001a\u0004\u0018\u00010\bH\u0002J\u0016\u0010%\u001a\u00020\u00062\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\b0\u0011H\u0002J&\u0010&\u001a\u00020\u0006*\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\f0'2\f\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00170)H\u0002¨\u0006-"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController;", "Landroidx/fragment/app/SpecialEffectsController;", "container", "Landroid/view/ViewGroup;", "(Landroid/view/ViewGroup;)V", "applyContainerChanges", "", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "captureTransitioningViews", "transitioningViews", "Ljava/util/ArrayList;", "Landroid/view/View;", "Lkotlin/collections/ArrayList;", "view", "executeOperations", "operations", "", "isPop", "", "findNamedViews", "namedViews", "", "", "startAnimations", "animationInfos", "Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "awaitingContainerChanges", "", "startedAnyTransition", "startedTransitions", "", "startTransitions", "transitionInfos", "Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "firstOut", "lastIn", "syncAnimations", "retainMatchingViews", "Landroidx/collection/ArrayMap;", "names", "", "AnimationInfo", "SpecialEffectsInfo", "TransitionInfo", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: DefaultSpecialEffectsController.kt */
public final class DefaultSpecialEffectsController extends SpecialEffectsController {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DefaultSpecialEffectsController(ViewGroup viewGroup) {
        super(viewGroup);
        Intrinsics.checkNotNullParameter(viewGroup, "container");
    }

    public void executeOperations(List<? extends SpecialEffectsController.Operation> list, boolean z) {
        SpecialEffectsController.Operation operation;
        Object obj;
        boolean z2;
        boolean z3;
        List<? extends SpecialEffectsController.Operation> list2 = list;
        boolean z4 = z;
        Intrinsics.checkNotNullParameter(list2, "operations");
        Iterator it = list2.iterator();
        while (true) {
            operation = null;
            if (!it.hasNext()) {
                obj = null;
                break;
            }
            obj = it.next();
            SpecialEffectsController.Operation operation2 = (SpecialEffectsController.Operation) obj;
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.Companion;
            View view = operation2.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            if (companion.asOperationState(view) != SpecialEffectsController.Operation.State.VISIBLE || operation2.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                z3 = false;
                continue;
            } else {
                z3 = true;
                continue;
            }
            if (z3) {
                break;
            }
        }
        SpecialEffectsController.Operation operation3 = (SpecialEffectsController.Operation) obj;
        ListIterator<? extends SpecialEffectsController.Operation> listIterator = list2.listIterator(list.size());
        while (true) {
            if (!listIterator.hasPrevious()) {
                break;
            }
            Object previous = listIterator.previous();
            SpecialEffectsController.Operation operation4 = (SpecialEffectsController.Operation) previous;
            SpecialEffectsController.Operation.State.Companion companion2 = SpecialEffectsController.Operation.State.Companion;
            View view2 = operation4.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view2, "operation.fragment.mView");
            if (companion2.asOperationState(view2) == SpecialEffectsController.Operation.State.VISIBLE || operation4.getFinalState() != SpecialEffectsController.Operation.State.VISIBLE) {
                z2 = false;
                continue;
            } else {
                z2 = true;
                continue;
            }
            if (z2) {
                operation = previous;
                break;
            }
        }
        SpecialEffectsController.Operation operation5 = operation;
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Executing operations from " + operation3 + " to " + operation5);
        }
        List arrayList = new ArrayList();
        List arrayList2 = new ArrayList();
        List<SpecialEffectsController.Operation> mutableList = CollectionsKt.toMutableList(list2);
        syncAnimations(list);
        for (SpecialEffectsController.Operation operation6 : list) {
            CancellationSignal cancellationSignal = new CancellationSignal();
            operation6.markStartedSpecialEffect(cancellationSignal);
            arrayList.add(new AnimationInfo(operation6, cancellationSignal, z4));
            CancellationSignal cancellationSignal2 = new CancellationSignal();
            operation6.markStartedSpecialEffect(cancellationSignal2);
            arrayList2.add(new TransitionInfo(operation6, cancellationSignal2, z4, !z4 ? operation6 == operation5 : operation6 == operation3));
            operation6.addCompletionListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda0(mutableList, operation6, this));
        }
        Map<SpecialEffectsController.Operation, Boolean> startTransitions = startTransitions(arrayList2, mutableList, z, operation3, operation5);
        startAnimations(arrayList, mutableList, startTransitions.containsValue(true), startTransitions);
        for (SpecialEffectsController.Operation applyContainerChanges : mutableList) {
            applyContainerChanges(applyContainerChanges);
        }
        mutableList.clear();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Completed executing operations from " + operation3 + " to " + operation5);
        }
    }

    /* access modifiers changed from: private */
    public static final void executeOperations$lambda$2(List list, SpecialEffectsController.Operation operation, DefaultSpecialEffectsController defaultSpecialEffectsController) {
        Intrinsics.checkNotNullParameter(list, "$awaitingContainerChanges");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        Intrinsics.checkNotNullParameter(defaultSpecialEffectsController, "this$0");
        if (list.contains(operation)) {
            list.remove(operation);
            defaultSpecialEffectsController.applyContainerChanges(operation);
        }
    }

    private final void syncAnimations(List<? extends SpecialEffectsController.Operation> list) {
        Fragment fragment = ((SpecialEffectsController.Operation) CollectionsKt.last(list)).getFragment();
        for (SpecialEffectsController.Operation operation : list) {
            operation.getFragment().mAnimationInfo.mEnterAnim = fragment.mAnimationInfo.mEnterAnim;
            operation.getFragment().mAnimationInfo.mExitAnim = fragment.mAnimationInfo.mExitAnim;
            operation.getFragment().mAnimationInfo.mPopEnterAnim = fragment.mAnimationInfo.mPopEnterAnim;
            operation.getFragment().mAnimationInfo.mPopExitAnim = fragment.mAnimationInfo.mPopExitAnim;
        }
    }

    private final void startAnimations(List<AnimationInfo> list, List<SpecialEffectsController.Operation> list2, boolean z, Map<SpecialEffectsController.Operation, Boolean> map) {
        Context context = getContainer().getContext();
        List<AnimationInfo> arrayList = new ArrayList<>();
        boolean z2 = false;
        for (AnimationInfo next : list) {
            if (next.isVisibilityUnchanged()) {
                next.completeSpecialEffect();
            } else {
                Intrinsics.checkNotNullExpressionValue(context, "context");
                FragmentAnim.AnimationOrAnimator animation = next.getAnimation(context);
                if (animation == null) {
                    next.completeSpecialEffect();
                } else {
                    Animator animator = animation.animator;
                    if (animator == null) {
                        arrayList.add(next);
                    } else {
                        SpecialEffectsController.Operation operation = next.getOperation();
                        Fragment fragment = operation.getFragment();
                        if (Intrinsics.areEqual((Object) map.get(operation), (Object) true)) {
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Ignoring Animator set on " + fragment + " as this Fragment was involved in a Transition.");
                            }
                            next.completeSpecialEffect();
                        } else {
                            boolean z3 = operation.getFinalState() == SpecialEffectsController.Operation.State.GONE;
                            List<SpecialEffectsController.Operation> list3 = list2;
                            if (z3) {
                                list3.remove(operation);
                            }
                            View view = fragment.mView;
                            getContainer().startViewTransition(view);
                            View view2 = view;
                            SpecialEffectsController.Operation operation2 = operation;
                            animator.addListener(new DefaultSpecialEffectsController$startAnimations$1(this, view2, z3, operation, next));
                            animator.setTarget(view2);
                            animator.start();
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Animator from operation " + operation2 + " has started.");
                            }
                            next.getSignal().setOnCancelListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda5(animator, operation2));
                            z2 = true;
                        }
                    }
                }
            }
            Map<SpecialEffectsController.Operation, Boolean> map2 = map;
        }
        for (AnimationInfo animationInfo : arrayList) {
            SpecialEffectsController.Operation operation3 = animationInfo.getOperation();
            Fragment fragment2 = operation3.getFragment();
            if (z) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Transitions.");
                }
                animationInfo.completeSpecialEffect();
            } else if (z2) {
                if (FragmentManager.isLoggingEnabled(2)) {
                    Log.v(FragmentManager.TAG, "Ignoring Animation set on " + fragment2 + " as Animations cannot run alongside Animators.");
                }
                animationInfo.completeSpecialEffect();
            } else {
                View view3 = fragment2.mView;
                Intrinsics.checkNotNullExpressionValue(context, "context");
                FragmentAnim.AnimationOrAnimator animation2 = animationInfo.getAnimation(context);
                if (animation2 != null) {
                    Animation animation3 = animation2.animation;
                    if (animation3 != null) {
                        if (operation3.getFinalState() != SpecialEffectsController.Operation.State.REMOVED) {
                            view3.startAnimation(animation3);
                            animationInfo.completeSpecialEffect();
                        } else {
                            getContainer().startViewTransition(view3);
                            Animation endViewTransitionAnimation = new FragmentAnim.EndViewTransitionAnimation(animation3, getContainer(), view3);
                            endViewTransitionAnimation.setAnimationListener(new DefaultSpecialEffectsController$startAnimations$3(operation3, this, view3, animationInfo));
                            view3.startAnimation(endViewTransitionAnimation);
                            if (FragmentManager.isLoggingEnabled(2)) {
                                Log.v(FragmentManager.TAG, "Animation from operation " + operation3 + " has started.");
                            }
                        }
                        animationInfo.getSignal().setOnCancelListener(new DefaultSpecialEffectsController$$ExternalSyntheticLambda6(view3, this, animationInfo, operation3));
                    } else {
                        throw new IllegalStateException("Required value was null.".toString());
                    }
                } else {
                    throw new IllegalStateException("Required value was null.".toString());
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void startAnimations$lambda$3(Animator animator, SpecialEffectsController.Operation operation) {
        Intrinsics.checkNotNullParameter(operation, "$operation");
        animator.end();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animator from operation " + operation + " has been canceled.");
        }
    }

    /* access modifiers changed from: private */
    public static final void startAnimations$lambda$4(View view, DefaultSpecialEffectsController defaultSpecialEffectsController, AnimationInfo animationInfo, SpecialEffectsController.Operation operation) {
        Intrinsics.checkNotNullParameter(defaultSpecialEffectsController, "this$0");
        Intrinsics.checkNotNullParameter(animationInfo, "$animationInfo");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        view.clearAnimation();
        defaultSpecialEffectsController.getContainer().endViewTransition(view);
        animationInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Animation from operation " + operation + " has been cancelled.");
        }
    }

    private final Map<SpecialEffectsController.Operation, Boolean> startTransitions(List<TransitionInfo> list, List<SpecialEffectsController.Operation> list2, boolean z, SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2) {
        FragmentTransitionImpl fragmentTransitionImpl;
        View view;
        Iterable iterable;
        Object obj;
        Iterator<TransitionInfo> it;
        Object obj2;
        ArrayList arrayList;
        View view2;
        Object obj3;
        ArrayList arrayList2;
        Map<SpecialEffectsController.Operation, Boolean> map;
        Object obj4;
        Object obj5;
        View view3;
        Map<SpecialEffectsController.Operation, Boolean> map2;
        Rect rect;
        View view4;
        Pair pair;
        Collection collection;
        Collection collection2;
        Object obj6;
        FragmentTransitionImpl fragmentTransitionImpl2;
        Rect rect2;
        View view5;
        DefaultSpecialEffectsController defaultSpecialEffectsController = this;
        boolean z2 = z;
        SpecialEffectsController.Operation operation3 = operation;
        SpecialEffectsController.Operation operation4 = operation2;
        Map<SpecialEffectsController.Operation, Boolean> linkedHashMap = new LinkedHashMap<>();
        Iterable iterable2 = list;
        Collection arrayList3 = new ArrayList();
        for (Object next : iterable2) {
            if (!((TransitionInfo) next).isVisibilityUnchanged()) {
                arrayList3.add(next);
            }
        }
        Collection arrayList4 = new ArrayList();
        for (Object next2 : (List) arrayList3) {
            if (((TransitionInfo) next2).getHandlingImpl() != null) {
                arrayList4.add(next2);
            }
        }
        FragmentTransitionImpl fragmentTransitionImpl3 = null;
        for (TransitionInfo transitionInfo : (List) arrayList4) {
            FragmentTransitionImpl handlingImpl = transitionInfo.getHandlingImpl();
            if (fragmentTransitionImpl3 == null || handlingImpl == fragmentTransitionImpl3) {
                fragmentTransitionImpl3 = handlingImpl;
            } else {
                throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + transitionInfo.getOperation().getFragment() + " returned Transition " + transitionInfo.getTransition() + " which uses a different Transition type than other Fragments.").toString());
            }
        }
        if (fragmentTransitionImpl3 == null) {
            for (TransitionInfo next3 : list) {
                linkedHashMap.put(next3.getOperation(), false);
                next3.completeSpecialEffect();
            }
            return linkedHashMap;
        }
        View view6 = new View(getContainer().getContext());
        Rect rect3 = new Rect();
        ArrayList arrayList5 = new ArrayList();
        ArrayList arrayList6 = new ArrayList();
        ArrayMap arrayMap = new ArrayMap();
        boolean z3 = false;
        View view7 = null;
        loop4:
        while (true) {
            obj = null;
            for (TransitionInfo next4 : list) {
                if (!next4.hasSharedElementTransition() || operation3 == null || operation4 == null) {
                    Rect rect4 = rect3;
                    map2 = linkedHashMap;
                    view4 = view6;
                    rect = rect4;
                    arrayList5 = arrayList5;
                    fragmentTransitionImpl = fragmentTransitionImpl;
                    arrayList6 = arrayList6;
                    iterable = iterable;
                    view = view;
                    arrayMap = arrayMap;
                } else {
                    Object wrapTransitionInSet = fragmentTransitionImpl.wrapTransitionInSet(fragmentTransitionImpl.cloneTransition(next4.getSharedElementTransition()));
                    ArrayList<String> sharedElementSourceNames = operation2.getFragment().getSharedElementSourceNames();
                    Iterable iterable3 = iterable;
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames, "lastIn.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementSourceNames2 = operation.getFragment().getSharedElementSourceNames();
                    View view8 = view;
                    Intrinsics.checkNotNullExpressionValue(sharedElementSourceNames2, "firstOut.fragment.sharedElementSourceNames");
                    ArrayList<String> sharedElementTargetNames = operation.getFragment().getSharedElementTargetNames();
                    Map<SpecialEffectsController.Operation, Boolean> map3 = linkedHashMap;
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames, "firstOut.fragment.sharedElementTargetNames");
                    int size = sharedElementTargetNames.size();
                    View view9 = view6;
                    Rect rect5 = rect3;
                    int i = 0;
                    while (i < size) {
                        int i2 = size;
                        int indexOf = sharedElementSourceNames.indexOf(sharedElementTargetNames.get(i));
                        if (indexOf != -1) {
                            sharedElementSourceNames.set(indexOf, sharedElementSourceNames2.get(i));
                        }
                        i++;
                        size = i2;
                    }
                    ArrayList<String> sharedElementTargetNames2 = operation2.getFragment().getSharedElementTargetNames();
                    Intrinsics.checkNotNullExpressionValue(sharedElementTargetNames2, "lastIn.fragment.sharedElementTargetNames");
                    if (!z2) {
                        pair = TuplesKt.to(operation.getFragment().getExitTransitionCallback(), operation2.getFragment().getEnterTransitionCallback());
                    } else {
                        pair = TuplesKt.to(operation.getFragment().getEnterTransitionCallback(), operation2.getFragment().getExitTransitionCallback());
                    }
                    SharedElementCallback sharedElementCallback = (SharedElementCallback) pair.component1();
                    SharedElementCallback sharedElementCallback2 = (SharedElementCallback) pair.component2();
                    int size2 = sharedElementSourceNames.size();
                    int i3 = 0;
                    while (i3 < size2) {
                        arrayMap.put(sharedElementSourceNames.get(i3), sharedElementTargetNames2.get(i3));
                        i3++;
                        wrapTransitionInSet = wrapTransitionInSet;
                        size2 = size2;
                        fragmentTransitionImpl = fragmentTransitionImpl;
                    }
                    FragmentTransitionImpl fragmentTransitionImpl4 = fragmentTransitionImpl;
                    Object obj7 = wrapTransitionInSet;
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, ">>> entering view names <<<");
                        Iterator<String> it2 = sharedElementTargetNames2.iterator();
                        while (it2.hasNext()) {
                            Log.v(FragmentManager.TAG, "Name: " + it2.next());
                        }
                        Log.v(FragmentManager.TAG, ">>> exiting view names <<<");
                        Iterator<String> it3 = sharedElementSourceNames.iterator();
                        while (it3.hasNext()) {
                            Log.v(FragmentManager.TAG, "Name: " + it3.next());
                        }
                    }
                    ArrayMap arrayMap2 = new ArrayMap();
                    Map map4 = arrayMap2;
                    View view10 = operation.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view10, "firstOut.fragment.mView");
                    defaultSpecialEffectsController.findNamedViews(map4, view10);
                    Collection collection3 = sharedElementSourceNames;
                    arrayMap2.retainAll(collection3);
                    if (sharedElementCallback != null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            collection = collection3;
                            Log.v(FragmentManager.TAG, "Executing exit callback for operation " + operation3);
                        } else {
                            collection = collection3;
                        }
                        sharedElementCallback.onMapSharedElements(sharedElementSourceNames, map4);
                        int size3 = sharedElementSourceNames.size() - 1;
                        if (size3 >= 0) {
                            while (true) {
                                int i4 = size3 - 1;
                                String str = sharedElementSourceNames.get(size3);
                                View view11 = (View) arrayMap2.get(str);
                                if (view11 == null) {
                                    arrayMap.remove(str);
                                } else if (!Intrinsics.areEqual((Object) str, (Object) ViewCompat.getTransitionName(view11))) {
                                    arrayMap.put(ViewCompat.getTransitionName(view11), (String) arrayMap.remove(str));
                                }
                                if (i4 < 0) {
                                    break;
                                }
                                size3 = i4;
                            }
                        }
                    } else {
                        collection = collection3;
                        arrayMap.retainAll(arrayMap2.keySet());
                    }
                    ArrayMap arrayMap3 = new ArrayMap();
                    Map map5 = arrayMap3;
                    View view12 = operation2.getFragment().mView;
                    Intrinsics.checkNotNullExpressionValue(view12, "lastIn.fragment.mView");
                    defaultSpecialEffectsController.findNamedViews(map5, view12);
                    Collection collection4 = sharedElementTargetNames2;
                    arrayMap3.retainAll(collection4);
                    arrayMap3.retainAll(arrayMap.values());
                    if (sharedElementCallback2 != null) {
                        if (FragmentManager.isLoggingEnabled(2)) {
                            collection2 = collection4;
                            Log.v(FragmentManager.TAG, "Executing enter callback for operation " + operation4);
                        } else {
                            collection2 = collection4;
                        }
                        sharedElementCallback2.onMapSharedElements(sharedElementTargetNames2, map5);
                        int size4 = sharedElementTargetNames2.size() - 1;
                        if (size4 >= 0) {
                            while (true) {
                                int i5 = size4 - 1;
                                String str2 = sharedElementTargetNames2.get(size4);
                                View view13 = (View) arrayMap3.get(str2);
                                if (view13 == null) {
                                    Intrinsics.checkNotNullExpressionValue(str2, "name");
                                    String findKeyForValue = FragmentTransition.findKeyForValue(arrayMap, str2);
                                    if (findKeyForValue != null) {
                                        arrayMap.remove(findKeyForValue);
                                    }
                                } else if (!Intrinsics.areEqual((Object) str2, (Object) ViewCompat.getTransitionName(view13))) {
                                    Intrinsics.checkNotNullExpressionValue(str2, "name");
                                    String findKeyForValue2 = FragmentTransition.findKeyForValue(arrayMap, str2);
                                    if (findKeyForValue2 != null) {
                                        arrayMap.put(findKeyForValue2, ViewCompat.getTransitionName(view13));
                                    }
                                }
                                if (i5 < 0) {
                                    break;
                                }
                                size4 = i5;
                            }
                        }
                    } else {
                        collection2 = collection4;
                        FragmentTransition.retainValues(arrayMap, arrayMap3);
                    }
                    Set keySet = arrayMap.keySet();
                    Intrinsics.checkNotNullExpressionValue(keySet, "sharedElementNameMapping.keys");
                    defaultSpecialEffectsController.retainMatchingViews(arrayMap2, keySet);
                    Collection values = arrayMap.values();
                    Intrinsics.checkNotNullExpressionValue(values, "sharedElementNameMapping.values");
                    defaultSpecialEffectsController.retainMatchingViews(arrayMap3, values);
                    if (arrayMap.isEmpty()) {
                        arrayList5.clear();
                        arrayList6.clear();
                        rect3 = rect5;
                        iterable2 = iterable3;
                        view7 = view8;
                        linkedHashMap = map3;
                        view6 = view9;
                        fragmentTransitionImpl3 = fragmentTransitionImpl4;
                    } else {
                        FragmentTransition.callSharedElementStartEnd(operation2.getFragment(), operation.getFragment(), z2, arrayMap2, true);
                        OneShotPreDrawListener.add(getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda1(operation4, operation3, z2, arrayMap3));
                        arrayList5.addAll(arrayMap2.values());
                        if (!collection.isEmpty()) {
                            View view14 = (View) arrayMap2.get(sharedElementSourceNames.get(0));
                            obj6 = obj7;
                            fragmentTransitionImpl2 = fragmentTransitionImpl4;
                            fragmentTransitionImpl2.setEpicenter(obj6, view14);
                            view8 = view14;
                        } else {
                            obj6 = obj7;
                            fragmentTransitionImpl2 = fragmentTransitionImpl4;
                        }
                        arrayList6.addAll(arrayMap3.values());
                        if (!(!collection2.isEmpty()) || (view5 = (View) arrayMap3.get(sharedElementTargetNames2.get(0))) == null) {
                            rect2 = rect5;
                            view4 = view9;
                        } else {
                            rect2 = rect5;
                            OneShotPreDrawListener.add(getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda2(fragmentTransitionImpl2, view5, rect2));
                            view4 = view9;
                            z3 = true;
                        }
                        fragmentTransitionImpl2.setSharedElementTargets(obj6, view4, arrayList5);
                        ArrayList arrayList7 = arrayList6;
                        rect = rect2;
                        fragmentTransitionImpl2.scheduleRemoveTargets(obj6, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null, obj6, arrayList7);
                        map2 = map3;
                        map2.put(operation3, true);
                        map2.put(operation4, true);
                        arrayList5 = arrayList5;
                        obj = obj6;
                        arrayList6 = arrayList7;
                        iterable = iterable3;
                        arrayMap = arrayMap;
                        fragmentTransitionImpl = fragmentTransitionImpl2;
                        view = view8;
                    }
                }
                Rect rect6 = rect;
                view6 = view4;
                linkedHashMap = map2;
                rect3 = rect6;
            }
            break loop4;
        }
        Iterable iterable4 = iterable;
        View view15 = view;
        FragmentTransitionImpl fragmentTransitionImpl5 = fragmentTransitionImpl;
        ArrayMap arrayMap4 = arrayMap;
        ArrayList arrayList8 = arrayList6;
        ArrayList arrayList9 = arrayList5;
        Rect rect7 = rect3;
        Map<SpecialEffectsController.Operation, Boolean> map6 = linkedHashMap;
        View view16 = view6;
        Rect rect8 = rect7;
        ArrayList arrayList10 = new ArrayList();
        Iterator<TransitionInfo> it4 = list.iterator();
        Object obj8 = null;
        Object obj9 = null;
        while (it4.hasNext()) {
            TransitionInfo next5 = it4.next();
            if (next5.isVisibilityUnchanged()) {
                it = it4;
                map6.put(next5.getOperation(), false);
                next5.completeSpecialEffect();
                obj2 = obj;
            } else {
                it = it4;
                Object cloneTransition = fragmentTransitionImpl5.cloneTransition(next5.getTransition());
                SpecialEffectsController.Operation operation5 = next5.getOperation();
                boolean z4 = obj != null && (operation5 == operation3 || operation5 == operation4);
                if (cloneTransition == null) {
                    obj2 = obj;
                    if (!z4) {
                        map6.put(operation5, false);
                        next5.completeSpecialEffect();
                    }
                } else {
                    Object obj10 = obj;
                    ArrayList arrayList11 = new ArrayList();
                    Object obj11 = obj8;
                    View view17 = operation5.getFragment().mView;
                    Object obj12 = obj9;
                    Intrinsics.checkNotNullExpressionValue(view17, "operation.fragment.mView");
                    defaultSpecialEffectsController.captureTransitioningViews(arrayList11, view17);
                    if (z4) {
                        if (operation5 == operation3) {
                            arrayList11.removeAll(CollectionsKt.toSet(arrayList9));
                        } else {
                            arrayList11.removeAll(CollectionsKt.toSet(arrayList8));
                        }
                    }
                    if (arrayList11.isEmpty()) {
                        fragmentTransitionImpl5.addTarget(cloneTransition, view16);
                        obj3 = obj11;
                        view2 = view16;
                        arrayList = arrayList9;
                        arrayList2 = arrayList11;
                        map = map6;
                        obj4 = obj10;
                        obj5 = obj12;
                        List<SpecialEffectsController.Operation> list3 = list2;
                    } else {
                        fragmentTransitionImpl5.addTargets(cloneTransition, arrayList11);
                        SpecialEffectsController.Operation operation6 = operation5;
                        obj3 = obj11;
                        ArrayList arrayList12 = arrayList11;
                        view2 = view16;
                        obj4 = obj10;
                        obj5 = obj12;
                        arrayList = arrayList9;
                        map = map6;
                        fragmentTransitionImpl5.scheduleRemoveTargets(cloneTransition, cloneTransition, arrayList12, (Object) null, (ArrayList<View>) null, (Object) null, (ArrayList<View>) null);
                        if (operation6.getFinalState() == SpecialEffectsController.Operation.State.GONE) {
                            operation5 = operation6;
                            list2.remove(operation5);
                            arrayList2 = arrayList12;
                            ArrayList arrayList13 = new ArrayList(arrayList2);
                            arrayList13.remove(operation5.getFragment().mView);
                            fragmentTransitionImpl5.scheduleHideFragmentView(cloneTransition, operation5.getFragment().mView, arrayList13);
                            OneShotPreDrawListener.add(getContainer(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda3(arrayList2));
                        } else {
                            List<SpecialEffectsController.Operation> list4 = list2;
                            arrayList2 = arrayList12;
                            operation5 = operation6;
                        }
                    }
                    if (operation5.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                        arrayList10.addAll(arrayList2);
                        if (z3) {
                            fragmentTransitionImpl5.setEpicenter(cloneTransition, rect8);
                        }
                        view3 = view15;
                    } else {
                        view3 = view15;
                        fragmentTransitionImpl5.setEpicenter(cloneTransition, view3);
                    }
                    map.put(operation5, true);
                    if (next5.isOverlapAllowed()) {
                        Object mergeTransitionsTogether = fragmentTransitionImpl5.mergeTransitionsTogether(obj5, cloneTransition, (Object) null);
                        it4 = it;
                        obj9 = mergeTransitionsTogether;
                        obj = obj4;
                        map6 = map;
                        view15 = view3;
                        obj8 = obj3;
                        view16 = view2;
                        arrayList9 = arrayList;
                        defaultSpecialEffectsController = this;
                    } else {
                        obj9 = obj5;
                        obj = obj4;
                        map6 = map;
                        view15 = view3;
                        view16 = view2;
                        arrayList9 = arrayList;
                        defaultSpecialEffectsController = this;
                        obj8 = fragmentTransitionImpl5.mergeTransitionsTogether(obj3, cloneTransition, (Object) null);
                        it4 = it;
                    }
                }
            }
            it4 = it;
            obj = obj2;
        }
        ArrayList arrayList14 = arrayList9;
        Object obj13 = obj;
        Map<SpecialEffectsController.Operation, Boolean> map7 = map6;
        Object mergeTransitionsInSequence = fragmentTransitionImpl5.mergeTransitionsInSequence(obj9, obj8, obj13);
        if (mergeTransitionsInSequence == null) {
            return map7;
        }
        Collection arrayList15 = new ArrayList();
        for (Object next6 : iterable4) {
            if (!((TransitionInfo) next6).isVisibilityUnchanged()) {
                arrayList15.add(next6);
            }
        }
        for (TransitionInfo transitionInfo2 : (List) arrayList15) {
            Object transition = transitionInfo2.getTransition();
            SpecialEffectsController.Operation operation7 = transitionInfo2.getOperation();
            boolean z5 = obj13 != null && (operation7 == operation3 || operation7 == operation4);
            if (transition != null || z5) {
                if (!ViewCompat.isLaidOut(getContainer())) {
                    if (FragmentManager.isLoggingEnabled(2)) {
                        Log.v(FragmentManager.TAG, "SpecialEffectsController: Container " + getContainer() + " has not been laid out. Completing operation " + operation7);
                    }
                    transitionInfo2.completeSpecialEffect();
                } else {
                    fragmentTransitionImpl5.setListenerForTransitionEnd(transitionInfo2.getOperation().getFragment(), mergeTransitionsInSequence, transitionInfo2.getSignal(), new DefaultSpecialEffectsController$$ExternalSyntheticLambda4(transitionInfo2, operation7));
                }
            }
        }
        if (!ViewCompat.isLaidOut(getContainer())) {
            return map7;
        }
        List list5 = arrayList10;
        FragmentTransition.setViewVisibility(list5, 4);
        ArrayList<String> prepareSetNameOverridesReordered = fragmentTransitionImpl5.prepareSetNameOverridesReordered(arrayList8);
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, ">>>>> Beginning transition <<<<<");
            Log.v(FragmentManager.TAG, ">>>>> SharedElementFirstOutViews <<<<<");
            Iterator it5 = arrayList14.iterator();
            while (it5.hasNext()) {
                Object next7 = it5.next();
                Intrinsics.checkNotNullExpressionValue(next7, "sharedElementFirstOutViews");
                View view18 = (View) next7;
                Log.v(FragmentManager.TAG, "View: " + view18 + " Name: " + ViewCompat.getTransitionName(view18));
            }
            Log.v(FragmentManager.TAG, ">>>>> SharedElementLastInViews <<<<<");
            Iterator it6 = arrayList8.iterator();
            while (it6.hasNext()) {
                Object next8 = it6.next();
                Intrinsics.checkNotNullExpressionValue(next8, "sharedElementLastInViews");
                View view19 = (View) next8;
                Log.v(FragmentManager.TAG, "View: " + view19 + " Name: " + ViewCompat.getTransitionName(view19));
            }
        }
        fragmentTransitionImpl5.beginDelayedTransition(getContainer(), mergeTransitionsInSequence);
        fragmentTransitionImpl5.setNameOverridesReordered(getContainer(), arrayList14, arrayList8, prepareSetNameOverridesReordered, arrayMap4);
        FragmentTransition.setViewVisibility(list5, 0);
        fragmentTransitionImpl5.swapSharedElementTargets(obj13, arrayList14, arrayList8);
        return map7;
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$9(SpecialEffectsController.Operation operation, SpecialEffectsController.Operation operation2, boolean z, ArrayMap arrayMap) {
        Intrinsics.checkNotNullParameter(arrayMap, "$lastInViews");
        FragmentTransition.callSharedElementStartEnd(operation.getFragment(), operation2.getFragment(), z, arrayMap, false);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$10(FragmentTransitionImpl fragmentTransitionImpl, View view, Rect rect) {
        Intrinsics.checkNotNullParameter(fragmentTransitionImpl, "$impl");
        Intrinsics.checkNotNullParameter(rect, "$lastInEpicenterRect");
        fragmentTransitionImpl.getBoundsOnScreen(view, rect);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$11(ArrayList arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "$transitioningViews");
        FragmentTransition.setViewVisibility(arrayList, 4);
    }

    /* access modifiers changed from: private */
    public static final void startTransitions$lambda$14$lambda$13(TransitionInfo transitionInfo, SpecialEffectsController.Operation operation) {
        Intrinsics.checkNotNullParameter(transitionInfo, "$transitionInfo");
        Intrinsics.checkNotNullParameter(operation, "$operation");
        transitionInfo.completeSpecialEffect();
        if (FragmentManager.isLoggingEnabled(2)) {
            Log.v(FragmentManager.TAG, "Transition for operation " + operation + " has completed");
        }
    }

    private final void retainMatchingViews(ArrayMap<String, View> arrayMap, Collection<String> collection) {
        Set<Map.Entry<String, View>> entrySet = arrayMap.entrySet();
        Intrinsics.checkNotNullExpressionValue(entrySet, "entries");
        CollectionsKt.retainAll(entrySet, new DefaultSpecialEffectsController$retainMatchingViews$1(collection));
    }

    private final void captureTransitioningViews(ArrayList<View> arrayList, View view) {
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (!ViewGroupCompat.isTransitionGroup(viewGroup)) {
                int childCount = viewGroup.getChildCount();
                for (int i = 0; i < childCount; i++) {
                    View childAt = viewGroup.getChildAt(i);
                    if (childAt.getVisibility() == 0) {
                        Intrinsics.checkNotNullExpressionValue(childAt, "child");
                        captureTransitioningViews(arrayList, childAt);
                    }
                }
            } else if (!arrayList.contains(view)) {
                arrayList.add(view);
            }
        } else if (!arrayList.contains(view)) {
            arrayList.add(view);
        }
    }

    private final void findNamedViews(Map<String, View> map, View view) {
        String transitionName = ViewCompat.getTransitionName(view);
        if (transitionName != null) {
            map.put(transitionName, view);
        }
        if (view instanceof ViewGroup) {
            ViewGroup viewGroup = (ViewGroup) view;
            int childCount = viewGroup.getChildCount();
            for (int i = 0; i < childCount; i++) {
                View childAt = viewGroup.getChildAt(i);
                if (childAt.getVisibility() == 0) {
                    Intrinsics.checkNotNullExpressionValue(childAt, "child");
                    findNamedViews(map, childAt);
                }
            }
        }
    }

    private final void applyContainerChanges(SpecialEffectsController.Operation operation) {
        View view = operation.getFragment().mView;
        SpecialEffectsController.Operation.State finalState = operation.getFinalState();
        Intrinsics.checkNotNullExpressionValue(view, "view");
        finalState.applyState(view);
    }

    @Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\b\u0012\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0006\u0010\u000e\u001a\u00020\u000fR\u0011\u0010\u0007\u001a\u00020\b8F¢\u0006\u0006\u001a\u0004\b\u0007\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0010"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;)V", "isVisibilityUnchanged", "", "()Z", "getOperation", "()Landroidx/fragment/app/SpecialEffectsController$Operation;", "getSignal", "()Landroidx/core/os/CancellationSignal;", "completeSpecialEffect", "", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static class SpecialEffectsInfo {
        private final SpecialEffectsController.Operation operation;
        private final CancellationSignal signal;

        public SpecialEffectsInfo(SpecialEffectsController.Operation operation2, CancellationSignal cancellationSignal) {
            Intrinsics.checkNotNullParameter(operation2, "operation");
            Intrinsics.checkNotNullParameter(cancellationSignal, "signal");
            this.operation = operation2;
            this.signal = cancellationSignal;
        }

        public final SpecialEffectsController.Operation getOperation() {
            return this.operation;
        }

        public final CancellationSignal getSignal() {
            return this.signal;
        }

        public final boolean isVisibilityUnchanged() {
            SpecialEffectsController.Operation.State.Companion companion = SpecialEffectsController.Operation.State.Companion;
            View view = this.operation.getFragment().mView;
            Intrinsics.checkNotNullExpressionValue(view, "operation.fragment.mView");
            SpecialEffectsController.Operation.State asOperationState = companion.asOperationState(view);
            SpecialEffectsController.Operation.State finalState = this.operation.getFinalState();
            return asOperationState == finalState || !(asOperationState == SpecialEffectsController.Operation.State.VISIBLE || finalState == SpecialEffectsController.Operation.State.VISIBLE);
        }

        public final void completeSpecialEffect() {
            this.operation.completeSpecialEffect(this.signal);
        }
    }

    @Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0010\u0010\f\u001a\u0004\u0018\u00010\n2\u0006\u0010\r\u001a\u00020\u000eR\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0004¢\u0006\u0002\n\u0000¨\u0006\u000f"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$AnimationInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "isPop", "", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;Z)V", "animation", "Landroidx/fragment/app/FragmentAnim$AnimationOrAnimator;", "isAnimLoaded", "getAnimation", "context", "Landroid/content/Context;", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static final class AnimationInfo extends SpecialEffectsInfo {
        private FragmentAnim.AnimationOrAnimator animation;
        private boolean isAnimLoaded;
        private final boolean isPop;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public AnimationInfo(SpecialEffectsController.Operation operation, CancellationSignal cancellationSignal, boolean z) {
            super(operation, cancellationSignal);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(cancellationSignal, "signal");
            this.isPop = z;
        }

        public final FragmentAnim.AnimationOrAnimator getAnimation(Context context) {
            Intrinsics.checkNotNullParameter(context, "context");
            if (this.isAnimLoaded) {
                return this.animation;
            }
            FragmentAnim.AnimationOrAnimator loadAnimation = FragmentAnim.loadAnimation(context, getOperation().getFragment(), getOperation().getFinalState() == SpecialEffectsController.Operation.State.VISIBLE, this.isPop);
            this.animation = loadAnimation;
            this.isAnimLoaded = true;
            return loadAnimation;
        }
    }

    @Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0006\b\u0002\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0002\u0010\tJ\u0014\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\u0010\u0014\u001a\u0004\u0018\u00010\u0011H\u0002J\u0006\u0010\u0016\u001a\u00020\u0007R\u0013\u0010\n\u001a\u0004\u0018\u00010\u000b8F¢\u0006\u0006\u001a\u0004\b\f\u0010\rR\u0011\u0010\u000e\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013¨\u0006\u0017"}, d2 = {"Landroidx/fragment/app/DefaultSpecialEffectsController$TransitionInfo;", "Landroidx/fragment/app/DefaultSpecialEffectsController$SpecialEffectsInfo;", "operation", "Landroidx/fragment/app/SpecialEffectsController$Operation;", "signal", "Landroidx/core/os/CancellationSignal;", "isPop", "", "providesSharedElementTransition", "(Landroidx/fragment/app/SpecialEffectsController$Operation;Landroidx/core/os/CancellationSignal;ZZ)V", "handlingImpl", "Landroidx/fragment/app/FragmentTransitionImpl;", "getHandlingImpl", "()Landroidx/fragment/app/FragmentTransitionImpl;", "isOverlapAllowed", "()Z", "sharedElementTransition", "", "getSharedElementTransition", "()Ljava/lang/Object;", "transition", "getTransition", "hasSharedElementTransition", "fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DefaultSpecialEffectsController.kt */
    private static final class TransitionInfo extends SpecialEffectsInfo {
        private final boolean isOverlapAllowed;
        private final Object sharedElementTransition;
        private final Object transition;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public TransitionInfo(SpecialEffectsController.Operation operation, CancellationSignal cancellationSignal, boolean z, boolean z2) {
            super(operation, cancellationSignal);
            Object obj;
            boolean z3;
            Object obj2;
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(cancellationSignal, "signal");
            if (operation.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                Fragment fragment = operation.getFragment();
                obj = z ? fragment.getReenterTransition() : fragment.getEnterTransition();
            } else {
                Fragment fragment2 = operation.getFragment();
                obj = z ? fragment2.getReturnTransition() : fragment2.getExitTransition();
            }
            this.transition = obj;
            if (operation.getFinalState() == SpecialEffectsController.Operation.State.VISIBLE) {
                z3 = z ? operation.getFragment().getAllowReturnTransitionOverlap() : operation.getFragment().getAllowEnterTransitionOverlap();
            } else {
                z3 = true;
            }
            this.isOverlapAllowed = z3;
            if (z2) {
                obj2 = z ? operation.getFragment().getSharedElementReturnTransition() : operation.getFragment().getSharedElementEnterTransition();
            } else {
                obj2 = null;
            }
            this.sharedElementTransition = obj2;
        }

        public final Object getTransition() {
            return this.transition;
        }

        public final boolean isOverlapAllowed() {
            return this.isOverlapAllowed;
        }

        public final Object getSharedElementTransition() {
            return this.sharedElementTransition;
        }

        public final boolean hasSharedElementTransition() {
            return this.sharedElementTransition != null;
        }

        public final FragmentTransitionImpl getHandlingImpl() {
            FragmentTransitionImpl handlingImpl = getHandlingImpl(this.transition);
            FragmentTransitionImpl handlingImpl2 = getHandlingImpl(this.sharedElementTransition);
            if (handlingImpl == null || handlingImpl2 == null || handlingImpl == handlingImpl2) {
                return handlingImpl == null ? handlingImpl2 : handlingImpl;
            }
            throw new IllegalArgumentException(("Mixing framework transitions and AndroidX transitions is not allowed. Fragment " + getOperation().getFragment() + " returned Transition " + this.transition + " which uses a different Transition  type than its shared element transition " + this.sharedElementTransition).toString());
        }

        private final FragmentTransitionImpl getHandlingImpl(Object obj) {
            if (obj == null) {
                return null;
            }
            if (FragmentTransition.PLATFORM_IMPL != null && FragmentTransition.PLATFORM_IMPL.canHandle(obj)) {
                return FragmentTransition.PLATFORM_IMPL;
            }
            if (FragmentTransition.SUPPORT_IMPL != null && FragmentTransition.SUPPORT_IMPL.canHandle(obj)) {
                return FragmentTransition.SUPPORT_IMPL;
            }
            throw new IllegalArgumentException("Transition " + obj + " for fragment " + getOperation().getFragment() + " is not a valid framework Transition or AndroidX Transition");
        }
    }
}
