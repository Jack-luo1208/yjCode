function useWarnOnce(arg0) {
  closure_0 = arg0;
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = true;
  }
  closure_1 = flag;
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = arg0;
  }
  closure_2 = tmp;
  const items = [];
  items[0] = flag;
  const layoutEffect = closure_2().useLayoutEffect(function() { /* body not rendered: F9044 */ }, items);
}
