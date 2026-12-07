function f7165(arg0) {
  closure_0 = arg0;
  const items = [];
  items[0] = arg0.children;
  const memo = closure_3().useMemo(() => { /* body not rendered: F9770 */ }, items);
  const obj = { value: true, children: null };
  const jsx = closure_2().jsx;
  const IsWithinNativeNavigator = closure_4.IsWithinNativeNavigator;
  const obj1 = {};
  const jsx2 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj1.children = memo;
  obj1.UNSTABLE_router = closure_6.stackRouterOverride;
  obj.children = jsx2(closure_9, obj1);
  return jsx(IsWithinNativeNavigator, obj);
}
