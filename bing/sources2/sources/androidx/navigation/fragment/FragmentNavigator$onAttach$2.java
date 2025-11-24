package androidx.navigation.fragment;

import android.util.Log;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.navigation.NavBackStackEntry;
import androidx.navigation.NavigatorState;
import java.util.List;
import java.util.ListIterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0018\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\u0018\u0010\b\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0016J\b\u0010\t\u001a\u00020\u0003H\u0016¨\u0006\n"}, d2 = {"androidx/navigation/fragment/FragmentNavigator$onAttach$2", "Landroidx/fragment/app/FragmentManager$OnBackStackChangedListener;", "onBackStackChangeCommitted", "", "fragment", "Landroidx/fragment/app/Fragment;", "pop", "", "onBackStackChangeStarted", "onBackStackChanged", "navigation-fragment_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* compiled from: FragmentNavigator.kt */
public final class FragmentNavigator$onAttach$2 implements FragmentManager.OnBackStackChangedListener {
    final /* synthetic */ NavigatorState $state;
    final /* synthetic */ FragmentNavigator this$0;

    public void onBackStackChanged() {
    }

    FragmentNavigator$onAttach$2(NavigatorState navigatorState, FragmentNavigator fragmentNavigator) {
        this.$state = navigatorState;
        this.this$0 = fragmentNavigator;
    }

    public void onBackStackChangeStarted(Fragment fragment, boolean z) {
        Object obj;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (z) {
            List list = (List) this.$state.getBackStack().getValue();
            ListIterator listIterator = list.listIterator(list.size());
            while (true) {
                if (!listIterator.hasPrevious()) {
                    obj = null;
                    break;
                }
                obj = listIterator.previous();
                if (Intrinsics.areEqual((Object) ((NavBackStackEntry) obj).getId(), (Object) fragment.getTag())) {
                    break;
                }
            }
            NavBackStackEntry navBackStackEntry = (NavBackStackEntry) obj;
            if (FragmentManager.isLoggingEnabled(2)) {
                Log.v("FragmentNavigator", "OnBackStackChangedStarted for fragment " + fragment + " associated with entry " + navBackStackEntry);
            }
            if (navBackStackEntry != null) {
                this.$state.prepareForTransition(navBackStackEntry);
            }
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: kotlin.Pair} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: kotlin.Pair} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v2, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: kotlin.Pair} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v6, resolved type: kotlin.Pair} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void onBackStackChangeCommitted(androidx.fragment.app.Fragment r11, boolean r12) {
        /*
            r10 = this;
            java.lang.String r0 = "fragment"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r11, r0)
            androidx.navigation.NavigatorState r0 = r10.$state
            kotlinx.coroutines.flow.StateFlow r0 = r0.getBackStack()
            java.lang.Object r0 = r0.getValue()
            java.util.Collection r0 = (java.util.Collection) r0
            androidx.navigation.NavigatorState r1 = r10.$state
            kotlinx.coroutines.flow.StateFlow r1 = r1.getTransitionsInProgress()
            java.lang.Object r1 = r1.getValue()
            java.lang.Iterable r1 = (java.lang.Iterable) r1
            java.util.List r0 = kotlin.collections.CollectionsKt.plus(r0, r1)
            int r1 = r0.size()
            java.util.ListIterator r0 = r0.listIterator(r1)
        L_0x0029:
            boolean r1 = r0.hasPrevious()
            r2 = 0
            if (r1 == 0) goto L_0x0046
            java.lang.Object r1 = r0.previous()
            r3 = r1
            androidx.navigation.NavBackStackEntry r3 = (androidx.navigation.NavBackStackEntry) r3
            java.lang.String r3 = r3.getId()
            java.lang.String r4 = r11.getTag()
            boolean r3 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r3, (java.lang.Object) r4)
            if (r3 == 0) goto L_0x0029
            goto L_0x0047
        L_0x0046:
            r1 = r2
        L_0x0047:
            androidx.navigation.NavBackStackEntry r1 = (androidx.navigation.NavBackStackEntry) r1
            r0 = 1
            r3 = 0
            if (r12 == 0) goto L_0x0061
            androidx.navigation.fragment.FragmentNavigator r4 = r10.this$0
            java.util.List r4 = r4.getPendingOps$navigation_fragment_release()
            boolean r4 = r4.isEmpty()
            if (r4 == 0) goto L_0x0061
            boolean r4 = r11.isRemoving()
            if (r4 == 0) goto L_0x0061
            r4 = r0
            goto L_0x0062
        L_0x0061:
            r4 = r3
        L_0x0062:
            androidx.navigation.fragment.FragmentNavigator r5 = r10.this$0
            java.util.List r5 = r5.getPendingOps$navigation_fragment_release()
            java.lang.Iterable r5 = (java.lang.Iterable) r5
            java.util.Iterator r5 = r5.iterator()
        L_0x006e:
            boolean r6 = r5.hasNext()
            if (r6 == 0) goto L_0x008a
            java.lang.Object r6 = r5.next()
            r7 = r6
            kotlin.Pair r7 = (kotlin.Pair) r7
            java.lang.Object r7 = r7.getFirst()
            java.lang.String r8 = r11.getTag()
            boolean r7 = kotlin.jvm.internal.Intrinsics.areEqual((java.lang.Object) r7, (java.lang.Object) r8)
            if (r7 == 0) goto L_0x006e
            r2 = r6
        L_0x008a:
            kotlin.Pair r2 = (kotlin.Pair) r2
            if (r2 == 0) goto L_0x0097
            androidx.navigation.fragment.FragmentNavigator r5 = r10.this$0
            java.util.List r5 = r5.getPendingOps$navigation_fragment_release()
            r5.remove(r2)
        L_0x0097:
            java.lang.String r5 = "OnBackStackChangedCommitted for fragment "
            java.lang.String r6 = "FragmentNavigator"
            r7 = 2
            if (r4 != 0) goto L_0x00be
            boolean r8 = androidx.fragment.app.FragmentManager.isLoggingEnabled(r7)
            if (r8 == 0) goto L_0x00be
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            r8.<init>(r5)
            java.lang.StringBuilder r8 = r8.append(r11)
            java.lang.String r9 = " associated with entry "
            java.lang.StringBuilder r8 = r8.append(r9)
            java.lang.StringBuilder r8 = r8.append(r1)
            java.lang.String r8 = r8.toString()
            android.util.Log.v(r6, r8)
        L_0x00be:
            if (r2 == 0) goto L_0x00cd
            java.lang.Object r2 = r2.getSecond()
            java.lang.Boolean r2 = (java.lang.Boolean) r2
            boolean r2 = r2.booleanValue()
            if (r2 != r0) goto L_0x00cd
            goto L_0x00ce
        L_0x00cd:
            r0 = r3
        L_0x00ce:
            if (r12 != 0) goto L_0x00f4
            if (r0 != 0) goto L_0x00f4
            if (r1 == 0) goto L_0x00d5
            goto L_0x00f4
        L_0x00d5:
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            java.lang.String r0 = "The fragment "
            r12.<init>(r0)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = " is unknown to the FragmentNavigator. Please use the navigate() function to add fragments to the FragmentNavigator managed FragmentManager."
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            java.lang.IllegalArgumentException r12 = new java.lang.IllegalArgumentException
            java.lang.String r11 = r11.toString()
            r12.<init>(r11)
            throw r12
        L_0x00f4:
            if (r1 == 0) goto L_0x012a
            androidx.navigation.fragment.FragmentNavigator r12 = r10.this$0
            androidx.navigation.NavigatorState r0 = r10.$state
            r12.attachClearViewModel$navigation_fragment_release(r11, r1, r0)
            if (r4 == 0) goto L_0x012a
            boolean r12 = androidx.fragment.app.FragmentManager.isLoggingEnabled(r7)
            if (r12 == 0) goto L_0x0125
            java.lang.StringBuilder r12 = new java.lang.StringBuilder
            r12.<init>(r5)
            java.lang.StringBuilder r11 = r12.append(r11)
            java.lang.String r12 = " popping associated entry "
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.StringBuilder r11 = r11.append(r1)
            java.lang.String r12 = " via system back"
            java.lang.StringBuilder r11 = r11.append(r12)
            java.lang.String r11 = r11.toString()
            android.util.Log.v(r6, r11)
        L_0x0125:
            androidx.navigation.NavigatorState r11 = r10.$state
            r11.popWithTransition(r1, r3)
        L_0x012a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.navigation.fragment.FragmentNavigator$onAttach$2.onBackStackChangeCommitted(androidx.fragment.app.Fragment, boolean):void");
    }
}
