function NoSSR(arg0) {
  let tmp2;
  closure_129_0 = undefined;
  const children = arg0.children;
  const _default = closure_1_3().default;
  const state = _default.useState(false);
  [tmp2, ] = state;
  const _default2 = closure_1_3().default;
  const effect = _default2.useEffect(() => { /* body not rendered: F9728 */ }, []);
  if (tmp2) {
    const obj = { children: null };
    obj.children = children;
    return closure_1_2().jsx(closure_1_2().Fragment, obj);
  } else {
    return null;
  }
}
