function useOptionsGetters(arg0) {
  closure_129_0 = arg0.key;
  closure_129_1 = arg0.options;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  closure_129_5 = undefined;
  closure_129_6 = undefined;
  const obj = closure_1_2();
  closure_129_2 = obj.useRef({});
  const addOptionsGetter = closure_1_2().use(closure_1_4.NavigationStateContext).addOptionsGetter;
  closure_129_3 = addOptionsGetter;
  closure_129_4 = closure_1_5.useIsRouteFocused(arg0.key);
  const obj2 = closure_1_2();
  closure_129_5 = obj2.useCallback(function() { /* body not rendered: F8920 */ }, []);
  const defaultResult = closure_1_3.default(function() { /* body not rendered: F8921 */ });
  closure_129_6 = defaultResult;
  const items = [, , ];
  items[0] = defaultResult;
  items[1] = addOptionsGetter;
  items[2] = arg0.key;
  const obj3 = closure_1_2();
  const effect = obj3.useEffect(() => { /* body not rendered: F8922 */ }, items);
  const obj4 = closure_1_2();
  const obj1 = { addOptionsGetter: obj4.useCallback(() => { /* body not rendered: F8923 */ }, []), getCurrentOptions: defaultResult };
  return obj1;
}
