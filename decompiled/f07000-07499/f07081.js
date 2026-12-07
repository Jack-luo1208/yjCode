function SitemapItemPressable(arg0) {
  ({ style: closure_0, leftIcon: closure_1, rightIcon: closure_2, filename: closure_3, level: closure_4, info: closure_5 } = arg0);
  const obj = {};
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ style: 0, leftIcon: 0, rightIcon: 0, filename: 0, level: 0, info: 0 }));
  const jsx = closure_3().jsx;
  const Pressable = closure_10.Pressable;
  HermesBuiltin.arraySpread(obj, arraySpreadResult);
  obj.children = function children() { /* body not rendered: F9725 */ };
  return jsx(Pressable, obj);
}
