function useLatestCallback(arg0) {
  closure_129_0 = arg0;
  const obj = closure_1_2();
  closure_129_1 = obj.useRef(arg0);
  const items = [];
  items[0] = arg0;
  const obj2 = closure_1_2();
  const current = obj2.useRef(function latestCallback() { /* body not rendered: F8882 */ }).current;
  closure_1_4(() => { /* body not rendered: F8883 */ }, items);
  return current;
}
