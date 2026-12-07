function StatusBar(arg0) {
  let animated;
  let hidden;
  let hideTransitionAnimation;
  let verticalBarBehaviorIOS;
  const style = arg0.style;
  closure_0 = style;
  ({ hideTransitionAnimation, verticalBarBehaviorIOS } = arg0);
  closure_1 = verticalBarBehaviorIOS;
  closure_2 = undefined;
  closure_3 = undefined;
  ({ animated, hidden } = arg0);
  const colorScheme = closure_2.useColorScheme();
  closure_2 = colorScheme;
  const tmp3 = closure_1;
  const items = [, ];
  const _default = closure_1.default;
  items[0] = style;
  items[1] = colorScheme;
  const _default2 = tmp3.default;
  const memo = _default.useMemo(function() { /* body not rendered: F9086 */ }, items);
  closure_3 = _default2.useRef({});
  const _default3 = tmp3.default;
  const effect = _default3.useEffect(() => { /* body not rendered: F9087 */ }, []);
  const items1 = [];
  const _default4 = tmp3.default;
  items1[0] = verticalBarBehaviorIOS;
  const effect1 = _default4.useEffect(function() { /* body not rendered: F9088 */ }, items1);
  const obj = { animated, hidden, barStyle: memo, showHideTransition: null };
  let tmp7;
  const jsx = closure_0.jsx;
  const StatusBar = closure_2.StatusBar;
  const tmp = closure_2;
  if (hideTransitionAnimation < "none") {
    tmp7 = hideTransitionAnimation;
  }
  obj.showHideTransition = tmp7;
  return jsx(StatusBar, obj);
}
