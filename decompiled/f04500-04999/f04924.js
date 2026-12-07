function f4924(arg0) {
  closure_0 = arg0;
  const isStackAnimationDisabled = closure_4.useLinkPreviewContext().isStackAnimationDisabled;
  closure_1 = isStackAnimationDisabled;
  const items = [, ];
  ({ screenOptions: arr[0], children: arr[1] } = arg0);
  const memo = closure_3().useMemo(() => { /* body not rendered: F8648 */ }, items);
  closure_2 = memo;
  const items1 = [, ];
  items1[0] = memo;
  items1[1] = isStackAnimationDisabled;
  const memo1 = closure_3().useMemo(() => { /* body not rendered: F8649 */ }, items1);
  const items2 = [];
  items2[0] = arg0.children;
  const memo2 = closure_3().useMemo(() => { /* body not rendered: F8650 */ }, items2);
  const obj = { value: true, children: null };
  const jsx = closure_2().jsx;
  const IsWithinNativeNavigator = closure_6.IsWithinNativeNavigator;
  const obj1 = {};
  const jsx2 = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arg0);
  obj1.children = memo2;
  obj1.screenOptions = memo1;
  obj.children = jsx2(closure_10, obj1);
  return jsx(IsWithinNativeNavigator, obj);
}
