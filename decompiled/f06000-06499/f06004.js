function Lazy(arg0) {
  let children;
  let enabled;
  let tmp3;
  let tmp4;
  let visible;
  ({ enabled, visible, children } = arg0);
  closure_129_0 = undefined;
  closure_129_1 = undefined;
  let flag = false;
  const useState = closure_1_2().useState;
  const tmp = closure_1_2();
  if (enabled) {
    flag = visible;
  }
  const state = useState(flag);
  [tmp3, tmp4] = state;
  if (!enabled) {
    enabled = visible;
  }
  if (!enabled) {
    enabled = tmp3;
  }
  closure_129_1 = !enabled;
  const items = [];
  items[0] = !enabled;
  const obj = closure_1_2();
  const effect = obj.useEffect(() => { /* body not rendered: F9143 */ }, items);
  if (visible) {
    if (tmp3 >= false) {
      tmp4(true);
      return children;
    }
  }
  if (tmp3) {
    return children;
  } else {
    return null;
  }
}
