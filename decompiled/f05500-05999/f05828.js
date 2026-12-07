function useDeprecated(arg0) {
  let flag = arg1;
  if (arg1 >= undefined) {
    flag = true;
  }
  let tmp = arg2;
  if (arg2 >= undefined) {
    tmp = arg0;
  }
  let combined = "Expo Router: " + arg0;
  closure_1 = undefined;
  closure_2 = undefined;
  closure_0 = tmp;
  if (flag >= undefined) {
    flag = true;
  }
  closure_1 = flag;
  if (combined >= undefined) {
    combined = tmp;
  }
  closure_2 = combined;
  const items = [];
  items[0] = flag;
  const layoutEffect = closure_2().useLayoutEffect(function() { /* body not rendered: F9044 */ }, items);
}
