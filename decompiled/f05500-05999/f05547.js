function useFocusedListenersChildrenAdapter(arg0) {
  const navigation = arg0.navigation;
  closure_129_0 = navigation;
  const focusedListeners = arg0.focusedListeners;
  closure_129_1 = focusedListeners;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  const addListener = closure_1_2().use(closure_1_3.NavigationBuilderContext).addListener;
  closure_129_2 = addListener;
  const items = [, ];
  items[0] = focusedListeners;
  items[1] = navigation;
  const obj = closure_1_2();
  const callback = obj.useCallback(function() { /* body not rendered: F8945 */ }, items);
  closure_129_3 = callback;
  const items1 = [, ];
  items1[0] = addListener;
  items1[1] = callback;
  const obj2 = closure_1_2();
  const effect = obj2.useEffect(() => { /* body not rendered: F8946 */ }, items1);
}
