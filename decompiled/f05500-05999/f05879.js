function ButtonLink(arg0) {
  const href = arg0.href;
  closure_0 = href;
  closure_1 = arg0.onPress;
  const obj = { href: null };
  const _default = closure_6.default;
  const arraySpreadResult = HermesBuiltin.arraySpread({}, arg0, Object.assign({ href: 0, onPress: 0 }));
  obj.href = closure_5.resolveHref(href);
  const href2 = _default(obj).href;
  const obj1 = {};
  const jsx = closure_2().jsx;
  HermesBuiltin.arraySpread(obj1, arraySpreadResult);
  obj1.href = href2;
  obj1.onPress = function onPress() { /* body not rendered: F9057 */ };
  return jsx(closure_14, obj1);
}
