function LinkPreviewContextProvider(arg0) {
  let tmp2;
  closure_0 = undefined;
  closure_1 = undefined;
  const children = arg0.children;
  const state = closure_3().useState(closure_6);
  [tmp2] = state;
  const syncExternalStore = closure_3().useSyncExternalStore(tmp2.subscribe, tmp2.getSnapshot, tmp2.getSnapshot);
  const items = [];
  items[0] = tmp2;
  const callback = closure_3().useCallback(() => { /* body not rendered: F9210 */ }, items);
  closure_1 = callback;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = tmp2;
  const effect = closure_3().useEffect(() => { /* body not rendered: F9211 */ }, items1);
  const obj = { value: { isStackAnimationDisabled: syncExternalStore !== undefined, openPreviewKey: syncExternalStore, getOpenPreviewKey: tmp2.getSnapshot, setOpenPreviewKey: callback }, children };
  return closure_2().jsx(closure_5.Provider, obj);
}
