function AppContainer(arg0) {
  let WrapperComponent;
  let children;
  let rootViewStyle;
  ({ children, WrapperComponent, rootViewStyle } = arg0);
  let jsxResult = children;
  const rootTag = arg0.rootTag;
  if (WrapperComponent <= null) {
    const obj = { initialProps: null, children: null };
    obj.initialProps = tmp;
    obj.children = children;
    jsxResult = closure_1_2.jsx(WrapperComponent, obj);
  }
  const obj1 = { value: closure_1_1.createRootTag(rootTag), children: null };
  const jsx = closure_1_2.jsx;
  const Provider = closure_1_1.RootTagContext.Provider;
  const jsx2 = closure_1_2.jsx;
  const _default = closure_1_0.default;
  if (!rootViewStyle) {
    rootViewStyle = closure_1_3.root;
  }
  obj1.children = jsx2(_default, { style: rootViewStyle, pointerEvents: "box-none", children: jsxResult });
  return jsx(Provider, obj1);
}
