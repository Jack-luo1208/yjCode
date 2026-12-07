function useEventListener(arg0, arg1, arg2) {
  closure_129_0 = arg0;
  closure_129_1 = arg1;
  const ref = closure_1_0.useRef(arg2);
  closure_129_2 = ref;
  ref.current = arg2;
  const items = [, , ];
  items[0] = arg0;
  items[1] = arg1;
  items[2] = ref;
  const effect = closure_1_0.useEffect(function() { /* body not rendered: F8579 */ }, items);
}
