package androidx.navigation.fragment;

import androidx.lifecycle.LifecycleEventObserver;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016¨\u0006\b"}, d2 = {"androidx/navigation/fragment/DialogFragmentNavigator$observer$1", "Landroidx/lifecycle/LifecycleEventObserver;", "onStateChanged", "", "source", "Landroidx/lifecycle/LifecycleOwner;", "event", "Landroidx/lifecycle/Lifecycle$Event;", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: DialogFragmentNavigator.kt */
public final class DialogFragmentNavigator$observer$1 implements LifecycleEventObserver {
    final /* synthetic */ DialogFragmentNavigator this$0;

    @Metadata(k = 3, mv = {1, 8, 0}, xi = 48)
    /* compiled from: DialogFragmentNavigator.kt */
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                androidx.lifecycle.Lifecycle$Event[] r0 = androidx.lifecycle.Lifecycle.Event.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_CREATE     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_RESUME     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_STOP     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                androidx.lifecycle.Lifecycle$Event r1 = androidx.lifecycle.Lifecycle.Event.ON_DESTROY     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                $EnumSwitchMapping$0 = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.DialogFragmentNavigator$observer$1.WhenMappings.<clinit>():void");
        }
    }

    DialogFragmentNavigator$observer$1(DialogFragmentNavigator dialogFragmentNavigator) {
        this.this$0 = dialogFragmentNavigator;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v9, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v10, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v8, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v1, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v21, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v17, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v5, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v23, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v24, resolved type: androidx.navigation.NavBackStackEntry} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onStateChanged(androidx.lifecycle.LifecycleOwner r5, androidx.lifecycle.Lifecycle.Event r6) {
        /*
            r4 = this;
            java.lang.String r0 = "source"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r5, r0)
            java.lang.String r0 = "event"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            int[] r0 = androidx.navigation.fragment.DialogFragmentNavigator$observer$1.WhenMappings.$EnumSwitchMapping$0
            int r6 = r6.ordinal()
            r6 = r0[r6]
            r0 = 1
            r1 = 0
            if (r6 == r0) goto L_0x0126
            r0 = 2
            r2 = 0
            if (r6 == r0) goto L_0x00e5
            r0 = 3
            if (r6 == r0) goto L_0x006e
            r0 = 4
            if (r6 == r0) goto L_0x0022
            goto L_0x016a
        L_0x0022:
            androidx.fragment.app.DialogFragment r5 = (androidx.fragment.app.DialogFragment) r5
            androidx.navigation.fragment.DialogFragmentNavigator r6 = r4.this$0
            androidx.navigation.NavigatorState r6 = r6.getState()
            kotlinx.coroutines.flow.StateFlow r6 = r6.getTransitionsInProgress()
            java.lang.Object r6 = r6.getValue()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x0038:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0055
            java.lang.Object r0 = r6.next()
            r1 = r0
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            java.lang.String r1 = r1.getId()
            java.lang.String r3 = r5.getTag()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r1, (java.lang.Object) r3)
            if (r1 == 0) goto L_0x0038
            r2 = r0
            goto L_0x0038
        L_0x0055:
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            if (r2 == 0) goto L_0x0062
            androidx.navigation.fragment.DialogFragmentNavigator r6 = r4.this$0
            androidx.navigation.NavigatorState r6 = r6.getState()
            r6.markTransitionComplete(r2)
        L_0x0062:
            androidx.lifecycle.Lifecycle r5 = r5.getLifecycle()
            r6 = r4
            androidx.lifecycle.LifecycleObserver r6 = (androidx.lifecycle.LifecycleObserver) r6
            r5.removeObserver(r6)
            goto L_0x016a
        L_0x006e:
            androidx.fragment.app.DialogFragment r5 = (androidx.fragment.app.DialogFragment) r5
            android.app.Dialog r6 = r5.requireDialog()
            boolean r6 = r6.isShowing()
            if (r6 != 0) goto L_0x016a
            androidx.navigation.fragment.DialogFragmentNavigator r6 = r4.this$0
            androidx.navigation.NavigatorState r6 = r6.getState()
            kotlinx.coroutines.flow.StateFlow r6 = r6.getBackStack()
            java.lang.Object r6 = r6.getValue()
            java.util.List r6 = (java.util.List) r6
            int r0 = r6.size()
            java.util.ListIterator r0 = r6.listIterator(r0)
        L_0x0092:
            boolean r2 = r0.hasPrevious()
            if (r2 == 0) goto L_0x00b1
            java.lang.Object r2 = r0.previous()
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = r5.getTag()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r2, (java.lang.Object) r3)
            if (r2 == 0) goto L_0x0092
            int r0 = r0.nextIndex()
            goto L_0x00b2
        L_0x00b1:
            r0 = -1
        L_0x00b2:
            java.lang.Object r2 = kotlin.collections.CollectionsKt.getOrNull(r6, r0)
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            java.lang.Object r6 = kotlin.collections.CollectionsKt.lastOrNull(r6)
            boolean r6 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r6, (java.lang.Object) r2)
            if (r6 != 0) goto L_0x00dc
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r3 = "Dialog "
            r6.<init>(r3)
            java.lang.StringBuilder r5 = r6.append(r5)
            java.lang.String r6 = " was dismissed while it was not the top of the back stack, popping all dialogs above this dismissed dialog"
            java.lang.StringBuilder r5 = r5.append(r6)
            java.lang.String r5 = r5.toString()
            java.lang.String r6 = "DialogFragmentNavigator"
            android.util.Log.i(r6, r5)
        L_0x00dc:
            if (r2 == 0) goto L_0x016a
            androidx.navigation.fragment.DialogFragmentNavigator r5 = r4.this$0
            r5.popWithTransition(r0, r2, r1)
            goto L_0x016a
        L_0x00e5:
            androidx.fragment.app.DialogFragment r5 = (androidx.fragment.app.DialogFragment) r5
            androidx.navigation.fragment.DialogFragmentNavigator r6 = r4.this$0
            androidx.navigation.NavigatorState r6 = r6.getState()
            kotlinx.coroutines.flow.StateFlow r6 = r6.getTransitionsInProgress()
            java.lang.Object r6 = r6.getValue()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.Iterator r6 = r6.iterator()
        L_0x00fb:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L_0x0118
            java.lang.Object r0 = r6.next()
            r1 = r0
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            java.lang.String r1 = r1.getId()
            java.lang.String r3 = r5.getTag()
            boolean r1 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r1, (java.lang.Object) r3)
            if (r1 == 0) goto L_0x00fb
            r2 = r0
            goto L_0x00fb
        L_0x0118:
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            if (r2 == 0) goto L_0x016a
            androidx.navigation.fragment.DialogFragmentNavigator r5 = r4.this$0
            androidx.navigation.NavigatorState r5 = r5.getState()
            r5.markTransitionComplete(r2)
            goto L_0x016a
        L_0x0126:
            androidx.fragment.app.DialogFragment r5 = (androidx.fragment.app.DialogFragment) r5
            androidx.navigation.fragment.DialogFragmentNavigator r6 = r4.this$0
            androidx.navigation.NavigatorState r6 = r6.getState()
            kotlinx.coroutines.flow.StateFlow r6 = r6.getBackStack()
            java.lang.Object r6 = r6.getValue()
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            boolean r2 = r6 instanceof java.util.Collection
            if (r2 == 0) goto L_0x0147
            r2 = r6
            java.util.Collection r2 = (java.util.Collection) r2
            boolean r2 = r2.isEmpty()
            if (r2 == 0) goto L_0x0147
        L_0x0145:
            r0 = r1
            goto L_0x0165
        L_0x0147:
            java.util.Iterator r6 = r6.iterator()
        L_0x014b:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L_0x0145
            java.lang.Object r2 = r6.next()
            androidx.navigation.NavBackStackEntry r2 = (androidx.navigation.NavBackStackEntry) r2
            java.lang.String r2 = r2.getId()
            java.lang.String r3 = r5.getTag()
            boolean r2 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r2, (java.lang.Object) r3)
            if (r2 == 0) goto L_0x014b
        L_0x0165:
            if (r0 != 0) goto L_0x016a
            r5.dismiss()
        L_0x016a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.DialogFragmentNavigator$observer$1.onStateChanged(androidx.lifecycle.LifecycleOwner, androidx.lifecycle.Lifecycle$Event):void");
    }
}
