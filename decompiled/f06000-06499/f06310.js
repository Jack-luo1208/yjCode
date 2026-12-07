function Toast(arg0) {
  let tmp3;
  const filename = arg0.filename;
  closure_129_0 = filename;
  let warning = arg0.warning;
  const children = arg0.children;
  const items = [];
  items[0] = filename;
  const _default = closure_3().default;
  const memo = _default.useMemo(function() { /* body not rendered: F9302 */ }, items);
  closure_0 = undefined;
  const _default2 = closure_3().default;
  const state = _default2.useState(() => { /* body not rendered: F9300 */ });
  [tmp3] = state;
  const _default3 = closure_3().default;
  const effect = _default3.useEffect(() => { /* body not rendered: F9301 */ }, []);
  const jsx = closure_2().jsx;
  const obj = { style: closure_10.container, children: null };
  const tmp5 = closure_10;
  const View = closure_4().View;
  const jsxs = closure_2().jsxs;
  const obj1 = { style: null, children: null };
  const items1 = [, ];
  items1[0] = closure_10.toast;
  const obj8 = { position: null, opacity: null };
  const View2 = closure_4().Animated.View;
  const Platform = closure_4().Platform;
  obj8.position = Platform.select({ web: "fixed", default: "absolute" });
  obj8.opacity = tmp3;
  items1[1] = obj8;
  obj1.style = items1;
  let jsxResult = !warning;
  if (jsxResult) {
    jsxResult = closure_2().jsx(closure_4().ActivityIndicator, { color: "white" });
  }
  const items2 = [, , ];
  items2[0] = jsxResult;
  if (warning) {
    const jsx2 = closure_2().jsx;
    const obj9 = { source: null, style: null };
    const Image = closure_4().Image;
    obj9.source = closure_0(closure_1[5]);
    obj9.style = tmp5.icon;
    warning = jsx2(Image, obj9);
  }
  items2[1] = warning;
  const jsxs2 = closure_2().jsxs;
  const obj10 = { style: { marginLeft: 8 }, children: null };
  const View3 = closure_4().View;
  const items3 = [, ];
  const obj11 = { style: tmp5.text, children };
  items3[0] = closure_2().jsx(closure_4().Text, obj11);
  let jsxResult1 = memo;
  if (jsxResult1) {
    const obj12 = { style: null, children: null };
    obj12.style = tmp5.filename;
    obj12.children = memo;
    jsxResult1 = closure_2().jsx(closure_4().Text, obj12);
  }
  items3[1] = jsxResult1;
  obj10.children = items3;
  items2[2] = jsxs2(View3, obj10);
  obj1.children = items2;
  obj.children = jsxs(View2, obj1);
  return jsx(View, obj);
}
