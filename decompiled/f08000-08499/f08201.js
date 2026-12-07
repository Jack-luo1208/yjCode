function useAnimatedProps(arg0) {
  closure_0 = arg0;
  const obj = closure_1_9;
  const reducer = closure_1_9.useReducer(() => { /* body not rendered: F10343 */ }, 0);
  const iter = reducer[Symbol.iterator]();
  iter.next();
  let tmp3 = iter === undefined;
  let nextResult1;
  if (!tmp3) {
    tmp3 = tmp6;
    if (!tmp3) {
      nextResult1 = iter.next();
      tmp3 = tmp6;
    }
  }
  closure_1 = nextResult1;
  if (!tmp3) {
    iter.return();
  }
  closure_2 = obj.useRef(null);
  closure_3 = obj.useRef(null);
  closure_4 = obj.useContext(closure_1_3.RootTagContext);
  const tmp8 = closure_1(function() { /* body not rendered: F10344 */ }, arg0);
  closure_5 = tmp8;
  const effect = obj.useEffect(() => { /* body not rendered: F10345 */ });
  closure_1_14(tmp8);
  const items = [];
  items[0] = tmp8;
  const items1 = [, ];
  const defaultResult = closure_1_4.default(obj.useCallback(function() { /* body not rendered: F10346 */ }, items));
  items1[0] = closure_1_11(tmp8, arg0);
  items1[1] = defaultResult;
  return items1;
}
