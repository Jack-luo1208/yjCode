function EnsureSingleNavigator(arg0) {
  closure_0 = undefined;
  const children = arg0.children;
  const obj = closure_3();
  closure_0 = obj.useRef(undefined);
  const obj2 = closure_3();
  const memo = obj2.useMemo(() => { /* body not rendered: F8913 */ }, []);
  return closure_2().jsx(closure_6.Provider, { value: memo, children });
}
