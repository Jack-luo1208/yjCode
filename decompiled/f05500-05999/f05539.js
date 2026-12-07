function useEventEmitter(arg0) {
  closure_129_0 = arg0;
  const defaultResult = closure_1_3.default(() => { /* body not rendered: F8934 */ });
  closure_129_1 = defaultResult;
  const obj = closure_1_2();
  closure_129_2 = obj.useRef(Object.create(null));
  const obj2 = closure_1_2();
  const callback = obj2.useCallback(() => { /* body not rendered: F8935 */ }, []);
  closure_129_3 = callback;
  const items = [];
  items[0] = defaultResult;
  const obj3 = closure_1_2();
  const callback1 = obj3.useCallback(function() { /* body not rendered: F8936 */ }, items);
  closure_129_4 = callback1;
  const items1 = [, ];
  items1[0] = callback;
  items1[1] = callback1;
  const obj4 = closure_1_2();
  return obj4.useMemo(() => { /* body not rendered: F8937 */ }, items1);
}
