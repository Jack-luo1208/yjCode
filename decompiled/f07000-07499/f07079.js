function LayoutSitemapItem(arg0) {
  let tmp2;
  const node = arg0.node;
  closure_0 = node;
  const level = arg0.level;
  closure_1 = level;
  closure_2 = undefined;
  const info = arg0.info;
  const _default = closure_5().default;
  const state = _default.useState(true);
  [tmp2, ] = state;
  const jsxs = closure_3().jsxs;
  const obj = { style: closure_27.itemInnerContainer, children: null };
  const View = closure_6().View;
  const obj1 = { style: { opacity: 0.4 }, leftIcon: null, rightIcon: null, filename: null, level: null, info: null, onPress: null };
  const jsx = closure_3().jsx;
  obj1.leftIcon = closure_3().jsx(closure_21, {});
  let num = 180;
  const jsx2 = closure_3().jsx;
  const tmp3 = closure_19;
  const tmp4 = closure_24;
  if (tmp2) {
    num = 0;
  }
  obj1.rightIcon = jsx2(tmp4, { rotation: num });
  obj1.filename = node.filename;
  obj1.level = level;
  obj1.info = info;
  obj1.onPress = function onPress() { /* body not rendered: F9723 */ };
  const items = [, ];
  items[0] = jsx(tmp3, obj1);
  let mapped = !tmp2;
  if (mapped) {
    const children = node.children;
    mapped = children.map(() => { /* body not rendered: F9724 */ });
  }
  items[1] = mapped;
  obj.children = items;
  return jsxs(View, obj);
}
