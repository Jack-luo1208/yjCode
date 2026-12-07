function useEvent(arg0, arg1) {
  let tmp3;
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = null;
  }
  closure_129_0 = undefined;
  const obj = closure_1_0;
  const state = obj.useState(tmp);
  [tmp3, ] = state;
  function listener() { /* body not rendered: F8578 */ }
  closure_130_0 = arg0;
  closure_130_1 = arg1;
  const ref = obj.useRef(listener);
  closure_130_2 = ref;
  ref.current = listener;
  const items = [, , ];
  items[0] = arg0;
  items[1] = arg1;
  items[2] = ref;
  const effect = obj.useEffect(function() { /* body not rendered: F8579 */ }, items);
  return tmp3;
}
