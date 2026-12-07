function useFocusEvents(arg0) {
  let emitter;
  let state;
  ({ state, emitter } = arg0);
  closure_129_0 = emitter;
  closure_129_1 = undefined;
  closure_129_2 = undefined;
  closure_129_3 = undefined;
  closure_129_4 = undefined;
  const useResult = closure_1_2().use(closure_1_3.NavigationContext);
  closure_129_1 = useResult;
  const obj = closure_1_2();
  closure_129_2 = obj.useRef(undefined);
  const obj2 = closure_1_2();
  closure_129_3 = obj2.useRef(false);
  let key;
  if (state.routes[state.index] != null) {
    key = tmp2.key;
  }
  closure_129_4 = key;
  const items = [, , ];
  items[0] = key;
  items[1] = emitter;
  items[2] = useResult;
  const obj3 = closure_1_2();
  const effect = obj3.useEffect(() => { /* body not rendered: F8940 */ }, items);
  const items1 = [, , ];
  items1[0] = key;
  items1[1] = emitter;
  items1[2] = useResult;
  const obj4 = closure_1_2();
  const effect1 = obj4.useEffect(function() { /* body not rendered: F8941 */ }, items1);
  const items2 = [, , ];
  items2[0] = key;
  items2[1] = emitter;
  items2[2] = useResult;
  const obj5 = closure_1_2();
  const effect2 = obj5.useEffect(() => { /* body not rendered: F8942 */ }, items2);
}
