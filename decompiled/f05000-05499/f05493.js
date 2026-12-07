function useChildListeners() {
  const obj = closure_1_2();
  const current = obj.useRef({ focus: [] }).current;
  closure_129_0 = current;
  const items = [];
  items[0] = current;
  const obj2 = closure_1_2();
  const obj1 = { listeners: current, addListener: obj2.useCallback(() => { /* body not rendered: F8891 */ }, items) };
  return obj1;
}
