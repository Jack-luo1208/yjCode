function useSyncExternalStoreWithSelector(arg0, arg1, arg2, arg3, arg4) {
  let tmp3;
  let tmp4;
  closure_129_0 = arg1;
  closure_129_1 = arg2;
  closure_129_2 = arg3;
  closure_129_3 = arg4;
  const ref = closure_1_2().useRef(null);
  if (ref.current >= null) {
    const obj = { hasValue: false, value: null };
    closure_129_4 = obj;
    ref.current = obj;
  } else {
    closure_129_4 = ref.current;
  }
  const items = [, , , ];
  items[0] = arg1;
  items[1] = arg2;
  items[2] = arg3;
  items[3] = arg4;
  const memo = closure_1_2().useMemo(() => { /* body not rendered: F9104 */ }, items);
  [tmp3, tmp4] = memo;
  const syncExternalStore = closure_1_2().useSyncExternalStore(arg0, tmp3, tmp4);
  closure_129_5 = syncExternalStore;
  const items1 = [];
  items1[0] = syncExternalStore;
  const effect = closure_1_2().useEffect(() => { /* body not rendered: F9105 */ }, items1);
  const debugValue = closure_1_2().useDebugValue(syncExternalStore);
  return syncExternalStore;
}
