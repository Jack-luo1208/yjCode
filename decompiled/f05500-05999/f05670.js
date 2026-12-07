function DelayedFreeze(arg0) {
  let tmp3;
  const freeze = arg0.freeze;
  closure_129_0 = freeze;
  closure_129_1 = undefined;
  const children = arg0.children;
  const _default = closure_1_0.default;
  const state = _default.useState(false);
  [tmp3, ] = state;
  const items = [];
  const _default2 = closure_1_0.default;
  items[0] = freeze;
  const effect = _default2.useEffect(function() { /* body not rendered: F9011 */ }, items);
  let freeze1 = false;
  const jsx = closure_1_2.jsx;
  const Freeze = closure_1_1.Freeze;
  if (freeze) {
    freeze1 = tmp3;
  }
  return jsx(Freeze, { freeze: freeze1, children });
}
